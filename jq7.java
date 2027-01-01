package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleDestroyedException;
import androidx.lifecycle.LifecycleEventObserver;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import kotlin.Result;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jq7 implements LifecycleEventObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jq7(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        Object objH;
        int i2 = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.c;
        Object obj4 = this.d;
        switch (i2) {
            case 0:
                oq7 oq7Var = (oq7) obj2;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                int i3 = iq7.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
                if (i3 == 1) {
                    try {
                        oq7.a(oq7Var);
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                    break;
                } else if (i3 == 3) {
                    try {
                        ((EpisodePlayerActivity) obj3).unregisterReceiver((au) obj4);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    try {
                        AppConfig.INSTANCE.getApplication().unregisterActivityLifecycleCallbacks((kq7) obj);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    oq7Var.f3831h = null;
                    oq7Var.g = null;
                    oq7Var.n = null;
                    break;
                }
                break;
            default:
                zz0 zz0Var = (zz0) obj4;
                qr5 qr5Var = (qr5) obj3;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                Lifecycle$Event.Companion.getClass();
                if (lifecycle$Event == nr5.c((Lifecycle$State) obj2)) {
                    qr5Var.c(this);
                    Function0 function0 = (Function0) obj;
                    try {
                        px8 px8Var = Result.Companion;
                        objH = Result.m806constructorimpl(function0.invoke());
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        objH = y02.h(th);
                    }
                    zz0Var.resumeWith(objH);
                } else if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    qr5Var.c(this);
                    px8 px8Var3 = Result.Companion;
                    zz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(new LifecycleDestroyedException())));
                }
                break;
        }
    }
}
