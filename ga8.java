package defpackage;

import android.net.Uri;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ga8 extends af0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z12 f2848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kw3 f2849i;
    public final b23 j;
    public final mf9 k;
    public final int l;
    public final b m;
    public boolean n = true;
    public long o = C.TIME_UNSET;
    public boolean p;
    public boolean q;
    public m62 r;
    public ud6 s;

    public ga8(ud6 ud6Var, z12 z12Var, kw3 kw3Var, b23 b23Var, mf9 mf9Var, int i2, b bVar) {
        this.s = ud6Var;
        this.f2848h = z12Var;
        this.f2849i = kw3Var;
        this.j = b23Var;
        this.k = mf9Var;
        this.l = i2;
        this.m = bVar;
    }

    @Override // defpackage.af0
    public final je6 b(xe6 xe6Var, e52 e52Var, long j) {
        b22 b22VarCreateDataSource = this.f2848h.createDataSource();
        m62 m62Var = this.r;
        if (m62Var != null) {
            b22VarCreateDataSource.d(m62Var);
        }
        nd6 nd6Var = h().b;
        nd6Var.getClass();
        Uri uri = nd6Var.a;
        bxb.n(this.g);
        return new z98(uri, b22VarCreateDataSource, new mna((hi3) this.f2849i.b, 12), this.j, new u13(this.d.c, 0, xe6Var), this.k, a(xe6Var), this, e52Var, nd6Var.d, this.l, this.m, jya.O(nd6Var.f), null);
    }

    @Override // defpackage.af0
    public final synchronized ud6 h() {
        return this.s;
    }

    @Override // defpackage.af0
    public final void l(m62 m62Var) {
        this.r = m62Var;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        zx7 zx7Var = this.g;
        bxb.n(zx7Var);
        b23 b23Var = this.j;
        b23Var.b(looperMyLooper, zx7Var);
        b23Var.prepare();
        t();
    }

    @Override // defpackage.af0
    public final void n(je6 je6Var) {
        z98 z98Var = (z98) je6Var;
        if (z98Var.x) {
            for (u49 u49Var : z98Var.u) {
                u49Var.h();
                ab6 ab6Var = u49Var.f4260h;
                if (ab6Var != null) {
                    ab6Var.O(u49Var.e);
                    u49Var.f4260h = null;
                    u49Var.g = null;
                }
            }
        }
        z98Var.m.G(z98Var);
        z98Var.r.removeCallbacksAndMessages(null);
        z98Var.s = null;
        z98Var.P = true;
    }

    @Override // defpackage.af0
    public final void p() {
        this.j.release();
    }

    @Override // defpackage.af0
    public final synchronized void s(ud6 ud6Var) {
        this.s = ud6Var;
    }

    public final void t() {
        long j = this.o;
        boolean z = this.p;
        boolean z2 = this.q;
        ud6 ud6VarH = h();
        lda bm9Var = new bm9(C.TIME_UNSET, C.TIME_UNSET, j, j, 0L, 0L, z, false, false, null, ud6VarH, z2 ? ud6VarH.c : null);
        if (this.n) {
            bm9Var = new ba8(bm9Var);
        }
        m(bm9Var);
    }

    public final void u(long j, m99 m99Var, boolean z) {
        if (j == C.TIME_UNSET) {
            j = this.o;
        }
        boolean zIsSeekable = m99Var.isSeekable();
        if (!this.n && this.o == j && this.p == zIsSeekable && this.q == z) {
            return;
        }
        this.o = j;
        this.p = zIsSeekable;
        this.q = z;
        this.n = false;
        t();
    }

    @Override // defpackage.af0
    public final void j() {
    }
}
