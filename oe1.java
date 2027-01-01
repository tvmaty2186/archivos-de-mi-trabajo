package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.newleaf.app.android.victor.manager.c;
import com.newleaf.app.android.victor.manager.p;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class oe1 implements LifecycleEventObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Ref$ObjectRef b;
    public final /* synthetic */ AppCompatActivity c;

    public /* synthetic */ oe1(Ref$ObjectRef ref$ObjectRef, AppCompatActivity appCompatActivity, int i2) {
        this.a = i2;
        this.b = ref$ObjectRef;
        this.c = appCompatActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        int i2 = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        AppCompatActivity appCompatActivity = this.c;
        switch (i2) {
            case 0:
                ds5Var.getClass();
                lifecycle$Event.getClass();
                try {
                    if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                        c cVar = c.a;
                        c.b((xw5) ref$ObjectRef.element);
                        yt9 yt9Var = c.g;
                        if (yt9Var != null) {
                            yt9Var.h(null);
                        }
                        c.g = null;
                        appCompatActivity.getLifecycle().c(this);
                        rv.S("ComebackTimeDiscountManager", "--requestVipLimitTimePopupData  ON_DESTROY --");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    rv.C("ComebackTimeDiscountManager", "--requestVipLimitTimePopupData  Exception=" + e + " --");
                    return;
                }
                break;
            default:
                ds5Var.getClass();
                lifecycle$Event.getClass();
                try {
                    if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                        p pVar = p.a;
                        p.a((xw5) ref$ObjectRef.element, appCompatActivity);
                        yt9 yt9Var2 = p.j;
                        if (yt9Var2 != null) {
                            yt9Var2.h(null);
                        }
                        p.j = null;
                        appCompatActivity.getLifecycle().c(this);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                break;
        }
    }
}
