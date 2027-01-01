package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class gr8 extends uea {

    @ml5("refresh_token")
    private String refreshToken;

    public gr8(sm4 sm4Var, vj5 vj5Var, k74 k74Var, String str) {
        super(sm4Var, vj5Var, k74Var, "refresh_token");
        setRefreshToken(str);
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public gr8 setClientAuthentication(bm4 bm4Var) {
        this.clientAuthentication = bm4Var;
        return this;
    }

    public gr8 setRefreshToken(String str) {
        str.getClass();
        this.refreshToken = str;
        return this;
    }

    public gr8 setRequestInitializer(km4 km4Var) {
        this.requestInitializer = km4Var;
        return this;
    }

    @Override // defpackage.uea
    public /* bridge */ /* synthetic */ uea setResponseClass(Class cls) {
        return setResponseClass((Class<? extends vea>) cls);
    }

    @Override // defpackage.uea
    public gr8 setScopes(Collection collection) {
        super.setScopes(collection);
        return this;
    }

    @Override // defpackage.uea
    public gr8 setGrantType(String str) {
        super.setGrantType(str);
        return this;
    }

    @Override // defpackage.uea
    public gr8 setResponseClass(Class<? extends vea> cls) {
        this.responseClass = cls;
        return this;
    }

    @Override // defpackage.uea
    public gr8 setTokenServerUrl(k74 k74Var) {
        super.setTokenServerUrl(k74Var);
        return this;
    }

    @Override // defpackage.uea, defpackage.c74
    public gr8 set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }
}
