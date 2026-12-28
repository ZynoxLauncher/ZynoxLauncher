package com.zynox.launcher.version;

import android.os.Handler;
import android.os.Looper;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VersionManager {

    private static final String MANIFEST_URL =
            "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json";

    private final List<VersionInfo> versions =
            new ArrayList<>();

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    private final Handler mainHandler =
            new Handler(Looper.getMainLooper());

    public interface VersionCallback {
        void onSuccess(List<VersionInfo> versions);
        void onError(String message);
    }

    public void fetchVersions(VersionCallback callback) {

        executor.execute(() -> {

            HttpURLConnection connection = null;

            try {
                URL url = new URL(MANIFEST_URL);

                connection = (HttpURLConnection)
                        url.openConnection();

                connection.setRequestMethod("GET");
                connection.setConnectTimeout(15000);
                connection.setReadTimeout(20000);
                connection.setRequestProperty(
                        "Accept", "application/json"
                );

                int responseCode =
                        connection.getResponseCode();

                if (responseCode != 200) {
                    throw new Exception(
                            "Server error: " + responseCode
                    );
                }

                StringBuilder response =
                        new StringBuilder();

                try (InputStream input =
                             connection.getInputStream();

                     BufferedReader reader =
                             new BufferedReader(
                                     new InputStreamReader(
                                             input,
                                             StandardCharsets.UTF_8
                                     )
                             )) {

                    String line;

                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                }

                JSONObject manifest =
                        new JSONObject(response.toString());

                JSONArray list =
                        manifest.getJSONArray("versions");

                List<VersionInfo> result =
                        new ArrayList<>();

                for (int i = 0; i < list.length(); i++) {

                    JSONObject item =
                            list.getJSONObject(i);

                    String versionId =
                            item.getString("id");

                    int javaVersion =
                            getJavaVersionFallback(versionId);

                    result.add(new VersionInfo(
                            versionId,
                            item.getString("type"),
                            item.optString("releaseTime", ""),
                            item.getString("url"),
                            javaVersion
                    ));
                }

                synchronized (versions) {
                    versions.clear();
                    versions.addAll(result);
                }

                mainHandler.post(() ->
                        callback.onSuccess(
                                new ArrayList<>(result)
                        )
                );

            } catch (Exception e) {

                String message = e.getMessage();

                mainHandler.post(() ->
                        callback.onError(
                                message != null
                                        ? message
                                        : "Unable to load versions"
                        )
                );

            } finally {

                if (connection != null) {
                    connection.disconnect();
                }
            }
        });
    }

    private int getJavaVersionFallback(String versionId) {

        if (versionId == null || !versionId.startsWith("1.")) {
            return 0;
        }

        try {
            String[] parts = versionId.split("\\.");

            int minor = Integer.parseInt(parts[1]);
            int patch = 0;

            if (parts.length > 2) {
                patch = Integer.parseInt(
                        parts[2].replaceAll("[^0-9].*", "")
                );
            }

            if (minor >= 21) {
                return 21;
            }

            if (minor == 20 && patch >= 5) {
                return 21;
            }

            if (minor == 17) {
                return 16;
            }

            if (minor >= 18) {
                return 17;
            }

            return 8;

        } catch (Exception e) {
            return 0;
        }
    }

    public List<VersionInfo> getVersions() {
        synchronized (versions) {
            return new ArrayList<>(versions);
        }
    }

    public void close() {
        executor.shutdownNow();
    }

    public void clearVersions() {
        synchronized (versions) {
            versions.clear();
        }
    }
}
