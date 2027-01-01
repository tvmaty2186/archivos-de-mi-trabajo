package com.facebook.login;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.g1;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.ca;
import defpackage.cd1;
import defpackage.shb;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/facebook/login/NativeAppLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "Lcom/facebook/login/LoginClient$Request;", "request", "Landroid/os/Bundle;", HandleInvocationsFromAdViewer.KEY_EXTRAS, "", "processSuccessResponse", "(Lcom/facebook/login/LoginClient$Request;Landroid/os/Bundle;)V", "Lcom/facebook/login/LoginClient$Result;", "outcome", "completeLogin", "(Lcom/facebook/login/LoginClient$Result;)V", "Landroid/content/Intent;", "intent", "", "isCallable", "(Landroid/content/Intent;)Z", "", "tryAuthorize", "(Lcom/facebook/login/LoginClient$Request;)I", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)Z", "Lcom/facebook/AccessTokenSource;", "tokenSource", "Lcom/facebook/AccessTokenSource;", "getTokenSource", "()Lcom/facebook/AccessTokenSource;", "facebook-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class NativeAppLoginMethodHandler extends LoginMethodHandler {

    @NotNull
    private final AccessTokenSource tokenSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        loginClient.getClass();
        this.tokenSource = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
    }

    private final void completeLogin(LoginClient.Result outcome) {
        if (outcome != null) {
            getLoginClient().completeAndValidate(outcome);
        } else {
            getLoginClient().tryNextHandler();
        }
    }

    private final boolean isCallable(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = com.facebook.j0.a().getPackageManager().queryIntentActivities(intent, 65536);
        listQueryIntentActivities.getClass();
        return !listQueryIntentActivities.isEmpty();
    }

    private final void processSuccessResponse(LoginClient.Request request, Bundle extras) {
        if (!extras.containsKey("code") || g1.y(extras.getString("code"))) {
            j(request, extras);
        } else {
            com.facebook.j0.d().execute(new shb(this, 12, request, extras));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processSuccessResponse$lambda$0(NativeAppLoginMethodHandler nativeAppLoginMethodHandler, LoginClient.Request request, Bundle bundle) {
        nativeAppLoginMethodHandler.getClass();
        request.getClass();
        bundle.getClass();
        try {
            nativeAppLoginMethodHandler.f(request, bundle);
            nativeAppLoginMethodHandler.j(request, bundle);
        } catch (FacebookServiceException e) {
            FacebookRequestError requestError = e.getRequestError();
            nativeAppLoginMethodHandler.h(request, requestError.getErrorType(), requestError.getErrorMessage(), String.valueOf(requestError.getErrorCode()));
        } catch (FacebookException e2) {
            nativeAppLoginMethodHandler.h(request, null, e2.getMessage(), null);
        }
    }

    @NotNull
    public AccessTokenSource getTokenSource() {
        return this.tokenSource;
    }

    public final void h(LoginClient.Request request, String str, String str2, String str3) {
        if (str != null && str.equals("logged_out")) {
            CustomTabLoginMethodHandler.calledThroughLoggedOutAppSwitch = true;
            completeLogin(null);
        } else if (CollectionsKt.H(cd1.i("service_disabled", "AndroidAuthKillSwitchException"), str)) {
            completeLogin(null);
        } else if (CollectionsKt.H(cd1.i("access_denied", "OAuthAccessDeniedException"), str)) {
            LoginClient.Result.Companion.getClass();
            completeLogin(a0.a(request, null));
        } else {
            LoginClient.Result.Companion.getClass();
            completeLogin(a0.b(request, str, str2, str3));
        }
    }

    public final void j(LoginClient.Request request, Bundle bundle) {
        LoginClient.Request request2;
        request.getClass();
        try {
            j0 j0Var = LoginMethodHandler.Companion;
            Set<String> permissions = request.getPermissions();
            AccessTokenSource tokenSource = getTokenSource();
            String applicationId = request.getApplicationId();
            j0Var.getClass();
            AccessToken accessTokenB = j0.b(permissions, bundle, tokenSource, applicationId);
            AuthenticationToken authenticationTokenD = j0.d(bundle, request.getNonce());
            LoginClient.Result.Companion.getClass();
            request2 = request;
            try {
                completeLogin(new LoginClient.Result(request2, LoginClient.Result.Code.SUCCESS, accessTokenB, authenticationTokenD, null, null));
            } catch (FacebookException e) {
                e = e;
                completeLogin(a0.c(LoginClient.Result.Companion, request2, null, e.getMessage()));
            }
        } catch (FacebookException e2) {
            e = e2;
            request2 = request;
        }
    }

    public final boolean k(Intent intent) {
        if (intent == null || !isCallable(intent)) {
            return false;
        }
        Fragment fragment = getLoginClient().getFragment();
        Unit unit = null;
        LoginFragment loginFragment = fragment instanceof LoginFragment ? (LoginFragment) fragment : null;
        if (loginFragment != null) {
            ca caVar = loginFragment.d;
            if (caVar == null) {
                Intrinsics.h("launcher");
                throw null;
            }
            caVar.b(intent);
            unit = Unit.a;
        }
        return unit != null;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        String string;
        String string2;
        Object obj;
        LoginClient.Request pendingRequest = getLoginClient().getPendingRequest();
        if (data == null) {
            LoginClient.Result.Companion.getClass();
            completeLogin(a0.a(pendingRequest, "Operation canceled"));
            return true;
        }
        String string3 = null;
        if (resultCode == 0) {
            Bundle extras = data.getExtras();
            if (extras == null || (string = extras.getString("error")) == null) {
                string = extras != null ? extras.getString("error_type") : null;
            }
            String string4 = (extras == null || (obj = extras.get("error_code")) == null) ? null : obj.toString();
            if (!"CONNECTION_FAILURE".equals(string4)) {
                LoginClient.Result.Companion.getClass();
                completeLogin(a0.a(pendingRequest, string));
                return true;
            }
            if (extras != null && (string2 = extras.getString("error_message")) != null) {
                string3 = string2;
            } else if (extras != null) {
                string3 = extras.getString(Keys.WebAuth.REDIRECT_QUERY_ERROR_DESCRIPTION);
            }
            LoginClient.Result.Companion.getClass();
            completeLogin(a0.b(pendingRequest, string, string3, string4));
            return true;
        }
        if (resultCode != -1) {
            completeLogin(a0.c(LoginClient.Result.Companion, pendingRequest, "Unexpected resultCode from authorization.", null));
            return true;
        }
        Bundle extras2 = data.getExtras();
        if (extras2 == null) {
            completeLogin(a0.c(LoginClient.Result.Companion, pendingRequest, "Unexpected null from returned authorization data.", null));
            return true;
        }
        String string5 = extras2.getString("error");
        if (string5 == null) {
            string5 = extras2.getString("error_type");
        }
        Object obj2 = extras2.get("error_code");
        string3 = obj2 != null ? obj2.toString() : null;
        String string6 = extras2.getString("error_message");
        if (string6 == null) {
            string6 = extras2.getString(Keys.WebAuth.REDIRECT_QUERY_ERROR_DESCRIPTION);
        }
        String string7 = extras2.getString("e2e");
        if (!g1.y(string7)) {
            e(string7);
        }
        if (string5 == null && string3 == null && string6 == null && pendingRequest != null) {
            processSuccessResponse(pendingRequest, extras2);
            return true;
        }
        h(pendingRequest, string5, string6, string3);
        return true;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public abstract int tryAuthorize(@NotNull LoginClient.Request request);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(@NotNull Parcel parcel) {
        super(parcel);
        parcel.getClass();
        this.tokenSource = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
    }
}
