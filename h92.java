package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class h92 {
    public final /* synthetic */ int a;
    public final long b;
    public final long c;
    public long d = C.TIME_UNSET;
    public long e = C.TIME_UNSET;
    public long g = C.TIME_UNSET;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2921h = C.TIME_UNSET;
    public float k = 0.97f;
    public float j = 1.03f;
    public float l = 1.0f;
    public long m = C.TIME_UNSET;
    public long f = C.TIME_UNSET;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2922i = C.TIME_UNSET;
    public long n = C.TIME_UNSET;
    public long o = C.TIME_UNSET;

    public /* synthetic */ h92(long j, long j2, int i2) {
        this.a = i2;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        long j;
        switch (this.a) {
            case 0:
                long j2 = this.d;
                if (j2 != C.TIME_UNSET) {
                    j = this.e;
                    if (j == C.TIME_UNSET) {
                        long j3 = this.g;
                        if (j3 != C.TIME_UNSET && j2 < j3) {
                            j2 = j3;
                        }
                        j = this.f2921h;
                        if (j == C.TIME_UNSET || j2 <= j) {
                            j = j2;
                        }
                    }
                } else {
                    j = -9223372036854775807L;
                }
                if (this.f != j) {
                    this.f = j;
                    this.f2922i = j;
                    this.n = C.TIME_UNSET;
                    this.o = C.TIME_UNSET;
                    this.m = C.TIME_UNSET;
                    break;
                }
                break;
            default:
                long j4 = this.d;
                if (j4 != C.TIME_UNSET) {
                    long j5 = this.e;
                    if (j5 != C.TIME_UNSET) {
                        j4 = j5;
                    }
                    long j6 = this.g;
                    if (j6 != C.TIME_UNSET && j4 < j6) {
                        j4 = j6;
                    }
                    long j7 = this.f2921h;
                    if (j7 != C.TIME_UNSET && j4 > j7) {
                        j4 = j7;
                    }
                } else {
                    j4 = -9223372036854775807L;
                }
                if (this.f != j4) {
                    this.f = j4;
                    this.f2922i = j4;
                    this.n = C.TIME_UNSET;
                    this.o = C.TIME_UNSET;
                    this.m = C.TIME_UNSET;
                    break;
                }
                break;
        }
    }
}
