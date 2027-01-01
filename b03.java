package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b03 {
    public static final long a = yk7.b(0.0f, 0.0f);
    public static final long b = yk7.b(Float.NaN, Float.NaN);
    public static final /* synthetic */ int c = 0;

    public static final float a(long j) {
        if (j != b) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        j2b.h("DpSize is unspecified");
        return 0.0f;
    }

    public static final float b(long j) {
        if (j != b) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        j2b.h("DpSize is unspecified");
        return 0.0f;
    }

    public static final long c(long j, float f) {
        return yk7.b(b(j) * f, a(j) * f);
    }
}
