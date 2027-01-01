package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class jl0 {
    public final long a;
    public final long b;
    public final long c;
    public long d;
    public long e;
    public long f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3407h;

    public jl0(long j, long j2, long j3, long j4, long j5, long j6, int i2) {
        switch (i2) {
            case 1:
                this.a = j;
                this.b = j2;
                this.d = 0L;
                this.e = j3;
                this.f = j4;
                this.g = j5;
                this.c = j6;
                this.f3407h = b(j2, 0L, j3, j4, j5, j6);
                break;
            default:
                this.a = j;
                this.b = j2;
                this.d = 0L;
                this.e = j3;
                this.f = j4;
                this.g = j5;
                this.c = j6;
                this.f3407h = a(j2, 0L, j3, j4, j5, j6);
                break;
        }
    }

    public static long a(long j, long j2, long j3, long j4, long j5, long j6) {
        if (j4 + 1 >= j5 || j2 + 1 >= j3) {
            return j4;
        }
        long j7 = (long) ((j - j2) * ((j5 - j4) / (j3 - j2)));
        return jya.i(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
    }

    public static long b(long j, long j2, long j3, long j4, long j5, long j6) {
        if (j4 + 1 >= j5 || j2 + 1 >= j3) {
            return j4;
        }
        long j7 = (long) ((j - j2) * ((j5 - j4) / (j3 - j2)));
        return iya.i(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
    }
}
