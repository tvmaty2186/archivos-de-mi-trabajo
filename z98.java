package defpackage;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.datasource.DataSourceException;
import io.bidmachine.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import io.bidmachine.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class z98 implements je6, fi3, kw5, ow5, t49 {
    public static final Map Q;
    public static final b R;
    public ve9 A;
    public m99 B;
    public long C;
    public boolean D;
    public int E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean J;
    public long K;
    public long L;
    public boolean M;
    public int N;
    public boolean O;
    public boolean P;
    public final Uri a;
    public final b22 b;
    public final b23 c;
    public final mf9 d;
    public final u13 e;
    public final u13 f;
    public final ga8 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e52 f4710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4711i;
    public final long j;
    public final b k;
    public final long l;
    public final mna m;
    public final mna n;
    public final pm1 o;
    public final q98 p;
    public final q98 q;
    public final Handler r;
    public he6 s;
    public lr4 t;
    public u49[] u;
    public x98[] v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    static {
        HashMap map = new HashMap();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        Q = Collections.unmodifiableMap(map);
        mx3 mx3Var = new mx3();
        mx3Var.a = "icy";
        mx3Var.m = rk6.p("application/x-icy");
        R = new b(mx3Var);
    }

    public z98(Uri uri, b22 b22Var, mna mnaVar, b23 b23Var, u13 u13Var, mf9 mf9Var, u13 u13Var2, ga8 ga8Var, e52 e52Var, String str, int i2, b bVar, long j, pr8 pr8Var) {
        this.a = uri;
        this.b = b22Var;
        this.c = b23Var;
        this.f = u13Var;
        this.d = mf9Var;
        this.e = u13Var2;
        this.g = ga8Var;
        this.f4710h = e52Var;
        this.f4711i = str;
        this.j = i2;
        this.k = bVar;
        this.m = pr8Var != null ? new mna(pr8Var, 3) : new mna("ProgressiveMediaPeriod", 3);
        this.n = mnaVar;
        this.l = j;
        this.o = new pm1(0);
        this.p = new q98(this, 0);
        this.q = new q98(this, 1);
        this.r = jya.o(null);
        this.v = new x98[0];
        this.u = new u49[0];
        this.L = C.TIME_UNSET;
        this.E = 1;
    }

    @Override // defpackage.t49
    public final void a() {
        this.r.post(this.p);
    }

    @Override // defpackage.je6
    public final void b(long j) throws Throwable {
        if (this.z) {
            return;
        }
        e();
        if (n()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.A.d;
        int length = this.u.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.u[i2].g(j, zArr[i2]);
        }
    }

    @Override // defpackage.je6
    public final long c(long j, o99 o99Var) {
        e();
        if (!this.B.isSeekable()) {
            return 0L;
        }
        k99 seekPoints = this.B.getSeekPoints(j);
        return o99Var.a(j, seekPoints.a.a, seekPoints.b.a);
    }

    @Override // defpackage.je6
    public final long d(fg3[] fg3VarArr, boolean[] zArr, w49[] w49VarArr, boolean[] zArr2, long j) {
        fg3 fg3Var;
        e();
        ve9 ve9Var = this.A;
        wga wgaVar = (wga) ve9Var.b;
        boolean[] zArr3 = (boolean[]) ve9Var.d;
        int i2 = this.I;
        int i3 = 0;
        for (int i4 = 0; i4 < fg3VarArr.length; i4++) {
            w49 w49Var = w49VarArr[i4];
            if (w49Var != null && (fg3VarArr[i4] == null || !zArr[i4])) {
                int i5 = ((v98) w49Var).a;
                bxb.m(zArr3[i5]);
                this.I--;
                zArr3[i5] = false;
                w49VarArr[i4] = null;
            }
        }
        boolean z = !this.F ? j == 0 || this.z : i2 != 0;
        for (int i6 = 0; i6 < fg3VarArr.length; i6++) {
            if (w49VarArr[i6] == null && (fg3Var = fg3VarArr[i6]) != null) {
                bxb.m(fg3Var.length() == 1);
                bxb.m(fg3Var.getIndexInTrackGroup(0) == 0);
                int iB = wgaVar.b(fg3Var.getTrackGroup());
                bxb.m(!zArr3[iB]);
                this.I++;
                zArr3[iB] = true;
                this.H = fg3Var.getSelectedFormat().t | this.H;
                w49VarArr[i6] = new v98(this, iB);
                zArr2[i6] = true;
                if (!z) {
                    u49 u49Var = this.u[iB];
                    z = (u49Var.p() == 0 || u49Var.B(j, true)) ? false : true;
                }
            }
        }
        if (this.I == 0) {
            this.M = false;
            this.G = false;
            this.H = false;
            mna mnaVar = this.m;
            if (mnaVar.A()) {
                u49[] u49VarArr = this.u;
                int length = u49VarArr.length;
                while (i3 < length) {
                    u49VarArr[i3].h();
                    i3++;
                }
                mnaVar.n();
            } else {
                this.O = false;
                for (u49 u49Var2 : this.u) {
                    u49Var2.z(false);
                }
            }
        } else if (z) {
            j = seekToUs(j);
            while (i3 < w49VarArr.length) {
                if (w49VarArr[i3] != null) {
                    zArr2[i3] = true;
                }
                i3++;
            }
        }
        this.F = true;
        return j;
    }

    public final void e() {
        bxb.m(this.x);
        this.A.getClass();
        this.B.getClass();
    }

    @Override // defpackage.fi3
    public final void endTracks() {
        this.w = true;
        this.r.post(this.p);
    }

    @Override // defpackage.fi3
    public final void f(m99 m99Var) {
        this.r.post(new fr7(10, this, m99Var));
    }

    @Override // defpackage.je6
    public final void g(he6 he6Var, long j) {
        this.s = he6Var;
        b bVar = this.k;
        if (bVar == null) {
            this.o.c();
            t();
        } else {
            track(0, 3).d(bVar);
            s(new cx4(new long[]{0}, new long[]{0}, C.TIME_UNSET));
            endTracks();
            this.L = j;
        }
    }

    @Override // defpackage.pb9
    public final long getBufferedPositionUs() {
        long jK;
        boolean z;
        e();
        if (this.O || this.I == 0) {
            return Long.MIN_VALUE;
        }
        if (n()) {
            return this.L;
        }
        if (this.y) {
            int length = this.u.length;
            jK = Long.MAX_VALUE;
            for (int i2 = 0; i2 < length; i2++) {
                ve9 ve9Var = this.A;
                if (((boolean[]) ve9Var.c)[i2] && ((boolean[]) ve9Var.d)[i2]) {
                    u49 u49Var = this.u[i2];
                    synchronized (u49Var) {
                        z = u49Var.w;
                    }
                    if (!z) {
                        jK = Math.min(jK, this.u[i2].n());
                    }
                }
            }
        } else {
            jK = Long.MAX_VALUE;
        }
        if (jK == Long.MAX_VALUE) {
            jK = k(false);
        }
        return jK == Long.MIN_VALUE ? this.K : jK;
    }

    @Override // defpackage.pb9
    public final long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // defpackage.je6
    public final wga getTrackGroups() {
        e();
        return (wga) this.A.b;
    }

    @Override // defpackage.kw5
    public final void h(nw5 nw5Var, long j, long j2, boolean z) {
        t98 t98Var = (t98) nw5Var;
        fw9 fw9Var = t98Var.b;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        this.d.getClass();
        this.e.c(ew5Var, 1, -1, null, 0, null, t98Var.f4186i, this.C);
        if (z) {
            return;
        }
        for (u49 u49Var : this.u) {
            u49Var.z(false);
        }
        if (this.I > 0) {
            he6 he6Var = this.s;
            he6Var.getClass();
            he6Var.h(this);
        }
    }

    @Override // defpackage.pb9
    public final boolean i(zw5 zw5Var) {
        if (this.O) {
            return false;
        }
        mna mnaVar = this.m;
        if (mnaVar.w() || this.M) {
            return false;
        }
        if ((this.x || this.k != null) && this.I == 0) {
            return false;
        }
        boolean zC = this.o.c();
        if (mnaVar.A()) {
            return zC;
        }
        t();
        return true;
    }

    @Override // defpackage.pb9
    public final boolean isLoading() {
        boolean z;
        if (!this.m.A()) {
            return false;
        }
        pm1 pm1Var = this.o;
        synchronized (pm1Var) {
            z = pm1Var.b;
        }
        return z;
    }

    public final int j() {
        int i2 = 0;
        for (u49 u49Var : this.u) {
            i2 += u49Var.q + u49Var.p;
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final long k(boolean z) {
        long jMax = Long.MIN_VALUE;
        for (int i2 = 0; i2 < this.u.length; i2++) {
            if (z) {
                jMax = Math.max(jMax, this.u[i2].n());
            } else {
                ve9 ve9Var = this.A;
                ve9Var.getClass();
                if (((boolean[]) ve9Var.d)[i2]) {
                    jMax = Math.max(jMax, this.u[i2].n());
                }
            }
        }
        return jMax;
    }

    @Override // defpackage.kw5
    public final void l(nw5 nw5Var, long j, long j2, int i2) {
        ew5 ew5Var;
        t98 t98Var = (t98) nw5Var;
        fw9 fw9Var = t98Var.b;
        if (i2 == 0) {
            ew5Var = new ew5(t98Var.j);
        } else {
            Uri uri = fw9Var.c;
            ew5Var = new ew5(j2, fw9Var.d);
        }
        this.e.g(ew5Var, 1, -1, null, 0, null, t98Var.f4186i, this.C, i2);
    }

    @Override // defpackage.kw5
    public final dw5 m(nw5 nw5Var, long j, long j2, IOException iOException, int i2) {
        dw5 dw5Var;
        m99 m99Var;
        t98 t98Var = (t98) nw5Var;
        fw9 fw9Var = t98Var.b;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        int i3 = jya.a;
        this.d.getClass();
        long jMin = ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader$UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) ? -9223372036854775807L : Math.min((i2 - 1) * 1000, 5000);
        if (jMin == C.TIME_UNSET) {
            dw5Var = mna.j;
        } else {
            int iJ = j();
            int i4 = iJ > this.N ? 1 : 0;
            if (this.J || !((m99Var = this.B) == null || m99Var.getDurationUs() == C.TIME_UNSET)) {
                this.N = iJ;
            } else if (!this.x || v()) {
                this.G = this.x;
                this.K = 0L;
                this.N = 0;
                for (u49 u49Var : this.u) {
                    u49Var.z(false);
                }
                t98Var.f.b = 0L;
                t98Var.f4186i = 0L;
                t98Var.f4185h = true;
                t98Var.l = false;
            } else {
                this.M = true;
                dw5Var = mna.f3660i;
            }
            dw5Var = new dw5(i4, jMin, false);
        }
        dw5 dw5Var2 = dw5Var;
        this.e.e(ew5Var, 1, -1, null, 0, null, t98Var.f4186i, this.C, iOException, !dw5Var2.a());
        return dw5Var2;
    }

    @Override // defpackage.je6
    public final void maybeThrowPrepareError() throws IOException {
        int iF = this.d.f(this.E);
        mna mnaVar = this.m;
        IOException iOException = (IOException) mnaVar.d;
        if (iOException != null) {
            throw iOException;
        }
        mw5 mw5Var = (mw5) mnaVar.b;
        if (mw5Var != null) {
            if (iF == Integer.MIN_VALUE) {
                iF = mw5Var.b;
            }
            IOException iOException2 = mw5Var.d;
            if (iOException2 != null && mw5Var.e > iF) {
                throw iOException2;
            }
        }
        if (this.O && !this.x) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    public final boolean n() {
        return this.L != C.TIME_UNSET;
    }

    public final void o() {
        long j = this.l;
        if (this.P || this.x || !this.w || this.B == null) {
            return;
        }
        for (u49 u49Var : this.u) {
            if (u49Var.s() == null) {
                return;
            }
        }
        pm1 pm1Var = this.o;
        synchronized (pm1Var) {
            pm1Var.b = false;
        }
        int length = this.u.length;
        uga[] ugaVarArr = new uga[length];
        boolean[] zArr = new boolean[length];
        for (int i2 = 0; i2 < length; i2++) {
            b bVarS = this.u[i2].s();
            bVarS.getClass();
            String str = bVarS.n;
            boolean zK = rk6.k(str);
            boolean z = zK || rk6.o(str);
            zArr[i2] = z;
            this.y = z | this.y;
            this.z = j != C.TIME_UNSET && length == 1 && rk6.m(str);
            lr4 lr4Var = this.t;
            if (lr4Var != null) {
                int i3 = lr4Var.a;
                if (zK || this.v[i2].b) {
                    uj6 uj6Var = bVarS.l;
                    uj6 uj6Var2 = uj6Var == null ? new uj6(lr4Var) : uj6Var.a(lr4Var);
                    mx3 mx3VarA = bVarS.a();
                    mx3VarA.k = uj6Var2;
                    bVarS = new b(mx3VarA);
                }
                if (zK && bVarS.f3204h == -1 && bVarS.f3205i == -1 && i3 != -1) {
                    mx3 mx3VarA2 = bVarS.a();
                    mx3VarA2.f3678h = i3;
                    bVarS = new b(mx3VarA2);
                }
            }
            int iC = this.c.c(bVarS);
            mx3 mx3VarA3 = bVarS.a();
            mx3VarA3.L = iC;
            b bVar = new b(mx3VarA3);
            ugaVarArr[i2] = new uga(Integer.toString(i2), bVar);
            this.H = bVar.t | this.H;
        }
        this.A = new ve9(new wga(ugaVarArr), zArr);
        if (this.z && this.C == C.TIME_UNSET) {
            this.C = j;
            this.B = new s98(this, this.B);
        }
        this.g.u(this.C, this.B, this.D);
        this.x = true;
        he6 he6Var = this.s;
        he6Var.getClass();
        he6Var.l(this);
    }

    @Override // defpackage.ow5
    public final void onLoaderReleased() {
        for (u49 u49Var : this.u) {
            u49Var.z(true);
            ab6 ab6Var = u49Var.f4260h;
            if (ab6Var != null) {
                ab6Var.O(u49Var.e);
                u49Var.f4260h = null;
                u49Var.g = null;
            }
        }
        mna mnaVar = this.n;
        bi3 bi3Var = (bi3) mnaVar.b;
        if (bi3Var != null) {
            bi3Var.release();
            mnaVar.b = null;
        }
        mnaVar.d = null;
    }

    public final void p(int i2) {
        e();
        ve9 ve9Var = this.A;
        boolean[] zArr = (boolean[]) ve9Var.e;
        if (zArr[i2]) {
            return;
        }
        b bVar = ((wga) ve9Var.b).a(i2).d[0];
        this.e.b(rk6.i(bVar.n), bVar, 0, null, this.K);
        zArr[i2] = true;
    }

    public final void q(int i2) {
        e();
        if (this.M) {
            if ((!this.y || ((boolean[]) this.A.c)[i2]) && !this.u[i2].t(false)) {
                this.L = 0L;
                this.M = false;
                this.G = true;
                this.K = 0L;
                this.N = 0;
                for (u49 u49Var : this.u) {
                    u49Var.z(false);
                }
                he6 he6Var = this.s;
                he6Var.getClass();
                he6Var.h(this);
            }
        }
    }

    public final cha r(x98 x98Var) {
        int length = this.u.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (x98Var.equals(this.v[i2])) {
                return this.u[i2];
            }
        }
        if (this.w) {
            te6.J0("Extractor added new track (id=" + x98Var.a + ") after finishing tracks.");
            return new yn2();
        }
        b23 b23Var = this.c;
        b23Var.getClass();
        u49 u49Var = new u49(this.f4710h, b23Var, this.f);
        u49Var.f = this;
        int i3 = length + 1;
        x98[] x98VarArr = (x98[]) Arrays.copyOf(this.v, i3);
        x98VarArr[length] = x98Var;
        int i4 = jya.a;
        this.v = x98VarArr;
        u49[] u49VarArr = (u49[]) Arrays.copyOf(this.u, i3);
        u49VarArr[length] = u49Var;
        this.u = u49VarArr;
        return u49Var;
    }

    @Override // defpackage.je6
    public final long readDiscontinuity() {
        if (this.H) {
            this.H = false;
            return this.K;
        }
        if (!this.G) {
            return C.TIME_UNSET;
        }
        if (!this.O && j() <= this.N) {
            return C.TIME_UNSET;
        }
        this.G = false;
        return this.K;
    }

    public final void s(m99 m99Var) {
        this.B = this.t == null ? m99Var : new na0(C.TIME_UNSET);
        this.C = m99Var.getDurationUs();
        boolean z = !this.J && m99Var.getDurationUs() == C.TIME_UNSET;
        this.D = z;
        this.E = z ? 7 : 1;
        if (this.x) {
            this.g.u(this.C, m99Var, z);
        } else {
            o();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f A[LOOP:1: B:40:0x007d->B:41:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0094 A[LOOP:2: B:45:0x0092->B:46:0x0094, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x007a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x008b, please report this as an issue */
    @Override // defpackage.je6
    public final long seekToUs(long j) {
        int i2;
        e();
        boolean[] zArr = (boolean[]) this.A.c;
        if (!this.B.isSeekable()) {
            j = 0;
        }
        this.G = false;
        boolean z = this.K == j;
        this.K = j;
        if (n()) {
            this.L = j;
            return j;
        }
        int i3 = this.E;
        mna mnaVar = this.m;
        if (i3 == 7 || !(this.O || mnaVar.A())) {
            this.M = false;
            this.L = j;
            this.O = false;
            this.H = false;
            if (mnaVar.A()) {
                mnaVar.d = null;
                for (u49 u49Var : this.u) {
                    u49Var.z(false);
                }
                break;
            }
            for (u49 u49Var2 : this.u) {
                u49Var2.h();
            }
            mnaVar.n();
            return j;
        }
        int length = this.u.length;
        for (int i4 = 0; i4 < length; i4++) {
            u49 u49Var3 = this.u[i4];
            if (u49Var3.p() != 0 || !z) {
                if (!(this.z ? u49Var3.A(u49Var3.q) : u49Var3.B(j, false)) && (zArr[i4] || !this.y)) {
                    this.M = false;
                    this.L = j;
                    this.O = false;
                    this.H = false;
                    if (mnaVar.A()) {
                        mnaVar.d = null;
                        while (i2 < r0) {
                            u49Var.z(false);
                        }
                        break;
                        break;
                    }
                    while (i < r0) {
                        u49Var2.h();
                    }
                    mnaVar.n();
                    return j;
                }
            }
        }
        return j;
    }

    public final void t() {
        t98 t98Var = new t98(this, this.a, this.b, this.n, this, this.o);
        if (this.x) {
            bxb.m(n());
            long j = this.C;
            if (j != C.TIME_UNSET && this.L > j) {
                this.O = true;
                this.L = C.TIME_UNSET;
                return;
            }
            m99 m99Var = this.B;
            m99Var.getClass();
            long j2 = m99Var.getSeekPoints(this.L).a.b;
            long j3 = this.L;
            t98Var.f.b = j2;
            t98Var.f4186i = j3;
            t98Var.f4185h = true;
            t98Var.l = false;
            for (u49 u49Var : this.u) {
                u49Var.t = this.L;
            }
            this.L = C.TIME_UNSET;
        }
        this.N = j();
        this.m.Q(t98Var, this, this.d.f(this.E));
    }

    @Override // defpackage.fi3
    public final cha track(int i2, int i3) {
        return r(new x98(i2, false));
    }

    @Override // defpackage.kw5
    public final void u(nw5 nw5Var, long j, long j2) {
        t98 t98Var = (t98) nw5Var;
        if (this.C == C.TIME_UNSET && this.B != null) {
            long jK = k(true);
            long j3 = jK == Long.MIN_VALUE ? 0L : jK + 10000;
            this.C = j3;
            this.g.u(j3, this.B, this.D);
        }
        fw9 fw9Var = t98Var.b;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        this.d.getClass();
        this.e.d(ew5Var, 1, -1, null, 0, null, t98Var.f4186i, this.C);
        this.O = true;
        he6 he6Var = this.s;
        he6Var.getClass();
        he6Var.h(this);
    }

    public final boolean v() {
        return this.G || n();
    }

    @Override // defpackage.pb9
    public final void reevaluateBuffer(long j) {
    }
}
