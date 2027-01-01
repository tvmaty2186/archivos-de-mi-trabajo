package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pn1 implements u99, m99 {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3896i;
    public final int j;
    public final boolean k;
    public final long l;

    public pn1(long j, int i2, int i3, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = i3 == -1 ? 1 : i3;
        this.e = i2;
        this.g = z;
        if (j == -1) {
            this.d = -1L;
            this.f = C.TIME_UNSET;
        } else {
            long j3 = j - j2;
            this.d = j3;
            this.f = (Math.max(0L, j3) * 8000000) / ((long) i2);
        }
        this.f3895h = j2;
        this.f3896i = i2;
        this.j = i3;
        this.k = z;
        this.l = j == -1 ? -1L : j;
    }

    @Override // defpackage.u99
    public final long a() {
        return this.l;
    }

    @Override // defpackage.u99
    public final int f() {
        return this.f3896i;
    }

    @Override // defpackage.m99
    public final long getDurationUs() {
        return this.f;
    }

    @Override // defpackage.m99
    public final k99 getSeekPoints(long j) {
        long j2 = this.d;
        long j3 = this.b;
        if (j2 == -1 && !this.g) {
            q99 q99Var = new q99(0L, j3);
            return new k99(q99Var, q99Var);
        }
        int i2 = this.e;
        long j4 = this.c;
        long jMin = (((((long) i2) * j) / 8000000) / j4) * j4;
        if (j2 != -1) {
            jMin = Math.min(jMin, j2 - j4);
        }
        long jMax = Math.max(jMin, 0L) + j3;
        long jMax2 = (Math.max(0L, jMax - j3) * 8000000) / ((long) i2);
        q99 q99Var2 = new q99(jMax2, jMax);
        if (j2 != -1 && jMax2 < j) {
            long j5 = jMax + j4;
            if (j5 < this.a) {
                return new k99(q99Var2, new q99((Math.max(0L, j5 - j3) * 8000000) / ((long) i2), j5));
            }
        }
        return new k99(q99Var2, q99Var2);
    }

    @Override // defpackage.u99
    public final long getTimeUs(long j) {
        return (Math.max(0L, j - this.b) * 8000000) / ((long) this.e);
    }

    @Override // defpackage.m99
    public final boolean isSeekable() {
        return this.d != -1 || this.g;
    }
}
