package com.google.api.client.googleapis.auth.oauth2;

import com.facebook.AuthenticationToken;
import defpackage.ml5;
import defpackage.vea;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class GoogleTokenResponse extends vea {

    @ml5(AuthenticationToken.AUTHENTICATION_TOKEN_KEY)
    private String idToken;

    @Override // defpackage.vea, defpackage.i74, defpackage.c74, java.util.AbstractMap
    public GoogleTokenResponse clone() {
        return (GoogleTokenResponse) super.clone();
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public GoogleIdToken parseIdToken() throws IOException {
        return GoogleIdToken.parse(getFactory(), getIdToken());
    }

    public GoogleTokenResponse setIdToken(String str) {
        str.getClass();
        this.idToken = str;
        return this;
    }

    @Override // defpackage.vea
    public GoogleTokenResponse setAccessToken(String str) {
        super.setAccessToken(str);
        return this;
    }

    @Override // defpackage.vea
    public GoogleTokenResponse setExpiresInSeconds(Long l) {
        super.setExpiresInSeconds(l);
        return this;
    }

    @Override // defpackage.vea
    public GoogleTokenResponse setRefreshToken(String str) {
        super.setRefreshToken(str);
        return this;
    }

    @Override // defpackage.vea
    public GoogleTokenResponse setScope(String str) {
        super.setScope(str);
        return this;
    }

    @Override // defpackage.vea
    public GoogleTokenResponse setTokenType(String str) {
        super.setTokenType(str);
        return this;
    }

    @Override // defpackage.vea, defpackage.i74, defpackage.c74
    public GoogleTokenResponse set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }
}
