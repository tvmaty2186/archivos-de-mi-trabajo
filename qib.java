package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class qib {
    public final int a;
    public final double b;
    public final double c;

    public qib(int i2, double d, double d2) {
        Integer numValueOf = i2 <= 0 ? null : Integer.valueOf(i2);
        this.a = numValueOf != null ? numValueOf.intValue() : 128;
        Double dValueOf = d <= 0.0d ? null : Double.valueOf(d);
        this.b = dValueOf != null ? dValueOf.doubleValue() : 0.12d;
        Double dValueOf2 = d2 > 0.0d ? Double.valueOf(d2) : null;
        this.c = dValueOf2 != null ? dValueOf2.doubleValue() : 1.3d;
    }
}
