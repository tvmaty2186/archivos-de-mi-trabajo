package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class r52 implements pu7, lf6, x13 {
    public final g5a a;
    public final hda b;
    public final jda c;
    public final p52 d;
    public final SparseArray e;
    public y52 f;
    public tu7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n5a f4014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4015i;

    public r52(g5a g5aVar) {
        g5aVar.getClass();
        this.a = g5aVar;
        int i2 = iya.a;
        Looper looperMyLooper = Looper.myLooper();
        this.f = new y52(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, g5aVar, new h52(2));
        hda hdaVar = new hda();
        this.b = hdaVar;
        this.c = new jda();
        p52 p52Var = new p52();
        p52Var.c = hdaVar;
        p52Var.a = ImmutableList.of();
        p52Var.b = ImmutableMap.of();
        this.d = p52Var;
        this.e = new SparseArray();
    }

    @Override // defpackage.pu7
    public final void A(be6 be6Var) {
        I(e(), 14, new f52(1));
    }

    @Override // defpackage.pu7
    public final void B(Metadata metadata) {
        I(e(), 28, new j52(7));
    }

    @Override // defpackage.pu7
    public final void C(th2 th2Var) {
        I(e(), 29, new j52(4));
    }

    @Override // defpackage.pu7
    public final void D(td6 td6Var, int i2) {
        I(e(), 1, new f52(17));
    }

    public final bk E(ye6 ye6Var) {
        this.g.getClass();
        kda kdaVar = ye6Var == null ? null : (kda) ((ImmutableMap) this.d.b).get(ye6Var);
        if (ye6Var != null && kdaVar != null) {
            return F(kdaVar, kdaVar.g(ye6Var.a, this.b).c, ye6Var);
        }
        int i2 = ((sf3) this.g).i();
        kda kdaVarM = ((sf3) this.g).m();
        if (i2 >= kdaVarM.o()) {
            kdaVarM = kda.a;
        }
        return F(kdaVarM, i2, null);
    }

    public final bk F(kda kdaVar, int i2, ye6 ye6Var) {
        ye6 ye6Var2 = kdaVar.p() ? null : ye6Var;
        this.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = kdaVar.equals(((sf3) this.g).m()) && i2 == ((sf3) this.g).i();
        long jG = 0;
        if (ye6Var2 == null || !ye6Var2.a()) {
            if (z) {
                jG = ((sf3) this.g).f();
            } else if (!kdaVar.p()) {
                jG = iya.G(kdaVar.m(i2, this.c, 0L).l);
            }
        } else if (z && ((sf3) this.g).g() == ye6Var2.b && ((sf3) this.g).h() == ye6Var2.c) {
            jG = ((sf3) this.g).k();
        }
        long j = jG;
        ye6 ye6Var3 = (ye6) this.d.d;
        kda kdaVarM = ((sf3) this.g).m();
        int i3 = ((sf3) this.g).i();
        long jK = ((sf3) this.g).k();
        sf3 sf3Var = (sf3) this.g;
        sf3Var.Y();
        return new bk(jElapsedRealtime, kdaVar, i2, ye6Var2, j, kdaVarM, i3, ye6Var3, jK, iya.G(sf3Var.j0.q));
    }

    public final bk G(int i2, ye6 ye6Var) {
        this.g.getClass();
        kda kdaVar = kda.a;
        if (ye6Var != null) {
            return ((kda) ((ImmutableMap) this.d.b).get(ye6Var)) != null ? E(ye6Var) : F(kdaVar, i2, ye6Var);
        }
        kda kdaVarM = ((sf3) this.g).m();
        if (i2 < kdaVarM.o()) {
            kdaVar = kdaVarM;
        }
        return F(kdaVar, i2, null);
    }

    public final bk H() {
        return E((ye6) this.d.f);
    }

    public final void I(bk bkVar, int i2, kv5 kv5Var) {
        this.e.put(i2, bkVar);
        this.f.d(i2, kv5Var);
    }

    public final void J(sf3 sf3Var, Looper looper) {
        jna.h(this.g == null || ((ImmutableList) this.d.a).isEmpty());
        sf3Var.getClass();
        this.g = sf3Var;
        this.f4014h = this.a.a(looper, null);
        y52 y52Var = this.f;
        this.f = new y52((CopyOnWriteArraySet) y52Var.e, looper, (g5a) y52Var.b, new j(16, this, sf3Var));
    }

    @Override // defpackage.pu7
    public final void a(int i2, int i3) {
        I(H(), 24, new f52(14));
    }

    @Override // defpackage.pu7
    public final void b(int i2) {
        tu7 tu7Var = this.g;
        tu7Var.getClass();
        p52 p52Var = this.d;
        p52Var.d = p52.e(tu7Var, (ImmutableList) p52Var.a, (ye6) p52Var.e, (hda) p52Var.c);
        p52Var.i(((sf3) tu7Var).m());
        I(e(), 0, new j52(1));
    }

    @Override // defpackage.lf6
    public final void c(int i2, ye6 ye6Var, fw5 fw5Var, yd6 yd6Var, IOException iOException, boolean z) {
        bk bkVarG = G(i2, ye6Var);
        I(bkVarG, 1003, new j52(bkVarG, fw5Var, yd6Var, iOException, z));
    }

    @Override // defpackage.lf6
    public final void d(int i2, ye6 ye6Var, yd6 yd6Var) {
        bk bkVarG = G(i2, ye6Var);
        I(bkVarG, 1004, new j(18, bkVarG, yd6Var));
    }

    public final bk e() {
        return E((ye6) this.d.d);
    }

    @Override // defpackage.pu7
    public final void f(boolean z, int i2) {
        I(e(), 5, new f52(18));
    }

    @Override // defpackage.pu7
    public final void g(boolean z) {
        I(e(), 7, new j52(13));
    }

    @Override // defpackage.pu7
    public final void h(int i2) {
        I(e(), 6, new h52(22));
    }

    @Override // defpackage.pu7
    public final void i(int i2) {
        I(e(), 4, new f52(28));
    }

    @Override // defpackage.pu7
    public final void j(boolean z) {
        I(H(), 23, new j52(16));
    }

    @Override // defpackage.pu7
    public final void k(boolean z) {
        I(e(), 3, new h52(28));
    }

    @Override // defpackage.pu7
    public final void l(float f) {
        I(H(), 22, new j52(3));
    }

    @Override // defpackage.pu7
    public final void m(int i2, boolean z) {
        I(e(), 30, new j52(5));
    }

    @Override // defpackage.pu7
    public final void n(p5b p5bVar) {
        bk bkVarH = H();
        I(bkVarH, 25, new m52(bkVarH, p5bVar));
    }

    @Override // defpackage.pu7
    public final void o(PlaybackException playbackException) {
        ne6 ne6Var;
        I((!(playbackException instanceof ExoPlaybackException) || (ne6Var = ((ExoPlaybackException) playbackException).mediaPeriodId) == null) ? e() : E(new ye6(ne6Var)), 10, new h52(20));
    }

    @Override // defpackage.pu7
    public final void onCues(List list) {
        bk bkVarE = e();
        I(bkVarE, 27, new i52(bkVarE, list, 0));
    }

    @Override // defpackage.pu7
    public final void onPlayerStateChanged(boolean z, int i2) {
        I(e(), -1, new f52(7));
    }

    @Override // defpackage.pu7
    public final void onRepeatModeChanged(int i2) {
        I(e(), 8, new h52(10));
    }

    @Override // defpackage.pu7
    public final void onSeekProcessed() {
        I(e(), -1, new f52(12));
    }

    @Override // defpackage.pu7
    public final void onShuffleModeEnabledChanged(boolean z) {
        I(e(), 9, new j52(29));
    }

    @Override // defpackage.pu7
    public final void p(iu7 iu7Var) {
        I(e(), 13, new f52(23));
    }

    @Override // defpackage.pu7
    public final void q(yha yhaVar) {
        I(e(), 2, new h52(16));
    }

    @Override // defpackage.lf6
    public final void s(int i2, ye6 ye6Var, fw5 fw5Var, yd6 yd6Var) {
        I(G(i2, ye6Var), 1000, new j52(10));
    }

    @Override // defpackage.pu7
    public final void t(PlaybackException playbackException) {
        ne6 ne6Var;
        bk bkVarE = (!(playbackException instanceof ExoPlaybackException) || (ne6Var = ((ExoPlaybackException) playbackException).mediaPeriodId) == null) ? e() : E(new ye6(ne6Var));
        I(bkVarE, 10, new zc(26, bkVarE, playbackException));
    }

    @Override // defpackage.lf6
    public final void u(int i2, ye6 ye6Var, fw5 fw5Var, yd6 yd6Var) {
        I(G(i2, ye6Var), 1002, new j52(12));
    }

    @Override // defpackage.lf6
    public final void v(int i2, ye6 ye6Var, fw5 fw5Var, yd6 yd6Var) {
        I(G(i2, ye6Var), 1001, new j52(18));
    }

    @Override // defpackage.pu7
    public final void w(zt7 zt7Var) {
        I(e(), 12, new f52(5));
    }

    @Override // defpackage.pu7
    public final void x(qu7 qu7Var, qu7 qu7Var2, int i2) {
        if (i2 == 1) {
            this.f4015i = false;
        }
        tu7 tu7Var = this.g;
        tu7Var.getClass();
        p52 p52Var = this.d;
        p52Var.d = p52.e(tu7Var, (ImmutableList) p52Var.a, (ye6) p52Var.e, (hda) p52Var.c);
        bk bkVarE = e();
        I(bkVarE, 11, new g52(bkVarE, i2, qu7Var, qu7Var2, 1));
    }

    @Override // defpackage.pu7
    public final void y(mha mhaVar) {
        I(e(), 19, new h52(4));
    }

    @Override // defpackage.pu7
    public final void z(cx1 cx1Var) {
        I(e(), 27, new f52(20));
    }

    @Override // defpackage.pu7
    public final void onRenderedFirstFrame() {
    }

    @Override // defpackage.pu7
    public final void r(lu7 lu7Var) {
    }
}
