package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class q00 extends lu0 {
    public final /* synthetic */ r00 p;

    public q00(r00 r00Var) {
        this.p = r00Var;
    }

    @Override // defpackage.lu0
    public final Object E(int i2, int i3) {
        r00 r00Var = this.p;
        Object obj = ((List) r00Var.c).get(i2);
        Object obj2 = ((List) r00Var.d).get(i3);
        if (obj != null && obj2 != null) {
            return ((ju1) ((t00) r00Var.f).b.b).w(obj, obj2);
        }
        l2c.o();
        return null;
    }

    @Override // defpackage.lu0
    public final int G() {
        return ((List) this.p.d).size();
    }

    @Override // defpackage.lu0
    public final int H() {
        return ((List) this.p.c).size();
    }

    @Override // defpackage.lu0
    public final boolean f(int i2, int i3) {
        r00 r00Var = this.p;
        Object obj = ((List) r00Var.c).get(i2);
        Object obj2 = ((List) r00Var.d).get(i3);
        if (obj != null && obj2 != null) {
            return ((ju1) ((t00) r00Var.f).b.b).e(obj, obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        l2c.o();
        return false;
    }

    @Override // defpackage.lu0
    public final boolean g(int i2, int i3) {
        r00 r00Var = this.p;
        Object obj = ((List) r00Var.c).get(i2);
        Object obj2 = ((List) r00Var.d).get(i3);
        if (obj == null || obj2 == null) {
            return obj == null && obj2 == null;
        }
        return ((ju1) ((t00) r00Var.f).b.b).f(obj, obj2);
    }
}
