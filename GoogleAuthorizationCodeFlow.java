package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.auth.oauth2.StoredCredential;
import defpackage.a40;
import defpackage.aa1;
import defpackage.bm4;
import defpackage.c40;
import defpackage.fw1;
import defpackage.g22;
import defpackage.i22;
import defpackage.k05;
import defpackage.k74;
import defpackage.km4;
import defpackage.nw1;
import defpackage.pw1;
import defpackage.sa1;
import defpackage.sm4;
import defpackage.ui0;
import defpackage.vj5;
import defpackage.xz8;
import defpackage.z30;
import java.io.IOException;
import java.util.Collection;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class GoogleAuthorizationCodeFlow extends c40 {
    private final String accessType;
    private final String approvalPrompt;

    public GoogleAuthorizationCodeFlow(sm4 sm4Var, vj5 vj5Var, String str, String str2, Collection<String> collection) {
        this(new Builder(sm4Var, vj5Var, str, str2, collection));
    }

    public final String getAccessType() {
        return this.accessType;
    }

    public final String getApprovalPrompt() {
        return this.approvalPrompt;
    }

    /* JADX INFO: renamed from: newAuthorizationUrl, reason: merged with bridge method [inline-methods] */
    public GoogleAuthorizationCodeRequestUrl m430newAuthorizationUrl() {
        return new GoogleAuthorizationCodeRequestUrl(getAuthorizationServerEncodedUrl(), getClientId(), "", getScopes()).setAccessType(this.accessType).setApprovalPrompt(this.approvalPrompt);
    }

    /* JADX INFO: renamed from: newTokenRequest, reason: merged with bridge method [inline-methods] */
    public GoogleAuthorizationCodeTokenRequest m431newTokenRequest(String str) {
        return new GoogleAuthorizationCodeTokenRequest(getTransport(), getJsonFactory(), getTokenServerEncodedUrl(), "", "", str, "").m438setClientAuthentication(getClientAuthentication()).m439setRequestInitializer(getRequestInitializer()).setScopes(getScopes());
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Builder extends z30 {
        String accessType;
        String approvalPrompt;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(sm4 sm4Var, vj5 vj5Var, GoogleClientSecrets googleClientSecrets, Collection<String> collection) {
            super(new k05(5), sm4Var, vj5Var, new k74(GoogleOAuthConstants.TOKEN_SERVER_URL), new aa1(googleClientSecrets.getDetails().getClientId(), googleClientSecrets.getDetails().getClientSecret(), 0), googleClientSecrets.getDetails().getClientId());
            Pattern pattern = ui0.a;
            setScopes(collection);
        }

        public GoogleAuthorizationCodeFlow build() {
            return new GoogleAuthorizationCodeFlow(this);
        }

        public final String getAccessType() {
            return this.accessType;
        }

        public final String getApprovalPrompt() {
            return this.approvalPrompt;
        }

        public Builder setAccessType(String str) {
            this.accessType = str;
            return this;
        }

        public Builder setApprovalPrompt(String str) {
            this.approvalPrompt = str;
            return this;
        }

        /* JADX INFO: renamed from: setDataStoreFactory, reason: merged with bridge method [inline-methods] */
        public Builder m437setDataStoreFactory(i22 i22Var) throws IOException {
            StoredCredential.getDefaultDataStore(i22Var);
            return (Builder) m435setCredentialDataStore((g22) null);
        }

        @Override // defpackage.z30
        public /* bridge */ /* synthetic */ z30 setRefreshListeners(Collection collection) {
            return setRefreshListeners((Collection<nw1>) collection);
        }

        @Override // defpackage.z30
        public Builder setScopes(Collection<String> collection) {
            xz8.t(!collection.isEmpty());
            super.setScopes((Collection) collection);
            return this;
        }

        /* JADX INFO: renamed from: addRefreshListener, reason: merged with bridge method [inline-methods] */
        public Builder m432addRefreshListener(nw1 nw1Var) {
            throw null;
        }

        @Override // defpackage.z30
        public Builder setAuthorizationServerEncodedUrl(String str) {
            super.setAuthorizationServerEncodedUrl(str);
            return this;
        }

        @Override // defpackage.z30
        public Builder setClientAuthentication(bm4 bm4Var) {
            super.setClientAuthentication(bm4Var);
            return this;
        }

        @Override // defpackage.z30
        public Builder setClientId(String str) {
            super.setClientId(str);
            return this;
        }

        @Override // defpackage.z30
        public Builder setClock(sa1 sa1Var) {
            super.setClock(sa1Var);
            return this;
        }

        /* JADX INFO: renamed from: setCredentialCreatedListener, reason: merged with bridge method [inline-methods] */
        public Builder m434setCredentialCreatedListener(a40 a40Var) {
            return this;
        }

        /* JADX INFO: renamed from: setCredentialDataStore, reason: merged with bridge method [inline-methods] */
        public Builder m435setCredentialDataStore(g22 g22Var) {
            return this;
        }

        @Deprecated
        /* JADX INFO: renamed from: setCredentialStore, reason: merged with bridge method [inline-methods] */
        public Builder m436setCredentialStore(pw1 pw1Var) {
            return this;
        }

        @Override // defpackage.z30
        public Builder setJsonFactory(vj5 vj5Var) {
            super.setJsonFactory(vj5Var);
            return this;
        }

        @Override // defpackage.z30
        public Builder setMethod(fw1 fw1Var) {
            super.setMethod(fw1Var);
            return this;
        }

        @Override // defpackage.z30
        public Builder setRefreshListeners(Collection<nw1> collection) {
            super.setRefreshListeners((Collection) collection);
            return this;
        }

        @Override // defpackage.z30
        public Builder setRequestInitializer(km4 km4Var) {
            super.setRequestInitializer(km4Var);
            return this;
        }

        @Override // defpackage.z30
        public Builder setTokenServerUrl(k74 k74Var) {
            super.setTokenServerUrl(k74Var);
            return this;
        }

        @Override // defpackage.z30
        public Builder setTransport(sm4 sm4Var) {
            super.setTransport(sm4Var);
            return this;
        }

        @Override // defpackage.z30
        public /* bridge */ /* synthetic */ z30 setScopes(Collection collection) {
            return setScopes((Collection<String>) collection);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(sm4 sm4Var, vj5 vj5Var, String str, String str2, Collection<String> collection) {
            super(new k05(5), sm4Var, vj5Var, new k74(GoogleOAuthConstants.TOKEN_SERVER_URL), new aa1(str, str2, 0), str);
            Pattern pattern = ui0.a;
            setScopes(collection);
        }
    }

    public GoogleAuthorizationCodeFlow(Builder builder) {
        super(builder);
        this.accessType = builder.accessType;
        this.approvalPrompt = builder.approvalPrompt;
    }
}
