package defpackage;

import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.OverwritingInputMerger;
import androidx.work.WorkInfo$State;
import androidx.work.a;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class evb {
    public final String a;
    public WorkInfo$State b;
    public final String c;
    public final String d;
    public a e;
    public final a f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2721i;
    public oo1 j;
    public final int k;
    public BackoffPolicy l;
    public long m;
    public long n;
    public final long o;
    public final long p;
    public boolean q;
    public final OutOfQuotaPolicy r;
    public final int s;
    public final int t;
    public long u;
    public int v;
    public final int w;
    public String x;

    static {
        vy5.e("WorkSpec");
    }

    public /* synthetic */ evb(String str, WorkInfo$State workInfo$State, String str2, String str3, a aVar, a aVar2, long j, long j2, long j3, oo1 oo1Var, int i2, BackoffPolicy backoffPolicy, long j4, long j5, long j6, long j7, boolean z, OutOfQuotaPolicy outOfQuotaPolicy, int i3, long j8, int i4, int i5, String str4, int i6) {
        this(str, (i6 & 2) != 0 ? WorkInfo$State.ENQUEUED : workInfo$State, str2, (i6 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i6 & 16) != 0 ? a.b : aVar, (i6 & 32) != 0 ? a.b : aVar2, (i6 & 64) != 0 ? 0L : j, (i6 & 128) != 0 ? 0L : j2, (i6 & 256) != 0 ? 0L : j3, (i6 & 512) != 0 ? oo1.j : oo1Var, (i6 & 1024) != 0 ? 0 : i2, (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? BackoffPolicy.EXPONENTIAL : backoffPolicy, (i6 & 4096) != 0 ? 30000L : j4, (i6 & 8192) != 0 ? -1L : j5, (i6 & 16384) == 0 ? j6 : 0L, (32768 & i6) != 0 ? -1L : j7, (65536 & i6) != 0 ? false : z, (131072 & i6) != 0 ? OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST : outOfQuotaPolicy, (262144 & i6) != 0 ? 0 : i3, 0, (1048576 & i6) != 0 ? Long.MAX_VALUE : j8, (2097152 & i6) != 0 ? 0 : i4, (4194304 & i6) != 0 ? -256 : i5, (i6 & 8388608) != 0 ? null : str4);
    }

    public static evb b(evb evbVar, String str, WorkInfo$State workInfo$State, String str2, a aVar, int i2, long j, int i3, int i4, long j2, int i5, int i6) {
        String str3 = (i6 & 1) != 0 ? evbVar.a : str;
        WorkInfo$State workInfo$State2 = (i6 & 2) != 0 ? evbVar.b : workInfo$State;
        String str4 = (i6 & 4) != 0 ? evbVar.c : str2;
        String str5 = evbVar.d;
        a aVar2 = (i6 & 16) != 0 ? evbVar.e : aVar;
        a aVar3 = evbVar.f;
        long j3 = evbVar.g;
        long j4 = evbVar.f2720h;
        long j5 = evbVar.f2721i;
        oo1 oo1Var = evbVar.j;
        int i7 = (i6 & 1024) != 0 ? evbVar.k : i2;
        BackoffPolicy backoffPolicy = evbVar.l;
        long j6 = evbVar.m;
        long j7 = (i6 & 8192) != 0 ? evbVar.n : j;
        long j8 = evbVar.o;
        long j9 = evbVar.p;
        boolean z = evbVar.q;
        OutOfQuotaPolicy outOfQuotaPolicy = evbVar.r;
        int i8 = (i6 & 262144) != 0 ? evbVar.s : i3;
        int i9 = (i6 & 524288) != 0 ? evbVar.t : i4;
        long j10 = (i6 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? evbVar.u : j2;
        int i10 = (i6 & 2097152) != 0 ? evbVar.v : i5;
        int i11 = evbVar.w;
        String str6 = evbVar.x;
        evbVar.getClass();
        str3.getClass();
        workInfo$State2.getClass();
        str4.getClass();
        str5.getClass();
        aVar2.getClass();
        aVar3.getClass();
        oo1Var.getClass();
        backoffPolicy.getClass();
        outOfQuotaPolicy.getClass();
        return new evb(str3, workInfo$State2, str4, str5, aVar2, aVar3, j3, j4, j5, oo1Var, i7, backoffPolicy, j6, j7, j8, j9, z, outOfQuotaPolicy, i8, i9, j10, i10, i11, str6);
    }

    public final long a() {
        WorkInfo$State workInfo$State = this.b;
        WorkInfo$State workInfo$State2 = WorkInfo$State.ENQUEUED;
        int i2 = this.k;
        boolean z = workInfo$State == workInfo$State2 && i2 > 0;
        BackoffPolicy backoffPolicy = this.l;
        long j = this.m;
        long j2 = this.n;
        boolean zJ = j();
        long j3 = this.g;
        long j4 = this.f2721i;
        long j5 = this.f2720h;
        long j6 = this.u;
        backoffPolicy.getClass();
        int i3 = this.s;
        if (j6 != Long.MAX_VALUE && zJ) {
            if (i3 != 0) {
                long j7 = j2 + 900000;
                if (j6 < j7) {
                    return j7;
                }
            }
            return j6;
        }
        if (z) {
            long jScalb = backoffPolicy == BackoffPolicy.LINEAR ? j * ((long) i2) : (long) Math.scalb(j, i2 - 1);
            if (jScalb > 18000000) {
                jScalb = 18000000;
            }
            return j2 + jScalb;
        }
        if (zJ) {
            long j8 = i3 == 0 ? j2 + j3 : j2 + j5;
            return (j4 == j5 || i3 != 0) ? j8 : (j5 - j4) + j8;
        }
        if (j2 == -1) {
            return Long.MAX_VALUE;
        }
        return j2 + j3;
    }

    public final int c() {
        return this.t;
    }

    public final long d() {
        return this.u;
    }

    public final int e() {
        return this.v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof evb)) {
            return false;
        }
        evb evbVar = (evb) obj;
        return Intrinsics.b(this.a, evbVar.a) && this.b == evbVar.b && Intrinsics.b(this.c, evbVar.c) && Intrinsics.b(this.d, evbVar.d) && Intrinsics.b(this.e, evbVar.e) && Intrinsics.b(this.f, evbVar.f) && this.g == evbVar.g && this.f2720h == evbVar.f2720h && this.f2721i == evbVar.f2721i && Intrinsics.b(this.j, evbVar.j) && this.k == evbVar.k && this.l == evbVar.l && this.m == evbVar.m && this.n == evbVar.n && this.o == evbVar.o && this.p == evbVar.p && this.q == evbVar.q && this.r == evbVar.r && this.s == evbVar.s && this.t == evbVar.t && this.u == evbVar.u && this.v == evbVar.v && this.w == evbVar.w && Intrinsics.b(this.x, evbVar.x);
    }

    public final int f() {
        return this.s;
    }

    public final int g() {
        return this.w;
    }

    public final String h() {
        return this.x;
    }

    public final int hashCode() {
        int iD = ij6.d(this.w, ij6.d(this.v, y02.c(ij6.d(this.t, ij6.d(this.s, (this.r.hashCode() + qub.a(y02.c(y02.c(y02.c(y02.c((this.l.hashCode() + ij6.d(this.k, (this.j.hashCode() + y02.c(y02.c(y02.c((this.f.hashCode() + ((this.e.hashCode() + y02.d(y02.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d)) * 31)) * 31, 31, this.g), 31, this.f2720h), 31, this.f2721i)) * 31, 31)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q)) * 31, 31), 31), 31, this.u), 31), 31);
        String str = this.x;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final boolean i() {
        return !Intrinsics.b(oo1.j, this.j);
    }

    public final boolean j() {
        return this.f2720h != 0;
    }

    public final String toString() {
        return ij6.i('}', this.a, new StringBuilder("{WorkSpec: "));
    }

    public evb(String str, WorkInfo$State workInfo$State, String str2, String str3, a aVar, a aVar2, long j, long j2, long j3, oo1 oo1Var, int i2, BackoffPolicy backoffPolicy, long j4, long j5, long j6, long j7, boolean z, OutOfQuotaPolicy outOfQuotaPolicy, int i3, int i4, long j8, int i5, int i6, String str4) {
        str.getClass();
        workInfo$State.getClass();
        str2.getClass();
        str3.getClass();
        aVar.getClass();
        aVar2.getClass();
        oo1Var.getClass();
        backoffPolicy.getClass();
        outOfQuotaPolicy.getClass();
        this.a = str;
        this.b = workInfo$State;
        this.c = str2;
        this.d = str3;
        this.e = aVar;
        this.f = aVar2;
        this.g = j;
        this.f2720h = j2;
        this.f2721i = j3;
        this.j = oo1Var;
        this.k = i2;
        this.l = backoffPolicy;
        this.m = j4;
        this.n = j5;
        this.o = j6;
        this.p = j7;
        this.q = z;
        this.r = outOfQuotaPolicy;
        this.s = i3;
        this.t = i4;
        this.u = j8;
        this.v = i5;
        this.w = i6;
        this.x = str4;
    }
}
