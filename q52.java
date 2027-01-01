package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import io.bidmachine.media3.common.PlaybackException;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class q52 implements ou7, kf6, w13 {
    public final h5a a;
    public final gda b;
    public final ida c;
    public final p52 d;
    public final SparseArray e;
    public pv5 f;
    public uu7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m5a f3939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3940i;

    public q52(h5a h5aVar) {
        h5aVar.getClass();
        this.a = h5aVar;
        int i2 = jya.a;
        Looper looperMyLooper = Looper.myLooper();
        this.f = new pv5(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, h5aVar, new f52(11));
        gda gdaVar = new gda();
        this.b = gdaVar;
        this.c = new ida();
        p52 p52Var = new p52();
        p52Var.c = gdaVar;
        p52Var.a = ImmutableList.of();
        p52Var.b = ImmutableMap.of();
        this.d = p52Var;
        this.e = new SparseArray();
    }

    @Override // defpackage.ou7
    public final void A(ud6 ud6Var, int i2) {
        I(D(), 1, new h52(12));
    }

    @Override // defpackage.kf6
    public final void B(int i2, xe6 xe6Var, ew5 ew5Var, xd6 xd6Var, int i3) {
        I(G(i2, xe6Var), 1000, new j52(0));
    }

    @Override // defpackage.kf6
    public final void C(int i2, xe6 xe6Var, xd6 xd6Var) {
        I(G(i2, xe6Var), 1005, new h52(27));
    }

    public final ak D() {
        return E((xe6) this.d.d);
    }

    public final ak E(xe6 xe6Var) {
        this.g.getClass();
        lda ldaVar = xe6Var == null ? null : (lda) ((ImmutableMap) this.d.b).get(xe6Var);
        if (xe6Var != null && ldaVar != null) {
            return F(ldaVar, ldaVar.g(xe6Var.a, this.b).c, xe6Var);
        }
        int iH = ((rf3) this.g).h();
        lda ldaVarK = ((rf3) this.g).k();
        if (iH >= ldaVarK.o()) {
            ldaVarK = lda.a;
        }
        return F(ldaVarK, iH, null);
    }

    public final ak F(lda ldaVar, int i2, xe6 xe6Var) {
        xe6 xe6Var2 = ldaVar.p() ? null : xe6Var;
        this.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = ldaVar.equals(((rf3) this.g).k()) && i2 == ((rf3) this.g).h();
        long jB0 = 0;
        if (xe6Var2 == null || !xe6Var2.b()) {
            if (z) {
                rf3 rf3Var = (rf3) this.g;
                rf3Var.S();
                jB0 = rf3Var.e(rf3Var.h0);
            } else if (!ldaVar.p()) {
                jB0 = jya.b0(ldaVar.m(i2, this.c, 0L).k);
            }
        } else if (z && ((rf3) this.g).f() == xe6Var2.b && ((rf3) this.g).g() == xe6Var2.c) {
            jB0 = ((rf3) this.g).i();
        }
        long j = jB0;
        xe6 xe6Var3 = (xe6) this.d.d;
        lda ldaVarK = ((rf3) this.g).k();
        int iH = ((rf3) this.g).h();
        long jI = ((rf3) this.g).i();
        rf3 rf3Var2 = (rf3) this.g;
        rf3Var2.S();
        return new ak(jElapsedRealtime, ldaVar, i2, xe6Var2, j, ldaVarK, iH, xe6Var3, jI, jya.b0(rf3Var2.h0.r));
    }

    public final ak G(int i2, xe6 xe6Var) {
        this.g.getClass();
        if (xe6Var != null) {
            return ((lda) ((ImmutableMap) this.d.b).get(xe6Var)) != null ? E(xe6Var) : F(lda.a, i2, xe6Var);
        }
        lda ldaVarK = ((rf3) this.g).k();
        if (i2 >= ldaVarK.o()) {
            ldaVarK = lda.a;
        }
        return F(ldaVarK, i2, null);
    }

    public final ak H() {
        return E((xe6) this.d.f);
    }

    public final void I(ak akVar, int i2, jv5 jv5Var) {
        this.e.put(i2, akVar);
        this.f.e(i2, jv5Var);
    }

    public final void J(rf3 rf3Var, Looper looper) {
        bxb.m(this.g == null || ((ImmutableList) this.d.a).isEmpty());
        rf3Var.getClass();
        this.g = rf3Var;
        this.f3939h = this.a.a(looper, null);
        pv5 pv5Var = this.f;
        this.f = new pv5(pv5Var.d, looper, pv5Var.a, new j(19, this, rf3Var), pv5Var.f3915i);
    }

    @Override // defpackage.ou7
    public final void a(int i2, int i3) {
        I(H(), 24, new j52(28));
    }

    @Override // defpackage.ou7
    public final void b(int i2) {
        uu7 uu7Var = this.g;
        uu7Var.getClass();
        p52 p52Var = this.d;
        p52Var.d = p52.d(uu7Var, (ImmutableList) p52Var.a, (xe6) p52Var.e, (gda) p52Var.c);
        p52Var.j(((rf3) uu7Var).k());
        I(D(), 0, new f52(0));
    }

    @Override // defpackage.kf6
    public final void c(int i2, xe6 xe6Var, ew5 ew5Var, xd6 xd6Var, IOException iOException, boolean z) {
        ak akVarG = G(i2, xe6Var);
        I(akVarG, 1003, new zc(akVarG, ew5Var, xd6Var, iOException, z));
    }

    @Override // defpackage.kf6
    public final void d(int i2, xe6 xe6Var, xd6 xd6Var) {
        ak akVarG = G(i2, xe6Var);
        I(akVarG, 1004, new j(17, akVarG, xd6Var));
    }

    @Override // defpackage.kf6
    public final void e(int i2, xe6 xe6Var, ew5 ew5Var, xd6 xd6Var) {
        I(G(i2, xe6Var), 1001, new h52(15));
    }

    @Override // defpackage.ou7
    public final void f(boolean z, int i2) {
        I(D(), 5, new f52(13));
    }

    @Override // defpackage.ou7
    public final void g(boolean z) {
        I(D(), 7, new h52(14));
    }

    @Override // defpackage.ou7
    public final void h(int i2) {
        I(D(), 6, new h52(3));
    }

    @Override // defpackage.ou7
    public final void i(int i2) {
        I(D(), 4, new f52(29));
    }

    @Override // defpackage.ou7
    public final void j(boolean z) {
        I(H(), 23, new j52(23));
    }

    @Override // defpackage.ou7
    public final void k(boolean z) {
        I(D(), 3, new h52(7));
    }

    @Override // defpackage.ou7
    public final void l(float f) {
        I(H(), 22, new h52(5));
    }

    @Override // defpackage.ou7
    public final void m(int i2) {
        I(H(), 21, new h52(19));
    }

    @Override // defpackage.ou7
    public final void n(zha zhaVar) {
        I(D(), 2, new f52(15));
    }

    @Override // defpackage.ou7
    public final void o(q5b q5bVar) {
        ak akVarH = H();
        I(akVarH, 25, new k52(akVarH, q5bVar));
    }

    @Override // defpackage.ou7
    public final void onCues(List list) {
        ak akVarD = D();
        I(akVarD, 27, new i52(akVarD, list, 1));
    }

    @Override // defpackage.ou7
    public final void onPlayerStateChanged(boolean z, int i2) {
        I(D(), -1, new h52(1));
    }

    @Override // defpackage.ou7
    public final void onRepeatModeChanged(int i2) {
        I(D(), 8, new f52(21));
    }

    @Override // defpackage.ou7
    public final void onShuffleModeEnabledChanged(boolean z) {
        I(D(), 9, new f52(16));
    }

    @Override // defpackage.ou7
    public final void p(ju7 ju7Var) {
        I(D(), 13, new j52(26));
    }

    @Override // defpackage.ou7
    public final void r(uj6 uj6Var) {
        I(D(), 28, new h52(11));
    }

    @Override // defpackage.ou7
    public final void s(ru7 ru7Var, ru7 ru7Var2, int i2) {
        if (i2 == 1) {
            this.f3940i = false;
        }
        uu7 uu7Var = this.g;
        uu7Var.getClass();
        p52 p52Var = this.d;
        p52Var.d = p52.d(uu7Var, (ImmutableList) p52Var.a, (xe6) p52Var.e, (gda) p52Var.c);
        ak akVarD = D();
        I(akVarD, 11, new g52(akVarD, i2, ru7Var, ru7Var2, 0));
    }

    @Override // defpackage.ou7
    public final void t(PlaybackException playbackException) {
        xe6 xe6Var;
        I((!(playbackException instanceof ExoPlaybackException) || (xe6Var = ((ExoPlaybackException) playbackException).mediaPeriodId) == null) ? D() : E(xe6Var), 10, new o52(0));
    }

    @Override // defpackage.ou7
    public final void u(nha nhaVar) {
        I(D(), 19, new h52(9));
    }

    @Override // defpackage.ou7
    public final void v(dx1 dx1Var) {
        I(D(), 27, new f52(2));
    }

    @Override // defpackage.ou7
    public final void w(au7 au7Var) {
        I(D(), 12, new f52(8));
    }

    @Override // defpackage.kf6
    public final void x(int i2, xe6 xe6Var, ew5 ew5Var, xd6 xd6Var) {
        I(G(i2, xe6Var), 1002, new j52(8));
    }

    @Override // defpackage.ou7
    public final void y(PlaybackException playbackException) {
        xe6 xe6Var;
        ak akVarD = (!(playbackException instanceof ExoPlaybackException) || (xe6Var = ((ExoPlaybackException) playbackException).mediaPeriodId) == null) ? D() : E(xe6Var);
        I(akVarD, 10, new zc(28, akVarD, playbackException));
    }

    @Override // defpackage.ou7
    public final void z(ce6 ce6Var) {
        I(D(), 14, new qh1(28));
    }

    @Override // defpackage.ou7
    public final void onRenderedFirstFrame() {
    }

    @Override // defpackage.ou7
    public final void q(mu7 mu7Var) {
    }
}
