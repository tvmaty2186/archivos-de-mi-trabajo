package defpackage;

import android.window.OnBackInvokedDispatcher;
import androidx.activity.ComponentActivity;
import androidx.activity.b;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import com.facebook.login.j;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gk1 implements LifecycleEventObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gk1(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) obj2;
                ComponentActivity componentActivity = (ComponentActivity) obj;
                int i3 = ComponentActivity.w;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                if (lifecycle$Event == Lifecycle$Event.ON_CREATE) {
                    OnBackInvokedDispatcher onBackInvokedDispatcherI = ji1.i(componentActivity);
                    bVar.getClass();
                    bVar.e = onBackInvokedDispatcherI;
                    bVar.e(bVar.g);
                }
                break;
            case 1:
                rr5 rr5Var = (rr5) obj2;
                xh5 xh5Var = (xh5) obj;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                if (ds5Var.getLifecycle().b() == Lifecycle$State.DESTROYED) {
                    xh5Var.h(null);
                    rr5Var.a();
                    break;
                } else {
                    int iCompareTo = ds5Var.getLifecycle().b().compareTo(rr5Var.b);
                    iw2 iw2Var = rr5Var.c;
                    if (iCompareTo < 0) {
                        iw2Var.a = true;
                        break;
                    } else if (iw2Var.a) {
                        if (!iw2Var.b) {
                            iw2Var.a = false;
                            iw2Var.a();
                        } else {
                            j2b.h("Cannot resume a finished dispatcher");
                        }
                        break;
                    }
                }
                break;
            case 2:
                mh6 mh6Var = (mh6) obj2;
                di6 di6Var = (di6) obj;
                mh6Var.getClass();
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    mh6Var.b(di6Var);
                }
                break;
            default:
                j jVar = (j) obj2;
                d.f fVar = (d.f) obj;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                int i4 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.j.a[lifecycle$Event.ordinal()];
                if (i4 == 1) {
                    ((d.e) jVar.b).invoke();
                    break;
                } else if (i4 == 4) {
                    fVar.invoke();
                    break;
                }
                break;
        }
    }
}
