package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface iq3 extends eo {
    @Override // defpackage.eo
    default d1b a(ah6 ah6Var) {
        ah6Var.getClass();
        return new ve9(this);
    }

    float b(long j, float f, float f2, float f3);

    long d(float f, float f2, float f3);

    default float e(float f, float f2, float f3) {
        return b(d(f, f2, f3), f, f2, f3);
    }

    float f(long j, float f, float f2, float f3);
}
