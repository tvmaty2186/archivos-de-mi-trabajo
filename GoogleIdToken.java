package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.json.webtoken.JsonWebSignature;
import defpackage.ml5;
import defpackage.vj5;
import defpackage.vr4;
import defpackage.wr4;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class GoogleIdToken extends wr4 {
    public GoogleIdToken(JsonWebSignature.Header header, Payload payload, byte[] bArr, byte[] bArr2) {
        super(header, payload, bArr, bArr2);
    }

    public static GoogleIdToken parse(vj5 vj5Var, String str) throws IOException {
        JsonWebSignature jsonWebSignature = JsonWebSignature.parser(vj5Var).setPayloadClass(Payload.class).parse(str);
        return new GoogleIdToken(jsonWebSignature.getHeader(), (Payload) jsonWebSignature.getPayload(), jsonWebSignature.getSignatureBytes(), jsonWebSignature.getSignedContentBytes());
    }

    @Override // defpackage.wr4, com.google.api.client.json.webtoken.JsonWebToken
    public Payload getPayload() {
        return (Payload) super.getPayload();
    }

    public boolean verify(GoogleIdTokenVerifier googleIdTokenVerifier) throws GeneralSecurityException, IOException {
        return googleIdTokenVerifier.verify(this);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Payload extends vr4 {

        @ml5("email")
        private String email;

        @ml5("email_verified")
        private Object emailVerified;

        @ml5("hd")
        private String hostedDomain;

        @Override // defpackage.vr4, com.google.api.client.json.webtoken.JsonWebToken.Payload, defpackage.i74, defpackage.c74, java.util.AbstractMap
        public Payload clone() {
            return (Payload) super.clone();
        }

        public String getEmail() {
            return this.email;
        }

        public Boolean getEmailVerified() {
            Object obj = this.emailVerified;
            if (obj == null) {
                return null;
            }
            return obj instanceof Boolean ? (Boolean) obj : Boolean.valueOf((String) obj);
        }

        public String getHostedDomain() {
            return this.hostedDomain;
        }

        @Deprecated
        public String getIssuee() {
            return getAuthorizedParty();
        }

        @Deprecated
        public String getUserId() {
            return getSubject();
        }

        @Override // defpackage.vr4, com.google.api.client.json.webtoken.JsonWebToken.Payload, defpackage.i74, defpackage.c74
        public Payload set(String str, Object obj) {
            return (Payload) super.set(str, obj);
        }

        @Override // defpackage.vr4, com.google.api.client.json.webtoken.JsonWebToken.Payload
        public Payload setAudience(Object obj) {
            return (Payload) super.setAudience(obj);
        }

        public Payload setEmail(String str) {
            this.email = str;
            return this;
        }

        public Payload setEmailVerified(Boolean bool) {
            this.emailVerified = bool;
            return this;
        }

        @Override // defpackage.vr4, com.google.api.client.json.webtoken.JsonWebToken.Payload
        public Payload setExpirationTimeSeconds(Long l) {
            return (Payload) super.setExpirationTimeSeconds(l);
        }

        public Payload setHostedDomain(String str) {
            this.hostedDomain = str;
            return this;
        }

        @Override // defpackage.vr4, com.google.api.client.json.webtoken.JsonWebToken.Payload
        public Payload setIssuedAtTimeSeconds(Long l) {
            return (Payload) super.setIssuedAtTimeSeconds(l);
        }

        @Deprecated
        public Payload setIssuee(String str) {
            return setAuthorizedParty(str);
        }

        @Override // defpackage.vr4, com.google.api.client.json.webtoken.JsonWebToken.Payload
        public Payload setIssuer(String str) {
            return (Payload) super.setIssuer(str);
        }

        @Override // defpackage.vr4, com.google.api.client.json.webtoken.JsonWebToken.Payload
        public Payload setJwtId(String str) {
            return (Payload) super.setJwtId(str);
        }

        @Override // defpackage.vr4
        public /* bridge */ /* synthetic */ vr4 setMethodsReferences(List list) {
            return setMethodsReferences((List<String>) list);
        }

        @Override // defpackage.vr4, com.google.api.client.json.webtoken.JsonWebToken.Payload
        public Payload setNotBeforeTimeSeconds(Long l) {
            return (Payload) super.setNotBeforeTimeSeconds(l);
        }

        @Override // defpackage.vr4, com.google.api.client.json.webtoken.JsonWebToken.Payload
        public Payload setSubject(String str) {
            return (Payload) super.setSubject(str);
        }

        @Override // defpackage.vr4, com.google.api.client.json.webtoken.JsonWebToken.Payload
        public Payload setType(String str) {
            return (Payload) super.setType(str);
        }

        @Deprecated
        public Payload setUserId(String str) {
            return setSubject(str);
        }

        @Override // defpackage.vr4
        public Payload setAccessTokenHash(String str) {
            super.setAccessTokenHash(str);
            return this;
        }

        @Override // defpackage.vr4
        public Payload setAuthorizationTimeSeconds(Long l) {
            super.setAuthorizationTimeSeconds(l);
            return this;
        }

        @Override // defpackage.vr4
        public Payload setAuthorizedParty(String str) {
            super.setAuthorizedParty(str);
            return this;
        }

        @Override // defpackage.vr4
        public Payload setClassReference(String str) {
            super.setClassReference(str);
            return this;
        }

        @Override // defpackage.vr4
        public Payload setMethodsReferences(List<String> list) {
            super.setMethodsReferences((List) list);
            return this;
        }

        @Override // defpackage.vr4
        public Payload setNonce(String str) {
            super.setNonce(str);
            return this;
        }
    }
}
