package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ch2 extends hya {
    @Override // defpackage.hya
    public final float J(dh2 dh2Var) {
        return dh2Var.o.b * 10000.0f;
    }

    @Override // defpackage.hya
    public final void p0(dh2 dh2Var, float f) {
        dh2Var.o.b = f / 10000.0f;
        dh2Var.invalidateSelf();
    }
}
