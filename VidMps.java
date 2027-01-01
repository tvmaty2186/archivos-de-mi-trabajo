package com.aliyun.player.source;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class VidMps extends VidSourceBase {
    private String mAccessKeyId;
    private String mAccessKeySecret;
    private String mAuthInfo;
    private String mHlsUriToken;
    private String mMediaId;
    private String mPlayDomain;
    private String mRegion;
    private String mSecurityToken;

    @Deprecated
    public String getAccessKeyId() {
        return this.mAccessKeyId;
    }

    @Deprecated
    public String getAccessKeySecret() {
        return this.mAccessKeySecret;
    }

    @Deprecated
    public String getAuthInfo() {
        return this.mAuthInfo;
    }

    @Deprecated
    public String getHlsUriToken() {
        return this.mHlsUriToken;
    }

    @Deprecated
    public String getMediaId() {
        return this.mMediaId;
    }

    @Deprecated
    public String getPlayDomain() {
        return this.mPlayDomain;
    }

    @Deprecated
    public String getRegion() {
        return this.mRegion;
    }

    @Deprecated
    public String getSecurityToken() {
        return this.mSecurityToken;
    }

    @Deprecated
    public void setAccessKeyId(String str) {
        this.mAccessKeyId = str;
    }

    @Deprecated
    public void setAccessKeySecret(String str) {
        this.mAccessKeySecret = str;
    }

    @Deprecated
    public void setAuthInfo(String str) {
        this.mAuthInfo = str;
    }

    @Deprecated
    public void setHlsUriToken(String str) {
        this.mHlsUriToken = str;
    }

    @Deprecated
    public void setMediaId(String str) {
        this.mMediaId = str;
    }

    @Deprecated
    public void setPlayDomain(String str) {
        this.mPlayDomain = str;
    }

    @Deprecated
    public void setQuality(String str, boolean z) {
        this.mQuality = str;
        this.mForceQuality = z;
    }

    @Deprecated
    public void setRegion(String str) {
        this.mRegion = str;
    }

    @Deprecated
    public void setSecurityToken(String str) {
        this.mSecurityToken = str;
    }
}
