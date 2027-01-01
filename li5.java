package defpackage;

import kotlinx.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class li5 extends fi5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f3565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mi5 f3566i;
    public final d61 j;
    public final Object k;

    public li5(d dVar, mi5 mi5Var, d61 d61Var, Object obj) {
        this.f3565h = dVar;
        this.f3566i = mi5Var;
        this.j = d61Var;
        this.k = obj;
    }

    @Override // defpackage.fi5
    public final boolean p() {
        return false;
    }

    @Override // defpackage.fi5
    public final void q(Throwable th) {
        d61 d61Var = this.j;
        d61 d61VarJ0 = d.j0(d61Var);
        d dVar = this.f3565h;
        mi5 mi5Var = this.f3566i;
        Object obj = this.k;
        if (d61VarJ0 == null || !dVar.w0(mi5Var, d61VarJ0, obj)) {
            mi5Var.a.c(new fu5(2), 2);
            d61 d61VarJ1 = d.j0(d61Var);
            if (d61VarJ1 == null || !dVar.w0(mi5Var, d61VarJ1, obj)) {
                dVar.y(dVar.L(mi5Var, obj));
            }
        }
    }
}
