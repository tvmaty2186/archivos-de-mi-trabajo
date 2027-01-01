package com.google.api.client.json.webtoken;

import com.facebook.AuthenticationTokenClaims;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.i74;
import defpackage.i93;
import defpackage.ml5;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class JsonWebToken {
    private final Header header;
    private final Payload payload;

    public JsonWebToken(Header header, Payload payload) {
        header.getClass();
        this.header = header;
        payload.getClass();
        this.payload = payload;
    }

    public Header getHeader() {
        return this.header;
    }

    public Payload getPayload() {
        return this.payload;
    }

    public String toString() {
        i93 i93Var = new i93(getClass().getSimpleName(), 24);
        i93Var.w(this.header, "header");
        i93Var.w(this.payload, HandleInvocationsFromAdViewer.KEY_PAYLOAD);
        return i93Var.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Header extends i74 {

        @ml5("cty")
        private String contentType;

        @ml5("typ")
        private String type;

        @Override // defpackage.i74, defpackage.c74, java.util.AbstractMap
        public Header clone() {
            return (Header) super.clone();
        }

        public final String getContentType() {
            return this.contentType;
        }

        public final String getType() {
            return this.type;
        }

        public Header setContentType(String str) {
            this.contentType = str;
            return this;
        }

        public Header setType(String str) {
            this.type = str;
            return this;
        }

        @Override // defpackage.i74, defpackage.c74
        public Header set(String str, Object obj) {
            super.set(str, obj);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Payload extends i74 {

        @ml5(AuthenticationTokenClaims.JSON_KEY_AUD)
        private Object audience;

        @ml5(AuthenticationTokenClaims.JSON_KEY_EXP)
        private Long expirationTimeSeconds;

        @ml5(AuthenticationTokenClaims.JSON_KEY_IAT)
        private Long issuedAtTimeSeconds;

        @ml5(AuthenticationTokenClaims.JSON_KEY_ISS)
        private String issuer;

        @ml5(AuthenticationTokenClaims.JSON_KEY_JIT)
        private String jwtId;

        @ml5("nbf")
        private Long notBeforeTimeSeconds;

        @ml5(AuthenticationTokenClaims.JSON_KEY_SUB)
        private String subject;

        @ml5("typ")
        private String type;

        @Override // defpackage.i74, defpackage.c74, java.util.AbstractMap
        public Payload clone() {
            return (Payload) super.clone();
        }

        public final Object getAudience() {
            return this.audience;
        }

        public final List<String> getAudienceAsList() {
            Object obj = this.audience;
            if (obj == null) {
                return Collections.EMPTY_LIST;
            }
            return obj instanceof String ? Collections.singletonList((String) obj) : (List) obj;
        }

        public final Long getExpirationTimeSeconds() {
            return this.expirationTimeSeconds;
        }

        public final Long getIssuedAtTimeSeconds() {
            return this.issuedAtTimeSeconds;
        }

        public final String getIssuer() {
            return this.issuer;
        }

        public final String getJwtId() {
            return this.jwtId;
        }

        public final Long getNotBeforeTimeSeconds() {
            return this.notBeforeTimeSeconds;
        }

        public final String getSubject() {
            return this.subject;
        }

        public final String getType() {
            return this.type;
        }

        public Payload setAudience(Object obj) {
            this.audience = obj;
            return this;
        }

        public Payload setExpirationTimeSeconds(Long l) {
            this.expirationTimeSeconds = l;
            return this;
        }

        public Payload setIssuedAtTimeSeconds(Long l) {
            this.issuedAtTimeSeconds = l;
            return this;
        }

        public Payload setIssuer(String str) {
            this.issuer = str;
            return this;
        }

        public Payload setJwtId(String str) {
            this.jwtId = str;
            return this;
        }

        public Payload setNotBeforeTimeSeconds(Long l) {
            this.notBeforeTimeSeconds = l;
            return this;
        }

        public Payload setSubject(String str) {
            this.subject = str;
            return this;
        }

        public Payload setType(String str) {
            this.type = str;
            return this;
        }

        @Override // defpackage.i74, defpackage.c74
        public Payload set(String str, Object obj) {
            super.set(str, obj);
            return this;
        }
    }
}
