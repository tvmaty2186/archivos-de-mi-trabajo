package com.newleaf.app.android.victor.cmsrn.bridge.loading;

import android.app.Activity;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsLoadingModuleSpec;
import defpackage.kw6;
import defpackage.px8;
import defpackage.xw5;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bridge/loading/NativeLoadingModule;", "Lcom/newleaf/app/android/victor/cmsrn/spec/NativeCmsLoadingModuleSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lxw5;", "createLoadingDialog", "()Lxw5;", "Landroid/app/Activity;", "", "isAvailable", "(Landroid/app/Activity;)Z", "", "getName", "()Ljava/lang/String;", "", "showLoading", "()V", "hideLoading", "invalidate", "Lcom/newleaf/app/android/victor/cmsrn/bridge/loading/a;", "loadingController", "Lcom/newleaf/app/android/victor/cmsrn/bridge/loading/a;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativeLoadingModule extends NativeCmsLoadingModuleSpec {

    @NotNull
    private final a loadingController;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeLoadingModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        this.loadingController = new a(new NativeLoadingModule$loadingController$1(this), NativeLoadingModule$loadingController$2.INSTANCE, NativeLoadingModule$loadingController$3.INSTANCE, NativeLoadingModule$loadingController$4.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final xw5 createLoadingDialog() {
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity != null && isAvailable(currentActivity)) {
            return new xw5(currentActivity);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideLoading$lambda$0(NativeLoadingModule nativeLoadingModule) {
        nativeLoadingModule.loadingController.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invalidate$lambda$0(NativeLoadingModule nativeLoadingModule) {
        nativeLoadingModule.loadingController.a();
    }

    private final boolean isAvailable(Activity activity) {
        return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLoading$lambda$0(NativeLoadingModule nativeLoadingModule) {
        Object objH;
        Object objH2;
        a aVar = nativeLoadingModule.loadingController;
        Function1 function1 = aVar.b;
        Object obj = aVar.f;
        if (obj != null) {
            try {
                px8 px8Var = Result.Companion;
                Boolean bool = (Boolean) function1.invoke(obj);
                bool.booleanValue();
                objH = Result.m806constructorimpl(bool);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Boolean bool2 = Boolean.FALSE;
            if (Result.m812isFailureimpl(objH)) {
                objH = bool2;
            }
            if (((Boolean) objH).booleanValue()) {
                return;
            }
        }
        Object objInvoke = aVar.a.invoke();
        if (objInvoke == null) {
            return;
        }
        aVar.f = objInvoke;
        try {
            px8 px8Var3 = Result.Companion;
            if (!((Boolean) function1.invoke(objInvoke)).booleanValue()) {
                aVar.c.invoke(objInvoke);
            }
            objH2 = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th2) {
            px8 px8Var4 = Result.Companion;
            objH2 = y02.h(th2);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH2);
        if (thM809exceptionOrNullimpl != null) {
            aVar.f = null;
            aVar.e.invoke(thM809exceptionOrNullimpl);
        }
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsLoadingModuleSpec, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return NativeCmsLoadingModuleSpec.NAME;
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsLoadingModuleSpec
    public void hideLoading() {
        UiThreadUtil.runOnUiThread(new kw6(this, 2));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        UiThreadUtil.runOnUiThread(new kw6(this, 0));
        super.invalidate();
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsLoadingModuleSpec
    public void showLoading() {
        UiThreadUtil.runOnUiThread(new kw6(this, 1));
    }
}
