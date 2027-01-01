package defpackage;

import com.google.api.client.auth.oauth2.TokenResponseException;
import com.tiktok.open.sdk.auth.constants.Keys;
import java.io.IOException;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class uea extends c74 {
    bm4 clientAuthentication;

    @ml5("grant_type")
    private String grantType;
    private final vj5 jsonFactory;
    km4 requestInitializer;
    protected Class<? extends vea> responseClass;

    @ml5(Keys.WebAuth.QUERY_SCOPE)
    private String scopes;
    private k74 tokenServerUrl;
    private final sm4 transport;

    public uea(sm4 sm4Var, vj5 vj5Var, k74 k74Var, String str) {
        sm4Var.getClass();
        this.transport = sm4Var;
        vj5Var.getClass();
        this.jsonFactory = vj5Var;
        setTokenServerUrl(k74Var);
        setGrantType(str);
        setResponseClass(vea.class);
    }

    public vea execute() {
        return (vea) executeUnparsed().d(this.responseClass);
    }

    public final om4 executeUnparsed() throws IOException {
        sm4 sm4Var = this.transport;
        opb opbVar = new opb(this, 1);
        sm4Var.getClass();
        k74 k74Var = this.tokenServerUrl;
        swa swaVar = new swa(this);
        jm4 jm4Var = new jm4(sm4Var);
        if (k74Var != null) {
            jm4Var.k = k74Var;
        }
        opbVar.initialize(jm4Var);
        jm4Var.d("POST");
        jm4Var.f3410h = swaVar;
        jm4Var.o = new dk5(this.jsonFactory);
        jm4Var.q = false;
        om4 om4VarB = jm4Var.b();
        if (d94.F(om4VarB.f)) {
            return om4VarB;
        }
        throw TokenResponseException.from(this.jsonFactory, om4VarB);
    }

    public final bm4 getClientAuthentication() {
        return this.clientAuthentication;
    }

    public final String getGrantType() {
        return this.grantType;
    }

    public final vj5 getJsonFactory() {
        return this.jsonFactory;
    }

    public final km4 getRequestInitializer() {
        return this.requestInitializer;
    }

    public final Class<? extends vea> getResponseClass() {
        return this.responseClass;
    }

    public final String getScopes() {
        return this.scopes;
    }

    public final k74 getTokenServerUrl() {
        return this.tokenServerUrl;
    }

    public final sm4 getTransport() {
        return this.transport;
    }

    public uea setGrantType(String str) {
        str.getClass();
        this.grantType = str;
        return this;
    }

    public uea setResponseClass(Class cls) {
        this.responseClass = vea.class;
        return this;
    }

    public uea setScopes(Collection collection) {
        this.scopes = collection == null ? null : ((a53) si5.A().b).g(collection);
        return this;
    }

    public uea setTokenServerUrl(k74 k74Var) {
        this.tokenServerUrl = k74Var;
        xz8.i(k74Var.getFragment() == null);
        return this;
    }

    @Override // defpackage.c74
    public uea set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }
}
