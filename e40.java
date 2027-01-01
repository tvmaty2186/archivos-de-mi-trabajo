package defpackage;

import com.tiktok.open.sdk.auth.constants.Keys;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class e40 extends uea {

    @ml5
    private String code;

    @ml5(Keys.WebAuth.QUERY_REDIRECT_URI)
    private String redirectUri;

    public final String getCode() {
        return this.code;
    }

    public final String getRedirectUri() {
        return this.redirectUri;
    }

    @Override // defpackage.uea, defpackage.c74
    public e40 set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }

    public e40 setClientAuthentication(bm4 bm4Var) {
        this.clientAuthentication = bm4Var;
        return this;
    }

    public e40 setCode(String str) {
        str.getClass();
        this.code = str;
        return this;
    }

    @Override // defpackage.uea
    public e40 setGrantType(String str) {
        super.setGrantType(str);
        return this;
    }

    public e40 setRedirectUri(String str) {
        this.redirectUri = str;
        return this;
    }

    public e40 setRequestInitializer(km4 km4Var) {
        this.requestInitializer = km4Var;
        return this;
    }

    @Override // defpackage.uea
    public /* bridge */ /* synthetic */ uea setResponseClass(Class cls) {
        return setResponseClass((Class<? extends vea>) cls);
    }

    @Override // defpackage.uea
    public e40 setScopes(Collection collection) {
        super.setScopes(collection);
        return this;
    }

    @Override // defpackage.uea
    public e40 setTokenServerUrl(k74 k74Var) {
        super.setTokenServerUrl(k74Var);
        return this;
    }

    @Override // defpackage.uea
    public e40 setResponseClass(Class<? extends vea> cls) {
        this.responseClass = cls;
        return this;
    }
}
