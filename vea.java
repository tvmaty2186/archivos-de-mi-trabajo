package defpackage;

import com.facebook.AccessToken;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class vea extends i74 {

    @ml5(AccessToken.ACCESS_TOKEN_KEY)
    private String accessToken;

    @ml5(AccessToken.EXPIRES_IN_KEY)
    private Long expiresInSeconds;

    @ml5("refresh_token")
    private String refreshToken;

    @ml5
    private String scope;

    @ml5("token_type")
    private String tokenType;

    @Override // defpackage.i74, defpackage.c74, java.util.AbstractMap
    public vea clone() {
        return (vea) super.clone();
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public Long getExpiresInSeconds() {
        return this.expiresInSeconds;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public String getScope() {
        return this.scope;
    }

    public String getTokenType() {
        return this.tokenType;
    }

    public vea setAccessToken(String str) {
        str.getClass();
        this.accessToken = str;
        return this;
    }

    public vea setExpiresInSeconds(Long l) {
        this.expiresInSeconds = l;
        return this;
    }

    public vea setRefreshToken(String str) {
        this.refreshToken = str;
        return this;
    }

    public vea setScope(String str) {
        this.scope = str;
        return this;
    }

    public vea setTokenType(String str) {
        str.getClass();
        this.tokenType = str;
        return this;
    }

    @Override // defpackage.i74, defpackage.c74
    public vea set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }
}
