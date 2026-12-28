package com.zynox.launcher.version;

public class VersionInfo {

    private final String id;
    private final String type;
    private final String releaseTime;
    private final String url;
    private final int javaMajorVersion;

    public VersionInfo(
            String id,
            String type,
            String releaseTime,
            String url,
            int javaMajorVersion
    ) {
        this.id = id;
        this.type = type;
        this.releaseTime = releaseTime;
        this.url = url;
        this.javaMajorVersion = javaMajorVersion;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getReleaseTime() {
        return releaseTime;
    }

    public String getUrl() {
        return url;
    }

    public int getJavaMajorVersion() {
        return javaMajorVersion;
    }

    @Override
    public String toString() {
        return id + " (" + type + ")";
    }
}
