package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vg0 extends zu8 {
    public final qr5 a;
    public final xh5 b;

    public vg0(qr5 qr5Var, xh5 xh5Var) {
        this.a = qr5Var;
        this.b = xh5Var;
    }

    @Override // defpackage.zu8
    public final void b() {
        this.a.c(this);
    }

    @Override // defpackage.zu8
    public final void c() {
        this.a.a(this);
    }

    @Override // defpackage.e92
    public final void onDestroy(ds5 ds5Var) {
        this.b.h(null);
    }
}
