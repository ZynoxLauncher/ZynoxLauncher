package com.zynox.launcher.version;

public class VersionInfo {

    private final String id;
    private final String type;
    private final String releaseTime;
    private final String url;

    public VersionInfo(
            String id,
            String type,
            String releaseTime,
            String url
    ) {
        this.id = id;
        this.type = type;
        this.releaseTime = releaseTime;
        this.url = url;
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

    @Override
    public String toString() {
        return id + " (" + type + ")";
    }
}
