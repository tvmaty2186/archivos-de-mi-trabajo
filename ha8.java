package defpackage;

import android.net.Uri;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ha8 extends bf0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final td6 f2926h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final od6 f2927i;
    public final a22 j;
    public final da8 k;
    public final c23 l;
    public final oya m;
    public final int n;
    public boolean o;
    public long p;
    public boolean q;
    public boolean r;
    public n62 s;

    public ha8(td6 td6Var, a22 a22Var, da8 da8Var, c23 c23Var, oya oyaVar, int i2) {
        od6 od6Var = td6Var.b;
        od6Var.getClass();
        this.f2927i = od6Var;
        this.f2926h = td6Var;
        this.j = a22Var;
        this.k = da8Var;
        this.l = c23Var;
        this.m = oyaVar;
        this.n = i2;
        this.o = true;
        this.p = C.TIME_UNSET;
    }

    @Override // defpackage.bf0
    public final ke6 a(ye6 ye6Var, e52 e52Var, long j) {
        c22 c22VarMo1createDataSource = this.j.mo1createDataSource();
        n62 n62Var = this.s;
        if (n62Var != null) {
            c22VarMo1createDataSource.i(n62Var);
        }
        od6 od6Var = this.f2927i;
        Uri uri = od6Var.a;
        jna.i(this.g);
        int i2 = 0;
        return new aa8(uri, c22VarMo1createDataSource, new mna((b82) this.k.b, 13), this.l, new v13(this.d.c, i2, ye6Var), this.m, new v13(this.c.c, i2, ye6Var), this, e52Var, od6Var.d, this.n);
    }

    @Override // defpackage.bf0
    public final td6 g() {
        return this.f2926h;
    }

    @Override // defpackage.bf0
    public final void k(n62 n62Var) {
        this.s = n62Var;
        this.l.getClass();
        Looper.myLooper().getClass();
        jna.i(this.g);
        r();
    }

    @Override // defpackage.bf0
    public final void m(ke6 ke6Var) {
        aa8 aa8Var = (aa8) ke6Var;
        if (aa8Var.v) {
            for (v49 v49Var : aa8Var.s) {
                v49Var.f();
                gz6 gz6Var = v49Var.f4352h;
                if (gz6Var != null) {
                    gz6Var.O(v49Var.e);
                    v49Var.f4352h = null;
                    v49Var.g = null;
                }
            }
        }
        mna mnaVar = aa8Var.k;
        ExecutorService executorService = (ExecutorService) mnaVar.c;
        mw5 mw5Var = (mw5) mnaVar.b;
        if (mw5Var != null) {
            mw5Var.a(true);
        }
        executorService.execute(new gi5(aa8Var, 4));
        executorService.shutdown();
        aa8Var.p.removeCallbacksAndMessages(null);
        aa8Var.q = null;
        aa8Var.L = true;
    }

    @Override // defpackage.bf0
    public final void o() {
        this.l.getClass();
    }

    public final void r() {
        kda cm9Var = new cm9(this.p, this.q, this.r, this.f2926h);
        if (this.o) {
            cm9Var = new ca8(cm9Var);
        }
        l(cm9Var);
    }

    public final void s(long j, boolean z, boolean z2) {
        if (j == C.TIME_UNSET) {
            j = this.p;
        }
        if (!this.o && this.p == j && this.q == z && this.r == z2) {
            return;
        }
        this.p = j;
        this.q = z;
        this.r = z2;
        this.o = false;
        r();
    }

    @Override // defpackage.bf0
    public final void i() {
    }
}
