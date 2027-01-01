package defpackage;

import android.animation.ObjectAnimator;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.newleaf.app.android.victor.splash.SplashLogoFrameImageView;
import com.newleaf.app.android.victor.splash.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class g92 implements LifecycleEventObserver {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Object c;

    public g92(e92 e92Var, LifecycleEventObserver lifecycleEventObserver) {
        e92Var.getClass();
        this.b = e92Var;
        this.c = lifecycleEventObserver;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                e92 e92Var = (e92) obj2;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                switch (f92.$EnumSwitchMapping$0[lifecycle$Event.ordinal()]) {
                    case 1:
                        e92Var.onCreate(ds5Var);
                        break;
                    case 2:
                        e92Var.onStart(ds5Var);
                        break;
                    case 3:
                        e92Var.onResume(ds5Var);
                        break;
                    case 4:
                        e92Var.onPause(ds5Var);
                        break;
                    case 5:
                        e92Var.onStop(ds5Var);
                        break;
                    case 6:
                        e92Var.onDestroy(ds5Var);
                        break;
                    case 7:
                        zg0.p("ON_ANY must not been send by anybody");
                        break;
                    default:
                        l2c.g();
                        break;
                }
                LifecycleEventObserver lifecycleEventObserver = (LifecycleEventObserver) obj;
                if (lifecycleEventObserver != null) {
                    lifecycleEventObserver.onStateChanged(ds5Var, lifecycle$Event);
                }
                break;
            default:
                SplashLogoFrameImageView splashLogoFrameImageView = (SplashLogoFrameImageView) obj2;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                int i3 = es9.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
                if (i3 == 1 || i3 == 2) {
                    splashLogoFrameImageView.i();
                    break;
                } else if (i3 == 3) {
                    splashLogoFrameImageView.j();
                    break;
                } else if (i3 == 4) {
                    a aVar = (a) obj;
                    ObjectAnimator objectAnimator = aVar.g;
                    if (objectAnimator != null) {
                        objectAnimator.cancel();
                    }
                    aVar.g = null;
                    splashLogoFrameImageView.f(true);
                    ds5Var.getLifecycle().c(this);
                    break;
                }
                break;
        }
    }

    public g92(SplashLogoFrameImageView splashLogoFrameImageView, a aVar) {
        this.b = splashLogoFrameImageView;
        this.c = aVar;
    }
}
