package com.facebook.login;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.g1;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.MBridgeConstans;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.bz1;
import defpackage.dz1;
import defpackage.shb;
import java.math.BigInteger;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 82\u00020\u0001:\u00019B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ!\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0015H\u0016¢\u0006\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\u0016\u0010+\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u001a\u0010,\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010.R\u001a\u00100\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0014\u00105\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u0010.R\u0016\u00107\u001a\u0004\u0018\u00010\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u0010.¨\u0006:"}, d2 = {"Lcom/facebook/login/CustomTabLoginMethodHandler;", "Lcom/facebook/login/WebLoginMethodHandler;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "", "url", "Lcom/facebook/login/LoginClient$Request;", "request", "", "onCustomTabComplete", "(Ljava/lang/String;Lcom/facebook/login/LoginClient$Request;)V", "Landroid/os/Bundle;", "values", "", "validateChallengeParam", "(Landroid/os/Bundle;)Z", "", "tryAuthorize", "(Lcom/facebook/login/LoginClient$Request;)I", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)Z", "Lorg/json/JSONObject;", "param", "putChallengeParam", "(Lorg/json/JSONObject;)V", "describeContents", "()I", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "currentPackage", "Ljava/lang/String;", "expectedChallenge", "validRedirectURI", "nameForLogging", "getNameForLogging", "()Ljava/lang/String;", "Lcom/facebook/AccessTokenSource;", "tokenSource", "Lcom/facebook/AccessTokenSource;", "getTokenSource", "()Lcom/facebook/AccessTokenSource;", "getDeveloperDefinedRedirectURI", "developerDefinedRedirectURI", "getChromePackage", "chromePackage", "Companion", "com/facebook/login/b", "facebook-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CustomTabLoginMethodHandler extends WebLoginMethodHandler {
    private static final int API_EC_DIALOG_CANCEL = 4201;
    private static final int CHALLENGE_LENGTH = 20;
    private static final int CUSTOM_TAB_REQUEST_CODE = 1;

    @NotNull
    public static final String OAUTH_DIALOG = "oauth";
    public static boolean calledThroughLoggedOutAppSwitch;

    @Nullable
    private String currentPackage;

    @Nullable
    private String expectedChallenge;

    @NotNull
    private final String nameForLogging;

    @NotNull
    private final AccessTokenSource tokenSource;

    @NotNull
    private String validRedirectURI;

    @NotNull
    public static final b Companion = new b();

    @NotNull
    public static final Parcelable.Creator<CustomTabLoginMethodHandler> CREATOR = new a(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        loginClient.getClass();
        this.nameForLogging = "custom_tab";
        this.tokenSource = AccessTokenSource.CHROME_CUSTOM_TAB;
        String string = new BigInteger(100, new Random()).toString(32);
        string.getClass();
        this.expectedChallenge = string;
        calledThroughLoggedOutAppSwitch = false;
        this.validRedirectURI = com.facebook.internal.i.c(getDeveloperDefinedRedirectURI());
    }

    private final String getChromePackage() {
        String str = this.currentPackage;
        if (str != null) {
            return str;
        }
        String strA = com.facebook.internal.i.a();
        this.currentPackage = strA;
        return strA;
    }

    private final String getDeveloperDefinedRedirectURI() {
        return super.getValidRedirectURI();
    }

    private final void onCustomTabComplete(String url, LoginClient.Request request) {
        int i2;
        if (url != null) {
            if (kotlin.text.d.y(url, "fbconnect://cct.", false) || kotlin.text.d.y(url, super.getValidRedirectURI(), false)) {
                Uri uri = Uri.parse(url);
                Bundle bundleE = g1.E(uri.getQuery());
                bundleE.putAll(g1.E(uri.getFragment()));
                if (!validateChallengeParam(bundleE)) {
                    super.onComplete(request, null, new FacebookException("Invalid state parameter"));
                    return;
                }
                String string = bundleE.getString("error");
                if (string == null) {
                    string = bundleE.getString("error_type");
                }
                String string2 = bundleE.getString("error_msg");
                if (string2 == null) {
                    string2 = bundleE.getString("error_message");
                }
                if (string2 == null) {
                    string2 = bundleE.getString(Keys.WebAuth.REDIRECT_QUERY_ERROR_DESCRIPTION);
                }
                String string3 = bundleE.getString("error_code");
                if (string3 != null) {
                    try {
                        i2 = Integer.parseInt(string3);
                    } catch (NumberFormatException unused) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (g1.y(string) && g1.y(string2) && i2 == -1) {
                    if (bundleE.containsKey(AccessToken.ACCESS_TOKEN_KEY)) {
                        super.onComplete(request, bundleE, null);
                        return;
                    } else {
                        com.facebook.j0.d().execute(new shb(this, 11, request, bundleE));
                        return;
                    }
                }
                if (string != null && (string.equals("access_denied") || string.equals("OAuthAccessDeniedException"))) {
                    super.onComplete(request, null, new FacebookOperationCanceledException());
                } else if (i2 == API_EC_DIALOG_CANCEL) {
                    super.onComplete(request, null, new FacebookOperationCanceledException());
                } else {
                    super.onComplete(request, null, new FacebookServiceException(new FacebookRequestError(i2, string, string2), string2));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCustomTabComplete$lambda$0(CustomTabLoginMethodHandler customTabLoginMethodHandler, LoginClient.Request request, Bundle bundle) {
        customTabLoginMethodHandler.getClass();
        request.getClass();
        bundle.getClass();
        try {
            customTabLoginMethodHandler.f(request, bundle);
            customTabLoginMethodHandler.onComplete(request, bundle, null);
        } catch (FacebookException e) {
            customTabLoginMethodHandler.onComplete(request, null, e);
        }
    }

    private final boolean validateChallengeParam(Bundle values) {
        try {
            String string = values.getString("state");
            if (string == null) {
                return false;
            }
            return Intrinsics.b(new JSONObject(string).getString("7_challenge"), this.expectedChallenge);
        } catch (JSONException unused) {
            return false;
        }
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getValidRedirectURI() {
        return this.validRedirectURI;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    @NotNull
    public String getNameForLogging() {
        return this.nameForLogging;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    @NotNull
    public AccessTokenSource getTokenSource() {
        return this.tokenSource;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (data != null) {
            int i2 = CustomTabMainActivity.c;
            if (data.getBooleanExtra("CustomTabMainActivity.no_activity_exception", false)) {
                return super.onActivityResult(requestCode, resultCode, data);
            }
        }
        if (requestCode != 1) {
            return super.onActivityResult(requestCode, resultCode, data);
        }
        LoginClient.Request pendingRequest = getLoginClient().getPendingRequest();
        if (pendingRequest == null) {
            return false;
        }
        String stringExtra = null;
        if (resultCode != -1) {
            super.onComplete(pendingRequest, null, new FacebookOperationCanceledException());
            return false;
        }
        if (data != null) {
            int i3 = CustomTabMainActivity.c;
            stringExtra = data.getStringExtra("CustomTabMainActivity.extra_url");
        }
        onCustomTabComplete(stringExtra, pendingRequest);
        return true;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public void putChallengeParam(@NotNull JSONObject param) throws JSONException {
        param.getClass();
        param.put("7_challenge", this.expectedChallenge);
    }

    @Override // com.facebook.login.LoginMethodHandler
    public int tryAuthorize(@NotNull LoginClient.Request request) {
        bz1 bz1Var;
        bz1 bz1Var2;
        request.getClass();
        LoginClient loginClient = getLoginClient();
        if (this.validRedirectURI.length() == 0) {
            return 0;
        }
        Bundle bundleG = g(request);
        bundleG.putString(Keys.WebAuth.QUERY_REDIRECT_URI, this.validRedirectURI);
        if (request.isInstagramLogin()) {
            bundleG.putString(MBridgeConstans.APP_ID, request.getApplicationId());
        } else {
            bundleG.putString("client_id", request.getApplicationId());
        }
        LoginClient.Companion.getClass();
        bundleG.putString("e2e", v.a());
        if (request.isInstagramLogin()) {
            bundleG.putString(Keys.WebAuth.QUERY_RESPONSE_TYPE, "token,signed_request,graph_domain,granted_scopes");
        } else {
            if (request.getPermissions().contains(Scopes.OPEN_ID)) {
                bundleG.putString(AuthenticationTokenClaims.JSON_KEY_NONCE, request.getNonce());
            }
            bundleG.putString(Keys.WebAuth.QUERY_RESPONSE_TYPE, "id_token,token,signed_request,graph_domain");
        }
        bundleG.putString(Keys.WebAuth.QUERY_CODE_CHALLENGE, request.getCodeChallenge());
        CodeChallengeMethod codeChallengeMethod = request.getCodeChallengeMethod();
        bundleG.putString("code_challenge_method", codeChallengeMethod != null ? codeChallengeMethod.name() : null);
        bundleG.putString("return_scopes", "true");
        bundleG.putString("auth_type", request.getAuthType());
        bundleG.putString("login_behavior", request.getLoginBehavior().name());
        com.facebook.j0 j0Var = com.facebook.j0.a;
        bundleG.putString(ServiceProvider.NAMED_SDK, "android-18.0.3");
        bundleG.putString("sso", "chrome_custom_tab");
        boolean z = com.facebook.j0.m;
        String str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        bundleG.putString("cct_prefetching", z ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL);
        if (request.getIsFamilyLogin()) {
            bundleG.putString("fx_app", request.getLoginTargetApp().getTargetApp());
        }
        if (request.getShouldSkipAccountDeduplication()) {
            bundleG.putString("skip_dedupe", "true");
        }
        if (request.getMessengerPageId() != null) {
            bundleG.putString("messenger_page_id", request.getMessengerPageId());
            if (request.getResetMessengerState()) {
                str = "1";
            }
            bundleG.putString("reset_messenger_state", str);
        }
        if (calledThroughLoggedOutAppSwitch) {
            bundleG.putString("cct_over_app_switch", "1");
        }
        if (com.facebook.j0.m) {
            if (request.isInstagramLogin()) {
                bz1 bz1Var3 = c.b;
                Uri uriA = g1.a(bundleG, com.facebook.appevents.g.g(), "oauth/authorize");
                ReentrantLock reentrantLock = c.d;
                reentrantLock.lock();
                if (c.c == null && (bz1Var2 = c.b) != null) {
                    c.c = bz1Var2.c(null);
                }
                reentrantLock.unlock();
                reentrantLock.lock();
                dz1 dz1Var = c.c;
                if (dz1Var != null) {
                    try {
                        dz1Var.b.mayLaunchUrl(dz1Var.c, uriA, new Bundle(), null);
                    } catch (RemoteException unused) {
                    }
                }
                reentrantLock.unlock();
            } else {
                bz1 bz1Var4 = c.b;
                Uri uriA2 = g1.a(bundleG, com.facebook.appevents.g.f(), com.facebook.j0.e() + "/dialog/oauth");
                ReentrantLock reentrantLock2 = c.d;
                reentrantLock2.lock();
                if (c.c == null && (bz1Var = c.b) != null) {
                    c.c = bz1Var.c(null);
                }
                reentrantLock2.unlock();
                reentrantLock2.lock();
                dz1 dz1Var2 = c.c;
                if (dz1Var2 != null) {
                    try {
                        dz1Var2.b.mayLaunchUrl(dz1Var2.c, uriA2, new Bundle(), null);
                    } catch (RemoteException unused2) {
                    }
                }
                reentrantLock2.unlock();
            }
        }
        FragmentActivity activity = loginClient.getActivity();
        if (activity == null) {
            return 0;
        }
        Intent intent = new Intent(activity, (Class<?>) CustomTabMainActivity.class);
        int i2 = CustomTabMainActivity.c;
        intent.putExtra("CustomTabMainActivity.extra_action", OAUTH_DIALOG);
        intent.putExtra("CustomTabMainActivity.extra_params", bundleG);
        intent.putExtra("CustomTabMainActivity.extra_chromePackage", getChromePackage());
        intent.putExtra("CustomTabMainActivity.extra_targetApp", request.getLoginTargetApp().getTargetApp());
        Fragment fragment = loginClient.getFragment();
        if (fragment != null) {
            fragment.startActivityForResult(intent, 1);
        }
        return 1;
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        super.writeToParcel(dest, flags);
        dest.writeString(this.expectedChallenge);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabLoginMethodHandler(@NotNull Parcel parcel) {
        super(parcel);
        parcel.getClass();
        this.nameForLogging = "custom_tab";
        this.tokenSource = AccessTokenSource.CHROME_CUSTOM_TAB;
        this.expectedChallenge = parcel.readString();
        this.validRedirectURI = com.facebook.internal.i.c(getDeveloperDefinedRedirectURI());
    }
}
