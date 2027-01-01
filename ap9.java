package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ap9 extends lv9 {
    public double c;

    public ap9(double d) {
        this.c = d;
    }

    @Override // defpackage.lv9
    public final void a(lv9 lv9Var) {
        lv9Var.getClass();
        this.c = ((ap9) lv9Var).c;
    }

    @Override // defpackage.lv9
    public final lv9 b() {
        return new ap9(this.c);
    }
}
