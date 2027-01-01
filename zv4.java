package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.facebook.appevents.iap.a;
import com.facebook.j0;
import com.newleaf.app.android.victor.lottery.LotteryFloatingView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zv4 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ int a;

    public /* synthetic */ zv4(int i2) {
        this.a = i2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.a) {
            case 0:
                activity.getClass();
                break;
            case 1:
                activity.getClass();
                if (bundle != null) {
                    e16 e16Var = e16.a;
                    e16.f(activity);
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.a) {
            case 0:
                activity.getClass();
                break;
            case 1:
                activity.getClass();
                e16.m.remove(activity);
                LotteryFloatingView lotteryFloatingView = (LotteryFloatingView) e16.l.remove(activity);
                if (lotteryFloatingView != null) {
                    lotteryFloatingView.p();
                }
                if (e16.k.get() == activity) {
                    e16.k.clear();
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.a) {
            case 0:
                activity.getClass();
                break;
            case 1:
                activity.getClass();
                LotteryFloatingView lotteryFloatingView = (LotteryFloatingView) e16.l.get(activity);
                if (lotteryFloatingView != null) {
                    lotteryFloatingView.setVisibility(8);
                }
                if (e16.k.get() == activity) {
                    e16.k.clear();
                }
                break;
            default:
                try {
                    rya.k(new i98(13));
                } catch (Throwable unused) {
                    return;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.a) {
            case 0:
                activity.getClass();
                try {
                    j0.d().execute(new s(18));
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                activity.getClass();
                e16 e16Var = e16.a;
                e16.i();
                e16.k = new WeakReference(activity);
                e16Var.j();
                break;
            default:
                try {
                    activity.getClass();
                    f94.k = new WeakReference(activity);
                    rya.k(new i98(12));
                } catch (Throwable unused2) {
                    return;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.a) {
            case 0:
            case 1:
                activity.getClass();
                bundle.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.a) {
            case 0:
                activity.getClass();
                break;
            case 1:
                activity.getClass();
                break;
            default:
                try {
                    activity.getClass();
                    f94.k = new WeakReference(activity);
                } catch (Throwable unused) {
                    return;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.a) {
            case 0:
                activity.getClass();
                try {
                    if (Intrinsics.b(a.c, Boolean.TRUE) && Intrinsics.b(activity.getLocalClassName(), "com.android.billingclient.api.ProxyBillingActivity")) {
                        j0.d().execute(new s(17));
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                activity.getClass();
                break;
        }
    }

    private final void b(Activity activity) {
    }

    private final void d(Activity activity) {
    }

    private final void a(Activity activity, Bundle bundle) {
    }

    private final void c(Activity activity, Bundle bundle) {
    }
}
