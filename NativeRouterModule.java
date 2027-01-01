package com.newleaf.app.android.victor.cmsrn.bridge.router;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsRouterModuleSpec;
import defpackage.js1;
import defpackage.oi5;
import defpackage.px8;
import defpackage.zo6;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002¨\u0006\u0011"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bridge/router/NativeRouterModule;", "Lcom/newleaf/app/android/victor/cmsrn/spec/NativeCmsRouterModuleSpec;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "openRoute", "", "p0", "", "finishPage", "", "openSystemBrowser", "url", "openSystemPage", "availableActivity", "Landroid/app/Activity;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativeRouterModule extends NativeCmsRouterModuleSpec {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeRouterModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
    }

    private final Activity availableActivity() {
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing() || currentActivity.isDestroyed()) {
            return null;
        }
        return currentActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finishPage$lambda$0(NativeRouterModule nativeRouterModule) {
        Activity activityAvailableActivity = nativeRouterModule.availableActivity();
        if (activityAvailableActivity == null || (activityAvailableActivity instanceof MainActivity)) {
            return;
        }
        try {
            px8 px8Var = Result.Companion;
            activityAvailableActivity.finish();
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openSystemBrowser$lambda$0(NativeRouterModule nativeRouterModule, String str) {
        Activity activityAvailableActivity = nativeRouterModule.availableActivity();
        if (activityAvailableActivity == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        try {
            px8 px8Var = Result.Companion;
            activityAvailableActivity.startActivity(intent);
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsRouterModuleSpec
    public void finishPage() {
        UiThreadUtil.runOnUiThread(new zo6(this, 5));
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsRouterModuleSpec
    public double openRoute(@Nullable String p0) {
        return 1.0d;
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsRouterModuleSpec
    public void openSystemBrowser(@NotNull String url) {
        url.getClass();
        UiThreadUtil.runOnUiThread(new oi5(20, this, url));
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsRouterModuleSpec
    public void openSystemPage(@Nullable String p0) {
    }
}
