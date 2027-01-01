package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bp9 extends lv9 {
    public float c;

    public bp9(float f) {
        this.c = f;
    }

    @Override // defpackage.lv9
    public final void a(lv9 lv9Var) {
        lv9Var.getClass();
        this.c = ((bp9) lv9Var).c;
    }

    @Override // defpackage.lv9
    public final lv9 b() {
        return new bp9(this.c);
    }
}
