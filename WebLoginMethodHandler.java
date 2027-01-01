package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.g1;
import com.facebook.y0;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.tiktok.open.sdk.auth.constants.Keys;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/facebook/login/WebLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "", "loadCookieToken", "()Ljava/lang/String;", BidResponsed.KEY_TOKEN, "", "saveCookieToken", "(Ljava/lang/String;)V", "Lcom/facebook/login/LoginClient$Request;", "request", "Landroid/os/Bundle;", "values", "Lcom/facebook/FacebookException;", "error", "onComplete", "(Lcom/facebook/login/LoginClient$Request;Landroid/os/Bundle;Lcom/facebook/FacebookException;)V", "e2e", "Ljava/lang/String;", "Lcom/facebook/AccessTokenSource;", "getTokenSource", "()Lcom/facebook/AccessTokenSource;", "tokenSource", "Companion", "com/facebook/login/o0", "facebook-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class WebLoginMethodHandler extends LoginMethodHandler {

    @NotNull
    public static final o0 Companion = new o0();

    @NotNull
    private static final String WEB_VIEW_AUTH_HANDLER_STORE = "com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY";

    @NotNull
    private static final String WEB_VIEW_AUTH_HANDLER_TOKEN_KEY = "TOKEN";

    @Nullable
    private String e2e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        loginClient.getClass();
    }

    private final String loadCookieToken() {
        Context activity = getLoginClient().getActivity();
        if (activity == null) {
            activity = com.facebook.j0.a();
        }
        return activity.getSharedPreferences(WEB_VIEW_AUTH_HANDLER_STORE, 0).getString(WEB_VIEW_AUTH_HANDLER_TOKEN_KEY, "");
    }

    private final void saveCookieToken(String token) {
        Context activity = getLoginClient().getActivity();
        if (activity == null) {
            activity = com.facebook.j0.a();
        }
        activity.getSharedPreferences(WEB_VIEW_AUTH_HANDLER_STORE, 0).edit().putString(WEB_VIEW_AUTH_HANDLER_TOKEN_KEY, token).apply();
    }

    public final Bundle g(LoginClient.Request request) {
        request.getClass();
        Bundle bundle = new Bundle();
        Set<String> permissions = request.getPermissions();
        if (permissions != null && !permissions.isEmpty()) {
            String strJoin = TextUtils.join(",", request.getPermissions());
            bundle.putString(Keys.WebAuth.QUERY_SCOPE, strJoin);
            a(Keys.WebAuth.QUERY_SCOPE, strJoin);
        }
        DefaultAudience defaultAudience = request.getDefaultAudience();
        if (defaultAudience == null) {
            defaultAudience = DefaultAudience.NONE;
        }
        bundle.putString("default_audience", defaultAudience.getNativeProtocolAudience());
        bundle.putString("state", c(request.getAuthId()));
        AccessToken.Companion.getClass();
        AccessToken accessTokenD = com.facebook.e.d();
        String token = accessTokenD != null ? accessTokenD.getToken() : null;
        String str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        if (token == null || !token.equals(loadCookieToken())) {
            FragmentActivity activity = getLoginClient().getActivity();
            if (activity != null) {
                g1.c(activity);
            }
            a(AccessToken.ACCESS_TOKEN_KEY, MBridgeConstans.ENDCARD_URL_TYPE_PL);
        } else {
            bundle.putString(AccessToken.ACCESS_TOKEN_KEY, token);
            a(AccessToken.ACCESS_TOKEN_KEY, "1");
        }
        bundle.putString("cbt", String.valueOf(System.currentTimeMillis()));
        com.facebook.j0 j0Var = com.facebook.j0.a;
        if (y0.c()) {
            str = "1";
        }
        bundle.putString("ies", str);
        return bundle;
    }

    @NotNull
    public abstract AccessTokenSource getTokenSource();

    public void onComplete(@NotNull LoginClient.Request request, @Nullable Bundle values, @Nullable FacebookException error) {
        String strValueOf;
        LoginClient.Result resultB;
        request.getClass();
        LoginClient loginClient = getLoginClient();
        this.e2e = null;
        if (values != null) {
            if (values.containsKey("e2e")) {
                this.e2e = values.getString("e2e");
            }
            try {
                j0 j0Var = LoginMethodHandler.Companion;
                Set<String> permissions = request.getPermissions();
                AccessTokenSource tokenSource = getTokenSource();
                String applicationId = request.getApplicationId();
                j0Var.getClass();
                AccessToken accessTokenB = j0.b(permissions, values, tokenSource, applicationId);
                AuthenticationToken authenticationTokenD = j0.d(values, request.getNonce());
                a0 a0Var = LoginClient.Result.Companion;
                LoginClient.Request pendingRequest = loginClient.getPendingRequest();
                a0Var.getClass();
                resultB = new LoginClient.Result(pendingRequest, LoginClient.Result.Code.SUCCESS, accessTokenB, authenticationTokenD, null, null);
                if (loginClient.getActivity() != null) {
                    try {
                        CookieSyncManager.createInstance(loginClient.getActivity()).sync();
                    } catch (Exception unused) {
                    }
                    if (accessTokenB != null) {
                        saveCookieToken(accessTokenB.getToken());
                    }
                }
            } catch (FacebookException e) {
                resultB = a0.c(LoginClient.Result.Companion, loginClient.getPendingRequest(), null, e.getMessage());
            }
        } else if (error instanceof FacebookOperationCanceledException) {
            a0 a0Var2 = LoginClient.Result.Companion;
            LoginClient.Request pendingRequest2 = loginClient.getPendingRequest();
            a0Var2.getClass();
            resultB = a0.a(pendingRequest2, LoginMethodHandler.USER_CANCELED_LOG_IN_ERROR_MESSAGE);
        } else {
            this.e2e = null;
            String message = error != null ? error.getMessage() : null;
            if (error instanceof FacebookServiceException) {
                FacebookRequestError requestError = ((FacebookServiceException) error).getRequestError();
                strValueOf = String.valueOf(requestError.getErrorCode());
                message = requestError.toString();
            } else {
                strValueOf = null;
            }
            a0 a0Var3 = LoginClient.Result.Companion;
            LoginClient.Request pendingRequest3 = loginClient.getPendingRequest();
            a0Var3.getClass();
            resultB = a0.b(pendingRequest3, null, message, strValueOf);
        }
        if (!g1.y(this.e2e)) {
            e(this.e2e);
        }
        loginClient.completeAndValidate(resultB);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(@NotNull Parcel parcel) {
        super(parcel);
        parcel.getClass();
    }
}
