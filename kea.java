package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kea implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ int a = 0;
    public Activity b;
    public Object c;

    public kea(do5 do5Var, Activity activity) {
        this.b = activity;
        this.c = do5Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        int i2 = this.a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.a) {
            case 0:
                if (this.b == activity) {
                    this.b = null;
                    mwb mwbVar = (mwb) this.c;
                    if (mwbVar != null) {
                        mwbVar.a = null;
                        mwbVar.c = null;
                        this.c = null;
                    }
                }
                break;
            default:
                if (activity == this.b) {
                    ((do5) this.c).f();
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        mwb mwbVar;
        switch (this.a) {
            case 0:
                Activity activity2 = this.b;
                if (activity2 != null && (mwbVar = (mwb) this.c) != null && activity2 == activity && mwbVar.e && activity2.isFinishing()) {
                    ((mwb) this.c).a();
                    break;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.a) {
            case 0:
                break;
            default:
                if (activity == this.b) {
                    ((do5) this.c).f();
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        int i2 = this.a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int i2 = this.a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i2 = this.a;
    }

    public /* synthetic */ kea() {
    }

    private final void c(Activity activity) {
    }

    private final void d(Activity activity) {
    }

    private final void g(Activity activity) {
    }

    private final void h(Activity activity) {
    }

    private final void i(Activity activity) {
    }

    private final void j(Activity activity) {
    }

    private final void a(Activity activity, Bundle bundle) {
    }

    private final void b(Activity activity, Bundle bundle) {
    }

    private final void e(Activity activity, Bundle bundle) {
    }

    private final void f(Activity activity, Bundle bundle) {
    }
}
