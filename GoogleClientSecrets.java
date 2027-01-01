package com.google.api.client.googleapis.auth.oauth2;

import defpackage.i74;
import defpackage.ml5;
import defpackage.vj5;
import defpackage.xz8;
import java.io.IOException;
import java.io.Reader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class GoogleClientSecrets extends i74 {

    @ml5
    private Details installed;

    @ml5
    private Details web;

    public static GoogleClientSecrets load(vj5 vj5Var, Reader reader) throws IOException {
        return (GoogleClientSecrets) vj5Var.fromReader(reader, GoogleClientSecrets.class);
    }

    @Override // defpackage.i74, defpackage.c74, java.util.AbstractMap
    public GoogleClientSecrets clone() {
        return (GoogleClientSecrets) super.clone();
    }

    public Details getDetails() {
        xz8.i((this.web == null) != (this.installed == null));
        Details details = this.web;
        return details == null ? this.installed : details;
    }

    public Details getInstalled() {
        return this.installed;
    }

    public Details getWeb() {
        return this.web;
    }

    public GoogleClientSecrets setInstalled(Details details) {
        this.installed = details;
        return this;
    }

    public GoogleClientSecrets setWeb(Details details) {
        this.web = details;
        return this;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Details extends i74 {

        @ml5("auth_uri")
        private String authUri;

        @ml5("client_id")
        private String clientId;

        @ml5("client_secret")
        private String clientSecret;

        @ml5("redirect_uris")
        private List<String> redirectUris;

        @ml5("token_uri")
        private String tokenUri;

        @Override // defpackage.i74, defpackage.c74, java.util.AbstractMap
        public Details clone() {
            return (Details) super.clone();
        }

        public String getAuthUri() {
            return this.authUri;
        }

        public String getClientId() {
            return this.clientId;
        }

        public String getClientSecret() {
            return this.clientSecret;
        }

        public List<String> getRedirectUris() {
            return this.redirectUris;
        }

        public String getTokenUri() {
            return this.tokenUri;
        }

        public Details setAuthUri(String str) {
            this.authUri = str;
            return this;
        }

        public Details setClientId(String str) {
            this.clientId = str;
            return this;
        }

        public Details setClientSecret(String str) {
            this.clientSecret = str;
            return this;
        }

        public Details setRedirectUris(List<String> list) {
            this.redirectUris = list;
            return this;
        }

        public Details setTokenUri(String str) {
            this.tokenUri = str;
            return this;
        }

        @Override // defpackage.i74, defpackage.c74
        public Details set(String str, Object obj) {
            super.set(str, obj);
            return this;
        }
    }

    @Override // defpackage.i74, defpackage.c74
    public GoogleClientSecrets set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }
}
