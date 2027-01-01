package com.tiktok.open.sdk.auth;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.tiktok.open.sdk.auth.webauth.WebAuthHelper;
import com.tiktok.open.sdk.core.appcheck.ITikTokAppCheck;
import com.tiktok.open.sdk.core.appcheck.TikTokAppCheckUtil;
import com.tiktok.open.sdk.core.constants.Constants;
import com.tiktok.open.sdk.core.constants.Keys;
import com.tiktok.open.sdk.core.utils.AppUtils;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.l2c;
import defpackage.xy1;
import defpackage.yy1;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u000eJ\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/tiktok/open/sdk/auth/AuthApi;", "", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "authorize", "", "request", "Lcom/tiktok/open/sdk/auth/AuthRequest;", "authMethod", "Lcom/tiktok/open/sdk/auth/AuthApi$AuthMethod;", "authorizeNative", "authRequest", "authorizeAppPackageName", "", "getAuthResponseFromIntent", "Lcom/tiktok/open/sdk/auth/AuthResponse;", "intent", "Landroid/content/Intent;", "redirectUrl", "launchChromeTab", "AuthMethod", "tiktok-open-sdk-auth_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AuthApi {

    @NotNull
    private final Activity activity;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/tiktok/open/sdk/auth/AuthApi$AuthMethod;", "", "(Ljava/lang/String;I)V", "ChromeTab", "TikTokApp", "tiktok-open-sdk-auth_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum AuthMethod {
        ChromeTab,
        TikTokApp;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static AuthMethod[] valuesCustom() {
            AuthMethod[] authMethodArrValuesCustom = values();
            return (AuthMethod[]) Arrays.copyOf(authMethodArrValuesCustom, authMethodArrValuesCustom.length);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthMethod.valuesCustom().length];
            iArr[AuthMethod.TikTokApp.ordinal()] = 1;
            iArr[AuthMethod.ChromeTab.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AuthApi(@NotNull Activity activity) {
        activity.getClass();
        this.activity = activity;
    }

    public static /* synthetic */ boolean authorize$default(AuthApi authApi, AuthRequest authRequest, AuthMethod authMethod, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            authMethod = AuthMethod.TikTokApp;
        }
        return authApi.authorize(authRequest, authMethod);
    }

    private final boolean authorizeNative(AuthRequest authRequest, String authorizeAppPackageName) {
        if (authorizeAppPackageName.length() == 0 || !authRequest.validate()) {
            return false;
        }
        Bundle bundle = authRequest.toBundle();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setComponent(new ComponentName(authorizeAppPackageName, AppUtils.INSTANCE.concatPackageAndClassPath(authorizeAppPackageName, Constants.TIKTOK.AUTH_ACTIVITY_NAME)));
        intent.putExtras(bundle);
        try {
            this.activity.startActivityForResult(intent, 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean launchChromeTab(AuthRequest authRequest) {
        if (!authRequest.validate()) {
            return false;
        }
        yy1 yy1VarA = new xy1().a();
        Activity activity = this.activity;
        WebAuthHelper webAuthHelper = WebAuthHelper.INSTANCE;
        String packageName = activity.getPackageName();
        packageName.getClass();
        yy1VarA.a(activity, Uri.parse(webAuthHelper.composeLoadUrl(activity, authRequest, packageName)));
        return true;
    }

    public final boolean authorize(@NotNull AuthRequest request, @NotNull AuthMethod authMethod) {
        request.getClass();
        authMethod.getClass();
        AuthRequest authRequestCopy$default = AuthRequest.copy$default(request, null, d.u(request.getScope(), " ", "", false), null, null, false, null, null, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, null);
        int i2 = WhenMappings.$EnumSwitchMapping$0[authMethod.ordinal()];
        if (i2 == 1) {
            ITikTokAppCheck installedTikTokApp = TikTokAppCheckUtil.INSTANCE.getInstalledTikTokApp(this.activity);
            return installedTikTokApp == null ? launchChromeTab(authRequestCopy$default) : authorizeNative(authRequestCopy$default, installedTikTokApp.getAppPackageName());
        }
        if (i2 == 2) {
            return launchChromeTab(authRequestCopy$default);
        }
        l2c.g();
        return false;
    }

    @Nullable
    public final AuthResponse getAuthResponseFromIntent(@Nullable Intent intent, @NotNull String redirectUrl) {
        String string;
        redirectUrl.getClass();
        if (intent == null) {
            return null;
        }
        Uri data = intent.getData();
        Bundle extras = intent.getExtras();
        Integer numValueOf = extras == null ? null : Integer.valueOf(extras.getInt(Keys.Base.TYPE));
        if (numValueOf != null && numValueOf.intValue() == 2) {
            return AuthResponseKt.toAuthResponse(extras);
        }
        if (Intrinsics.b((data == null || (string = data.toString()) == null) ? null : Boolean.valueOf(d.y(string, redirectUrl, false)), Boolean.TRUE)) {
            return WebAuthHelper.parseRedirectUriToAuthResponse$default(WebAuthHelper.INSTANCE, data, null, 2, null);
        }
        return null;
    }
}
