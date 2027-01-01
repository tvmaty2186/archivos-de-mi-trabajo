package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bg7 extends yg7 {
    public static final bg7 c = new bg7(0, 1, 1);

    @Override // defpackage.yg7
    public final void a(pc0 pc0Var, i0 i0Var, on9 on9Var, kfa kfaVar) {
        for (Object obj : (Object[]) pc0Var.e(0)) {
            i0Var.b(obj);
        }
    }

    @Override // defpackage.yg7
    public final String c(int i2) {
        return i2 == 0 ? "nodes" : super.c(i2);
    }
}
