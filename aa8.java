package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class aa8 implements ke6, gi3, lw5, pw5 {
    public static final Map M;
    public static final ox3 N;
    public boolean A;
    public boolean C;
    public boolean D;
    public int E;
    public boolean F;
    public long G;
    public boolean I;
    public int J;
    public boolean K;
    public boolean L;
    public final Uri a;
    public final c22 b;
    public final c23 c;
    public final oya d;
    public final v13 e;
    public final v13 f;
    public final ha8 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e52 f44h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f45i;
    public final long j;
    public final mna l;
    public ie6 q;
    public IcyHeaders r;
    public boolean u;
    public boolean v;
    public boolean w;
    public ve9 x;
    public n99 y;
    public final mna k = new mna("ProgressiveMediaPeriod", 2);
    public final pm1 m = new pm1(1);
    public final r98 n = new r98(this, 0);
    public final r98 o = new r98(this, 1);
    public final Handler p = iya.j(null);
    public y98[] t = new y98[0];
    public v49[] s = new v49[0];
    public long H = C.TIME_UNSET;
    public long z = C.TIME_UNSET;
    public int B = 1;

    static {
        HashMap map = new HashMap();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        M = Collections.unmodifiableMap(map);
        nx3 nx3Var = new nx3();
        nx3Var.a = "icy";
        nx3Var.k = "application/x-icy";
        N = new ox3(nx3Var);
    }

    public aa8(Uri uri, c22 c22Var, mna mnaVar, c23 c23Var, v13 v13Var, oya oyaVar, v13 v13Var2, ha8 ha8Var, e52 e52Var, String str, int i2) {
        this.a = uri;
        this.b = c22Var;
        this.c = c23Var;
        this.f = v13Var;
        this.d = oyaVar;
        this.e = v13Var2;
        this.g = ha8Var;
        this.f44h = e52Var;
        this.f45i = str;
        this.j = i2;
        this.l = mnaVar;
    }

    @Override // defpackage.lw5
    public final dw5 a(u98 u98Var, long j, long j2, IOException iOException, int i2) {
        dw5 dw5Var;
        n99 n99Var;
        gw9 gw9Var = u98Var.b;
        Uri uri = gw9Var.c;
        fw5 fw5Var = new fw5(gw9Var.d);
        int i3 = iya.a;
        this.d.getClass();
        long jMin = ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader$UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) ? -9223372036854775807L : Math.min((i2 - 1) * 1000, 5000);
        if (jMin == C.TIME_UNSET) {
            dw5Var = mna.g;
        } else {
            int iG = g();
            int i4 = iG > this.J ? 1 : 0;
            if (this.F || !((n99Var = this.y) == null || n99Var.getDurationUs() == C.TIME_UNSET)) {
                this.J = iG;
            } else if (!this.v || q()) {
                this.D = this.v;
                this.G = 0L;
                this.J = 0;
                for (v49 v49Var : this.s) {
                    v49Var.l(false);
                }
                u98Var.f.b = 0L;
                u98Var.f4274i = 0L;
                u98Var.f4273h = true;
                u98Var.l = false;
            } else {
                this.I = true;
                dw5Var = mna.f;
            }
            dw5Var = new dw5(i4, jMin, false);
        }
        int i5 = dw5Var.a;
        boolean z = i5 == 0 || i5 == 1;
        long j3 = u98Var.f4274i;
        long j4 = this.z;
        v13 v13Var = this.e;
        v13Var.e(fw5Var, new yd6(-1, null, v13Var.a(j3), v13Var.a(j4)), iOException, !z);
        return dw5Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    @Override // defpackage.ke6
    public final void b(long j) {
        long jE;
        long j2;
        int i2;
        f();
        if (k()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.x.d;
        int length = this.s.length;
        int i3 = 0;
        while (i3 < length) {
            v49 v49Var = this.s[i3];
            boolean z = zArr[i3];
            q49 q49Var = v49Var.a;
            synchronized (v49Var) {
                try {
                    int i4 = v49Var.p;
                    jE = -1;
                    if (i4 != 0) {
                        long[] jArr = v49Var.n;
                        int i5 = v49Var.r;
                        if (j < jArr[i5]) {
                            j2 = j;
                        } else {
                            j2 = j;
                            int iG = v49Var.g(i5, (!z || (i2 = v49Var.s) == i4) ? i4 : i2 + 1, j2, false);
                            if (iG != -1) {
                                jE = v49Var.e(iG);
                            }
                        }
                    } else {
                        j2 = j;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            q49Var.b(jE);
            i3++;
            j = j2;
        }
    }

    @Override // defpackage.lw5
    public final void c(u98 u98Var, long j, long j2) {
        n99 n99Var;
        if (this.z == C.TIME_UNSET && (n99Var = this.y) != null) {
            boolean zIsSeekable = n99Var.isSeekable();
            long jI = i(true);
            long j3 = jI == Long.MIN_VALUE ? 0L : jI + 10000;
            this.z = j3;
            this.g.s(j3, zIsSeekable, this.A);
        }
        gw9 gw9Var = u98Var.b;
        Uri uri = gw9Var.c;
        fw5 fw5Var = new fw5(gw9Var.d);
        this.d.getClass();
        long j4 = u98Var.f4274i;
        long j5 = this.z;
        v13 v13Var = this.e;
        v13Var.d(fw5Var, new yd6(-1, null, v13Var.a(j4), v13Var.a(j5)));
        this.K = true;
        ie6 ie6Var = this.q;
        ie6Var.getClass();
        ie6Var.c(this);
    }

    @Override // defpackage.qb9
    public final boolean continueLoading(long j) {
        if (this.K) {
            return false;
        }
        mna mnaVar = this.k;
        if (((IOException) mnaVar.d) != null || this.I) {
            return false;
        }
        if (this.v && this.E == 0) {
            return false;
        }
        boolean zC = this.m.c();
        if (mnaVar.A()) {
            return zC;
        }
        p();
        return true;
    }

    @Override // defpackage.ke6
    public final long d(gg3[] gg3VarArr, boolean[] zArr, x49[] x49VarArr, boolean[] zArr2, long j) {
        gg3 gg3Var;
        f();
        ve9 ve9Var = this.x;
        xga xgaVar = (xga) ve9Var.b;
        boolean[] zArr3 = (boolean[]) ve9Var.d;
        int i2 = this.E;
        for (int i3 = 0; i3 < gg3VarArr.length; i3++) {
            x49 x49Var = x49VarArr[i3];
            if (x49Var != null && (gg3VarArr[i3] == null || !zArr[i3])) {
                int i4 = ((w98) x49Var).a;
                jna.h(zArr3[i4]);
                this.E--;
                zArr3[i4] = false;
                x49VarArr[i3] = null;
            }
        }
        boolean z = !this.C ? j == 0 : i2 != 0;
        for (int i5 = 0; i5 < gg3VarArr.length; i5++) {
            if (x49VarArr[i5] == null && (gg3Var = gg3VarArr[i5]) != null) {
                jna.h(gg3Var.length() == 1);
                jna.h(gg3Var.getIndexInTrackGroup(0) == 0);
                int iIndexOf = xgaVar.b.indexOf(gg3Var.getTrackGroup());
                if (iIndexOf < 0) {
                    iIndexOf = -1;
                }
                jna.h(!zArr3[iIndexOf]);
                this.E++;
                zArr3[iIndexOf] = true;
                x49VarArr[i5] = new w98(this, iIndexOf);
                zArr2[i5] = true;
                if (!z) {
                    v49 v49Var = this.s[iIndexOf];
                    z = (v49Var.m(j, true) || v49Var.q + v49Var.s == 0) ? false : true;
                }
            }
        }
        if (this.E == 0) {
            this.I = false;
            this.D = false;
            mna mnaVar = this.k;
            boolean zA = mnaVar.A();
            v49[] v49VarArr = this.s;
            if (zA) {
                for (v49 v49Var2 : v49VarArr) {
                    v49Var2.f();
                }
                mw5 mw5Var = (mw5) mnaVar.b;
                jna.i(mw5Var);
                mw5Var.a(false);
            } else {
                for (v49 v49Var3 : v49VarArr) {
                    v49Var3.l(false);
                }
            }
        } else if (z) {
            j = seekToUs(j);
            for (int i6 = 0; i6 < x49VarArr.length; i6++) {
                if (x49VarArr[i6] != null) {
                    zArr2[i6] = true;
                }
            }
        }
        this.C = true;
        return j;
    }

    @Override // defpackage.lw5
    public final void e(u98 u98Var, long j, long j2, boolean z) {
        gw9 gw9Var = u98Var.b;
        Uri uri = gw9Var.c;
        fw5 fw5Var = new fw5(gw9Var.d);
        this.d.getClass();
        long j3 = u98Var.f4274i;
        long j4 = this.z;
        v13 v13Var = this.e;
        v13Var.c(fw5Var, new yd6(-1, null, v13Var.a(j3), v13Var.a(j4)));
        if (z) {
            return;
        }
        for (v49 v49Var : this.s) {
            v49Var.l(false);
        }
        if (this.E > 0) {
            ie6 ie6Var = this.q;
            ie6Var.getClass();
            ie6Var.c(this);
        }
    }

    @Override // defpackage.gi3
    public final void endTracks() {
        this.u = true;
        this.p.post(this.n);
    }

    public final void f() {
        jna.h(this.v);
        this.x.getClass();
        this.y.getClass();
    }

    public final int g() {
        int i2 = 0;
        for (v49 v49Var : this.s) {
            i2 += v49Var.q + v49Var.p;
        }
        return i2;
    }

    @Override // defpackage.qb9
    public final long getBufferedPositionUs() {
        long jI;
        boolean z;
        long j;
        f();
        if (this.K || this.E == 0) {
            return Long.MIN_VALUE;
        }
        if (k()) {
            return this.H;
        }
        if (this.w) {
            int length = this.s.length;
            jI = Long.MAX_VALUE;
            for (int i2 = 0; i2 < length; i2++) {
                ve9 ve9Var = this.x;
                if (((boolean[]) ve9Var.c)[i2] && ((boolean[]) ve9Var.d)[i2]) {
                    v49 v49Var = this.s[i2];
                    synchronized (v49Var) {
                        z = v49Var.w;
                    }
                    if (z) {
                        continue;
                    } else {
                        v49 v49Var2 = this.s[i2];
                        synchronized (v49Var2) {
                            j = v49Var2.v;
                        }
                        jI = Math.min(jI, j);
                    }
                }
            }
        } else {
            jI = Long.MAX_VALUE;
        }
        if (jI == Long.MAX_VALUE) {
            jI = i(false);
        }
        return jI == Long.MIN_VALUE ? this.G : jI;
    }

    @Override // defpackage.qb9
    public final long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // defpackage.ke6
    public final xga getTrackGroups() {
        f();
        return (xga) this.x.b;
    }

    @Override // defpackage.gi3
    public final void h(n99 n99Var) {
        this.p.post(new fr7(11, this, n99Var));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x001c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final long i(boolean z) {
        v49 v49Var;
        long jMax = Long.MIN_VALUE;
        for (int i2 = 0; i2 < this.s.length; i2++) {
            if (z) {
                v49Var = this.s[i2];
                synchronized (v49Var) {
                    jMax = Math.max(jMax, v49Var.v);
                }
            } else {
                ve9 ve9Var = this.x;
                ve9Var.getClass();
                if (((boolean[]) ve9Var.d)[i2]) {
                    v49Var = this.s[i2];
                    synchronized (v49Var) {
                    }
                    jMax = Math.max(jMax, v49Var.v);
                } else {
                    continue;
                }
            }
        }
        return jMax;
    }

    @Override // defpackage.qb9
    public final boolean isLoading() {
        boolean z;
        if (!this.k.A()) {
            return false;
        }
        pm1 pm1Var = this.m;
        synchronized (pm1Var) {
            z = pm1Var.b;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[RETURN] */
    @Override // defpackage.ke6
    public final long j(long j, p99 p99Var) {
        f();
        if (!this.y.isSeekable()) {
            return 0L;
        }
        l99 seekPoints = this.y.getSeekPoints(j);
        long j2 = seekPoints.a.a;
        long j3 = seekPoints.b.a;
        long j4 = p99Var.b;
        long j5 = p99Var.a;
        if (j5 == 0 && j4 == 0) {
            return j;
        }
        int i2 = iya.a;
        long j6 = j - j5;
        if (((j5 ^ j) & (j ^ j6)) < 0) {
            j6 = Long.MIN_VALUE;
        }
        long j7 = j + j4;
        if (((j4 ^ j7) & (j ^ j7)) < 0) {
            j7 = Long.MAX_VALUE;
        }
        boolean z = false;
        boolean z2 = j6 <= j2 && j2 <= j7;
        if (j6 <= j3 && j3 <= j7) {
            z = true;
        }
        if (z2 && z) {
            if (Math.abs(j2 - j) <= Math.abs(j3 - j)) {
                return j2;
            }
            return j3;
        }
        if (!z2) {
            if (z) {
                return j3;
            }
            return j6;
        }
        return j2;
    }

    public final boolean k() {
        return this.H != C.TIME_UNSET;
    }

    public final void l() {
        ox3 ox3Var;
        if (this.L || this.v || !this.u || this.y == null) {
            return;
        }
        v49[] v49VarArr = this.s;
        int length = v49VarArr.length;
        int i2 = 0;
        while (true) {
            ox3 ox3Var2 = null;
            if (i2 >= length) {
                this.m.b();
                int length2 = this.s.length;
                vga[] vgaVarArr = new vga[length2];
                boolean[] zArr = new boolean[length2];
                for (int i3 = 0; i3 < length2; i3++) {
                    v49 v49Var = this.s[i3];
                    synchronized (v49Var) {
                        ox3Var = v49Var.y ? null : v49Var.z;
                    }
                    ox3Var.getClass();
                    String str = ox3Var.l;
                    boolean zG = qk6.g(str);
                    boolean z = zG || qk6.i(str);
                    zArr[i3] = z;
                    this.w = z | this.w;
                    IcyHeaders icyHeaders = this.r;
                    if (icyHeaders != null) {
                        if (zG || this.t[i3].b) {
                            Metadata metadata = ox3Var.j;
                            Metadata metadata2 = metadata == null ? new Metadata(icyHeaders) : metadata.copyWithAppendedEntries(icyHeaders);
                            nx3 nx3VarA = ox3Var.a();
                            nx3VarA.f3763i = metadata2;
                            ox3Var = new ox3(nx3VarA);
                        }
                        if (zG && ox3Var.f == -1 && ox3Var.g == -1 && icyHeaders.bitrate != -1) {
                            nx3 nx3VarA2 = ox3Var.a();
                            nx3VarA2.f = icyHeaders.bitrate;
                            ox3Var = new ox3(nx3VarA2);
                        }
                    }
                    int iC = this.c.c(ox3Var);
                    nx3 nx3VarA3 = ox3Var.a();
                    nx3VarA3.D = iC;
                    vgaVarArr[i3] = new vga(Integer.toString(i3), new ox3(nx3VarA3));
                }
                this.x = new ve9(new xga(vgaVarArr), zArr);
                this.v = true;
                ie6 ie6Var = this.q;
                ie6Var.getClass();
                ie6Var.a(this);
                return;
            }
            v49 v49Var2 = v49VarArr[i2];
            synchronized (v49Var2) {
                if (!v49Var2.y) {
                    ox3Var2 = v49Var2.z;
                }
            }
            if (ox3Var2 == null) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void m(int i2) {
        f();
        ve9 ve9Var = this.x;
        boolean[] zArr = (boolean[]) ve9Var.e;
        if (zArr[i2]) {
            return;
        }
        ox3 ox3Var = ((xga) ve9Var.b).a(i2).d[0];
        int iF = qk6.f(ox3Var.l);
        long j = this.G;
        v13 v13Var = this.e;
        v13Var.b(new yd6(iF, ox3Var, v13Var.a(j), C.TIME_UNSET));
        zArr[i2] = true;
    }

    @Override // defpackage.ke6
    public final void maybeThrowPrepareError() throws IOException {
        int iJ = this.d.j(this.B);
        mna mnaVar = this.k;
        IOException iOException = (IOException) mnaVar.d;
        if (iOException != null) {
            throw iOException;
        }
        mw5 mw5Var = (mw5) mnaVar.b;
        if (mw5Var != null) {
            if (iJ == Integer.MIN_VALUE) {
                iJ = mw5Var.b;
            }
            IOException iOException2 = mw5Var.d;
            if (iOException2 != null && mw5Var.e > iJ) {
                throw iOException2;
            }
        }
        if (this.K && !this.v) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    public final void n(int i2) {
        f();
        boolean[] zArr = (boolean[]) this.x.c;
        if (this.I && zArr[i2] && !this.s[i2].i(false)) {
            this.H = 0L;
            this.I = false;
            this.D = true;
            this.G = 0L;
            this.J = 0;
            for (v49 v49Var : this.s) {
                v49Var.l(false);
            }
            ie6 ie6Var = this.q;
            ie6Var.getClass();
            ie6Var.c(this);
        }
    }

    public final v49 o(y98 y98Var) {
        int length = this.s.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (y98Var.equals(this.t[i2])) {
                return this.s[i2];
            }
        }
        c23 c23Var = this.c;
        c23Var.getClass();
        v49 v49Var = new v49(this.f44h, c23Var, this.f);
        v49Var.f = this;
        int i3 = length + 1;
        y98[] y98VarArr = (y98[]) Arrays.copyOf(this.t, i3);
        y98VarArr[length] = y98Var;
        int i4 = iya.a;
        this.t = y98VarArr;
        v49[] v49VarArr = (v49[]) Arrays.copyOf(this.s, i3);
        v49VarArr[length] = v49Var;
        this.s = v49VarArr;
        return v49Var;
    }

    public final void p() {
        u98 u98Var = new u98(this, this.a, this.b, this.l, this, this.m);
        if (this.v) {
            jna.h(k());
            long j = this.z;
            if (j != C.TIME_UNSET && this.H > j) {
                this.K = true;
                this.H = C.TIME_UNSET;
                return;
            }
            n99 n99Var = this.y;
            n99Var.getClass();
            long j2 = n99Var.getSeekPoints(this.H).a.b;
            long j3 = this.H;
            u98Var.f.b = j2;
            u98Var.f4274i = j3;
            u98Var.f4273h = true;
            u98Var.l = false;
            for (v49 v49Var : this.s) {
                v49Var.t = this.H;
            }
            this.H = C.TIME_UNSET;
        }
        this.J = g();
        int iJ = this.d.j(this.B);
        mna mnaVar = this.k;
        mnaVar.getClass();
        Looper looperMyLooper = Looper.myLooper();
        jna.i(looperMyLooper);
        mnaVar.d = null;
        mw5 mw5Var = new mw5(mnaVar, looperMyLooper, u98Var, this, iJ, SystemClock.elapsedRealtime(), 1);
        jna.h(((mw5) mnaVar.b) == null);
        mnaVar.b = mw5Var;
        mw5Var.d = null;
        ((ExecutorService) mnaVar.c).execute(mw5Var);
        Uri uri = u98Var.j.a;
        fw5 fw5Var = new fw5(Collections.EMPTY_MAP);
        long j4 = u98Var.f4274i;
        long j5 = this.z;
        v13 v13Var = this.e;
        v13Var.f(fw5Var, new yd6(-1, null, v13Var.a(j4), v13Var.a(j5)));
    }

    public final boolean q() {
        return this.D || k();
    }

    @Override // defpackage.ke6
    public final void r(ie6 ie6Var, long j) {
        this.q = ie6Var;
        this.m.c();
        p();
    }

    @Override // defpackage.ke6
    public final long readDiscontinuity() {
        if (!this.D) {
            return C.TIME_UNSET;
        }
        if (!this.K && g() <= this.J) {
            return C.TIME_UNSET;
        }
        this.D = false;
        return this.G;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0057 A[LOOP:1: B:25:0x0055->B:26:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073 A[LOOP:2: B:30:0x0071->B:31:0x0073, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0051, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x006a, please report this as an issue */
    @Override // defpackage.ke6
    public final long seekToUs(long j) {
        mna mnaVar;
        int i2;
        int i3;
        f();
        boolean[] zArr = (boolean[]) this.x.c;
        if (!this.y.isSeekable()) {
            j = 0;
        }
        this.D = false;
        this.G = j;
        if (k()) {
            this.H = j;
            return j;
        }
        if (this.B == 7) {
            this.I = false;
            this.H = j;
            this.K = false;
            mnaVar = this.k;
            if (mnaVar.A()) {
                mnaVar.d = null;
                for (v49 v49Var : this.s) {
                    v49Var.l(false);
                }
                break;
                break;
            }
            for (v49 v49Var2 : this.s) {
                v49Var2.f();
            }
            mw5 mw5Var = (mw5) mnaVar.b;
            jna.i(mw5Var);
            mw5Var.a(false);
            return j;
        }
        int length = this.s.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (!this.s[i4].m(j, false) && (zArr[i4] || !this.w)) {
                this.I = false;
                this.H = j;
                this.K = false;
                mnaVar = this.k;
                if (mnaVar.A()) {
                    mnaVar.d = null;
                    while (i2 < r0) {
                        v49Var.l(false);
                    }
                    break;
                }
                while (i3 < r2) {
                    v49Var2.f();
                }
                mw5 mw5Var2 = (mw5) mnaVar.b;
                jna.i(mw5Var2);
                mw5Var2.a(false);
                return j;
            }
        }
        return j;
    }

    @Override // defpackage.gi3
    /* JADX INFO: renamed from: track */
    public final dha mo564track(int i2, int i3) {
        return o(new y98(i2, false));
    }

    @Override // defpackage.qb9
    public final void reevaluateBuffer(long j) {
    }
}
