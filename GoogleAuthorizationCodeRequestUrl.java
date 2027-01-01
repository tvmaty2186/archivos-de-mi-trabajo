package com.google.api.client.googleapis.auth.oauth2;

import defpackage.d40;
import defpackage.f40;
import defpackage.ml5;
import defpackage.xz8;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class GoogleAuthorizationCodeRequestUrl extends d40 {

    @ml5("access_type")
    private String accessType;

    @ml5("approval_prompt")
    private String approvalPrompt;

    public GoogleAuthorizationCodeRequestUrl(String str, String str2, String str3, Collection<String> collection) {
        super(str, str2, Collections.singleton("code"));
        setRedirectUri(str3);
        setScopes(collection);
    }

    @Override // defpackage.k74, defpackage.c74, java.util.AbstractMap
    public GoogleAuthorizationCodeRequestUrl clone() {
        return (GoogleAuthorizationCodeRequestUrl) super.clone();
    }

    public final String getAccessType() {
        return this.accessType;
    }

    public final String getApprovalPrompt() {
        return this.approvalPrompt;
    }

    public GoogleAuthorizationCodeRequestUrl setAccessType(String str) {
        this.accessType = str;
        return this;
    }

    public GoogleAuthorizationCodeRequestUrl setApprovalPrompt(String str) {
        this.approvalPrompt = str;
        return this;
    }

    @Override // defpackage.f40
    public GoogleAuthorizationCodeRequestUrl setRedirectUri(String str) {
        str.getClass();
        super.setRedirectUri(str);
        return this;
    }

    @Override // defpackage.d40, defpackage.f40
    public /* bridge */ /* synthetic */ d40 setResponseTypes(Collection collection) {
        return setResponseTypes((Collection<String>) collection);
    }

    @Override // defpackage.d40, defpackage.f40
    public GoogleAuthorizationCodeRequestUrl setScopes(Collection<String> collection) {
        xz8.i(collection.iterator().hasNext());
        super.setScopes((Collection) collection);
        return this;
    }

    @Override // defpackage.f40
    public /* bridge */ /* synthetic */ f40 setResponseTypes(Collection collection) {
        return setResponseTypes((Collection<String>) collection);
    }

    @Override // defpackage.f40
    public GoogleAuthorizationCodeRequestUrl setClientId(String str) {
        super.setClientId(str);
        return this;
    }

    @Override // defpackage.d40, defpackage.f40
    public GoogleAuthorizationCodeRequestUrl setResponseTypes(Collection<String> collection) {
        super.setResponseTypes((Collection) collection);
        return this;
    }

    @Override // defpackage.f40
    public GoogleAuthorizationCodeRequestUrl setState(String str) {
        super.setState(str);
        return this;
    }

    @Override // defpackage.k74, defpackage.c74
    public GoogleAuthorizationCodeRequestUrl set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }

    @Override // defpackage.f40
    public /* bridge */ /* synthetic */ f40 setScopes(Collection collection) {
        return setScopes((Collection<String>) collection);
    }

    @Override // defpackage.d40, defpackage.f40
    public /* bridge */ /* synthetic */ d40 setScopes(Collection collection) {
        return setScopes((Collection<String>) collection);
    }

    public GoogleAuthorizationCodeRequestUrl(String str, String str2, Collection<String> collection) {
        this(GoogleOAuthConstants.AUTHORIZATION_SERVER_URL, str, str2, collection);
    }

    public GoogleAuthorizationCodeRequestUrl(GoogleClientSecrets googleClientSecrets, String str, Collection<String> collection) {
        this(googleClientSecrets.getDetails().getClientId(), str, collection);
    }
}
