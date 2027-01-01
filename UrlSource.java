package com.aliyun.player.source;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class UrlSource extends SourceBase {
    private long mOriginSize;
    private String mUri = null;
    private String mCacheFilePath = null;

    public UrlSource() {
        this.mQuality = "AUTO";
        this.mForceQuality = true;
        this.mOriginSize = 0L;
    }

    public String getCacheFilePath() {
        return this.mCacheFilePath;
    }

    public long getOriginSize() {
        return this.mOriginSize;
    }

    public String getUri() {
        return this.mUri;
    }

    public void setCacheFilePath(String str) {
        this.mCacheFilePath = str;
    }

    public void setOriginSize(long j) {
        this.mOriginSize = j;
    }

    public void setUri(String str) {
        this.mUri = str;
    }
}
