package defpackage;

import android.os.Build;
import androidx.work.NetworkType;
import androidx.work.impl.constraints.controllers.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class pz6 extends a {
    public final int b;

    static {
        vy5.e("NetworkMeteredCtrlr");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz6(ho1 ho1Var) {
        super(ho1Var);
        ho1Var.getClass();
        this.b = 7;
    }

    @Override // defpackage.wn1
    public final boolean b(evb evbVar) {
        evbVar.getClass();
        return evbVar.j.f() == NetworkType.METERED;
    }

    @Override // androidx.work.impl.constraints.controllers.a
    public final int d() {
        return this.b;
    }

    @Override // androidx.work.impl.constraints.controllers.a
    public final boolean e(Object obj) {
        o07 o07Var = (o07) obj;
        o07Var.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            return (o07Var.a() && o07Var.b()) ? false : true;
        }
        vy5.c().getClass();
        return !o07Var.a();
    }
}
