package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.facebook.g0;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.ExoTimeoutException;
import io.bidmachine.media3.exoplayer.a;
import io.bidmachine.media3.exoplayer.image.ImageOutput;
import io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class rf3 implements ExoPlayer, uu7 {
    public final nf3 A;
    public final h20 B;
    public final pm1 C;
    public final pm1 D;
    public final long E;
    public final x72 F;
    public int G;
    public boolean H;
    public int I;
    public int J;
    public boolean K;
    public final o99 L;
    public ok9 M;
    public final cf3 N;
    public ju7 O;
    public ce6 P;
    public Object Q;
    public Surface R;
    public SurfaceHolder S;
    public SphericalGLSurfaceView T;
    public boolean U;
    public TextureView V;
    public final int W;
    public lm9 X;
    public final d20 Y;
    public float Z;
    public boolean a0;
    public final rha b;
    public dx1 b0;
    public final ju7 c;
    public final boolean c0;
    public boolean d0;
    public final Context e;
    public final int e0;
    public final rf3 f;
    public q5b f0;
    public final tg0[] g;
    public ce6 g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final tg0[] f4046h;
    public xt7 h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final cc2 f4047i;
    public int i0;
    public final m5a j;
    public long j0;
    public final gf3 k;
    public final a l;
    public final pv5 m;
    public final CopyOnWriteArraySet n;
    public final gda o;
    public final ArrayList p;
    public final boolean q;
    public final ve6 r;
    public final q52 s;
    public final Looper t;
    public final m62 u;
    public final long v;
    public final long w;
    public final long x;
    public final h5a y;
    public final lf3 z;
    public final ida a = new ida();
    public final pm1 d = new pm1(0);

    static {
        wd6.a("media3.exoplayer");
    }

    public rf3(af3 af3Var) {
        try {
            te6.k0("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.7.1] [" + jya.b + "]");
            Context context = af3Var.a;
            Looper looper = af3Var.g;
            h5a h5aVar = af3Var.b;
            this.e = context.getApplicationContext();
            this.s = new q52(h5aVar);
            this.e0 = af3Var.f58h;
            this.Y = af3Var.f59i;
            this.W = af3Var.j;
            this.a0 = false;
            this.E = af3Var.r;
            lf3 lf3Var = new lf3(this);
            this.z = lf3Var;
            this.A = new nf3();
            tg0[] tg0VarArrQ = ((b72) af3Var.c.get()).q(new Handler(looper), lf3Var, lf3Var, lf3Var, lf3Var);
            this.g = tg0VarArrQ;
            bxb.m(tg0VarArrQ.length > 0);
            this.f4046h = new tg0[tg0VarArrQ.length];
            int i2 = 0;
            while (true) {
                tg0[] tg0VarArr = this.f4046h;
                if (i2 >= tg0VarArr.length) {
                    break;
                }
                int i3 = this.g[i2].b;
                tg0VarArr[i2] = null;
                i2++;
            }
            this.f4047i = (cc2) af3Var.e.get();
            this.r = (ve6) af3Var.d.get();
            this.u = (m62) af3Var.f.get();
            this.q = af3Var.k;
            this.L = af3Var.l;
            this.v = af3Var.m;
            this.w = af3Var.n;
            this.x = af3Var.o;
            this.t = looper;
            this.y = h5aVar;
            this.f = this;
            this.m = new pv5(looper, h5aVar, new m53(this, 11));
            this.n = new CopyOnWriteArraySet();
            this.p = new ArrayList();
            this.M = new ok9();
            this.N = cf3.a;
            tg0[] tg0VarArr2 = this.g;
            this.b = new rha(new ms8[tg0VarArr2.length], new fg3[tg0VarArr2.length], zha.b, (Object) null);
            this.o = new gda();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            for (int i4 = 0; i4 < 20; i4++) {
                int i5 = iArr[i4];
                bxb.m(!false);
                sparseBooleanArray.append(i5, true);
            }
            this.f4047i.getClass();
            bxb.m(!false);
            sparseBooleanArray.append(29, true);
            bxb.m(!false);
            yp3 yp3Var = new yp3(sparseBooleanArray);
            this.c = new ju7(yp3Var);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i6 = 0; i6 < yp3Var.a.size(); i6++) {
                int iA = yp3Var.a(i6);
                bxb.m(!false);
                sparseBooleanArray2.append(iA, true);
            }
            bxb.m(!false);
            sparseBooleanArray2.append(4, true);
            bxb.m(!false);
            sparseBooleanArray2.append(10, true);
            bxb.m(!false);
            this.O = new ju7(new yp3(sparseBooleanArray2));
            this.j = this.y.a(this.t, null);
            gf3 gf3Var = new gf3(this);
            this.k = gf3Var;
            this.h0 = xt7.j(this.b);
            this.s.J(this.f, this.t);
            zx7 zx7Var = new zx7(af3Var.u);
            a aVar = new a(this.e, this.g, this.f4046h, this.f4047i, this.b, new j92(), this.u, this.G, this.H, this.s, this.L, af3Var.p, af3Var.q, this.t, this.y, gf3Var, zx7Var, this.N);
            this.l = aVar;
            Looper looper2 = aVar.j;
            this.Z = 1.0f;
            this.G = 0;
            ce6 ce6Var = ce6.B;
            this.P = ce6Var;
            this.g0 = ce6Var;
            this.i0 = -1;
            this.b0 = dx1.b;
            this.c0 = true;
            q52 q52Var = this.s;
            pv5 pv5Var = this.m;
            q52Var.getClass();
            pv5Var.a(q52Var);
            m62 m62Var = this.u;
            Handler handler = new Handler(this.t);
            q52 q52Var2 = this.s;
            m62Var.getClass();
            q52Var2.getClass();
            opb opbVar = m62Var.c;
            opbVar.getClass();
            CopyOnWriteArrayList<cc0> copyOnWriteArrayList = (CopyOnWriteArrayList) opbVar.b;
            for (cc0 cc0Var : copyOnWriteArrayList) {
                if (cc0Var.b == q52Var2) {
                    cc0Var.c = true;
                    copyOnWriteArrayList.remove(cc0Var);
                }
            }
            copyOnWriteArrayList.add(new cc0(handler, q52Var2));
            this.n.add(this.z);
            if (jya.a >= 31) {
                this.y.a(aVar.j, null).c(new ad(this.e, af3Var.s, this, zx7Var));
            }
            x72 x72Var = new x72(0, looper2, this.t, this.y, new gf3(this));
            this.F = x72Var;
            ((m5a) x72Var.b).c(new qo2(this, 18));
            h20 h20Var = new h20(af3Var.a, looper2, af3Var.g, this.z, this.y);
            this.B = h20Var;
            h20Var.i();
            this.C = new pm1(context, looper2, this.y, 7);
            this.D = new pm1(context, looper2, this.y, 8);
            int i7 = uh2.c;
            this.f0 = q5b.d;
            this.X = lm9.c;
            d20 d20Var = this.Y;
            m5a m5aVar = aVar.f3206h;
            m5aVar.getClass();
            k5a k5aVarB = m5a.b();
            k5aVarB.a = m5aVar.a.obtainMessage(31, 0, 0, d20Var);
            k5aVarB.b();
            G(1, 3, this.Y);
            G(2, 4, Integer.valueOf(this.W));
            G(2, 5, 0);
            G(1, 9, Boolean.valueOf(this.a0));
            G(2, 7, this.A);
            G(6, 8, this.A);
            G(-1, 16, Integer.valueOf(this.e0));
        } finally {
            this.d.c();
        }
    }

    public static long q(xt7 xt7Var) {
        ida idaVar = new ida();
        gda gdaVar = new gda();
        xt7Var.a.g(xt7Var.b.a, gdaVar);
        long j = xt7Var.c;
        return j == C.TIME_UNSET ? xt7Var.a.m(gdaVar.c, idaVar, 0L).k : gdaVar.e + j;
    }

    public static xt7 w(xt7 xt7Var, int i2) {
        xt7 xt7VarH = xt7Var.h(i2);
        return (i2 == 1 || i2 == 4) ? xt7VarH.b(false) : xt7VarH;
    }

    public final void A() {
        S();
        xt7 xt7Var = this.h0;
        if (xt7Var.e != 1) {
            return;
        }
        xt7 xt7VarF = xt7Var.f(null);
        xt7 xt7VarW = w(xt7VarF, xt7VarF.a.p() ? 4 : 2);
        this.I++;
        m5a m5aVar = this.l.f3206h;
        m5aVar.getClass();
        k5a k5aVarB = m5a.b();
        k5aVarB.a = m5aVar.a.obtainMessage(29);
        k5aVarB.b();
        Q(xt7VarW, 1, false, 5, C.TIME_UNSET, -1, false);
    }

    public final void B(ou7 ou7Var) {
        S();
        ou7Var.getClass();
        pv5 pv5Var = this.m;
        pv5Var.f();
        CopyOnWriteArraySet<nv5> copyOnWriteArraySet = pv5Var.d;
        for (nv5 nv5Var : copyOnWriteArraySet) {
            if (nv5Var.a.equals(ou7Var)) {
                lv5 lv5Var = pv5Var.c;
                nv5Var.d = true;
                if (nv5Var.c) {
                    nv5Var.c = false;
                    lv5Var.a(nv5Var.a, nv5Var.b.b());
                }
                copyOnWriteArraySet.remove(nv5Var);
            }
        }
    }

    public final void C() {
        SphericalGLSurfaceView sphericalGLSurfaceView = this.T;
        lf3 lf3Var = this.z;
        if (sphericalGLSurfaceView != null) {
            jy7 jy7VarC = c(this.A);
            bxb.m(!jy7VarC.f);
            jy7VarC.c = 10000;
            bxb.m(!jy7VarC.f);
            jy7VarC.d = null;
            jy7VarC.b();
            this.T.a.remove(lf3Var);
            this.T = null;
        }
        TextureView textureView = this.V;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != lf3Var) {
                te6.J0("SurfaceTextureListener already unset or replaced.");
            } else {
                this.V.setSurfaceTextureListener(null);
            }
            this.V = null;
        }
        SurfaceHolder surfaceHolder = this.S;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(lf3Var);
            this.S = null;
        }
    }

    public final void D(int i2, long j, boolean z) {
        S();
        if (i2 == -1) {
            return;
        }
        bxb.h(i2 >= 0);
        lda ldaVar = this.h0.a;
        if (ldaVar.p() || i2 < ldaVar.o()) {
            q52 q52Var = this.s;
            if (!q52Var.f3940i) {
                ak akVarD = q52Var.D();
                q52Var.f3940i = true;
                q52Var.I(akVarD, -1, new f52(19));
            }
            this.I++;
            if (v()) {
                te6.J0("seekTo ignored because an ad is playing");
                eu6 eu6Var = new eu6(this.h0);
                eu6Var.c(1);
                rf3 rf3Var = this.k.a;
                rf3Var.j.c(new ld2(13, rf3Var, eu6Var));
                return;
            }
            xt7 xt7VarH = this.h0;
            int i3 = xt7VarH.e;
            if (i3 == 3 || (i3 == 4 && !ldaVar.p())) {
                xt7VarH = this.h0.h(2);
            }
            int iH = h();
            xt7 xt7VarX = x(xt7VarH, ldaVar, y(ldaVar, i2, j));
            this.l.f3206h.a(3, new ag3(ldaVar, i2, jya.O(j))).b();
            Q(xt7VarX, 0, true, 1, j(xt7VarX), iH, z);
        }
    }

    public final void E() {
        int iE;
        int iE2;
        if (k().p() || v()) {
            S();
            return;
        }
        lda ldaVarK = k();
        if (ldaVarK.p()) {
            iE = -1;
        } else {
            int iH = h();
            S();
            int i2 = this.G;
            if (i2 == 1) {
                i2 = 0;
            }
            S();
            iE = ldaVarK.e(iH, i2, this.H);
        }
        if (iE == -1) {
            if (t()) {
                lda ldaVarK2 = k();
                if (!ldaVarK2.p() && ldaVarK2.m(h(), this.a, 0L).f3014h) {
                    D(h(), C.TIME_UNSET, false);
                    return;
                }
            }
            S();
            return;
        }
        lda ldaVarK3 = k();
        if (ldaVarK3.p()) {
            iE2 = -1;
        } else {
            int iH2 = h();
            S();
            int i3 = this.G;
            if (i3 == 1) {
                i3 = 0;
            }
            S();
            iE2 = ldaVarK3.e(iH2, i3, this.H);
        }
        if (iE2 == -1) {
            S();
        } else if (iE2 == h()) {
            D(h(), C.TIME_UNSET, true);
        } else {
            D(iE2, C.TIME_UNSET, false);
        }
    }

    public final void F() {
        int iK;
        int iK2;
        int iK3;
        if (k().p() || v()) {
            S();
            return;
        }
        lda ldaVarK = k();
        if (ldaVarK.p()) {
            iK = -1;
        } else {
            int iH = h();
            S();
            int i2 = this.G;
            if (i2 == 1) {
                i2 = 0;
            }
            S();
            iK = ldaVarK.k(iH, i2, this.H);
        }
        boolean z = iK != -1;
        if (t()) {
            lda ldaVarK2 = k();
            if (ldaVarK2.p() || !ldaVarK2.m(h(), this.a, 0L).g) {
                if (!z) {
                    S();
                    return;
                }
                lda ldaVarK3 = k();
                if (ldaVarK3.p()) {
                    iK3 = -1;
                } else {
                    int iH2 = h();
                    S();
                    int i3 = this.G;
                    if (i3 == 1) {
                        i3 = 0;
                    }
                    S();
                    iK3 = ldaVarK3.k(iH2, i3, this.H);
                }
                if (iK3 == -1) {
                    S();
                    return;
                } else if (iK3 == h()) {
                    D(h(), C.TIME_UNSET, true);
                    return;
                } else {
                    D(iK3, C.TIME_UNSET, false);
                    return;
                }
            }
        }
        if (z) {
            long jI = i();
            S();
            if (jI <= this.x) {
                lda ldaVarK4 = k();
                if (ldaVarK4.p()) {
                    iK2 = -1;
                } else {
                    int iH3 = h();
                    S();
                    int i4 = this.G;
                    if (i4 == 1) {
                        i4 = 0;
                    }
                    S();
                    iK2 = ldaVarK4.k(iH3, i4, this.H);
                }
                if (iK2 == -1) {
                    S();
                    return;
                } else if (iK2 == h()) {
                    D(h(), C.TIME_UNSET, true);
                    return;
                } else {
                    D(iK2, C.TIME_UNSET, false);
                    return;
                }
            }
        }
        D(h(), 0L, false);
    }

    public final void G(int i2, int i3, Object obj) {
        for (tg0 tg0Var : this.g) {
            if (i2 == -1 || tg0Var.b == i2) {
                jy7 jy7VarC = c(tg0Var);
                bxb.m(!jy7VarC.f);
                jy7VarC.c = i3;
                bxb.m(!jy7VarC.f);
                jy7VarC.d = obj;
                jy7VarC.b();
            }
        }
        for (tg0 tg0Var2 : this.f4046h) {
            if (tg0Var2 != null && (i2 == -1 || tg0Var2.b == i2)) {
                jy7 jy7VarC2 = c(tg0Var2);
                bxb.m(!jy7VarC2.f);
                jy7VarC2.c = i3;
                bxb.m(!jy7VarC2.f);
                jy7VarC2.d = obj;
                jy7VarC2.b();
            }
        }
    }

    public final void H(SurfaceHolder surfaceHolder) {
        this.U = false;
        this.S = surfaceHolder;
        surfaceHolder.addCallback(this.z);
        Surface surface = this.S.getSurface();
        if (surface == null || !surface.isValid()) {
            z(0, 0);
        } else {
            Rect surfaceFrame = this.S.getSurfaceFrame();
            z(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void I(boolean z) {
        S();
        P(1, z);
    }

    public final void J(int i2) {
        S();
        if (this.G != i2) {
            this.G = i2;
            m5a m5aVar = this.l.f3206h;
            m5aVar.getClass();
            k5a k5aVarB = m5a.b();
            k5aVarB.a = m5aVar.a.obtainMessage(11, i2, 0);
            k5aVarB.b();
            g52 g52Var = new g52(i2, 3);
            pv5 pv5Var = this.m;
            pv5Var.c(8, g52Var);
            O();
            pv5Var.b();
        }
    }

    public final void K(boolean z) {
        S();
        if (this.H != z) {
            this.H = z;
            m5a m5aVar = this.l.f3206h;
            m5aVar.getClass();
            k5a k5aVarB = m5a.b();
            k5aVarB.a = m5aVar.a.obtainMessage(12, z ? 1 : 0, 0);
            k5aVarB.b();
            wj0 wj0Var = new wj0(z, 2);
            pv5 pv5Var = this.m;
            pv5Var.c(9, wj0Var);
            O();
            pv5Var.b();
        }
    }

    public final void L(nha nhaVar) {
        S();
        cc2 cc2Var = this.f4047i;
        cc2Var.getClass();
        if (nhaVar.equals(cc2Var.c())) {
            return;
        }
        if (nhaVar instanceof pb2) {
            cc2Var.g((pb2) nhaVar);
        }
        nb2 nb2Var = new nb2(cc2Var.c());
        nb2Var.b(nhaVar);
        cc2Var.g(new pb2(nb2Var));
        this.m.e(19, new l52(nhaVar, 15));
    }

    public final void M(Object obj) {
        Object obj2 = this.Q;
        int i2 = 0;
        boolean z = true;
        boolean z2 = (obj2 == null || obj2 == obj) ? false : true;
        long j = z2 ? this.E : -9223372036854775807L;
        a aVar = this.l;
        synchronized (aVar) {
            if (!aVar.D && aVar.j.getThread().isAlive()) {
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                aVar.f3206h.a(30, new Pair(obj, atomicBoolean)).b();
                if (j != C.TIME_UNSET) {
                    aVar.w0(new tf3(atomicBoolean, i2), j);
                    z = atomicBoolean.get();
                }
            }
        }
        if (z2) {
            Object obj3 = this.Q;
            Surface surface = this.R;
            if (obj3 == surface) {
                surface.release();
                this.R = null;
            }
        }
        this.Q = obj;
        if (z) {
            return;
        }
        N(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(3), 1003));
    }

    public final void N(ExoPlaybackException exoPlaybackException) {
        xt7 xt7Var = this.h0;
        xt7 xt7VarC = xt7Var.c(xt7Var.b);
        xt7VarC.q = xt7VarC.s;
        xt7VarC.r = 0L;
        xt7 xt7VarW = w(xt7VarC, 1);
        if (exoPlaybackException != null) {
            xt7VarW = xt7VarW.f(exoPlaybackException);
        }
        xt7 xt7Var2 = xt7VarW;
        this.I++;
        m5a m5aVar = this.l.f3206h;
        m5aVar.getClass();
        k5a k5aVarB = m5a.b();
        k5aVarB.a = m5aVar.a.obtainMessage(6);
        k5aVarB.b();
        Q(xt7Var2, 0, false, 5, C.TIME_UNSET, -1, false);
    }

    public final void O() {
        int iK;
        int iE;
        ju7 ju7Var = this.O;
        int i2 = jya.a;
        rf3 rf3Var = this.f;
        boolean zV = rf3Var.v();
        ida idaVar = rf3Var.a;
        lda ldaVarK = rf3Var.k();
        boolean z = !ldaVarK.p() && ldaVarK.m(rf3Var.h(), idaVar, 0L).g;
        lda ldaVarK2 = rf3Var.k();
        if (ldaVarK2.p()) {
            iK = -1;
        } else {
            int iH = rf3Var.h();
            rf3Var.S();
            int i3 = rf3Var.G;
            if (i3 == 1) {
                i3 = 0;
            }
            rf3Var.S();
            iK = ldaVarK2.k(iH, i3, rf3Var.H);
        }
        boolean z2 = iK != -1;
        lda ldaVarK3 = rf3Var.k();
        if (ldaVarK3.p()) {
            iE = -1;
        } else {
            int iH2 = rf3Var.h();
            rf3Var.S();
            int i4 = rf3Var.G;
            if (i4 == 1) {
                i4 = 0;
            }
            rf3Var.S();
            iE = ldaVarK3.e(iH2, i4, rf3Var.H);
        }
        boolean z3 = iE != -1;
        boolean zT = rf3Var.t();
        lda ldaVarK4 = rf3Var.k();
        boolean z4 = !ldaVarK4.p() && ldaVarK4.m(rf3Var.h(), idaVar, 0L).f3014h;
        boolean zP = rf3Var.k().p();
        fo4 fo4Var = new fo4(16);
        xp3 xp3Var = (xp3) fo4Var.a;
        yp3 yp3Var = this.c.a;
        xp3Var.getClass();
        for (int i5 = 0; i5 < yp3Var.a.size(); i5++) {
            xp3Var.a(yp3Var.a(i5));
        }
        boolean z5 = !zV;
        fo4Var.v(4, z5);
        fo4Var.v(5, z && !zV);
        fo4Var.v(6, z2 && !zV);
        fo4Var.v(7, !zP && (z2 || !zT || z) && !zV);
        fo4Var.v(8, z3 && !zV);
        fo4Var.v(9, !zP && (z3 || (zT && z4)) && !zV);
        fo4Var.v(10, z5);
        fo4Var.v(11, z && !zV);
        fo4Var.v(12, z && !zV);
        ju7 ju7Var2 = new ju7(xp3Var.b());
        this.O = ju7Var2;
        if (ju7Var2.equals(ju7Var)) {
            return;
        }
        this.m.c(13, new gf3(this));
    }

    public final void P(int i2, boolean z) {
        xt7 xt7VarA = this.h0;
        int i3 = xt7VarA.n;
        int i4 = (i3 != 1 || z) ? 0 : 1;
        if (xt7VarA.l == z && i3 == i4 && xt7VarA.m == i2) {
            return;
        }
        this.I++;
        if (xt7VarA.p) {
            xt7VarA = xt7VarA.a();
        }
        xt7 xt7VarE = xt7VarA.e(i2, i4, z);
        m5a m5aVar = this.l.f3206h;
        m5aVar.getClass();
        k5a k5aVarB = m5a.b();
        k5aVarB.a = m5aVar.a.obtainMessage(1, z ? 1 : 0, i2 | (i4 << 4));
        k5aVarB.b();
        Q(xt7VarE, 0, false, 5, C.TIME_UNSET, -1, false);
    }

    public final void Q(final xt7 xt7Var, int i2, boolean z, int i3, long j, int i4, boolean z2) {
        Pair pair;
        int i5;
        ud6 ud6Var;
        int i6;
        Object obj;
        ud6 ud6Var2;
        Object obj2;
        int i7;
        long j2;
        long j3;
        long jQ;
        long jQ2;
        Object obj3;
        ud6 ud6Var3;
        Object obj4;
        int i8;
        xt7 xt7Var2 = this.h0;
        this.h0 = xt7Var;
        boolean zEquals = xt7Var2.a.equals(xt7Var.a);
        ida idaVar = this.a;
        gda gdaVar = this.o;
        lda ldaVar = xt7Var2.a;
        xe6 xe6Var = xt7Var2.b;
        lda ldaVar2 = xt7Var.a;
        xe6 xe6Var2 = xt7Var.b;
        int i9 = 2;
        int i10 = 3;
        if (ldaVar2.p() && ldaVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (ldaVar2.p() != ldaVar.p()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else if (!ldaVar.m(ldaVar.g(xe6Var.a, gdaVar).c, idaVar, 0L).a.equals(ldaVar2.m(ldaVar2.g(xe6Var2.a, gdaVar).c, idaVar, 0L).a)) {
            if (z && i3 == 0) {
                i5 = 1;
            } else if (z && i3 == 1) {
                i5 = 2;
            } else {
                if (zEquals) {
                    g0.e();
                    return;
                }
                i5 = 3;
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
        } else if (z && i3 == 0 && xe6Var.d < xe6Var2.d) {
            pair = new Pair(Boolean.TRUE, 0);
        } else {
            pair = (z && i3 == 1 && z2) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        int iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            ud6Var = xt7Var.a.p() ? null : xt7Var.a.m(xt7Var.a.g(xt7Var.b.a, this.o).c, this.a, 0L).b;
            this.g0 = ce6.B;
        } else {
            ud6Var = null;
        }
        if (zBooleanValue || !xt7Var2.j.equals(xt7Var.j)) {
            zd6 zd6VarA = this.g0.a();
            List list = xt7Var.j;
            for (int i11 = 0; i11 < list.size(); i11++) {
                uj6 uj6Var = (uj6) list.get(i11);
                int i12 = 0;
                while (true) {
                    tj6[] tj6VarArr = uj6Var.a;
                    if (i12 < tj6VarArr.length) {
                        tj6VarArr[i12].a(zd6VarA);
                        i12++;
                    }
                }
            }
            this.g0 = new ce6(zd6VarA);
        }
        ce6 ce6VarA = a();
        boolean zEquals2 = ce6VarA.equals(this.P);
        this.P = ce6VarA;
        boolean z3 = xt7Var2.l != xt7Var.l;
        boolean z4 = xt7Var2.e != xt7Var.e;
        if (z4 || z3) {
            R();
        }
        boolean z5 = xt7Var2.g != xt7Var.g;
        if (!zEquals) {
            this.m.c(0, new ie(xt7Var, i2, i10));
        }
        if (z) {
            gda gdaVar2 = new gda();
            if (xt7Var2.a.p()) {
                i6 = i4;
                obj = null;
                ud6Var2 = null;
                obj2 = null;
                i7 = -1;
            } else {
                Object obj5 = xt7Var2.b.a;
                xt7Var2.a.g(obj5, gdaVar2);
                int i13 = gdaVar2.c;
                int iB = xt7Var2.a.b(obj5);
                obj = xt7Var2.a.m(i13, this.a, 0L).a;
                ud6Var2 = this.a.b;
                obj2 = obj5;
                i6 = i13;
                i7 = iB;
            }
            xe6 xe6Var3 = xt7Var2.b;
            if (i3 == 0) {
                boolean zB = xe6Var3.b();
                xe6 xe6Var4 = xt7Var2.b;
                if (zB) {
                    jQ = gdaVar2.a(xe6Var4.b, xe6Var4.c);
                    jQ2 = q(xt7Var2);
                } else {
                    if (xe6Var4.e != -1) {
                        jQ = q(this.h0);
                    } else {
                        j2 = gdaVar2.e;
                        j3 = gdaVar2.d;
                        jQ = j2 + j3;
                    }
                    jQ2 = jQ;
                }
            } else if (xe6Var3.b()) {
                jQ = xt7Var2.s;
                jQ2 = q(xt7Var2);
            } else {
                j2 = gdaVar2.e;
                j3 = xt7Var2.s;
                jQ = j2 + j3;
                jQ2 = jQ;
            }
            long jB0 = jya.b0(jQ);
            long jB1 = jya.b0(jQ2);
            xe6 xe6Var5 = xt7Var2.b;
            ru7 ru7Var = new ru7(obj, i6, ud6Var2, obj2, i7, jB0, jB1, xe6Var5.b, xe6Var5.c);
            ida idaVar2 = this.a;
            int iH = h();
            if (this.h0.a.p()) {
                obj3 = null;
                ud6Var3 = null;
                obj4 = null;
                i8 = -1;
            } else {
                xt7 xt7Var3 = this.h0;
                Object obj6 = xt7Var3.b.a;
                xt7Var3.a.g(obj6, this.o);
                int iB2 = this.h0.a.b(obj6);
                Object obj7 = this.h0.a.m(iH, idaVar2, 0L).a;
                ud6Var3 = idaVar2.b;
                i8 = iB2;
                obj4 = obj6;
                obj3 = obj7;
            }
            long jB2 = jya.b0(j);
            long jB3 = this.h0.b.b() ? jya.b0(q(this.h0)) : jB2;
            xe6 xe6Var6 = this.h0.b;
            this.m.c(11, new z32(i3, ru7Var, new ru7(obj3, iH, ud6Var3, obj4, i8, jB2, jB3, xe6Var6.b, xe6Var6.c), i9));
        } else {
            zBooleanValue = zBooleanValue;
            zEquals2 = zEquals2;
            z4 = z4;
        }
        final int i14 = 4;
        if (zBooleanValue) {
            this.m.c(1, new ie(ud6Var, iIntValue, i14));
        }
        if (xt7Var2.f != xt7Var.f) {
            final int i15 = 0;
            this.m.c(10, new jv5() { // from class: df3
                @Override // defpackage.jv5
                public final void invoke(Object obj8) {
                    int i16 = i15;
                    xt7 xt7Var4 = xt7Var;
                    ou7 ou7Var = (ou7) obj8;
                    switch (i16) {
                        case 0:
                            ou7Var.t(xt7Var4.f);
                            break;
                        case 1:
                            ou7Var.y(xt7Var4.f);
                            break;
                        case 2:
                            ou7Var.n((zha) xt7Var4.f4588i.f);
                            break;
                        case 3:
                            boolean z6 = xt7Var4.g;
                            ou7Var.getClass();
                            ou7Var.k(xt7Var4.g);
                            break;
                        case 4:
                            ou7Var.onPlayerStateChanged(xt7Var4.l, xt7Var4.e);
                            break;
                        case 5:
                            ou7Var.i(xt7Var4.e);
                            break;
                        case 6:
                            ou7Var.f(xt7Var4.l, xt7Var4.m);
                            break;
                        case 7:
                            ou7Var.h(xt7Var4.n);
                            break;
                        case 8:
                            ou7Var.g(xt7Var4.l());
                            break;
                        default:
                            ou7Var.w(xt7Var4.o);
                            break;
                    }
                }
            });
            if (xt7Var.f != null) {
                final int i16 = 1;
                this.m.c(10, new jv5() { // from class: df3
                    @Override // defpackage.jv5
                    public final void invoke(Object obj8) {
                        int i17 = i16;
                        xt7 xt7Var4 = xt7Var;
                        ou7 ou7Var = (ou7) obj8;
                        switch (i17) {
                            case 0:
                                ou7Var.t(xt7Var4.f);
                                break;
                            case 1:
                                ou7Var.y(xt7Var4.f);
                                break;
                            case 2:
                                ou7Var.n((zha) xt7Var4.f4588i.f);
                                break;
                            case 3:
                                boolean z6 = xt7Var4.g;
                                ou7Var.getClass();
                                ou7Var.k(xt7Var4.g);
                                break;
                            case 4:
                                ou7Var.onPlayerStateChanged(xt7Var4.l, xt7Var4.e);
                                break;
                            case 5:
                                ou7Var.i(xt7Var4.e);
                                break;
                            case 6:
                                ou7Var.f(xt7Var4.l, xt7Var4.m);
                                break;
                            case 7:
                                ou7Var.h(xt7Var4.n);
                                break;
                            case 8:
                                ou7Var.g(xt7Var4.l());
                                break;
                            default:
                                ou7Var.w(xt7Var4.o);
                                break;
                        }
                    }
                });
            }
        }
        rha rhaVar = xt7Var2.f4588i;
        rha rhaVar2 = xt7Var.f4588i;
        if (rhaVar != rhaVar2) {
            cc2 cc2Var = this.f4047i;
            Object obj8 = rhaVar2.c;
            cc2Var.getClass();
            final int i17 = 2;
            this.m.c(2, new jv5() { // from class: df3
                @Override // defpackage.jv5
                public final void invoke(Object obj9) {
                    int i18 = i17;
                    xt7 xt7Var4 = xt7Var;
                    ou7 ou7Var = (ou7) obj9;
                    switch (i18) {
                        case 0:
                            ou7Var.t(xt7Var4.f);
                            break;
                        case 1:
                            ou7Var.y(xt7Var4.f);
                            break;
                        case 2:
                            ou7Var.n((zha) xt7Var4.f4588i.f);
                            break;
                        case 3:
                            boolean z6 = xt7Var4.g;
                            ou7Var.getClass();
                            ou7Var.k(xt7Var4.g);
                            break;
                        case 4:
                            ou7Var.onPlayerStateChanged(xt7Var4.l, xt7Var4.e);
                            break;
                        case 5:
                            ou7Var.i(xt7Var4.e);
                            break;
                        case 6:
                            ou7Var.f(xt7Var4.l, xt7Var4.m);
                            break;
                        case 7:
                            ou7Var.h(xt7Var4.n);
                            break;
                        case 8:
                            ou7Var.g(xt7Var4.l());
                            break;
                        default:
                            ou7Var.w(xt7Var4.o);
                            break;
                    }
                }
            });
        }
        if (!zEquals2) {
            this.m.c(14, new l52(this.P, 13));
        }
        if (z5) {
            final int i18 = 3;
            this.m.c(3, new jv5() { // from class: df3
                @Override // defpackage.jv5
                public final void invoke(Object obj9) {
                    int i19 = i18;
                    xt7 xt7Var4 = xt7Var;
                    ou7 ou7Var = (ou7) obj9;
                    switch (i19) {
                        case 0:
                            ou7Var.t(xt7Var4.f);
                            break;
                        case 1:
                            ou7Var.y(xt7Var4.f);
                            break;
                        case 2:
                            ou7Var.n((zha) xt7Var4.f4588i.f);
                            break;
                        case 3:
                            boolean z6 = xt7Var4.g;
                            ou7Var.getClass();
                            ou7Var.k(xt7Var4.g);
                            break;
                        case 4:
                            ou7Var.onPlayerStateChanged(xt7Var4.l, xt7Var4.e);
                            break;
                        case 5:
                            ou7Var.i(xt7Var4.e);
                            break;
                        case 6:
                            ou7Var.f(xt7Var4.l, xt7Var4.m);
                            break;
                        case 7:
                            ou7Var.h(xt7Var4.n);
                            break;
                        case 8:
                            ou7Var.g(xt7Var4.l());
                            break;
                        default:
                            ou7Var.w(xt7Var4.o);
                            break;
                    }
                }
            });
        }
        if (z4 || z3) {
            this.m.c(-1, new jv5() { // from class: df3
                @Override // defpackage.jv5
                public final void invoke(Object obj9) {
                    int i19 = i14;
                    xt7 xt7Var4 = xt7Var;
                    ou7 ou7Var = (ou7) obj9;
                    switch (i19) {
                        case 0:
                            ou7Var.t(xt7Var4.f);
                            break;
                        case 1:
                            ou7Var.y(xt7Var4.f);
                            break;
                        case 2:
                            ou7Var.n((zha) xt7Var4.f4588i.f);
                            break;
                        case 3:
                            boolean z6 = xt7Var4.g;
                            ou7Var.getClass();
                            ou7Var.k(xt7Var4.g);
                            break;
                        case 4:
                            ou7Var.onPlayerStateChanged(xt7Var4.l, xt7Var4.e);
                            break;
                        case 5:
                            ou7Var.i(xt7Var4.e);
                            break;
                        case 6:
                            ou7Var.f(xt7Var4.l, xt7Var4.m);
                            break;
                        case 7:
                            ou7Var.h(xt7Var4.n);
                            break;
                        case 8:
                            ou7Var.g(xt7Var4.l());
                            break;
                        default:
                            ou7Var.w(xt7Var4.o);
                            break;
                    }
                }
            });
        }
        final int i19 = 5;
        if (z4) {
            this.m.c(4, new jv5() { // from class: df3
                @Override // defpackage.jv5
                public final void invoke(Object obj9) {
                    int i110 = i19;
                    xt7 xt7Var4 = xt7Var;
                    ou7 ou7Var = (ou7) obj9;
                    switch (i110) {
                        case 0:
                            ou7Var.t(xt7Var4.f);
                            break;
                        case 1:
                            ou7Var.y(xt7Var4.f);
                            break;
                        case 2:
                            ou7Var.n((zha) xt7Var4.f4588i.f);
                            break;
                        case 3:
                            boolean z6 = xt7Var4.g;
                            ou7Var.getClass();
                            ou7Var.k(xt7Var4.g);
                            break;
                        case 4:
                            ou7Var.onPlayerStateChanged(xt7Var4.l, xt7Var4.e);
                            break;
                        case 5:
                            ou7Var.i(xt7Var4.e);
                            break;
                        case 6:
                            ou7Var.f(xt7Var4.l, xt7Var4.m);
                            break;
                        case 7:
                            ou7Var.h(xt7Var4.n);
                            break;
                        case 8:
                            ou7Var.g(xt7Var4.l());
                            break;
                        default:
                            ou7Var.w(xt7Var4.o);
                            break;
                    }
                }
            });
        }
        final int i20 = 6;
        if (z3 || xt7Var2.m != xt7Var.m) {
            this.m.c(5, new jv5() { // from class: df3
                @Override // defpackage.jv5
                public final void invoke(Object obj9) {
                    int i110 = i20;
                    xt7 xt7Var4 = xt7Var;
                    ou7 ou7Var = (ou7) obj9;
                    switch (i110) {
                        case 0:
                            ou7Var.t(xt7Var4.f);
                            break;
                        case 1:
                            ou7Var.y(xt7Var4.f);
                            break;
                        case 2:
                            ou7Var.n((zha) xt7Var4.f4588i.f);
                            break;
                        case 3:
                            boolean z6 = xt7Var4.g;
                            ou7Var.getClass();
                            ou7Var.k(xt7Var4.g);
                            break;
                        case 4:
                            ou7Var.onPlayerStateChanged(xt7Var4.l, xt7Var4.e);
                            break;
                        case 5:
                            ou7Var.i(xt7Var4.e);
                            break;
                        case 6:
                            ou7Var.f(xt7Var4.l, xt7Var4.m);
                            break;
                        case 7:
                            ou7Var.h(xt7Var4.n);
                            break;
                        case 8:
                            ou7Var.g(xt7Var4.l());
                            break;
                        default:
                            ou7Var.w(xt7Var4.o);
                            break;
                    }
                }
            });
        }
        final int i21 = 7;
        if (xt7Var2.n != xt7Var.n) {
            this.m.c(6, new jv5() { // from class: df3
                @Override // defpackage.jv5
                public final void invoke(Object obj9) {
                    int i110 = i21;
                    xt7 xt7Var4 = xt7Var;
                    ou7 ou7Var = (ou7) obj9;
                    switch (i110) {
                        case 0:
                            ou7Var.t(xt7Var4.f);
                            break;
                        case 1:
                            ou7Var.y(xt7Var4.f);
                            break;
                        case 2:
                            ou7Var.n((zha) xt7Var4.f4588i.f);
                            break;
                        case 3:
                            boolean z6 = xt7Var4.g;
                            ou7Var.getClass();
                            ou7Var.k(xt7Var4.g);
                            break;
                        case 4:
                            ou7Var.onPlayerStateChanged(xt7Var4.l, xt7Var4.e);
                            break;
                        case 5:
                            ou7Var.i(xt7Var4.e);
                            break;
                        case 6:
                            ou7Var.f(xt7Var4.l, xt7Var4.m);
                            break;
                        case 7:
                            ou7Var.h(xt7Var4.n);
                            break;
                        case 8:
                            ou7Var.g(xt7Var4.l());
                            break;
                        default:
                            ou7Var.w(xt7Var4.o);
                            break;
                    }
                }
            });
        }
        if (xt7Var2.l() != xt7Var.l()) {
            final int i22 = 8;
            this.m.c(7, new jv5() { // from class: df3
                @Override // defpackage.jv5
                public final void invoke(Object obj9) {
                    int i110 = i22;
                    xt7 xt7Var4 = xt7Var;
                    ou7 ou7Var = (ou7) obj9;
                    switch (i110) {
                        case 0:
                            ou7Var.t(xt7Var4.f);
                            break;
                        case 1:
                            ou7Var.y(xt7Var4.f);
                            break;
                        case 2:
                            ou7Var.n((zha) xt7Var4.f4588i.f);
                            break;
                        case 3:
                            boolean z6 = xt7Var4.g;
                            ou7Var.getClass();
                            ou7Var.k(xt7Var4.g);
                            break;
                        case 4:
                            ou7Var.onPlayerStateChanged(xt7Var4.l, xt7Var4.e);
                            break;
                        case 5:
                            ou7Var.i(xt7Var4.e);
                            break;
                        case 6:
                            ou7Var.f(xt7Var4.l, xt7Var4.m);
                            break;
                        case 7:
                            ou7Var.h(xt7Var4.n);
                            break;
                        case 8:
                            ou7Var.g(xt7Var4.l());
                            break;
                        default:
                            ou7Var.w(xt7Var4.o);
                            break;
                    }
                }
            });
        }
        if (!xt7Var2.o.equals(xt7Var.o)) {
            final int i23 = 9;
            this.m.c(12, new jv5() { // from class: df3
                @Override // defpackage.jv5
                public final void invoke(Object obj9) {
                    int i110 = i23;
                    xt7 xt7Var4 = xt7Var;
                    ou7 ou7Var = (ou7) obj9;
                    switch (i110) {
                        case 0:
                            ou7Var.t(xt7Var4.f);
                            break;
                        case 1:
                            ou7Var.y(xt7Var4.f);
                            break;
                        case 2:
                            ou7Var.n((zha) xt7Var4.f4588i.f);
                            break;
                        case 3:
                            boolean z6 = xt7Var4.g;
                            ou7Var.getClass();
                            ou7Var.k(xt7Var4.g);
                            break;
                        case 4:
                            ou7Var.onPlayerStateChanged(xt7Var4.l, xt7Var4.e);
                            break;
                        case 5:
                            ou7Var.i(xt7Var4.e);
                            break;
                        case 6:
                            ou7Var.f(xt7Var4.l, xt7Var4.m);
                            break;
                        case 7:
                            ou7Var.h(xt7Var4.n);
                            break;
                        case 8:
                            ou7Var.g(xt7Var4.l());
                            break;
                        default:
                            ou7Var.w(xt7Var4.o);
                            break;
                    }
                }
            });
        }
        O();
        this.m.b();
        if (xt7Var2.p != xt7Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((lf3) it.next()).a.R();
            }
        }
    }

    public final void R() {
        int iP = p();
        pm1 pm1Var = this.D;
        pm1 pm1Var2 = this.C;
        boolean z = false;
        if (iP != 1) {
            if (iP == 2 || iP == 3) {
                S();
                boolean z2 = this.h0.p;
                if (o() && !z2) {
                    z = true;
                }
                pm1Var2.d(z);
                pm1Var.d(o());
                return;
            }
            if (iP != 4) {
                g0.e();
                return;
            }
        }
        pm1Var2.d(false);
        pm1Var.d(false);
    }

    public final void S() {
        this.d.a();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.t;
        if (threadCurrentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            int i2 = jya.a;
            Locale locale = Locale.US;
            String strI = jl5.i("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.c0) {
                j2b.h(strI);
            } else {
                te6.K0(strI, this.d0 ? null : new IllegalStateException());
                this.d0 = true;
            }
        }
    }

    public final ce6 a() {
        lda ldaVarK = k();
        if (ldaVarK.p()) {
            return this.g0;
        }
        ud6 ud6Var = ldaVarK.m(h(), this.a, 0L).b;
        zd6 zd6VarA = this.g0.a();
        ce6 ce6Var = ud6Var.d;
        if (ce6Var != null) {
            ImmutableList immutableList = ce6Var.A;
            byte[] bArr = ce6Var.f;
            CharSequence charSequence = ce6Var.a;
            if (charSequence != null) {
                zd6VarA.a = charSequence;
            }
            CharSequence charSequence2 = ce6Var.b;
            if (charSequence2 != null) {
                zd6VarA.b = charSequence2;
            }
            CharSequence charSequence3 = ce6Var.c;
            if (charSequence3 != null) {
                zd6VarA.c = charSequence3;
            }
            CharSequence charSequence4 = ce6Var.d;
            if (charSequence4 != null) {
                zd6VarA.d = charSequence4;
            }
            CharSequence charSequence5 = ce6Var.e;
            if (charSequence5 != null) {
                zd6VarA.e = charSequence5;
            }
            if (bArr != null) {
                Integer num = ce6Var.g;
                zd6VarA.f = bArr == null ? null : (byte[]) bArr.clone();
                zd6VarA.g = num;
            }
            Integer num2 = ce6Var.f428h;
            if (num2 != null) {
                zd6VarA.f4720h = num2;
            }
            Integer num3 = ce6Var.f429i;
            if (num3 != null) {
                zd6VarA.f4721i = num3;
            }
            Integer num4 = ce6Var.j;
            if (num4 != null) {
                zd6VarA.j = num4;
            }
            Boolean bool = ce6Var.k;
            if (bool != null) {
                zd6VarA.k = bool;
            }
            Integer num5 = ce6Var.l;
            if (num5 != null) {
                zd6VarA.l = num5;
            }
            Integer num6 = ce6Var.m;
            if (num6 != null) {
                zd6VarA.l = num6;
            }
            Integer num7 = ce6Var.n;
            if (num7 != null) {
                zd6VarA.m = num7;
            }
            Integer num8 = ce6Var.o;
            if (num8 != null) {
                zd6VarA.n = num8;
            }
            Integer num9 = ce6Var.p;
            if (num9 != null) {
                zd6VarA.o = num9;
            }
            Integer num10 = ce6Var.q;
            if (num10 != null) {
                zd6VarA.p = num10;
            }
            Integer num11 = ce6Var.r;
            if (num11 != null) {
                zd6VarA.q = num11;
            }
            CharSequence charSequence6 = ce6Var.s;
            if (charSequence6 != null) {
                zd6VarA.r = charSequence6;
            }
            CharSequence charSequence7 = ce6Var.t;
            if (charSequence7 != null) {
                zd6VarA.s = charSequence7;
            }
            CharSequence charSequence8 = ce6Var.u;
            if (charSequence8 != null) {
                zd6VarA.t = charSequence8;
            }
            Integer num12 = ce6Var.v;
            if (num12 != null) {
                zd6VarA.u = num12;
            }
            Integer num13 = ce6Var.w;
            if (num13 != null) {
                zd6VarA.v = num13;
            }
            CharSequence charSequence9 = ce6Var.x;
            if (charSequence9 != null) {
                zd6VarA.w = charSequence9;
            }
            CharSequence charSequence10 = ce6Var.y;
            if (charSequence10 != null) {
                zd6VarA.x = charSequence10;
            }
            Integer num14 = ce6Var.z;
            if (num14 != null) {
                zd6VarA.y = num14;
            }
            if (!immutableList.isEmpty()) {
                zd6VarA.z = ImmutableList.copyOf((Collection) immutableList);
            }
        }
        return new ce6(zd6VarA);
    }

    public final void b() {
        S();
        C();
        M(null);
        z(0, 0);
    }

    public final jy7 c(hy7 hy7Var) {
        int iM = m(this.h0);
        lda ldaVar = this.h0.a;
        if (iM == -1) {
            iM = 0;
        }
        a aVar = this.l;
        return new jy7(aVar, hy7Var, ldaVar, iM, aVar.j);
    }

    public final long d() {
        S();
        if (this.h0.a.p()) {
            return this.j0;
        }
        xt7 xt7Var = this.h0;
        long j = 0;
        if (xt7Var.k.d != xt7Var.b.d) {
            return jya.b0(xt7Var.a.m(h(), this.a, 0L).l);
        }
        long j2 = xt7Var.q;
        if (this.h0.k.b()) {
            xt7 xt7Var2 = this.h0;
            xt7Var2.a.g(xt7Var2.k.a, this.o).d(this.h0.k.b);
        } else {
            j = j2;
        }
        xt7 xt7Var3 = this.h0;
        lda ldaVar = xt7Var3.a;
        Object obj = xt7Var3.k.a;
        gda gdaVar = this.o;
        ldaVar.g(obj, gdaVar);
        return jya.b0(j + gdaVar.e);
    }

    public final long e(xt7 xt7Var) {
        xe6 xe6Var = xt7Var.b;
        long j = xt7Var.c;
        lda ldaVar = xt7Var.a;
        if (!xe6Var.b()) {
            return jya.b0(j(xt7Var));
        }
        Object obj = xt7Var.b.a;
        gda gdaVar = this.o;
        ldaVar.g(obj, gdaVar);
        if (j == C.TIME_UNSET) {
            return jya.b0(ldaVar.m(m(xt7Var), this.a, 0L).k);
        }
        return jya.b0(j) + jya.b0(gdaVar.e);
    }

    public final int f() {
        S();
        if (v()) {
            return this.h0.b.b;
        }
        return -1;
    }

    public final int g() {
        S();
        if (v()) {
            return this.h0.b.c;
        }
        return -1;
    }

    public final int h() {
        S();
        int iM = m(this.h0);
        if (iM == -1) {
            return 0;
        }
        return iM;
    }

    public final long i() {
        S();
        return jya.b0(j(this.h0));
    }

    public final long j(xt7 xt7Var) {
        if (xt7Var.a.p()) {
            return jya.O(this.j0);
        }
        long jK = xt7Var.p ? xt7Var.k() : xt7Var.s;
        if (xt7Var.b.b()) {
            return jK;
        }
        lda ldaVar = xt7Var.a;
        Object obj = xt7Var.b.a;
        gda gdaVar = this.o;
        ldaVar.g(obj, gdaVar);
        return jK + gdaVar.e;
    }

    public final lda k() {
        S();
        return this.h0.a;
    }

    public final zha l() {
        S();
        return (zha) this.h0.f4588i.f;
    }

    public final int m(xt7 xt7Var) {
        return xt7Var.a.p() ? this.i0 : xt7Var.a.g(xt7Var.b.a, this.o).c;
    }

    public final long n() {
        S();
        if (!v()) {
            lda ldaVarK = k();
            return ldaVarK.p() ? C.TIME_UNSET : jya.b0(ldaVarK.m(h(), this.a, 0L).l);
        }
        xt7 xt7Var = this.h0;
        xe6 xe6Var = xt7Var.b;
        lda ldaVar = xt7Var.a;
        Object obj = xe6Var.a;
        gda gdaVar = this.o;
        ldaVar.g(obj, gdaVar);
        return jya.b0(gdaVar.a(xe6Var.b, xe6Var.c));
    }

    public final boolean o() {
        S();
        return this.h0.l;
    }

    public final int p() {
        S();
        return this.h0.e;
    }

    public final pb2 r() {
        S();
        return this.f4047i.c();
    }

    public final boolean s(int i2) {
        S();
        return this.O.a.a.get(i2);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public final void setImageOutput(ImageOutput imageOutput) {
        S();
        G(4, 15, imageOutput);
    }

    public final boolean t() {
        lda ldaVarK = k();
        return !ldaVarK.p() && ldaVarK.m(h(), this.a, 0L).a();
    }

    public final boolean u() {
        if (p() != 3 || !o()) {
            return false;
        }
        S();
        return this.h0.n == 0;
    }

    public final boolean v() {
        S();
        return this.h0.b.b();
    }

    public final xt7 x(xt7 xt7Var, lda ldaVar, Pair pair) {
        bxb.h(ldaVar.p() || pair != null);
        lda ldaVar2 = xt7Var.a;
        long jE = e(xt7Var);
        xt7 xt7VarI = xt7Var.i(ldaVar);
        if (ldaVar.p()) {
            xe6 xe6Var = xt7.u;
            long jO = jya.O(this.j0);
            xt7 xt7VarC = xt7VarI.d(xe6Var, jO, jO, jO, 0L, wga.d, this.b, ImmutableList.of()).c(xe6Var);
            xt7VarC.q = xt7VarC.s;
            return xt7VarC;
        }
        Object obj = xt7VarI.b.a;
        boolean zEquals = obj.equals(pair.first);
        xe6 xe6Var2 = !zEquals ? new xe6(pair.first) : xt7VarI.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jO2 = jya.O(jE);
        if (!ldaVar2.p()) {
            jO2 -= ldaVar2.g(obj, this.o).e;
        }
        if (!zEquals || jLongValue < jO2) {
            xe6 xe6Var3 = xe6Var2;
            bxb.m(!xe6Var3.b());
            xt7 xt7VarC2 = xt7VarI.d(xe6Var3, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? wga.d : xt7VarI.f4587h, !zEquals ? this.b : xt7VarI.f4588i, !zEquals ? ImmutableList.of() : xt7VarI.j).c(xe6Var3);
            xt7VarC2.q = jLongValue;
            return xt7VarC2;
        }
        if (jLongValue != jO2) {
            xe6 xe6Var4 = xe6Var2;
            bxb.m(!xe6Var4.b());
            long jMax = Math.max(0L, xt7VarI.r - (jLongValue - jO2));
            long j = xt7VarI.q;
            if (xt7VarI.k.equals(xt7VarI.b)) {
                j = jLongValue + jMax;
            }
            xt7 xt7VarD = xt7VarI.d(xe6Var4, jLongValue, jLongValue, jLongValue, jMax, xt7VarI.f4587h, xt7VarI.f4588i, xt7VarI.j);
            xt7VarD.q = j;
            return xt7VarD;
        }
        int iB = ldaVar.b(xt7VarI.k.a);
        if (iB != -1 && ldaVar.f(iB, this.o, false).c == ldaVar.g(xe6Var2.a, this.o).c) {
            return xt7VarI;
        }
        ldaVar.g(xe6Var2.a, this.o);
        boolean zB = xe6Var2.b();
        gda gdaVar = this.o;
        long jA = zB ? gdaVar.a(xe6Var2.b, xe6Var2.c) : gdaVar.d;
        xe6 xe6Var5 = xe6Var2;
        xt7 xt7VarC3 = xt7VarI.d(xe6Var5, xt7VarI.s, xt7VarI.s, xt7VarI.d, jA - xt7VarI.s, xt7VarI.f4587h, xt7VarI.f4588i, xt7VarI.j).c(xe6Var5);
        xt7VarC3.q = jA;
        return xt7VarC3;
    }

    public final Pair y(lda ldaVar, int i2, long j) {
        if (ldaVar.p()) {
            this.i0 = i2;
            if (j == C.TIME_UNSET) {
                j = 0;
            }
            this.j0 = j;
            return null;
        }
        if (i2 == -1 || i2 >= ldaVar.o()) {
            i2 = ldaVar.a(this.H);
            j = jya.b0(ldaVar.m(i2, this.a, 0L).k);
        }
        return ldaVar.i(this.a, this.o, i2, jya.O(j));
    }

    public final void z(int i2, int i3) {
        lm9 lm9Var = this.X;
        if (i2 == lm9Var.a && i3 == lm9Var.b) {
            return;
        }
        this.X = new lm9(i2, i3);
        this.m.e(24, new y7(i2, i3, 1));
        G(2, 14, new lm9(i2, i3));
    }
}
