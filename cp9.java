package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cp9 extends lv9 {
    public int c;

    public cp9(int i2) {
        this.c = i2;
    }

    @Override // defpackage.lv9
    public final void a(lv9 lv9Var) {
        lv9Var.getClass();
        this.c = ((cp9) lv9Var).c;
    }

    @Override // defpackage.lv9
    public final lv9 b() {
        return new cp9(this.c);
    }
}
