package com.aliyun.player.nativeclass;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class PreloadConfig {
    private String[] mCustomHeaders;
    public int mLoadStartPositionMs;
    public int mNetworkRetryCount;
    public int mNetworkTimeout;
    private int mOptionIntValue;
    private String mOptionStringValue;
    private PreloadOptionType mOptionType;
    public int mPreloadDuration;
    public String mReferrer;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum PreloadOptionType {
        RESOLUTION,
        BANDWIDTH,
        QUALITY,
        NONE
    }

    public PreloadConfig(int i2) {
        this.mPreloadDuration = 1000;
        this.mLoadStartPositionMs = 0;
        this.mNetworkTimeout = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        this.mNetworkRetryCount = 2;
        this.mReferrer = "";
        this.mCustomHeaders = null;
        this.mOptionType = PreloadOptionType.NONE;
        this.mPreloadDuration = i2;
    }

    public String[] getCustomHeaders() {
        return this.mCustomHeaders;
    }

    public int getDefaultBandWidth() {
        if (this.mOptionType == PreloadOptionType.BANDWIDTH) {
            return this.mOptionIntValue;
        }
        return 0;
    }

    public String getDefaultQuality() {
        if (this.mOptionType == PreloadOptionType.QUALITY) {
            return this.mOptionStringValue;
        }
        return null;
    }

    public int getDefaultResolution() {
        if (this.mOptionType == PreloadOptionType.RESOLUTION) {
            return this.mOptionIntValue;
        }
        return 0;
    }

    public PreloadOptionType getDefaultType() {
        return this.mOptionType;
    }

    public int getDuration() {
        return this.mPreloadDuration;
    }

    public int getLoadStartPositionMs() {
        return this.mLoadStartPositionMs;
    }

    public int getNetworkRetryCount() {
        return this.mNetworkRetryCount;
    }

    public int getNetworkTimeout() {
        return this.mNetworkTimeout;
    }

    public String getReferrer() {
        return this.mReferrer;
    }

    public void setCustomHeaders(String[] strArr) {
        this.mCustomHeaders = strArr;
    }

    public void setDefaultBandWidth(int i2) {
        this.mOptionType = PreloadOptionType.BANDWIDTH;
        this.mOptionIntValue = i2;
        this.mOptionStringValue = null;
    }

    public void setDefaultQuality(String str) {
        this.mOptionType = PreloadOptionType.QUALITY;
        this.mOptionStringValue = str;
        this.mOptionIntValue = 0;
    }

    public void setDefaultResolution(int i2) {
        this.mOptionType = PreloadOptionType.RESOLUTION;
        this.mOptionIntValue = i2;
        this.mOptionStringValue = null;
    }

    public void setDuration(int i2) {
        this.mPreloadDuration = i2;
    }

    public void setLoadStartPositionMs(int i2) {
        this.mLoadStartPositionMs = i2;
    }

    public void setNetworkRetryCount(int i2) {
        this.mNetworkRetryCount = i2;
    }

    public void setNetworkTimeout(int i2) {
        this.mNetworkTimeout = i2;
    }

    public void setReferrer(String str) {
        this.mReferrer = str;
    }

    public PreloadConfig() {
        this.mPreloadDuration = 1000;
        this.mLoadStartPositionMs = 0;
        this.mNetworkTimeout = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        this.mNetworkRetryCount = 2;
        this.mReferrer = "";
        this.mCustomHeaders = null;
        this.mOptionType = PreloadOptionType.NONE;
    }
}
