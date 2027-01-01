package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.json.JsonToken;
import com.google.api.client.json.webtoken.JsonWebSignature;
import com.google.api.client.json.webtoken.JsonWebToken;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.a53;
import defpackage.aa1;
import defpackage.bm4;
import defpackage.gw1;
import defpackage.hk5;
import defpackage.ho3;
import defpackage.hw1;
import defpackage.i74;
import defpackage.k05;
import defpackage.k74;
import defpackage.km4;
import defpackage.lya;
import defpackage.mk3;
import defpackage.mq5;
import defpackage.mya;
import defpackage.nw1;
import defpackage.ph6;
import defpackage.sa1;
import defpackage.si5;
import defpackage.sm4;
import defpackage.uea;
import defpackage.ui0;
import defpackage.un7;
import defpackage.vea;
import defpackage.vj5;
import defpackage.xz8;
import defpackage.yz0;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class GoogleCredential extends hw1 {
    static final String SERVICE_ACCOUNT_FILE_TYPE = "service_account";
    static final String USER_FILE_TYPE = "authorized_user";
    private static DefaultCredentialProvider defaultCredentialProvider = new DefaultCredentialProvider();
    private String serviceAccountId;
    private PrivateKey serviceAccountPrivateKey;
    private String serviceAccountPrivateKeyId;
    private String serviceAccountProjectId;
    private Collection<String> serviceAccountScopes;
    private String serviceAccountUser;

    public GoogleCredential(Builder builder) {
        super(builder);
        PrivateKey privateKey = builder.serviceAccountPrivateKey;
        String str = builder.serviceAccountId;
        if (privateKey == null) {
            xz8.i(str == null && builder.serviceAccountScopes == null && builder.serviceAccountUser == null);
            return;
        }
        str.getClass();
        this.serviceAccountId = str;
        this.serviceAccountProjectId = builder.serviceAccountProjectId;
        Collection<String> collection = builder.serviceAccountScopes;
        this.serviceAccountScopes = collection == null ? Collections.EMPTY_LIST : Collections.unmodifiableCollection(collection);
        this.serviceAccountPrivateKey = builder.serviceAccountPrivateKey;
        this.serviceAccountPrivateKeyId = builder.serviceAccountPrivateKeyId;
        this.serviceAccountUser = builder.serviceAccountUser;
    }

    public static GoogleCredential fromStream(InputStream inputStream, sm4 sm4Var, vj5 vj5Var) throws IOException {
        inputStream.getClass();
        sm4Var.getClass();
        vj5Var.getClass();
        HashSet hashSet = new HashSet(new HashSet());
        hk5 hk5VarCreateJsonParser = vj5Var.createJsonParser(inputStream, OAuth2Utils.UTF_8);
        if (!hashSet.isEmpty()) {
            try {
                mq5.k((hk5VarCreateJsonParser.skipToKey(hashSet) == null || hk5VarCreateJsonParser.getCurrentToken() == JsonToken.END_OBJECT) ? false : true, "wrapper key(s) not found: %s", hashSet);
            } catch (Throwable th) {
                hk5VarCreateJsonParser.close();
                throw th;
            }
        }
        i74 i74Var = (i74) hk5VarCreateJsonParser.parse((Type) i74.class, true);
        String str = (String) i74Var.get("type");
        if (str == null) {
            ho3.h("Error reading credentials from stream, 'type' field not specified.");
            return null;
        }
        if (USER_FILE_TYPE.equals(str)) {
            return fromStreamUser(i74Var, sm4Var, vj5Var);
        }
        if (SERVICE_ACCOUNT_FILE_TYPE.equals(str)) {
            return fromStreamServiceAccount(i74Var, sm4Var, vj5Var);
        }
        ho3.h(yz0.h("Error reading credentials from stream, 'type' value '", str, "' not recognized. Expecting 'authorized_user' or 'service_account'."));
        return null;
    }

    private static GoogleCredential fromStreamServiceAccount(i74 i74Var, sm4 sm4Var, vj5 vj5Var) throws IOException {
        String str = (String) i74Var.get("client_id");
        String str2 = (String) i74Var.get("client_email");
        String str3 = (String) i74Var.get("private_key");
        String str4 = (String) i74Var.get("private_key_id");
        if (str == null || str2 == null || str3 == null || str4 == null) {
            ho3.h("Error reading service account credential from stream, expecting  'client_id', 'client_email', 'private_key' and 'private_key_id'.");
            return null;
        }
        Builder serviceAccountPrivateKeyId = new Builder().setTransport(sm4Var).setJsonFactory(vj5Var).setServiceAccountId(str2).setServiceAccountScopes(Collections.EMPTY_LIST).setServiceAccountPrivateKey(privateKeyFromPkcs8(str3)).setServiceAccountPrivateKeyId(str4);
        String str5 = (String) i74Var.get("token_uri");
        if (str5 != null) {
            serviceAccountPrivateKeyId.setTokenServerEncodedUrl(str5);
        }
        String str6 = (String) i74Var.get("project_id");
        if (str6 != null) {
            serviceAccountPrivateKeyId.setServiceAccountProjectId(str6);
        }
        return serviceAccountPrivateKeyId.m441build();
    }

    private static GoogleCredential fromStreamUser(i74 i74Var, sm4 sm4Var, vj5 vj5Var) throws IOException {
        String str = (String) i74Var.get("client_id");
        String str2 = (String) i74Var.get("client_secret");
        String str3 = (String) i74Var.get("refresh_token");
        if (str == null || str2 == null || str3 == null) {
            ho3.h("Error reading user credential from stream,  expecting 'client_id', 'client_secret' and 'refresh_token'.");
            return null;
        }
        GoogleCredential googleCredentialM441build = new Builder().setClientSecrets(str, str2).setTransport(sm4Var).setJsonFactory(vj5Var).m441build();
        googleCredentialM441build.setRefreshToken(str3);
        googleCredentialM441build.refreshToken();
        return googleCredentialM441build;
    }

    public static GoogleCredential getApplicationDefault(sm4 sm4Var, vj5 vj5Var) throws IOException {
        sm4Var.getClass();
        vj5Var.getClass();
        return defaultCredentialProvider.getDefaultCredential(sm4Var, vj5Var);
    }

    private static PrivateKey privateKeyFromPkcs8(String str) throws IOException {
        StringReader stringReader = new StringReader(str);
        un7 un7Var = new un7();
        BufferedReader bufferedReader = new BufferedReader(stringReader);
        un7Var.a = bufferedReader;
        try {
            ph6 ph6VarA = un7Var.a();
            bufferedReader.close();
            if (ph6VarA == null) {
                ho3.h("Invalid PKCS8 data.");
                return null;
            }
            try {
                return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec((byte[]) ph6VarA.b));
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
                throw ((IOException) OAuth2Utils.exceptionWithCause(new IOException("Unexpected exception reading PKCS data"), e));
            }
        } catch (Throwable th) {
            un7Var.a.close();
            throw th;
        }
    }

    public GoogleCredential createDelegated(String str) {
        return this.serviceAccountPrivateKey == null ? this : toBuilder().setServiceAccountUser(str).m441build();
    }

    public GoogleCredential createScoped(Collection<String> collection) {
        return this.serviceAccountPrivateKey == null ? this : toBuilder().setServiceAccountScopes(collection).m441build();
    }

    public boolean createScopedRequired() {
        if (this.serviceAccountPrivateKey == null) {
            return false;
        }
        Collection<String> collection = this.serviceAccountScopes;
        return collection == null || collection.isEmpty();
    }

    @Override // defpackage.hw1
    public vea executeRefreshToken() throws IOException {
        if (this.serviceAccountPrivateKey == null) {
            return super.executeRefreshToken();
        }
        JsonWebSignature.Header header = new JsonWebSignature.Header();
        header.setAlgorithm("RS256");
        header.setType("JWT");
        header.setKeyId(this.serviceAccountPrivateKeyId);
        JsonWebToken.Payload payload = new JsonWebToken.Payload();
        ((mk3) getClock()).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        payload.setIssuer(this.serviceAccountId);
        payload.setAudience(getTokenServerEncodedUrl());
        long j = jCurrentTimeMillis / 1000;
        payload.setIssuedAtTimeSeconds(Long.valueOf(j));
        payload.setExpirationTimeSeconds(Long.valueOf(j + 3600));
        payload.setSubject(this.serviceAccountUser);
        si5 si5VarA = si5.A();
        payload.put(Keys.WebAuth.QUERY_SCOPE, (Object) ((a53) si5VarA.b).g(this.serviceAccountScopes));
        try {
            String strSignUsingRsaSha256 = JsonWebSignature.signUsingRsaSha256(this.serviceAccountPrivateKey, getJsonFactory(), header, payload);
            uea ueaVar = new uea(getTransport(), getJsonFactory(), new k74(getTokenServerEncodedUrl()), "urn:ietf:params:oauth:grant-type:jwt-bearer");
            ueaVar.put("assertion", (Object) strSignUsingRsaSha256);
            return ueaVar.execute();
        } catch (GeneralSecurityException e) {
            IOException iOException = new IOException();
            iOException.initCause(e);
            throw iOException;
        }
    }

    public final String getServiceAccountId() {
        return this.serviceAccountId;
    }

    public final PrivateKey getServiceAccountPrivateKey() {
        return this.serviceAccountPrivateKey;
    }

    public final String getServiceAccountPrivateKeyId() {
        return this.serviceAccountPrivateKeyId;
    }

    public final String getServiceAccountProjectId() {
        return this.serviceAccountProjectId;
    }

    public final Collection<String> getServiceAccountScopes() {
        return this.serviceAccountScopes;
    }

    public final String getServiceAccountScopesAsString() {
        if (this.serviceAccountScopes == null) {
            return null;
        }
        si5 si5VarA = si5.A();
        return ((a53) si5VarA.b).g(this.serviceAccountScopes);
    }

    public final String getServiceAccountUser() {
        return this.serviceAccountUser;
    }

    @Override // defpackage.hw1
    public GoogleCredential setExpiresInSeconds(Long l) {
        return (GoogleCredential) super.setExpiresInSeconds(l);
    }

    @Override // defpackage.hw1
    public GoogleCredential setRefreshToken(String str) {
        if (str != null) {
            xz8.j((getJsonFactory() == null || getTransport() == null || getClientAuthentication() == null) ? false : true, "Please use the Builder and call setJsonFactory, setTransport and setClientSecrets");
        }
        super.setRefreshToken(str);
        return this;
    }

    public Builder toBuilder() {
        Builder clock = new Builder().setServiceAccountPrivateKey(this.serviceAccountPrivateKey).setServiceAccountPrivateKeyId(this.serviceAccountPrivateKeyId).setServiceAccountId(this.serviceAccountId).setServiceAccountProjectId(this.serviceAccountProjectId).setServiceAccountUser(this.serviceAccountUser).setServiceAccountScopes(this.serviceAccountScopes).setTokenServerEncodedUrl(getTokenServerEncodedUrl()).setTransport(getTransport()).setJsonFactory(getJsonFactory()).setClock(getClock());
        clock.setClientAuthentication(getClientAuthentication());
        return clock;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Builder extends gw1 {
        String serviceAccountId;
        PrivateKey serviceAccountPrivateKey;
        String serviceAccountPrivateKeyId;
        String serviceAccountProjectId;
        Collection<String> serviceAccountScopes;
        String serviceAccountUser;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder() {
            super(new k05(5));
            Pattern pattern = ui0.a;
            setTokenServerEncodedUrl(GoogleOAuthConstants.TOKEN_SERVER_URL);
        }

        /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] */
        public GoogleCredential m441build() {
            return new GoogleCredential(this);
        }

        public final String getServiceAccountId() {
            return this.serviceAccountId;
        }

        public final PrivateKey getServiceAccountPrivateKey() {
            return this.serviceAccountPrivateKey;
        }

        public final String getServiceAccountPrivateKeyId() {
            return this.serviceAccountPrivateKeyId;
        }

        public final String getServiceAccountProjectId() {
            return this.serviceAccountProjectId;
        }

        public final Collection<String> getServiceAccountScopes() {
            return this.serviceAccountScopes;
        }

        public final String getServiceAccountUser() {
            return this.serviceAccountUser;
        }

        public Builder setClientSecrets(GoogleClientSecrets googleClientSecrets) {
            GoogleClientSecrets.Details details = googleClientSecrets.getDetails();
            setClientAuthentication((bm4) new aa1(details.getClientId(), details.getClientSecret(), 0));
            return this;
        }

        @Override // defpackage.gw1
        public /* bridge */ /* synthetic */ gw1 setRefreshListeners(Collection collection) {
            return setRefreshListeners((Collection<nw1>) collection);
        }

        public Builder setServiceAccountId(String str) {
            this.serviceAccountId = str;
            return this;
        }

        public Builder setServiceAccountPrivateKey(PrivateKey privateKey) {
            this.serviceAccountPrivateKey = privateKey;
            return this;
        }

        public Builder setServiceAccountPrivateKeyFromP12File(InputStream inputStream) throws GeneralSecurityException, IOException {
            KeyStore keyStore = KeyStore.getInstance("PKCS12");
            try {
                keyStore.load(inputStream, new char[]{'n', 'o', 't', 'a', 's', 'e', 'c', 'r', 'e', 't'});
                inputStream.close();
                this.serviceAccountPrivateKey = (PrivateKey) keyStore.getKey("privatekey", new char[]{'n', 'o', 't', 'a', 's', 'e', 'c', 'r', 'e', 't'});
                return this;
            } catch (Throwable th) {
                inputStream.close();
                throw th;
            }
        }

        public Builder setServiceAccountPrivateKeyFromPemFile(File file) throws GeneralSecurityException, IOException {
            FileReader fileReader = new FileReader(file);
            un7 un7Var = new un7();
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            un7Var.a = bufferedReader;
            try {
                ph6 ph6VarA = un7Var.a();
                bufferedReader.close();
                this.serviceAccountPrivateKey = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec((byte[]) ph6VarA.b));
                return this;
            } catch (Throwable th) {
                un7Var.a.close();
                throw th;
            }
        }

        public Builder setServiceAccountPrivateKeyId(String str) {
            this.serviceAccountPrivateKeyId = str;
            return this;
        }

        public Builder setServiceAccountProjectId(String str) {
            this.serviceAccountProjectId = str;
            return this;
        }

        public Builder setServiceAccountScopes(Collection<String> collection) {
            this.serviceAccountScopes = collection;
            return this;
        }

        public Builder setServiceAccountUser(String str) {
            this.serviceAccountUser = str;
            return this;
        }

        /* JADX INFO: renamed from: addRefreshListener, reason: merged with bridge method [inline-methods] */
        public Builder m440addRefreshListener(nw1 nw1Var) {
            throw null;
        }

        @Override // defpackage.gw1
        public Builder setClientAuthentication(bm4 bm4Var) {
            super.setClientAuthentication(bm4Var);
            return this;
        }

        @Override // defpackage.gw1
        public Builder setClock(sa1 sa1Var) {
            super.setClock(sa1Var);
            return this;
        }

        @Override // defpackage.gw1
        public Builder setJsonFactory(vj5 vj5Var) {
            super.setJsonFactory(vj5Var);
            return this;
        }

        @Override // defpackage.gw1
        public Builder setRefreshListeners(Collection<nw1> collection) {
            super.setRefreshListeners((Collection) collection);
            return this;
        }

        @Override // defpackage.gw1
        public Builder setRequestInitializer(km4 km4Var) {
            super.setRequestInitializer(km4Var);
            return this;
        }

        @Override // defpackage.gw1
        public Builder setTokenServerEncodedUrl(String str) {
            super.setTokenServerEncodedUrl(str);
            return this;
        }

        @Override // defpackage.gw1
        public Builder setTokenServerUrl(k74 k74Var) {
            super.setTokenServerUrl(k74Var);
            return this;
        }

        @Override // defpackage.gw1
        public Builder setTransport(sm4 sm4Var) {
            super.setTransport(sm4Var);
            return this;
        }

        public Builder setClientSecrets(String str, String str2) {
            setClientAuthentication((bm4) new aa1(str, str2, 0));
            return this;
        }

        public Builder setServiceAccountPrivateKeyFromP12File(File file) throws GeneralSecurityException, IOException {
            setServiceAccountPrivateKeyFromP12File(new FileInputStream(file));
            return this;
        }
    }

    @Override // defpackage.hw1
    public GoogleCredential setAccessToken(String str) {
        super.setAccessToken(str);
        return this;
    }

    @Override // defpackage.hw1
    public GoogleCredential setExpirationTimeMilliseconds(Long l) {
        super.setExpirationTimeMilliseconds(l);
        return this;
    }

    @Override // defpackage.hw1
    public GoogleCredential setFromTokenResponse(vea veaVar) {
        super.setFromTokenResponse(veaVar);
        return this;
    }

    public static GoogleCredential getApplicationDefault() throws IOException {
        return getApplicationDefault(mya.a, lya.a);
    }

    public GoogleCredential() {
        this(new Builder());
    }

    public static GoogleCredential fromStream(InputStream inputStream) throws IOException {
        return fromStream(inputStream, mya.a, lya.a);
    }
}
