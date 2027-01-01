package defpackage;

import android.net.Uri;
import android.os.Looper;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class bk4 extends af0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j82 f360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h9c f361i;
    public final k05 j;
    public final b23 k;
    public final mf9 l;
    public final boolean m;
    public final int n;
    public final m82 o;
    public final long p;
    public ld6 q;
    public m62 r;
    public ud6 s;

    static {
        wd6.a("media3.exoplayer.hls");
    }

    public bk4(ud6 ud6Var, h9c h9cVar, j82 j82Var, k05 k05Var, b23 b23Var, mf9 mf9Var, m82 m82Var, long j, boolean z, int i2) {
        this.s = ud6Var;
        this.q = ud6Var.c;
        this.f361i = h9cVar;
        this.f360h = j82Var;
        this.j = k05Var;
        this.k = b23Var;
        this.l = mf9Var;
        this.o = m82Var;
        this.p = j;
        this.m = z;
        this.n = i2;
    }

    public static vj4 t(long j, List list) {
        vj4 vj4Var = null;
        for (int i2 = 0; i2 < list.size(); i2++) {
            vj4 vj4Var2 = (vj4) list.get(i2);
            long j2 = vj4Var2.e;
            if (j2 > j || !vj4Var2.l) {
                if (j2 > j) {
                    break;
                }
            } else {
                vj4Var = vj4Var2;
            }
        }
        return vj4Var;
    }

    @Override // defpackage.af0
    public final je6 b(xe6 xe6Var, e52 e52Var, long j) {
        u13 u13VarA = a(xe6Var);
        u13 u13Var = new u13(this.d.c, 0, xe6Var);
        m62 m62Var = this.r;
        zx7 zx7Var = this.g;
        bxb.n(zx7Var);
        return new sj4(this.f360h, this.o, this.f361i, m62Var, this.k, u13Var, this.l, u13VarA, e52Var, this.j, this.m, this.n, zx7Var);
    }

    @Override // defpackage.af0
    public final synchronized ud6 h() {
        return this.s;
    }

    @Override // defpackage.af0
    public final void j() throws IOException {
        m82 m82Var = this.o;
        mna mnaVar = m82Var.g;
        if (mnaVar != null) {
            mnaVar.maybeThrowError();
        }
        Uri uri = m82Var.k;
        if (uri != null) {
            l82 l82Var = (l82) m82Var.d.get(uri);
            l82Var.b.maybeThrowError();
            IOException iOException = l82Var.j;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // defpackage.af0
    public final void l(m62 m62Var) {
        this.r = m62Var;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        zx7 zx7Var = this.g;
        bxb.n(zx7Var);
        b23 b23Var = this.k;
        b23Var.b(looperMyLooper, zx7Var);
        b23Var.prepare();
        u13 u13VarA = a(null);
        nd6 nd6Var = h().b;
        nd6Var.getClass();
        Uri uri = nd6Var.a;
        m82 m82Var = this.o;
        m82Var.getClass();
        m82Var.f3622h = jya.o(null);
        m82Var.f = u13VarA;
        m82Var.f3623i = this;
        Map map = Collections.EMPTY_MAP;
        bxb.o(uri, "The uri must be set.");
        ll7 ll7Var = new ll7(((z12) m82Var.a.b).createDataSource(), new e22(uri, 1, null, map, 0L, -1L, null, 1), 4, m82Var.b.j());
        bxb.m(m82Var.g == null);
        mna mnaVar = new mna("DefaultHlsPlaylistTracker:MultivariantPlaylist", 3);
        m82Var.g = mnaVar;
        mnaVar.Q(ll7Var, m82Var, m82Var.c.f(ll7Var.c));
    }

    @Override // defpackage.af0
    public final void n(je6 je6Var) {
        sj4 sj4Var = (sj4) je6Var;
        sj4Var.b.e.remove(sj4Var);
        for (nk4 nk4Var : sj4Var.t) {
            if (nk4Var.D) {
                for (mk4 mk4Var : nk4Var.v) {
                    mk4Var.h();
                    ab6 ab6Var = mk4Var.f4260h;
                    if (ab6Var != null) {
                        ab6Var.O(mk4Var.e);
                        mk4Var.f4260h = null;
                        mk4Var.g = null;
                    }
                }
            }
            qj4 qj4Var = nk4Var.d;
            l82 l82Var = (l82) qj4Var.g.d.get(qj4Var.e[qj4Var.q.getSelectedIndexInTrackGroup()]);
            if (l82Var != null) {
                l82Var.k = false;
            }
            qj4Var.n = null;
            nk4Var.j.G(nk4Var);
            nk4Var.r.removeCallbacksAndMessages(null);
            nk4Var.H = true;
            nk4Var.s.clear();
        }
        sj4Var.q = null;
    }

    @Override // defpackage.af0
    public final void p() {
        m82 m82Var = this.o;
        m82Var.k = null;
        m82Var.l = null;
        m82Var.j = null;
        m82Var.n = C.TIME_UNSET;
        m82Var.g.G(null);
        m82Var.g = null;
        HashMap map = m82Var.d;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((l82) it.next()).b.G(null);
        }
        m82Var.f3622h.removeCallbacksAndMessages(null);
        m82Var.f3622h = null;
        map.clear();
        this.k.release();
    }

    @Override // defpackage.af0
    public final synchronized void s(ud6 ud6Var) {
        this.s = ud6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(ak4 ak4Var) {
        long j;
        bm9 bm9Var;
        long j2;
        long jO;
        long j3;
        boolean z = ak4Var.p;
        boolean z2 = ak4Var.g;
        ImmutableList immutableList = ak4Var.r;
        long j4 = ak4Var.u;
        long jO2 = ak4Var.e;
        int i2 = ak4Var.d;
        long j5 = ak4Var.f74h;
        long jB0 = z ? jya.b0(j5) : C.TIME_UNSET;
        long j6 = (i2 == 2 || i2 == 1) ? jB0 : C.TIME_UNSET;
        m82 m82Var = this.o;
        m82Var.j.getClass();
        nl4 nl4Var = new nl4(11);
        long j7 = 0;
        if (m82Var.m) {
            zj4 zj4Var = ak4Var.v;
            long j8 = j5 - m82Var.n;
            boolean z3 = ak4Var.o;
            long j9 = z3 ? j8 + j4 : -9223372036854775807L;
            long jO3 = ak4Var.p ? jya.O(jya.z(this.p)) - (j5 + j4) : 0L;
            long j10 = this.q.a;
            if (j10 != C.TIME_UNSET) {
                jO = jya.O(j10);
            } else {
                if (jO2 != C.TIME_UNSET) {
                    j2 = j4 - jO2;
                } else {
                    j2 = zj4Var.d;
                    if (j2 == C.TIME_UNSET || ak4Var.n == C.TIME_UNSET) {
                        j2 = zj4Var.c;
                        if (j2 == C.TIME_UNSET) {
                            j2 = 3 * ak4Var.m;
                        }
                    }
                }
                jO = j2 + jO3;
            }
            long j11 = j4 + jO3;
            long jI = jya.i(jO, jO3, j11);
            ld6 ld6Var = h().c;
            boolean z4 = ld6Var.d == -3.4028235E38f && ld6Var.e == -3.4028235E38f && zj4Var.c == C.TIME_UNSET && zj4Var.d == C.TIME_UNSET;
            kd6 kd6Var = new kd6();
            kd6Var.a = jya.b0(jI);
            kd6Var.d = z4 ? 1.0f : this.q.d;
            kd6Var.e = z4 ? 1.0f : this.q.e;
            ld6 ld6Var2 = new ld6(kd6Var);
            this.q = ld6Var2;
            if (jO2 == C.TIME_UNSET) {
                jO2 = j11 - jya.O(ld6Var2.a);
            }
            if (z2) {
                j7 = jO2;
            } else {
                vj4 vj4VarT = t(jO2, ak4Var.s);
                if (vj4VarT != null) {
                    j3 = vj4VarT.e;
                } else if (!immutableList.isEmpty()) {
                    xj4 xj4Var = (xj4) immutableList.get(jya.c(immutableList, Long.valueOf(jO2), true));
                    vj4 vj4VarT2 = t(jO2, xj4Var.m);
                    j3 = vj4VarT2 != null ? vj4VarT2.e : xj4Var.e;
                }
                j7 = j3;
            }
            bm9Var = new bm9(j6, jB0, j9, ak4Var.u, j8, j7, true, !z3, i2 == 2 && ak4Var.f, nl4Var, h(), this.q);
        } else {
            if (jO2 == C.TIME_UNSET || immutableList.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && jO2 != j4) {
                    jO2 = ((xj4) immutableList.get(jya.c(immutableList, Long.valueOf(jO2), true))).e;
                }
                j = jO2;
            }
            long j12 = ak4Var.u;
            bm9Var = new bm9(j6, jB0, j12, j12, 0L, j, true, false, true, nl4Var, h(), null);
        }
        m(bm9Var);
    }
}
