package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.android.billingclient.api.DeveloperProvidedBillingListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.UserChoiceBillingListener;
import com.facebook.react.ReactRootView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.f;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactSurfaceView;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class yh2 {
    public boolean a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public final Object f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f4631h;

    public yh2(AssetManager assetManager, Executor executor, p88 p88Var, String str, File file) {
        byte[] bArr;
        this.a = false;
        this.b = executor;
        this.c = p88Var;
        this.g = str;
        this.f = file;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 31) {
            switch (i2) {
                case 24:
                case 25:
                    bArr = jr0.m;
                    break;
                case 26:
                    bArr = jr0.l;
                    break;
                case 27:
                    bArr = jr0.k;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = jr0.j;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = jr0.f3419i;
        }
        this.d = bArr;
    }

    public void a(String str) {
        Activity activity = (Activity) this.b;
        str.getClass();
        if (!d12.c.enableBridgelessArchitecture()) {
            if (((ReactRootView) this.c) != null) {
                j2b.h("Cannot loadApp while app is already running.");
                return;
            }
            ReactRootView reactRootView = new ReactRootView(activity);
            reactRootView.setIsFabric(this.a);
            this.c = reactRootView;
            return;
        }
        f fVar = (f) this.f;
        if (((cl8) this.f4631h) == null && fVar != null) {
            Bundle bundle = (Bundle) this.d;
            activity.getClass();
            cl8 cl8Var = new cl8(activity, str, bundle);
            ReactSurfaceView reactSurfaceView = new ReactSurfaceView(activity, cl8Var);
            reactSurfaceView.setShouldLogContentAppeared(true);
            cl8Var.b(reactSurfaceView);
            cl8Var.a((ReactHostImpl) fVar);
            this.f4631h = cl8Var;
        }
        cl8 cl8Var2 = (cl8) this.f4631h;
        if (cl8Var2 != null) {
            cl8Var2.e();
        }
    }

    public void b(int i2, int i3, Intent intent, boolean z) {
        f fVar;
        if (d12.c.enableBridgelessArchitecture() && (fVar = (f) this.f) != null && z) {
            Activity activity = (Activity) this.b;
            ReactHostImpl reactHostImpl = (ReactHostImpl) fVar;
            activity.getClass();
            String str = "onActivityResult(activity = \"" + activity + "\", requestCode = \"" + i2 + "\", resultCode = \"" + i3 + "\", data = \"" + intent + "\")";
            ReactContext reactContextC = reactHostImpl.c();
            if (reactContextC != null) {
                reactContextC.onActivityResult(activity, i2, i3, intent);
            } else {
                reactHostImpl.i(null, str, "Tried to access onActivityResult while context is not ready");
            }
        }
    }

    public void c() {
        f fVar;
        h();
        if (!d12.c.enableBridgelessArchitecture() || (fVar = (f) this.f) == null) {
            return;
        }
        Activity activity = (Activity) this.b;
        ReactHostImpl reactHostImpl = (ReactHostImpl) fVar;
        reactHostImpl.n.e("onHostDestroy(activity)", null);
        if (reactHostImpl.b() == activity) {
            reactHostImpl.o.u(reactHostImpl.c());
            reactHostImpl.j(null);
            FrameTimingsObserver frameTimingsObserver = reactHostImpl.u;
            if (frameTimingsObserver != null) {
                frameTimingsObserver.setCurrentWindow(null);
            }
        }
    }

    public void d() {
        f fVar;
        rj8 rj8Var = d12.c;
        if (!rj8Var.enableBridgelessArchitecture() || (fVar = (f) this.f) == null) {
            return;
        }
        Activity activity = (Activity) this.b;
        ReactHostImpl reactHostImpl = (ReactHostImpl) fVar;
        reactHostImpl.n.e("onHostPause(activity)", null);
        Activity activityB = reactHostImpl.b();
        if (activityB != null) {
            boolean z = activity == activityB;
            if (!z) {
                String strJ = do3.j("Pausing an activity that is not the current activity, this is incorrect! Current activity: ", activityB.getClass().getSimpleName(), " Paused activity: ", activity == null ? "null" : activity.getClass().getSimpleName());
                if (rj8Var.skipActivityIdentityAssertionOnHostPause()) {
                    xi3.p("ReactHost", "onHostPause(activity)", strJ);
                } else {
                    yzb.e(z, strJ);
                }
            }
        }
        reactHostImpl.q = null;
        ee6 ee6Var = reactHostImpl.o;
        ReactContext reactContextC = reactHostImpl.c();
        a0b a0bVar = (a0b) ee6Var.b;
        if (reactContextC != null) {
            int i2 = ij8.$EnumSwitchMapping$0[((LifecycleState) ee6Var.c).ordinal()];
            if (i2 == 1) {
                a0bVar.e("ReactContext.onHostResume()", null);
                reactContextC.onHostResume(activityB);
                a0bVar.e("ReactContext.onHostPause()", null);
                reactContextC.onHostPause();
            } else if (i2 == 2) {
                a0bVar.e("ReactContext.onHostPause()", null);
                reactContextC.onHostPause();
            }
        }
        ee6Var.c = LifecycleState.BEFORE_RESUME;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e() {
        f fVar;
        Activity activity = (Activity) this.b;
        if (!(activity instanceof f82)) {
            throw new ClassCastException(yz0.h("Host Activity `", activity.getClass().getSimpleName(), "` does not implement DefaultHardwareBackBtnHandler"));
        }
        if (!d12.c.enableBridgelessArchitecture() || (fVar = (f) this.f) == null) {
            return;
        }
        activity.getClass();
        ReactHostImpl reactHostImpl = (ReactHostImpl) fVar;
        reactHostImpl.q = (f82) activity;
        reactHostImpl.n.e("onHostResume(activity)", null);
        reactHostImpl.j(activity);
        FrameTimingsObserver frameTimingsObserver = reactHostImpl.u;
        if (frameTimingsObserver != null) {
            frameTimingsObserver.setCurrentWindow(activity.getWindow());
        }
        ee6 ee6Var = reactHostImpl.o;
        ReactContext reactContextC = reactHostImpl.c();
        LifecycleState lifecycleState = (LifecycleState) ee6Var.c;
        LifecycleState lifecycleState2 = LifecycleState.RESUMED;
        if (lifecycleState == lifecycleState2) {
            return;
        }
        if (reactContextC != null) {
            ((a0b) ee6Var.b).e("ReactContext.onHostResume()", null);
            reactContextC.onHostResume(activity);
        }
        ee6Var.c = lifecycleState2;
    }

    public FileInputStream f(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null) {
                return null;
            }
            message.contains("compressed");
            return null;
        }
    }

    public void g(int i2, Serializable serializable) {
        ((Executor) this.b).execute(new u11(this, i2, serializable, 4));
    }

    public void h() {
        if (d12.c.enableBridgelessArchitecture()) {
            cl8 cl8Var = (cl8) this.f4631h;
            if (cl8Var != null) {
                cl8Var.f();
            }
            this.f4631h = null;
            return;
        }
        ReactRootView reactRootView = (ReactRootView) this.c;
        if (reactRootView != null) {
            if (reactRootView != null) {
                UiThreadUtil.assertOnUiThread();
                reactRootView.e = false;
            }
            this.c = null;
        }
    }

    public yh2(FragmentActivity fragmentActivity, f fVar, String str, Bundle bundle) {
        fragmentActivity.getClass();
        this.a = d12.c.enableFabricRenderer();
        this.b = fragmentActivity;
        this.g = str;
        this.d = bundle;
        this.e = new pm1(2);
        this.f = fVar;
    }

    public yh2(FragmentActivity fragmentActivity, String str, Bundle bundle, boolean z) {
        fragmentActivity.getClass();
        d12.c.enableFabricRenderer();
        this.a = z;
        this.b = fragmentActivity;
        this.g = str;
        this.d = bundle;
        this.e = new pm1(2);
    }

    public yh2(Context context, PurchasesUpdatedListener purchasesUpdatedListener, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, y8c y8cVar) {
        this.b = context;
        this.c = purchasesUpdatedListener;
        this.d = userChoiceBillingListener;
        this.e = developerProvidedBillingListener;
        this.f = y8cVar;
        this.g = new y9c(this, true);
        this.f4631h = new y9c(this, false);
    }

    public yh2(Context context, j4b j4bVar) {
        this.b = context.getApplicationContext();
        this.c = j4bVar;
        this.f = ImmutableList.of();
        this.g = nl4.d;
        this.f4631h = h5a.a;
    }
}
