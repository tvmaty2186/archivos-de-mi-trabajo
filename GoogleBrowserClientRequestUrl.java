package com.google.api.client.googleapis.auth.oauth2;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import defpackage.f40;
import defpackage.ml5;
import defpackage.rs0;
import defpackage.xz8;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class GoogleBrowserClientRequestUrl extends rs0 {

    @ml5("approval_prompt")
    private String approvalPrompt;

    public GoogleBrowserClientRequestUrl(String str, String str2, Collection<String> collection) {
        super(GoogleOAuthConstants.AUTHORIZATION_SERVER_URL, str, Collections.singleton(BidResponsed.KEY_TOKEN));
        setRedirectUri(str2);
        setScopes(collection);
    }

    @Override // defpackage.rs0, defpackage.f40, defpackage.k74, defpackage.c74, java.util.AbstractMap
    public GoogleBrowserClientRequestUrl clone() {
        return (GoogleBrowserClientRequestUrl) super.clone();
    }

    public final String getApprovalPrompt() {
        return this.approvalPrompt;
    }

    public GoogleBrowserClientRequestUrl setApprovalPrompt(String str) {
        this.approvalPrompt = str;
        return this;
    }

    @Override // defpackage.f40
    public /* bridge */ /* synthetic */ f40 setResponseTypes(Collection collection) {
        return setResponseTypes((Collection<String>) collection);
    }

    @Override // defpackage.rs0, defpackage.f40
    public GoogleBrowserClientRequestUrl setScopes(Collection<String> collection) {
        xz8.i(collection.iterator().hasNext());
        super.setScopes((Collection) collection);
        return this;
    }

    @Override // defpackage.rs0, defpackage.f40
    public /* bridge */ /* synthetic */ rs0 setResponseTypes(Collection collection) {
        return setResponseTypes((Collection<String>) collection);
    }

    @Override // defpackage.rs0, defpackage.f40
    public GoogleBrowserClientRequestUrl setClientId(String str) {
        super.setClientId(str);
        return this;
    }

    @Override // defpackage.rs0, defpackage.f40
    public GoogleBrowserClientRequestUrl setRedirectUri(String str) {
        super.setRedirectUri(str);
        return this;
    }

    @Override // defpackage.rs0, defpackage.f40
    public GoogleBrowserClientRequestUrl setResponseTypes(Collection<String> collection) {
        super.setResponseTypes((Collection) collection);
        return this;
    }

    @Override // defpackage.rs0, defpackage.f40
    public GoogleBrowserClientRequestUrl setState(String str) {
        super.setState(str);
        return this;
    }

    @Override // defpackage.rs0, defpackage.f40, defpackage.k74, defpackage.c74
    public GoogleBrowserClientRequestUrl set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }

    @Override // defpackage.rs0, defpackage.f40
    public /* bridge */ /* synthetic */ rs0 setScopes(Collection collection) {
        return setScopes((Collection<String>) collection);
    }

    @Override // defpackage.f40
    public /* bridge */ /* synthetic */ f40 setScopes(Collection collection) {
        return setScopes((Collection<String>) collection);
    }

    public GoogleBrowserClientRequestUrl(GoogleClientSecrets googleClientSecrets, String str, Collection<String> collection) {
        this(googleClientSecrets.getDetails().getClientId(), str, collection);
    }
}
