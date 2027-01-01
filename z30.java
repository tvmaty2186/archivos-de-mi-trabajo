package defpackage;

import com.google.api.client.googleapis.auth.oauth2.GoogleOAuthConstants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class z30 {
    String authorizationServerEncodedUrl;
    bm4 clientAuthentication;
    String clientId;
    a40 credentialCreatedListener;
    g22 credentialDataStore;

    @Deprecated
    pw1 credentialStore;
    vj5 jsonFactory;
    fw1 method;
    b40 pkce;
    km4 requestInitializer;
    k74 tokenServerUrl;
    sm4 transport;
    Collection<String> scopes = new ArrayList();
    sa1 clock = sa1.X8;
    Collection<nw1> refreshListeners = new ArrayList();

    public z30(k05 k05Var, sm4 sm4Var, vj5 vj5Var, k74 k74Var, aa1 aa1Var, String str) {
        setMethod(k05Var);
        setTransport(sm4Var);
        setJsonFactory(vj5Var);
        setTokenServerUrl(k74Var);
        setClientAuthentication(aa1Var);
        setClientId(str);
        setAuthorizationServerEncodedUrl(GoogleOAuthConstants.AUTHORIZATION_SERVER_URL);
    }

    public z30 enablePKCE() {
        b40 b40Var = new b40();
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        try {
            byte[] bytes = d12.t(bArr).getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes, 0, bytes.length);
            d12.t(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
        }
        this.pkce = b40Var;
        return this;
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

    public final a40 getCredentialCreatedListener() {
        return null;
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

    public final k74 getTokenServerUrl() {
        return this.tokenServerUrl;
    }

    public final sm4 getTransport() {
        return this.transport;
    }

    public z30 setAuthorizationServerEncodedUrl(String str) {
        str.getClass();
        this.authorizationServerEncodedUrl = str;
        return this;
    }

    public z30 setClientAuthentication(bm4 bm4Var) {
        this.clientAuthentication = bm4Var;
        return this;
    }

    public z30 setClientId(String str) {
        str.getClass();
        this.clientId = str;
        return this;
    }

    public z30 setClock(sa1 sa1Var) {
        sa1Var.getClass();
        this.clock = sa1Var;
        return this;
    }

    public z30 setJsonFactory(vj5 vj5Var) {
        vj5Var.getClass();
        this.jsonFactory = vj5Var;
        return this;
    }

    public z30 setMethod(fw1 fw1Var) {
        fw1Var.getClass();
        this.method = fw1Var;
        return this;
    }

    public z30 setRefreshListeners(Collection collection) {
        collection.getClass();
        this.refreshListeners = collection;
        return this;
    }

    public z30 setRequestInitializer(km4 km4Var) {
        this.requestInitializer = km4Var;
        return this;
    }

    public z30 setScopes(Collection collection) {
        this.scopes = collection;
        return this;
    }

    public z30 setTokenServerUrl(k74 k74Var) {
        k74Var.getClass();
        this.tokenServerUrl = k74Var;
        return this;
    }

    public z30 setTransport(sm4 sm4Var) {
        sm4Var.getClass();
        this.transport = sm4Var;
        return this;
    }
}
