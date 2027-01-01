package com.google.api.client.googleapis.auth.oauth2;

import defpackage.aa1;
import defpackage.bm4;
import defpackage.e40;
import defpackage.k74;
import defpackage.km4;
import defpackage.sm4;
import defpackage.uea;
import defpackage.vj5;
import java.io.IOException;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class GoogleAuthorizationCodeTokenRequest extends e40 {
    public GoogleAuthorizationCodeTokenRequest(sm4 sm4Var, vj5 vj5Var, String str, String str2, String str3, String str4, String str5) {
        super(sm4Var, vj5Var, new k74(str), "authorization_code");
        setCode(str4);
        m438setClientAuthentication((bm4) new aa1(str2, str3, 0));
        setRedirectUri(str5);
    }

    @Override // defpackage.uea
    public GoogleTokenResponse execute() throws IOException {
        return (GoogleTokenResponse) executeUnparsed().d(GoogleTokenResponse.class);
    }

    @Override // defpackage.e40
    /* JADX INFO: renamed from: setClientAuthentication, reason: merged with bridge method [inline-methods] */
    public GoogleAuthorizationCodeTokenRequest m438setClientAuthentication(bm4 bm4Var) {
        bm4Var.getClass();
        super.m438setClientAuthentication(bm4Var);
        return this;
    }

    @Override // defpackage.e40
    public GoogleAuthorizationCodeTokenRequest setRedirectUri(String str) {
        str.getClass();
        super.setRedirectUri(str);
        return this;
    }

    @Override // defpackage.e40, defpackage.uea
    public /* bridge */ /* synthetic */ e40 setScopes(Collection collection) {
        return setScopes((Collection<String>) collection);
    }

    @Override // defpackage.e40
    public GoogleAuthorizationCodeTokenRequest setCode(String str) {
        super.setCode(str);
        return this;
    }

    @Override // defpackage.uea
    public /* bridge */ /* synthetic */ uea setScopes(Collection collection) {
        return setScopes((Collection<String>) collection);
    }

    @Override // defpackage.uea
    public GoogleAuthorizationCodeTokenRequest setGrantType(String str) {
        super.setGrantType(str);
        return this;
    }

    @Override // defpackage.e40
    /* JADX INFO: renamed from: setRequestInitializer, reason: merged with bridge method [inline-methods] */
    public GoogleAuthorizationCodeTokenRequest m439setRequestInitializer(km4 km4Var) {
        super.m439setRequestInitializer(km4Var);
        return this;
    }

    @Override // defpackage.e40, defpackage.uea
    public GoogleAuthorizationCodeTokenRequest setScopes(Collection<String> collection) {
        super.setScopes((Collection) collection);
        return this;
    }

    @Override // defpackage.uea
    public GoogleAuthorizationCodeTokenRequest setTokenServerUrl(k74 k74Var) {
        super.setTokenServerUrl(k74Var);
        return this;
    }

    @Override // defpackage.uea, defpackage.c74
    public GoogleAuthorizationCodeTokenRequest set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }

    public GoogleAuthorizationCodeTokenRequest(sm4 sm4Var, vj5 vj5Var, String str, String str2, String str3, String str4) {
        this(sm4Var, vj5Var, GoogleOAuthConstants.TOKEN_SERVER_URL, str, str2, str3, str4);
    }
}
