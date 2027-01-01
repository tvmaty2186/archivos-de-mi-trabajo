package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class bd6 {
    public final long a;
    public final double b;

    public bd6(long j, double d) {
        this.a = j;
        this.b = d;
    }

    public final double a(double d) {
        long j = this.a;
        if (j == 0) {
            return 0.0d;
        }
        return this.b * jg8.b(1.0d - (d / j), 0.0d, 1.0d);
    }
}
