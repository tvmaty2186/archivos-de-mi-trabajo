package defpackage;

import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class c40 {
    private final String authorizationServerEncodedUrl;
    private final bm4 clientAuthentication;
    private final String clientId;
    private final sa1 clock;
    private final a40 credentialCreatedListener;
    private final g22 credentialDataStore;

    @Deprecated
    private final pw1 credentialStore;
    private final vj5 jsonFactory;
    private final fw1 method;
    private final b40 pkce;
    private final Collection<nw1> refreshListeners;
    private final km4 requestInitializer;
    private final Collection<String> scopes;
    private final String tokenServerEncodedUrl;
    private final sm4 transport;

    public c40(GoogleAuthorizationCodeFlow.Builder builder) {
        fw1 fw1Var = builder.method;
        fw1Var.getClass();
        this.method = fw1Var;
        sm4 sm4Var = builder.transport;
        sm4Var.getClass();
        this.transport = sm4Var;
        vj5 vj5Var = builder.jsonFactory;
        vj5Var.getClass();
        this.jsonFactory = vj5Var;
        k74 k74Var = builder.tokenServerUrl;
        k74Var.getClass();
        this.tokenServerEncodedUrl = k74Var.build();
        this.clientAuthentication = builder.clientAuthentication;
        String str = builder.clientId;
        str.getClass();
        this.clientId = str;
        String str2 = builder.authorizationServerEncodedUrl;
        str2.getClass();
        this.authorizationServerEncodedUrl = str2;
        this.requestInitializer = builder.requestInitializer;
        this.scopes = Collections.unmodifiableCollection(builder.scopes);
        sa1 sa1Var = builder.clock;
        sa1Var.getClass();
        this.clock = sa1Var;
        this.refreshListeners = Collections.unmodifiableCollection(builder.refreshListeners);
        this.pkce = builder.pkce;
    }

    public hw1 createAndStoreCredential(vea veaVar, String str) throws IOException {
        gw1 gw1Var = new gw1(this.method);
        gw1Var.transport = this.transport;
        gw1Var.jsonFactory = this.jsonFactory;
        gw1Var.setTokenServerEncodedUrl(this.tokenServerEncodedUrl);
        gw1Var.clientAuthentication = this.clientAuthentication;
        gw1Var.requestInitializer = this.requestInitializer;
        gw1Var.setClock(this.clock);
        gw1Var.getRefreshListeners().addAll(this.refreshListeners);
        hw1 hw1Var = new hw1(gw1Var);
        hw1Var.setFromTokenResponse(veaVar);
        return hw1Var;
    }

    public final String getAuthorizationServerEncodedUrl() {
        return this.authorizationServerEncodedUrl;
    }

    public final bm4 getClientAuthentication() {
        return this.clientAuthentication;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final sa1 getClock() {
        return this.clock;
    }

    public final g22 getCredentialDataStore() {
        return null;
    }

    @Deprecated
    public final pw1 getCredentialStore() {
        return null;
    }

    public final vj5 getJsonFactory() {
        return this.jsonFactory;
    }

    public final fw1 getMethod() {
        return this.method;
    }

    public final Collection<nw1> getRefreshListeners() {
        return this.refreshListeners;
    }

    public final km4 getRequestInitializer() {
        return this.requestInitializer;
    }

    public final Collection<String> getScopes() {
        return this.scopes;
    }

    public final String getScopesAsString() {
        si5 si5VarA = si5.A();
        return ((a53) si5VarA.b).g(this.scopes);
    }

    public final String getTokenServerEncodedUrl() {
        return this.tokenServerEncodedUrl;
    }

    public final sm4 getTransport() {
        return this.transport;
    }

    public hw1 loadCredential(String str) throws IOException {
        return null;
    }
}
