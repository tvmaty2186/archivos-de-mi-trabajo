package com.google.api.client.googleapis.auth.oauth2;

import defpackage.sa1;
import defpackage.sm4;
import defpackage.vj5;
import defpackage.wr4;
import defpackage.xr4;
import defpackage.yr4;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class GoogleIdTokenVerifier extends yr4 {
    private final GooglePublicKeysManager publicKeys;

    public GoogleIdTokenVerifier(sm4 sm4Var, vj5 vj5Var) {
        this(new Builder(sm4Var, vj5Var));
    }

    @Deprecated
    public final long getExpirationTimeMilliseconds() {
        return this.publicKeys.getExpirationTimeMilliseconds();
    }

    public final vj5 getJsonFactory() {
        return this.publicKeys.getJsonFactory();
    }

    @Deprecated
    public final String getPublicCertsEncodedUrl() {
        return this.publicKeys.getPublicCertsEncodedUrl();
    }

    @Deprecated
    public final List<PublicKey> getPublicKeys() throws GeneralSecurityException, IOException {
        return this.publicKeys.getPublicKeys();
    }

    public final GooglePublicKeysManager getPublicKeysManager() {
        return this.publicKeys;
    }

    public final sm4 getTransport() {
        return this.publicKeys.getTransport();
    }

    @Deprecated
    public GoogleIdTokenVerifier loadPublicCerts() throws GeneralSecurityException, IOException {
        this.publicKeys.refresh();
        return this;
    }

    public boolean verify(GoogleIdToken googleIdToken) throws GeneralSecurityException, IOException {
        if (!super.verify((wr4) googleIdToken)) {
            return false;
        }
        Iterator<PublicKey> it = this.publicKeys.getPublicKeys().iterator();
        while (it.hasNext()) {
            if (googleIdToken.verifySignature(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Builder extends xr4 {
        GooglePublicKeysManager publicKeys;

        public Builder(GooglePublicKeysManager googlePublicKeysManager) {
            googlePublicKeysManager.getClass();
            this.publicKeys = googlePublicKeysManager;
            setIssuers((Collection<String>) Arrays.asList("accounts.google.com", "https://accounts.google.com"));
        }

        /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] */
        public GoogleIdTokenVerifier m442build() {
            return new GoogleIdTokenVerifier(this);
        }

        public final vj5 getJsonFactory() {
            return this.publicKeys.getJsonFactory();
        }

        public final GooglePublicKeysManager getPublicCerts() {
            return this.publicKeys;
        }

        @Deprecated
        public final String getPublicCertsEncodedUrl() {
            return this.publicKeys.getPublicCertsEncodedUrl();
        }

        public final sm4 getTransport() {
            return this.publicKeys.getTransport();
        }

        @Override // defpackage.xr4
        public /* bridge */ /* synthetic */ xr4 setAudience(Collection collection) {
            return setAudience((Collection<String>) collection);
        }

        /* JADX INFO: renamed from: setIssuer, reason: merged with bridge method [inline-methods] */
        public Builder m443setIssuer(String str) {
            return (Builder) (str == null ? setIssuers((Collection) null) : setIssuers((Collection) Collections.singleton(str)));
        }

        @Override // defpackage.xr4
        public /* bridge */ /* synthetic */ xr4 setIssuers(Collection collection) {
            return setIssuers((Collection<String>) collection);
        }

        @Deprecated
        public Builder setPublicCertsEncodedUrl(String str) {
            this.publicKeys = new GooglePublicKeysManager.Builder(getTransport(), getJsonFactory()).setPublicCertsEncodedUrl(str).setClock(this.publicKeys.getClock()).build();
            return this;
        }

        @Override // defpackage.xr4
        public Builder setAcceptableTimeSkewSeconds(long j) {
            super.setAcceptableTimeSkewSeconds(j);
            return this;
        }

        @Override // defpackage.xr4
        public Builder setAudience(Collection<String> collection) {
            super.setAudience((Collection) collection);
            return this;
        }

        @Override // defpackage.xr4
        public Builder setClock(sa1 sa1Var) {
            super.setClock(sa1Var);
            return this;
        }

        @Override // defpackage.xr4
        public Builder setIssuers(Collection<String> collection) {
            super.setIssuers((Collection) collection);
            return this;
        }

        public Builder(sm4 sm4Var, vj5 vj5Var) {
            this(new GooglePublicKeysManager(sm4Var, vj5Var));
        }
    }

    public GoogleIdTokenVerifier(GooglePublicKeysManager googlePublicKeysManager) {
        this(new Builder(googlePublicKeysManager));
    }

    public GoogleIdTokenVerifier(Builder builder) {
        super(builder);
        this.publicKeys = builder.publicKeys;
    }

    public GoogleIdToken verify(String str) throws GeneralSecurityException, IOException {
        GoogleIdToken googleIdToken = GoogleIdToken.parse(getJsonFactory(), str);
        if (verify(googleIdToken)) {
            return googleIdToken;
        }
        return null;
    }
}
