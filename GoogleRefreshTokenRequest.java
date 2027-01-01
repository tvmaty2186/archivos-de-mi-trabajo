package com.google.api.client.googleapis.auth.oauth2;

import defpackage.aa1;
import defpackage.bm4;
import defpackage.gr8;
import defpackage.k74;
import defpackage.km4;
import defpackage.sm4;
import defpackage.uea;
import defpackage.vj5;
import java.io.IOException;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class GoogleRefreshTokenRequest extends gr8 {
    public GoogleRefreshTokenRequest(sm4 sm4Var, vj5 vj5Var, String str, String str2, String str3) {
        super(sm4Var, vj5Var, new k74(GoogleOAuthConstants.TOKEN_SERVER_URL), str);
        m444setClientAuthentication((bm4) new aa1(str2, str3, 0));
    }

    @Override // defpackage.uea
    public GoogleTokenResponse execute() throws IOException {
        return (GoogleTokenResponse) executeUnparsed().d(GoogleTokenResponse.class);
    }

    @Override // defpackage.gr8, defpackage.uea
    public /* bridge */ /* synthetic */ gr8 setScopes(Collection collection) {
        return setScopes((Collection<String>) collection);
    }

    @Override // defpackage.gr8
    public GoogleRefreshTokenRequest setRefreshToken(String str) {
        super.setRefreshToken(str);
        return this;
    }

    @Override // defpackage.uea
    public /* bridge */ /* synthetic */ uea setScopes(Collection collection) {
        return setScopes((Collection<String>) collection);
    }

    @Override // defpackage.gr8
    /* JADX INFO: renamed from: setClientAuthentication, reason: merged with bridge method [inline-methods] */
    public GoogleRefreshTokenRequest m444setClientAuthentication(bm4 bm4Var) {
        super.m444setClientAuthentication(bm4Var);
        return this;
    }

    @Override // defpackage.gr8, defpackage.uea
    public GoogleRefreshTokenRequest setGrantType(String str) {
        super.setGrantType(str);
        return this;
    }

    @Override // defpackage.gr8
    /* JADX INFO: renamed from: setRequestInitializer, reason: merged with bridge method [inline-methods] */
    public GoogleRefreshTokenRequest m445setRequestInitializer(km4 km4Var) {
        super.m445setRequestInitializer(km4Var);
        return this;
    }

    @Override // defpackage.gr8, defpackage.uea
    public GoogleRefreshTokenRequest setScopes(Collection<String> collection) {
        super.setScopes((Collection) collection);
        return this;
    }

    @Override // defpackage.gr8, defpackage.uea
    public GoogleRefreshTokenRequest setTokenServerUrl(k74 k74Var) {
        super.setTokenServerUrl(k74Var);
        return this;
    }

    @Override // defpackage.gr8, defpackage.uea, defpackage.c74
    public GoogleRefreshTokenRequest set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }
}
