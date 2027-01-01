package com.facebook.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.HttpMethod;
import com.facebook.internal.g1;
import com.facebook.t0;
import com.facebook.y0;
import com.mbridge.msdk.MBridgeConstans;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.k5c;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0010\b'\u0018\u0000 02\u00020\u0001:\u00011B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010\u0013R4\u0010#\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010\u0005R\u0014\u0010/\u001a\u00020\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/facebook/login/LoginMethodHandler;", "Landroid/os/Parcelable;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Lcom/facebook/login/LoginClient$Request;", "request", "", "tryAuthorize", "(Lcom/facebook/login/LoginClient$Request;)I", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "", "onActivityResult", "(IILandroid/content/Intent;)Z", "needsInternetPermission", "()Z", "", "cancel", "()V", "Lorg/json/JSONObject;", "param", "putChallengeParam", "(Lorg/json/JSONObject;)V", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "shouldKeepTrackOfMultipleIntents", "", "", "methodLoggingExtras", "Ljava/util/Map;", "getMethodLoggingExtras", "()Ljava/util/Map;", "setMethodLoggingExtras", "(Ljava/util/Map;)V", "Lcom/facebook/login/LoginClient;", "getLoginClient", "()Lcom/facebook/login/LoginClient;", "setLoginClient", "getNameForLogging", "()Ljava/lang/String;", "nameForLogging", "Companion", "com/facebook/login/j0", "facebook-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class LoginMethodHandler implements Parcelable {

    @NotNull
    public static final j0 Companion = new j0();

    @NotNull
    public static final String NO_SIGNED_REQUEST_ERROR_MESSAGE = "Authorization response does not contain the signed_request";

    @NotNull
    public static final String NO_USER_ID_ERROR_MESSAGE = "Failed to retrieve user_id from signed_request";

    @NotNull
    public static final String USER_CANCELED_LOG_IN_ERROR_MESSAGE = "User canceled log in.";
    public LoginClient loginClient;

    @Nullable
    private Map<String, String> methodLoggingExtras;

    public LoginMethodHandler(Parcel parcel) {
        HashMap map;
        parcel.getClass();
        parcel.getClass();
        int i2 = parcel.readInt();
        if (i2 < 0) {
            map = null;
        } else {
            map = new HashMap();
            for (int i3 = 0; i3 < i2; i3++) {
                map.put(parcel.readString(), parcel.readString());
            }
        }
        this.methodLoggingExtras = map != null ? new LinkedHashMap(map) : null;
    }

    @Nullable
    public static final AccessToken createAccessTokenFromNativeLogin(@NotNull Bundle bundle, @Nullable AccessTokenSource accessTokenSource, @NotNull String str) {
        Companion.getClass();
        return j0.a(bundle, accessTokenSource, str);
    }

    @Nullable
    public static final AccessToken createAccessTokenFromWebBundle(@Nullable Collection<String> collection, @NotNull Bundle bundle, @Nullable AccessTokenSource accessTokenSource, @NotNull String str) throws FacebookException {
        Companion.getClass();
        return j0.b(collection, bundle, accessTokenSource, str);
    }

    @Nullable
    public static final AuthenticationToken createAuthenticationTokenFromNativeLogin(@NotNull Bundle bundle, @Nullable String str) throws FacebookException {
        Companion.getClass();
        return j0.c(bundle, str);
    }

    @Nullable
    public static final AuthenticationToken createAuthenticationTokenFromWebBundle(@NotNull Bundle bundle, @Nullable String str) throws FacebookException {
        Companion.getClass();
        return j0.d(bundle, str);
    }

    @NotNull
    public static final String getUserIDFromSignedRequest(@Nullable String str) throws FacebookException {
        Companion.getClass();
        return j0.e(str);
    }

    public final void a(String str, String str2) {
        if (this.methodLoggingExtras == null) {
            this.methodLoggingExtras = new HashMap();
        }
        Map<String, String> map = this.methodLoggingExtras;
        if (map != null) {
            map.put(str, str2 != null ? str2.toString() : null);
        }
    }

    public final String c(String str) {
        str.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", str);
            jSONObject.put("3_method", getNameForLogging());
            putChallengeParam(jSONObject);
        } catch (JSONException e) {
            e.getMessage();
        }
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: d */
    public String getValidRedirectURI() {
        return "fb" + com.facebook.j0.b() + "://authorize/";
    }

    public final void e(String str) {
        String strB;
        LoginClient.Request pendingRequest = getLoginClient().getPendingRequest();
        if (pendingRequest == null || (strB = pendingRequest.getApplicationId()) == null) {
            strB = com.facebook.j0.b();
        }
        com.facebook.appevents.k kVar = new com.facebook.appevents.k(getLoginClient().getActivity(), strB);
        Bundle bundleF = k5c.f("fb_web_login_e2e", str);
        bundleF.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundleF.putString(MBridgeConstans.APP_ID, strB);
        com.facebook.j0 j0Var = com.facebook.j0.a;
        if (y0.c()) {
            kVar.g(bundleF, "fb_dialogs_web_login_dialog_complete");
        }
    }

    public final void f(LoginClient.Request request, Bundle bundle) {
        request.getClass();
        bundle.getClass();
        String string = bundle.getString("code");
        if (g1.y(string)) {
            com.facebook.g0.f("No code param found from the request");
            return;
        }
        if (string == null) {
            com.facebook.g0.f("Failed to create code exchange request");
            return;
        }
        String validRedirectURI = getValidRedirectURI();
        String codeVerifier = request.getCodeVerifier();
        if (codeVerifier == null) {
            codeVerifier = "";
        }
        validRedirectURI.getClass();
        Bundle bundle2 = new Bundle();
        bundle2.putString("code", string);
        bundle2.putString("client_id", com.facebook.j0.b());
        bundle2.putString(Keys.WebAuth.QUERY_REDIRECT_URI, validRedirectURI);
        bundle2.putString("code_verifier", codeVerifier);
        String str = com.facebook.q0.j;
        com.facebook.q0 q0VarR = com.facebook.g.r(null, "oauth/access_token", null);
        q0VarR.k(HttpMethod.GET);
        q0VarR.d = bundle2;
        t0 t0VarC = q0VarR.c();
        FacebookRequestError facebookRequestError = t0VarC.c;
        if (facebookRequestError != null) {
            throw new FacebookServiceException(facebookRequestError, facebookRequestError.getErrorMessage());
        }
        try {
            JSONObject jSONObject = t0VarC.b;
            String string2 = jSONObject != null ? jSONObject.getString(AccessToken.ACCESS_TOKEN_KEY) : null;
            if (jSONObject == null || g1.y(string2)) {
                throw new FacebookException("No access token found from result");
            }
            bundle.putString(AccessToken.ACCESS_TOKEN_KEY, string2);
            if (jSONObject.has(AuthenticationToken.AUTHENTICATION_TOKEN_KEY)) {
                bundle.putString(AuthenticationToken.AUTHENTICATION_TOKEN_KEY, jSONObject.getString(AuthenticationToken.AUTHENTICATION_TOKEN_KEY));
            }
        } catch (JSONException e) {
            throw new FacebookException("Fail to process code exchange response: " + e.getMessage());
        }
    }

    @NotNull
    public final LoginClient getLoginClient() {
        LoginClient loginClient = this.loginClient;
        if (loginClient != null) {
            return loginClient;
        }
        Intrinsics.h("loginClient");
        throw null;
    }

    @Nullable
    public final Map<String, String> getMethodLoggingExtras() {
        return this.methodLoggingExtras;
    }

    @NotNull
    public abstract String getNameForLogging();

    public boolean needsInternetPermission() {
        return false;
    }

    public boolean onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        return false;
    }

    public void putChallengeParam(@NotNull JSONObject param) throws JSONException {
        param.getClass();
    }

    public final void setLoginClient(@NotNull LoginClient loginClient) {
        loginClient.getClass();
        this.loginClient = loginClient;
    }

    public final void setMethodLoggingExtras(@Nullable Map<String, String> map) {
        this.methodLoggingExtras = map;
    }

    public boolean shouldKeepTrackOfMultipleIntents() {
        return false;
    }

    public abstract int tryAuthorize(@NotNull LoginClient.Request request);

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        Map<String, String> map = this.methodLoggingExtras;
        dest.getClass();
        if (map == null) {
            dest.writeInt(-1);
            return;
        }
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            dest.writeString(key);
            dest.writeString(value);
        }
    }

    public void cancel() {
    }

    public LoginMethodHandler(@NotNull LoginClient loginClient) {
        loginClient.getClass();
        setLoginClient(loginClient);
    }
}
