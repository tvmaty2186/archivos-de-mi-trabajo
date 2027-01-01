package com.aliyun.player.source;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class SourceBase {
    private String mCoverPath;
    protected boolean mForceQuality = false;
    protected String mQuality;
    private String mTitle;

    public String getCoverPath() {
        return this.mCoverPath;
    }

    public String getQuality() {
        return this.mQuality;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public boolean isForceQuality() {
        return this.mForceQuality;
    }

    public void setCoverPath(String str) {
        this.mCoverPath = str;
    }

    public void setQuality(String str) {
        this.mQuality = str;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }
}
