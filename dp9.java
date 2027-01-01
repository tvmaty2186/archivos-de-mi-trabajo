package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dp9 extends lv9 {
    public long c;

    public dp9(long j) {
        this.c = j;
    }

    @Override // defpackage.lv9
    public final void a(lv9 lv9Var) {
        lv9Var.getClass();
        this.c = ((dp9) lv9Var).c;
    }

    @Override // defpackage.lv9
    public final lv9 b() {
        return new dp9(this.c);
    }
}
