package io.bidmachine.media3.exoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.af0;
import defpackage.ag3;
import defpackage.au7;
import defpackage.b17;
import defpackage.bxb;
import defpackage.cc2;
import defpackage.cf3;
import defpackage.d20;
import defpackage.e52;
import defpackage.eda;
import defpackage.eu6;
import defpackage.ev4;
import defpackage.f18;
import defpackage.fg3;
import defpackage.g18;
import defpackage.gda;
import defpackage.gf3;
import defpackage.gx8;
import defpackage.h5a;
import defpackage.h92;
import defpackage.he6;
import defpackage.i92;
import defpackage.ida;
import defpackage.j2b;
import defpackage.j92;
import defpackage.je6;
import defpackage.jna;
import defpackage.jy7;
import defpackage.jya;
import defpackage.k2a;
import defpackage.k5a;
import defpackage.l52;
import defpackage.ld2;
import defpackage.ld6;
import defpackage.lda;
import defpackage.le6;
import defpackage.m5a;
import defpackage.m62;
import defpackage.m92;
import defpackage.mb6;
import defpackage.ms8;
import defpackage.o99;
import defpackage.oe6;
import defpackage.ok9;
import defpackage.os8;
import defpackage.pb9;
import defpackage.q52;
import defpackage.qe6;
import defpackage.qo2;
import defpackage.rf3;
import defpackage.rha;
import defpackage.rk6;
import defpackage.s20;
import defpackage.tb2;
import defpackage.te6;
import defpackage.tf6;
import defpackage.tg0;
import defpackage.tj6;
import defpackage.u20;
import defpackage.ud6;
import defpackage.uf3;
import defpackage.uf6;
import defpackage.uj6;
import defpackage.w49;
import defpackage.wf3;
import defpackage.wf6;
import defpackage.wga;
import defpackage.wv5;
import defpackage.xe6;
import defpackage.xt7;
import defpackage.yf6;
import defpackage.yw5;
import defpackage.yz0;
import defpackage.zf3;
import defpackage.zha;
import defpackage.zt9;
import defpackage.zw5;
import defpackage.zx7;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.datasource.DataSourceException;
import io.bidmachine.media3.exoplayer.drm.DrmSession$DrmSessionException;
import io.bidmachine.media3.exoplayer.source.BehindLiveWindowException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class a implements Handler.Callback, he6 {
    public static final long a0 = jya.b0(10000);
    public o99 A;
    public xt7 B;
    public eu6 C;
    public boolean D;
    public boolean F;
    public boolean G;
    public boolean I;
    public int J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public int O;
    public ag3 P;
    public long Q;
    public long R;
    public int S;
    public boolean T;
    public ExoPlaybackException U;
    public cf3 W;
    public boolean Y;
    public final os8[] a;
    public final tg0[] b;
    public final boolean[] c;
    public final cc2 d;
    public final rha e;
    public final j92 f;
    public final m62 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m5a f3206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b17 f3207i;
    public final Looper j;
    public final ida k;
    public final gda l;
    public final long m;
    public final m92 n;
    public final ArrayList o;
    public final h5a p;
    public final gf3 q;
    public final qe6 r;
    public final yf6 s;
    public final h92 t;
    public final long u;
    public final zx7 v;
    public final q52 w;
    public final m5a x;
    public final boolean y;
    public final u20 z;
    public long X = C.TIME_UNSET;
    public boolean E = false;
    public float Z = 1.0f;
    public long V = C.TIME_UNSET;
    public long H = C.TIME_UNSET;

    public a(Context context, tg0[] tg0VarArr, tg0[] tg0VarArr2, cc2 cc2Var, rha rhaVar, j92 j92Var, m62 m62Var, int i2, boolean z, q52 q52Var, o99 o99Var, h92 h92Var, long j, Looper looper, h5a h5aVar, gf3 gf3Var, zx7 zx7Var, cf3 cf3Var) {
        Looper looper2;
        this.q = gf3Var;
        this.d = cc2Var;
        this.e = rhaVar;
        this.f = j92Var;
        this.g = m62Var;
        this.J = i2;
        this.K = z;
        this.A = o99Var;
        this.t = h92Var;
        this.u = j;
        boolean z2 = false;
        this.p = h5aVar;
        this.v = zx7Var;
        this.W = cf3Var;
        this.w = q52Var;
        this.m = j92Var.g;
        eda edaVar = lda.a;
        xt7 xt7VarJ = xt7.j(rhaVar);
        this.B = xt7VarJ;
        this.C = new eu6(xt7VarJ);
        this.b = new tg0[tg0VarArr.length];
        this.c = new boolean[tg0VarArr.length];
        cc2Var.getClass();
        this.a = new os8[tg0VarArr.length];
        boolean z3 = false;
        for (int i3 = 0; i3 < tg0VarArr.length; i3++) {
            tg0 tg0Var = tg0VarArr[i3];
            tg0Var.e = i3;
            tg0Var.f = zx7Var;
            tg0Var.g = h5aVar;
            this.b[i3] = tg0Var;
            tg0 tg0Var2 = this.b[i3];
            synchronized (tg0Var2.a) {
                tg0Var2.q = cc2Var;
            }
            tg0 tg0Var3 = tg0VarArr2[i3];
            if (tg0Var3 != null) {
                tg0Var3.e = tg0VarArr.length + i3;
                tg0Var3.f = zx7Var;
                tg0Var3.g = h5aVar;
                z3 = true;
            }
            os8[] os8VarArr = this.a;
            tg0 tg0Var4 = tg0VarArr[i3];
            os8 os8Var = new os8();
            os8Var.e = tg0Var4;
            os8Var.c = i3;
            os8Var.f = tg0Var3;
            os8Var.d = 0;
            os8Var.a = false;
            os8Var.b = false;
            os8VarArr[i3] = os8Var;
        }
        this.y = z3;
        this.n = new m92(this, h5aVar);
        this.o = new ArrayList();
        this.k = new ida();
        this.l = new gda();
        cc2Var.a = this;
        cc2Var.b = m62Var;
        this.T = true;
        m5a m5aVarA = h5aVar.a(looper, null);
        this.x = m5aVarA;
        this.r = new qe6(q52Var, m5aVarA, new l52(this, 24), cf3Var);
        this.s = new yf6(this, q52Var, m5aVarA, zx7Var);
        b17 b17Var = new b17(4);
        this.f3207i = b17Var;
        synchronized (b17Var.e) {
            try {
                if (((Looper) b17Var.c) == null) {
                    if (b17Var.b == 0 && ((HandlerThread) b17Var.d) == null) {
                        z2 = true;
                    }
                    bxb.m(z2);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    b17Var.d = handlerThread;
                    handlerThread.start();
                    b17Var.c = ((HandlerThread) b17Var.d).getLooper();
                }
                b17Var.b++;
                looper2 = (Looper) b17Var.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.j = looper2;
        this.f3206h = h5aVar.a(looper2, this);
        this.z = new u20(context, looper2, this);
    }

    public static Pair P(lda ldaVar, ag3 ag3Var, boolean z, int i2, boolean z2, ida idaVar, gda gdaVar) {
        int iQ;
        lda ldaVar2 = ag3Var.a;
        if (ldaVar.p()) {
            return null;
        }
        lda ldaVar3 = ldaVar2.p() ? ldaVar : ldaVar2;
        try {
            Pair pairI = ldaVar3.i(idaVar, gdaVar, ag3Var.b, ag3Var.c);
            if (!ldaVar.equals(ldaVar3)) {
                if (ldaVar.b(pairI.first) == -1) {
                    if (!z || (iQ = Q(idaVar, gdaVar, i2, z2, pairI.first, ldaVar3, ldaVar)) == -1) {
                        return null;
                    }
                    return ldaVar.i(idaVar, gdaVar, iQ, C.TIME_UNSET);
                }
                if (ldaVar3.g(pairI.first, gdaVar).f && ldaVar3.m(gdaVar.c, idaVar, 0L).m == ldaVar3.b(pairI.first)) {
                    return ldaVar.i(idaVar, gdaVar, ldaVar.g(pairI.first, gdaVar).c, ag3Var.c);
                }
            }
            return pairI;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int Q(ida idaVar, gda gdaVar, int i2, boolean z, Object obj, lda ldaVar, lda ldaVar2) {
        lda ldaVar3 = ldaVar;
        Object obj2 = ldaVar3.m(ldaVar3.g(obj, gdaVar).c, idaVar, 0L).a;
        for (int i3 = 0; i3 < ldaVar2.o(); i3++) {
            if (ldaVar2.m(i3, idaVar, 0L).a.equals(obj2)) {
                return i3;
            }
        }
        int iB = ldaVar3.b(obj);
        int iH = ldaVar3.h();
        int iB2 = -1;
        int i4 = 0;
        while (i4 < iH && iB2 == -1) {
            lda ldaVar4 = ldaVar3;
            int iD = ldaVar4.d(iB, gdaVar, idaVar, i2, z);
            if (iD == -1) {
                break;
            }
            iB2 = ldaVar2.b(ldaVar4.l(iD));
            i4++;
            ldaVar3 = ldaVar4;
            iB = iD;
        }
        if (iB2 == -1) {
            return -1;
        }
        return ldaVar2.f(iB2, gdaVar, false).c;
    }

    public static boolean x(le6 le6Var) {
        if (le6Var != null) {
            try {
                je6 je6Var = le6Var.a;
                if (le6Var.e) {
                    for (w49 w49Var : le6Var.c) {
                        if (w49Var != null) {
                            w49Var.maybeThrowError();
                        }
                    }
                } else {
                    je6Var.maybeThrowPrepareError();
                }
                if ((!le6Var.e ? 0L : je6Var.getNextLoadPositionUs()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final void A() {
        qe6 qe6Var = this.r;
        qe6Var.k();
        le6 le6Var = qe6Var.m;
        if (le6Var != null) {
            je6 je6Var = le6Var.a;
            if ((!le6Var.d || le6Var.e) && !je6Var.isLoading()) {
                lda ldaVar = this.B.a;
                if (le6Var.e) {
                    je6Var.getBufferedPositionUs();
                }
                Iterator it = this.f.f3380h.values().iterator();
                while (it.hasNext()) {
                    if (((i92) it.next()).a) {
                        return;
                    }
                }
                if (!le6Var.d) {
                    long j = le6Var.g.b;
                    le6Var.d = true;
                    je6Var.g(this, j);
                    return;
                }
                yw5 yw5Var = new yw5();
                yw5Var.a = this.Q - le6Var.p;
                float f = this.n.getPlaybackParameters().a;
                bxb.h(f > 0.0f || f == -3.4028235E38f);
                yw5Var.b = f;
                long j2 = this.H;
                bxb.h(j2 >= 0 || j2 == C.TIME_UNSET);
                yw5Var.c = j2;
                zw5 zw5Var = new zw5(yw5Var);
                bxb.m(le6Var.m == null);
                je6Var.i(zw5Var);
            }
        }
    }

    public final void B() {
        eu6 eu6Var = this.C;
        xt7 xt7Var = this.B;
        boolean z = eu6Var.c | (((xt7) eu6Var.e) != xt7Var);
        eu6Var.c = z;
        eu6Var.e = xt7Var;
        if (z) {
            rf3 rf3Var = this.q.a;
            rf3Var.j.c(new ld2(13, rf3Var, eu6Var));
            this.C = new eu6(this.B);
        }
    }

    public final void C(int i2) {
        os8 os8Var = this.a[i2];
        try {
            le6 le6Var = this.r.f3958i;
            le6Var.getClass();
            tg0 tg0VarD = os8Var.d(le6Var);
            tg0VarD.getClass();
            w49 w49Var = tg0VarD.f4198i;
            w49Var.getClass();
            w49Var.maybeThrowError();
        } catch (IOException | RuntimeException e) {
            int i3 = ((tg0) os8Var.e).b;
            if (i3 != 3 && i3 != 5) {
                throw e;
            }
            rha rhaVar = this.r.f3958i.o;
            te6.c0("ExoPlayerImplInternal", "Disabling track due to error: ".concat(b.c(((fg3[]) rhaVar.e)[i2].getSelectedFormat())), e);
            rha rhaVar2 = new rha((ms8[]) ((ms8[]) rhaVar.d).clone(), (fg3[]) ((fg3[]) rhaVar.e).clone(), (zha) rhaVar.f, rhaVar.c);
            ((ms8[]) rhaVar2.d)[i2] = null;
            ((fg3[]) rhaVar2.e)[i2] = null;
            e(i2);
            le6 le6Var2 = this.r.f3958i;
            le6Var2.a(rhaVar2, this.B.s, false, new boolean[le6Var2.j.length]);
        }
    }

    public final void D(int i2, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i2] != z) {
            zArr[i2] = z;
            this.x.c(new s20(this, i2, z));
        }
    }

    public final void E() throws Throwable {
        t(this.s.e(), true);
    }

    public final void F() {
        this.C.c(1);
        throw null;
    }

    public final void G() {
        this.C.c(1);
        L(false, false, false, true);
        j92 j92Var = this.f;
        HashMap map = j92Var.f3380h;
        long id = Thread.currentThread().getId();
        long j = j92Var.f3381i;
        bxb.l("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        j92Var.f3381i = id;
        zx7 zx7Var = this.v;
        if (!map.containsKey(zx7Var)) {
            map.put(zx7Var, new i92());
        }
        i92 i92Var = (i92) map.get(zx7Var);
        i92Var.getClass();
        int i2 = j92Var.f;
        if (i2 == -1) {
            i2 = C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        i92Var.b = i2;
        i92Var.a = false;
        h0(this.B.a.p() ? 4 : 2);
        xt7 xt7Var = this.B;
        boolean z = xt7Var.l;
        s0(this.z.c(xt7Var.e, z), xt7Var.n, xt7Var.m, z);
        m62 m62Var = this.g;
        m62Var.getClass();
        yf6 yf6Var = this.s;
        ArrayList arrayList = (ArrayList) yf6Var.b;
        bxb.m(!yf6Var.g);
        yf6Var.m = m62Var;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            wf6 wf6Var = (wf6) arrayList.get(i3);
            yf6Var.j(wf6Var);
            ((HashSet) yf6Var.f).add(wf6Var);
        }
        yf6Var.g = true;
        this.f3206h.e(2);
    }

    public final void H() {
        tb2 tb2Var;
        try {
            L(true, false, true, false);
            I();
            j92 j92Var = this.f;
            if (j92Var.f3380h.remove(this.v) != null) {
                j92Var.d();
            }
            if (j92Var.f3380h.isEmpty()) {
                j92Var.f3381i = -1L;
            }
            u20 u20Var = this.z;
            u20Var.c = null;
            u20Var.a();
            u20Var.b(0);
            cc2 cc2Var = this.d;
            cc2Var.getClass();
            if (jya.a >= 32 && (tb2Var = cc2Var.g) != null) {
                tb2Var.f();
            }
            cc2Var.a = null;
            cc2Var.b = null;
            h0(1);
            this.f3207i.e();
            synchronized (this) {
                this.D = true;
                notifyAll();
            }
        } catch (Throwable th) {
            this.f3207i.e();
            synchronized (this) {
                this.D = true;
                notifyAll();
                throw th;
            }
        }
    }

    public final void I() {
        for (int i2 = 0; i2 < this.a.length; i2++) {
            tg0 tg0Var = this.b[i2];
            synchronized (tg0Var.a) {
                tg0Var.q = null;
            }
            os8 os8Var = this.a[i2];
            tg0 tg0Var2 = (tg0) os8Var.e;
            bxb.m(tg0Var2.f4197h == 0);
            tg0Var2.o();
            os8Var.a = false;
            tg0 tg0Var3 = (tg0) os8Var.f;
            if (tg0Var3 != null) {
                bxb.m(tg0Var3.f4197h == 0);
                tg0Var3.o();
                os8Var.b = false;
            }
        }
    }

    public final void J(int i2, int i3, ok9 ok9Var) throws Throwable {
        this.C.c(1);
        yf6 yf6Var = this.s;
        yf6Var.getClass();
        bxb.h(i2 >= 0 && i2 <= i3 && i3 <= ((ArrayList) yf6Var.b).size());
        yf6Var.l = ok9Var;
        yf6Var.n(i2, i3);
        t(yf6Var.e(), false);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x017c  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public final void K() {
        int i2;
        int i3;
        float f = this.n.getPlaybackParameters().a;
        qe6 qe6Var = this.r;
        le6 le6Var = qe6Var.f3958i;
        le6 le6Var2 = qe6Var.j;
        rha rhaVar = null;
        le6 le6Var3 = le6Var;
        boolean z = true;
        while (le6Var3 != null && le6Var3.e) {
            xt7 xt7Var = this.B;
            rha rhaVarJ = le6Var3.j(f, xt7Var.a, xt7Var.l);
            rha rhaVar2 = le6Var3 == this.r.f3958i ? rhaVarJ : rhaVar;
            rha rhaVar3 = le6Var3.o;
            fg3[] fg3VarArr = (fg3[]) rhaVarJ.e;
            if (rhaVar3 != null && ((fg3[]) rhaVar3.e).length == fg3VarArr.length) {
                int i4 = 0;
                while (true) {
                    if (i4 >= fg3VarArr.length) {
                        if (le6Var3 == le6Var2) {
                            z = false;
                        }
                        le6Var3 = le6Var3.m;
                        rhaVar = rhaVar2;
                    } else if (rhaVarJ.g(rhaVar3, i4)) {
                        i4++;
                    }
                }
            }
            qe6 qe6Var2 = this.r;
            if (!z) {
                i2 = 4;
                qe6Var2.n(le6Var3);
                if (le6Var3.e) {
                    long jMax = Math.max(le6Var3.g.b, this.Q - le6Var3.p);
                    if (this.y && b() && this.r.k == le6Var3) {
                        d();
                    }
                    i3 = 4;
                    le6Var3.a(rhaVarJ, jMax, false, new boolean[le6Var3.j.length]);
                }
                s(true);
                if (this.B.e != i3) {
                    z();
                    t0();
                    this.f3206h.e(2);
                    return;
                }
                return;
            }
            le6 le6Var4 = qe6Var2.f3958i;
            boolean z2 = (qe6Var2.n(le6Var4) & 1) != 0;
            boolean[] zArr = new boolean[this.a.length];
            rhaVar2.getClass();
            long jA = le6Var4.a(rhaVar2, this.B.s, z2, zArr);
            xt7 xt7Var2 = this.B;
            boolean z3 = (xt7Var2.e == 4 || jA == xt7Var2.s) ? false : true;
            xt7 xt7Var3 = this.B;
            i2 = 4;
            this.B = w(xt7Var3.b, jA, xt7Var3.c, xt7Var3.d, z3, 5);
            if (z3) {
                N(jA);
            }
            d();
            boolean[] zArr2 = new boolean[this.a.length];
            int i5 = 0;
            while (true) {
                os8[] os8VarArr = this.a;
                if (i5 >= os8VarArr.length) {
                    break;
                }
                int iC = os8VarArr[i5].c();
                zArr2[i5] = this.a[i5].g();
                os8 os8Var = this.a[i5];
                w49 w49Var = le6Var4.c[i5];
                m92 m92Var = this.n;
                long j = this.Q;
                boolean z4 = zArr[i5];
                tg0 tg0Var = (tg0) os8Var.e;
                if (os8.h(tg0Var)) {
                    if (w49Var != tg0Var.f4198i) {
                        os8Var.a(tg0Var, m92Var);
                    } else if (z4) {
                        tg0Var.n = false;
                        tg0Var.l = j;
                        tg0Var.m = j;
                        tg0Var.n(j, false);
                    }
                }
                tg0 tg0Var2 = (tg0) os8Var.f;
                if (tg0Var2 != null && os8.h(tg0Var2)) {
                    if (w49Var != tg0Var2.f4198i) {
                        os8Var.a(tg0Var2, m92Var);
                    } else if (z4) {
                        tg0Var2.n = false;
                        tg0Var2.l = j;
                        tg0Var2.m = j;
                        tg0Var2.n(j, false);
                    }
                }
                if (iC - this.a[i5].c() > 0) {
                    D(i5, false);
                }
                this.O -= iC - this.a[i5].c();
                i5++;
            }
            i(zArr2, this.Q);
            le6Var4.f3557h = true;
            i3 = i2;
            s(true);
            if (this.B.e != i3) {
                z();
                t0();
                this.f3206h.e(2);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x012c  */
    /* JADX WARN: Code duplicated, block: B:59:0x012e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0133  */
    /* JADX WARN: Code duplicated, block: B:63:0x0138  */
    /* JADX WARN: Code duplicated, block: B:65:0x013d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0142  */
    /* JADX WARN: Code duplicated, block: B:69:0x0147  */
    /* JADX WARN: Code duplicated, block: B:71:0x014e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0177  */
    /* JADX WARN: Code duplicated, block: B:76:0x0181  */
    /* JADX WARN: Code duplicated, block: B:79:0x018f A[LOOP:3: B:77:0x0187->B:79:0x018f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b9  */
    public final void L(boolean z, boolean z2, boolean z3, boolean z4) {
        long j;
        long j2;
        long j3;
        boolean z5;
        lda g18Var;
        xe6 xe6Var;
        xt7 xt7Var;
        ExoPlaybackException exoPlaybackException;
        wga wgaVar;
        rha rhaVar;
        List listOf;
        qe6 qe6Var;
        int i2;
        this.f3206h.d(2);
        this.U = null;
        v0(false, true);
        m92 m92Var = this.n;
        m92Var.c = false;
        zt9 zt9Var = (zt9) m92Var.d;
        if (zt9Var.b) {
            zt9Var.d(zt9Var.getPositionUs());
            zt9Var.b = false;
        }
        this.Q = 1000000000000L;
        for (int i3 = 0; i3 < this.a.length; i3++) {
            try {
                e(i3);
            } catch (ExoPlaybackException e) {
                e = e;
                te6.c0("ExoPlayerImplInternal", "Disable failed.", e);
            } catch (RuntimeException e2) {
                e = e2;
                te6.c0("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.X = C.TIME_UNSET;
        if (z) {
            for (os8 os8Var : this.a) {
                try {
                    os8Var.l();
                } catch (RuntimeException e3) {
                    te6.c0("ExoPlayerImplInternal", "Reset failed.", e3);
                }
            }
        }
        this.O = 0;
        xt7 xt7Var2 = this.B;
        xe6 xe6Var2 = xt7Var2.b;
        long j4 = xt7Var2.s;
        if (this.B.b.b()) {
            j = this.B.c;
        } else {
            xt7 xt7Var3 = this.B;
            gda gdaVar = this.l;
            xe6 xe6Var3 = xt7Var3.b;
            lda ldaVar = xt7Var3.a;
            if (ldaVar.p() || ldaVar.g(xe6Var3.a, gdaVar).f) {
                j = this.B.c;
            } else {
                j = this.B.s;
            }
        }
        if (z2) {
            this.P = null;
            Pair pairM = m(this.B.a);
            xe6Var2 = (xe6) pairM.first;
            long jLongValue = ((Long) pairM.second).longValue();
            z5 = xe6Var2.equals(this.B.b) ? false : true;
            j2 = jLongValue;
            j3 = -9223372036854775807L;
        } else {
            j2 = j4;
            j3 = j;
            z5 = false;
        }
        this.r.b();
        this.I = false;
        lda ldaVar2 = this.B.a;
        if (z3 && (ldaVar2 instanceof g18)) {
            g18 g18Var2 = (g18) ldaVar2;
            ok9 ok9Var = (ok9) this.s.l;
            lda[] ldaVarArr = g18Var2.f2821h;
            lda[] ldaVarArr2 = new lda[ldaVarArr.length];
            for (int i4 = 0; i4 < ldaVarArr.length; i4++) {
                ldaVarArr2[i4] = new f18(ldaVarArr[i4]);
            }
            g18Var = new g18(ldaVarArr2, g18Var2.f2822i, ok9Var);
            if (xe6Var2.b != -1) {
                g18Var.g(xe6Var2.a, this.l);
                int i5 = this.l.c;
                ida idaVar = this.k;
                g18Var.m(i5, idaVar, 0L);
                if (idaVar.a()) {
                    xe6Var = new xe6(xe6Var2.a, xe6Var2.d);
                }
            }
            xt7Var = this.B;
            int i6 = xt7Var.e;
            if (z4) {
                exoPlaybackException = null;
            } else {
                exoPlaybackException = xt7Var.f;
            }
            if (z5) {
                wgaVar = wga.d;
            } else {
                wgaVar = xt7Var.f4587h;
            }
            wga wgaVar2 = wgaVar;
            if (z5) {
                rhaVar = this.e;
            } else {
                rhaVar = xt7Var.f4588i;
            }
            rha rhaVar2 = rhaVar;
            if (z5) {
                listOf = ImmutableList.of();
            } else {
                listOf = xt7Var.j;
            }
            List list = listOf;
            xt7 xt7Var4 = this.B;
            this.B = new xt7(g18Var, xe6Var, j3, j2, i6, exoPlaybackException, false, wgaVar2, rhaVar2, list, xe6Var, xt7Var4.l, xt7Var4.m, xt7Var4.n, xt7Var4.o, j2, 0L, j2, 0L, false);
            if (z3) {
                qe6Var = this.r;
                if (!qe6Var.q.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (i2 = 0; i2 < qe6Var.q.size(); i2++) {
                        ((le6) qe6Var.q.get(i2)).i();
                    }
                    qe6Var.q = arrayList;
                    qe6Var.m = null;
                    qe6Var.k();
                }
                yf6 yf6Var = this.s;
                HashMap map = (HashMap) yf6Var.e;
                for (uf6 uf6Var : map.values()) {
                    try {
                        uf6Var.a.o(uf6Var.b);
                    } catch (RuntimeException e4) {
                        te6.c0("MediaSourceList", "Failed to release child source.", e4);
                    }
                    af0 af0Var = uf6Var.a;
                    tf6 tf6Var = uf6Var.c;
                    af0Var.r(tf6Var);
                    uf6Var.a.q(tf6Var);
                }
                map.clear();
                ((HashSet) yf6Var.f).clear();
                yf6Var.g = false;
            }
        }
        g18Var = ldaVar2;
        xe6Var = xe6Var2;
        xt7Var = this.B;
        int i7 = xt7Var.e;
        if (z4) {
            exoPlaybackException = null;
        } else {
            exoPlaybackException = xt7Var.f;
        }
        if (z5) {
            wgaVar = wga.d;
        } else {
            wgaVar = xt7Var.f4587h;
        }
        wga wgaVar3 = wgaVar;
        if (z5) {
            rhaVar = this.e;
        } else {
            rhaVar = xt7Var.f4588i;
        }
        rha rhaVar3 = rhaVar;
        if (z5) {
            listOf = ImmutableList.of();
        } else {
            listOf = xt7Var.j;
        }
        List list2 = listOf;
        xt7 xt7Var5 = this.B;
        this.B = new xt7(g18Var, xe6Var, j3, j2, i7, exoPlaybackException, false, wgaVar3, rhaVar3, list2, xe6Var, xt7Var5.l, xt7Var5.m, xt7Var5.n, xt7Var5.o, j2, 0L, j2, 0L, false);
        if (z3) {
            qe6Var = this.r;
            if (!qe6Var.q.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                while (i2 < qe6Var.q.size()) {
                    ((le6) qe6Var.q.get(i2)).i();
                }
                qe6Var.q = arrayList2;
                qe6Var.m = null;
                qe6Var.k();
            }
            yf6 yf6Var2 = this.s;
            HashMap map2 = (HashMap) yf6Var2.e;
            while (r3.hasNext()) {
                uf6Var.a.o(uf6Var.b);
                af0 af0Var2 = uf6Var.a;
                tf6 tf6Var2 = uf6Var.c;
                af0Var2.r(tf6Var2);
                uf6Var.a.q(tf6Var2);
            }
            map2.clear();
            ((HashSet) yf6Var2.f).clear();
            yf6Var2.g = false;
        }
    }

    public final void M() {
        le6 le6Var = this.r.f3958i;
        this.F = le6Var != null && le6Var.g.f3795i && this.E;
    }

    public final void N(long j) {
        le6 le6Var = this.r.f3958i;
        long j2 = j + (le6Var == null ? 1000000000000L : le6Var.p);
        this.Q = j2;
        ((zt9) this.n.d).d(j2);
        for (os8 os8Var : this.a) {
            long j3 = this.Q;
            tg0 tg0VarD = os8Var.d(le6Var);
            if (tg0VarD != null) {
                tg0VarD.n = false;
                tg0VarD.l = j3;
                tg0VarD.m = j3;
                tg0VarD.n(j3, false);
            }
        }
        for (le6 le6Var2 = r0.f3958i; le6Var2 != null; le6Var2 = le6Var2.m) {
            for (fg3 fg3Var : (fg3[]) le6Var2.o.e) {
                if (fg3Var != null) {
                    fg3Var.a();
                }
            }
        }
    }

    public final void O(lda ldaVar, lda ldaVar2) {
        if (ldaVar.p() && ldaVar2.p()) {
            return;
        }
        ArrayList arrayList = this.o;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            yz0.o(arrayList.get(size));
            throw null;
        }
    }

    public final void R(long j) {
        this.f3206h.a.sendEmptyMessageAtTime(2, j + ((this.B.e != 3 || k0()) ? a0 : 1000L));
    }

    public final void S(boolean z) {
        xe6 xe6Var = this.r.f3958i.g.a;
        long jU = U(xe6Var, this.B.s, true, false);
        if (jU != this.B.s) {
            xt7 xt7Var = this.B;
            this.B = w(xe6Var, jU, xt7Var.c, xt7Var.d, z, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a0 A[Catch: all -> 0x00a3, TRY_LEAVE, TryCatch #1 {all -> 0x00a3, blocks: (B:21:0x0096, B:23:0x00a0, B:31:0x00ae, B:33:0x00b2, B:34:0x00b5, B:36:0x00bd, B:40:0x00cb, B:44:0x00d3), top: B:98:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ae A[Catch: all -> 0x00a3, TRY_ENTER, TryCatch #1 {all -> 0x00a3, blocks: (B:21:0x0096, B:23:0x00a0, B:31:0x00ae, B:33:0x00b2, B:34:0x00b5, B:36:0x00bd, B:40:0x00cb, B:44:0x00d3), top: B:98:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:21:0x0096, B:23:0x00a0, B:31:0x00ae, B:33:0x00b2, B:34:0x00b5, B:36:0x00bd, B:40:0x00cb, B:44:0x00d3), top: B:98:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd A[Catch: all -> 0x00a3, TRY_LEAVE, TryCatch #1 {all -> 0x00a3, blocks: (B:21:0x0096, B:23:0x00a0, B:31:0x00ae, B:33:0x00b2, B:34:0x00b5, B:36:0x00bd, B:40:0x00cb, B:44:0x00d3), top: B:98:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:61:0x010d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0117  */
    /* JADX WARN: Code duplicated, block: B:65:0x0119  */
    /* JADX WARN: Code duplicated, block: B:68:0x0122  */
    /* JADX WARN: Code duplicated, block: B:70:0x0125  */
    /* JADX WARN: Code duplicated, block: B:74:0x012f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0132  */
    public final void T(ag3 ag3Var) throws Throwable {
        long jLongValue;
        xe6 xe6VarP;
        long j;
        boolean z;
        long j2;
        long j3;
        xt7 xt7Var;
        le6 le6Var;
        long jC;
        xt7 xt7Var2;
        int i2;
        long j4;
        xe6 xe6Var;
        int i3;
        long j5;
        boolean z2;
        qe6 qe6Var;
        boolean z3;
        long jU;
        boolean z4;
        xe6 xe6Var2;
        long j6;
        a aVar = this;
        aVar.C.c(1);
        Pair pairP = P(aVar.B.a, ag3Var, true, aVar.J, aVar.K, aVar.k, aVar.l);
        try {
            if (pairP != null) {
                Object obj = pairP.first;
                jLongValue = ((Long) pairP.second).longValue();
                long j7 = ag3Var.c == C.TIME_UNSET ? -9223372036854775807L : jLongValue;
                xe6VarP = aVar.r.p(aVar.B.a, obj, jLongValue);
                if (xe6VarP.b()) {
                    aVar.B.a.g(xe6VarP.a, aVar.l);
                    if (aVar.l.e(xe6VarP.b) == xe6VarP.c) {
                        aVar.l.g.getClass();
                    }
                    z = true;
                    j2 = j7;
                    jLongValue = 0;
                } else {
                    j = 0;
                    z = ag3Var.c == C.TIME_UNSET;
                    j2 = j7;
                }
                if (aVar.B.a.p()) {
                    xt7Var = aVar.B;
                    if (pairP == null) {
                        if (xt7Var.e != 1) {
                            aVar.h0(4);
                        }
                        aVar.L(false, true, false, true);
                    } else {
                        if (xe6VarP.equals(xt7Var.b)) {
                            try {
                                le6Var = aVar.r.f3958i;
                                if (le6Var == null && le6Var.e && jLongValue != j) {
                                    jC = le6Var.a.c(jLongValue, aVar.A);
                                } else {
                                    jC = jLongValue;
                                }
                                if (jya.b0(jC) != jya.b0(aVar.B.s) && ((i2 = (xt7Var2 = aVar.B).e) == 2 || i2 == 3)) {
                                    j4 = xt7Var2.s;
                                    z = z;
                                    xe6Var = xe6VarP;
                                    i3 = 2;
                                    j5 = j4;
                                }
                            } catch (Throwable th) {
                                th = th;
                                xe6VarP = xe6VarP;
                                j3 = jLongValue;
                                aVar.B = aVar.w(xe6VarP, j3, j2, j3, z, 2);
                                throw th;
                            }
                        } else {
                            jC = jLongValue;
                        }
                        try {
                            if (aVar.B.e == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            qe6Var = aVar.r;
                            if (qe6Var.f3958i != qe6Var.j) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            jU = aVar.U(xe6VarP, jC, z3, z2);
                            if (jLongValue != jU) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z |= z4;
                            try {
                                xt7 xt7Var3 = aVar.B;
                                xe6Var2 = xe6VarP;
                                try {
                                    lda ldaVar = xt7Var3.a;
                                    j6 = j2;
                                    try {
                                        aVar.u0(ldaVar, xe6Var2, ldaVar, xt7Var3.b, j6, true);
                                        xe6Var = xe6Var2;
                                        j2 = j6;
                                        j4 = jU;
                                        i3 = 2;
                                        j5 = j4;
                                        aVar = this;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        xe6VarP = xe6Var2;
                                        j2 = j6;
                                        j3 = jU;
                                        aVar.B = aVar.w(xe6VarP, j3, j2, j3, z, 2);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    xe6VarP = xe6Var2;
                                    j2 = j2;
                                    j3 = jU;
                                    aVar.B = aVar.w(xe6VarP, j3, j2, j3, z, 2);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            j2 = j2;
                            j3 = jLongValue;
                            aVar.B = aVar.w(xe6VarP, j3, j2, j3, z, 2);
                            throw th;
                        }
                    }
                    aVar.B = aVar.w(xe6Var, j4, j2, j5, z, i3);
                    return;
                }
                aVar.P = ag3Var;
                z = z;
                xe6Var = xe6VarP;
                j4 = jLongValue;
                i3 = 2;
                j5 = j4;
                aVar = this;
                aVar.B = aVar.w(xe6Var, j4, j2, j5, z, i3);
                return;
            }
            Pair pairM = aVar.m(aVar.B.a);
            xe6VarP = (xe6) pairM.first;
            jLongValue = ((Long) pairM.second).longValue();
            z = !aVar.B.a.p();
            j2 = -9223372036854775807L;
            if (aVar.B.a.p()) {
                xt7Var = aVar.B;
                if (pairP == null) {
                    if (xt7Var.e != 1) {
                        aVar.h0(4);
                    }
                    aVar.L(false, true, false, true);
                } else {
                    if (xe6VarP.equals(xt7Var.b)) {
                        le6Var = aVar.r.f3958i;
                        if (le6Var == null) {
                            jC = jLongValue;
                        } else {
                            jC = jLongValue;
                        }
                        if (jya.b0(jC) != jya.b0(aVar.B.s)) {
                        }
                    } else {
                        jC = jLongValue;
                    }
                    if (aVar.B.e == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qe6Var = aVar.r;
                    if (qe6Var.f3958i != qe6Var.j) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    jU = aVar.U(xe6VarP, jC, z3, z2);
                    if (jLongValue != jU) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z |= z4;
                    xt7 xt7Var4 = aVar.B;
                    xe6Var2 = xe6VarP;
                    lda ldaVar2 = xt7Var4.a;
                    j6 = j2;
                    aVar.u0(ldaVar2, xe6Var2, ldaVar2, xt7Var4.b, j6, true);
                    xe6Var = xe6Var2;
                    j2 = j6;
                    j4 = jU;
                    i3 = 2;
                    j5 = j4;
                    aVar = this;
                }
                aVar.B = aVar.w(xe6Var, j4, j2, j5, z, i3);
                return;
            }
            aVar.P = ag3Var;
            z = z;
            xe6Var = xe6VarP;
            j4 = jLongValue;
            i3 = 2;
            j5 = j4;
            aVar = this;
            aVar.B = aVar.w(xe6Var, j4, j2, j5, z, i3);
            return;
        } catch (Throwable th6) {
            th = th6;
        }
        j = 0;
    }

    public final long U(xe6 xe6Var, long j, boolean z, boolean z2) {
        os8[] os8VarArr;
        o0();
        v0(false, true);
        if (z2 || this.B.e == 3) {
            h0(2);
        }
        qe6 qe6Var = this.r;
        le6 le6Var = qe6Var.f3958i;
        le6 le6Var2 = le6Var;
        while (le6Var2 != null && !xe6Var.equals(le6Var2.g.a)) {
            le6Var2 = le6Var2.m;
        }
        if (z || le6Var != le6Var2 || (le6Var2 != null && le6Var2.p + j < 0)) {
            int i2 = 0;
            while (true) {
                os8VarArr = this.a;
                if (i2 >= os8VarArr.length) {
                    break;
                }
                e(i2);
                i2++;
            }
            this.X = C.TIME_UNSET;
            if (le6Var2 != null) {
                while (qe6Var.f3958i != le6Var2) {
                    qe6Var.a();
                }
                qe6Var.n(le6Var2);
                le6Var2.p = 1000000000000L;
                i(new boolean[os8VarArr.length], qe6Var.j.e());
                le6Var2.f3557h = true;
            }
        }
        d();
        if (le6Var2 != null) {
            je6 je6Var = le6Var2.a;
            qe6Var.n(le6Var2);
            if (!le6Var2.e) {
                le6Var2.g = le6Var2.g.b(j);
            } else if (le6Var2.f) {
                j = je6Var.seekToUs(j);
                je6Var.b(j - this.m);
            }
            N(j);
            z();
        } else {
            qe6Var.b();
            N(j);
        }
        s(false);
        this.f3206h.e(2);
        return j;
    }

    public final void V(jy7 jy7Var) {
        jy7Var.getClass();
        m5a m5aVar = this.f3206h;
        if (jy7Var.e != this.j) {
            m5aVar.a(15, jy7Var).b();
            return;
        }
        synchronized (jy7Var) {
        }
        try {
            jy7Var.a.handleMessage(jy7Var.c, jy7Var.d);
            jy7Var.a(true);
            int i2 = this.B.e;
            if (i2 == 3 || i2 == 2) {
                m5aVar.e(2);
            }
        } catch (Throwable th) {
            jy7Var.a(true);
            throw th;
        }
    }

    public final void W(jy7 jy7Var) {
        Looper looper = jy7Var.e;
        if (looper.getThread().isAlive()) {
            this.p.a(looper, null).c(new qo2(this, jy7Var, 19));
        } else {
            te6.J0("Trying to send message on a dead thread.");
            jy7Var.a(false);
        }
    }

    public final void X(d20 d20Var, boolean z) {
        cc2 cc2Var = this.d;
        if (!cc2Var.f425h.equals(d20Var)) {
            cc2Var.f425h = d20Var;
            cc2Var.d();
        }
        if (!z) {
            d20Var = null;
        }
        u20 u20Var = this.z;
        if (!Objects.equals(u20Var.d, d20Var)) {
            u20Var.d = d20Var;
            int i2 = d20Var == null ? 0 : 1;
            u20Var.f = i2;
            bxb.g("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i2 == 1 || i2 == 0);
        }
        xt7 xt7Var = this.B;
        boolean z2 = xt7Var.l;
        s0(u20Var.c(xt7Var.e, z2), xt7Var.n, xt7Var.m, z2);
    }

    public final void Y(boolean z, AtomicBoolean atomicBoolean) {
        if (this.L != z) {
            this.L = z;
            if (!z) {
                for (os8 os8Var : this.a) {
                    os8Var.l();
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void Z(wf3 wf3Var) throws Throwable {
        this.C.c(1);
        int i2 = wf3Var.c;
        ok9 ok9Var = wf3Var.b;
        ArrayList arrayList = wf3Var.a;
        if (i2 != -1) {
            this.P = new ag3(new g18(arrayList, ok9Var), wf3Var.c, wf3Var.d);
        }
        yf6 yf6Var = this.s;
        ArrayList arrayList2 = (ArrayList) yf6Var.b;
        yf6Var.n(0, arrayList2.size());
        t(yf6Var.b(arrayList2.size(), arrayList, ok9Var), false);
    }

    public final void a(wf3 wf3Var, int i2) throws Throwable {
        this.C.c(1);
        yf6 yf6Var = this.s;
        if (i2 == -1) {
            i2 = ((ArrayList) yf6Var.b).size();
        }
        t(yf6Var.b(i2, wf3Var.a, wf3Var.b), false);
    }

    public final void a0(boolean z) {
        this.E = z;
        M();
        if (this.F) {
            qe6 qe6Var = this.r;
            if (qe6Var.j != qe6Var.f3958i) {
                S(true);
                s(false);
            }
        }
    }

    public final boolean b() {
        if (!this.y) {
            return false;
        }
        for (os8 os8Var : this.a) {
            if (os8Var.f()) {
                return true;
            }
        }
        return false;
    }

    public final void b0(au7 au7Var) {
        this.f3206h.d(16);
        m92 m92Var = this.n;
        m92Var.b(au7Var);
        au7 playbackParameters = m92Var.getPlaybackParameters();
        v(playbackParameters, playbackParameters.a, true, true);
    }

    public final void c() {
        K();
        S(true);
    }

    public final void c0(cf3 cf3Var) {
        this.W = cf3Var;
        lda ldaVar = this.B.a;
        qe6 qe6Var = this.r;
        qe6Var.getClass();
        cf3Var.getClass();
        if (qe6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < qe6Var.q.size(); i2++) {
            ((le6) qe6Var.q.get(i2)).i();
        }
        qe6Var.q = arrayList;
        qe6Var.m = null;
        qe6Var.k();
    }

    public final void d() {
        tg0 tg0Var;
        if (this.y && b()) {
            for (os8 os8Var : this.a) {
                int iC = os8Var.c();
                if (os8Var.f()) {
                    int i2 = os8Var.d;
                    boolean z = i2 == 4 || i2 == 2;
                    int i3 = i2 != 4 ? 0 : 1;
                    if (z) {
                        tg0Var = (tg0) os8Var.e;
                    } else {
                        tg0Var = (tg0) os8Var.f;
                        tg0Var.getClass();
                    }
                    os8Var.a(tg0Var, this.n);
                    os8Var.j(z);
                    os8Var.d = i3;
                }
                this.O -= iC - os8Var.c();
            }
            this.X = C.TIME_UNSET;
        }
    }

    public final void d0(int i2) {
        this.J = i2;
        lda ldaVar = this.B.a;
        qe6 qe6Var = this.r;
        qe6Var.g = i2;
        int iR = qe6Var.r(ldaVar);
        if ((iR & 1) != 0) {
            S(true);
        } else if ((iR & 2) != 0) {
            d();
        }
        s(false);
    }

    public final void e(int i2) {
        os8[] os8VarArr = this.a;
        int iC = os8VarArr[i2].c();
        os8 os8Var = os8VarArr[i2];
        tg0 tg0Var = (tg0) os8Var.e;
        m92 m92Var = this.n;
        os8Var.a(tg0Var, m92Var);
        tg0 tg0Var2 = (tg0) os8Var.f;
        if (tg0Var2 != null) {
            boolean z = (tg0Var2.f4197h == 0 || os8Var.d == 3) ? false : true;
            os8Var.a(tg0Var2, m92Var);
            os8Var.j(false);
            if (z) {
                tg0 tg0Var3 = (tg0) os8Var.e;
                tg0Var2.getClass();
                tg0Var2.handleMessage(17, tg0Var3);
            }
        }
        os8Var.d = 0;
        D(i2, false);
        this.O -= iC;
    }

    public final void e0(o99 o99Var) {
        this.A = o99Var;
    }

    /* JADX WARN: Code duplicated, block: B:192:0x0363  */
    /* JADX WARN: Code duplicated, block: B:194:0x0368  */
    /* JADX WARN: Code duplicated, block: B:196:0x0382  */
    /* JADX WARN: Code duplicated, block: B:202:0x0392  */
    /* JADX WARN: Code duplicated, block: B:205:0x0398  */
    /* JADX WARN: Code duplicated, block: B:305:0x0502  */
    /* JADX WARN: Code duplicated, block: B:385:0x0649  */
    /* JADX WARN: Code duplicated, block: B:431:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:480:0x079b  */
    /* JADX WARN: Code duplicated, block: B:490:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:492:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:494:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:496:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:502:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:511:0x0804  */
    /* JADX WARN: Code duplicated, block: B:514:0x080a  */
    /* JADX WARN: Code duplicated, block: B:516:0x0812  */
    /* JADX WARN: Code duplicated, block: B:534:0x0865  */
    /* JADX WARN: Code duplicated, block: B:540:0x087a  */
    /* JADX WARN: Code duplicated, block: B:547:0x0886  */
    /* JADX WARN: Code duplicated, block: B:550:0x088d  */
    /* JADX WARN: Code duplicated, block: B:552:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:590:0x03c3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x0818 A[EDGE_INSN: B:620:0x0818->B:518:0x0818 BREAK  A[LOOP:11: B:512:0x0805->B:517:0x0815], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0815 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x07d6 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:492:0x07c5, please report this as an issue */
    public final void f() {
        int i2;
        long j;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        le6 le6Var;
        h92 h92Var;
        long j2;
        long j3;
        int i7;
        int i8;
        boolean zY;
        boolean z2;
        xt7 xt7Var;
        boolean z3;
        int i9;
        int i10;
        os8[] os8VarArr;
        xt7 xt7Var2;
        le6 le6Var2;
        int i11;
        le6 le6Var3;
        le6 le6Var4;
        boolean z4;
        boolean z5;
        int length;
        int i12;
        os8 os8Var;
        boolean zL;
        tg0 tg0Var;
        long j4;
        int i13;
        int i14;
        le6 le6Var5;
        le6 le6Var6;
        int i15;
        this.p.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f3206h.d(2);
        boolean zP = this.B.a.p();
        long j5 = C.TIME_UNSET;
        if (zP || !this.s.g) {
            i2 = 1;
            jUptimeMillis = jUptimeMillis;
            j = -9223372036854775807L;
            i3 = 3;
            i4 = 4;
        } else {
            this.r.m(this.Q);
            qe6 qe6Var = this.r;
            le6 le6Var7 = qe6Var.l;
            if (le6Var7 == null || (!le6Var7.g.j && le6Var7.g() && qe6Var.l.g.e != C.TIME_UNSET && qe6Var.n < 100)) {
                qe6 qe6Var2 = this.r;
                long j6 = this.Q;
                xt7 xt7Var3 = this.B;
                le6 le6Var8 = qe6Var2.l;
                oe6 oe6VarD = le6Var8 == null ? qe6Var2.d(xt7Var3.a, xt7Var3.b, xt7Var3.c, xt7Var3.s) : qe6Var2.c(xt7Var3.a, le6Var8, j6);
                if (oe6VarD != null) {
                    qe6 qe6Var3 = this.r;
                    le6 le6Var9 = qe6Var3.l;
                    long j7 = le6Var9 == null ? 1000000000000L : (le6Var9.p + le6Var9.g.e) - oe6VarD.b;
                    int i16 = 0;
                    while (true) {
                        if (i16 >= qe6Var3.q.size()) {
                            le6Var2 = null;
                            break;
                        }
                        oe6 oe6Var = ((le6) qe6Var3.q.get(i16)).g;
                        long j8 = oe6Var.e;
                        long j9 = oe6VarD.e;
                        if ((j8 == C.TIME_UNSET || j8 == j9) && oe6Var.b == oe6VarD.b && oe6Var.a.equals(oe6VarD.a)) {
                            le6Var2 = (le6) qe6Var3.q.remove(i16);
                            break;
                        }
                        i16++;
                    }
                    if (le6Var2 == null) {
                        a aVar = (a) qe6Var3.e.b;
                        tg0[] tg0VarArr = aVar.b;
                        cc2 cc2Var = aVar.d;
                        e52 e52Var = aVar.f.a;
                        yf6 yf6Var = aVar.s;
                        rha rhaVar = aVar.e;
                        aVar.W.getClass();
                        le6Var2 = new le6(tg0VarArr, j7, cc2Var, e52Var, yf6Var, oe6VarD, rhaVar);
                    } else {
                        le6Var2.g = oe6VarD;
                        le6Var2.p = j7;
                    }
                    le6 le6Var10 = qe6Var3.l;
                    if (le6Var10 == null) {
                        qe6Var3.f3958i = le6Var2;
                        qe6Var3.j = le6Var2;
                        qe6Var3.k = le6Var2;
                    } else if (le6Var2 != le6Var10.m) {
                        le6Var10.b();
                        le6Var10.m = le6Var2;
                        le6Var10.c();
                    }
                    qe6Var3.o = null;
                    qe6Var3.l = le6Var2;
                    qe6Var3.n++;
                    qe6Var3.l();
                    if (!le6Var2.d) {
                        long j10 = oe6VarD.b;
                        le6Var2.d = true;
                        le6Var2.a.g(this, j10);
                    } else if (le6Var2.e) {
                        this.f3206h.a(8, le6Var2.a).b();
                    }
                    if (this.r.f3958i == le6Var2) {
                        N(oe6VarD.b);
                    }
                    s(false);
                }
            } else {
                jUptimeMillis = jUptimeMillis;
            }
            if (this.I) {
                this.I = x(this.r.l);
                p0();
            } else {
                z();
            }
            qe6 qe6Var4 = this.r;
            if (!this.F && this.y && !this.Y && !b() && (le6Var5 = qe6Var4.k) != null && le6Var5 == qe6Var4.j && (le6Var6 = le6Var5.m) != null && le6Var6.e) {
                qe6Var4.k = le6Var6;
                qe6Var4.l();
                bxb.n(qe6Var4.k);
                os8[] os8VarArr2 = this.a;
                le6 le6Var11 = qe6Var4.k;
                if (le6Var11 != null) {
                    rha rhaVar2 = le6Var11.o;
                    for (int i17 = 0; i17 < os8VarArr2.length; i17++) {
                        if (rhaVar2.l(i17)) {
                            os8 os8Var2 = os8VarArr2[i17];
                            if (((tg0) os8Var2.f) != null && !os8Var2.f()) {
                                os8 os8Var3 = os8VarArr2[i17];
                                bxb.m(!os8Var3.f());
                                if (os8.h((tg0) os8Var3.e)) {
                                    i15 = 3;
                                } else {
                                    tg0 tg0Var2 = (tg0) os8Var3.f;
                                    i15 = (tg0Var2 == null || tg0Var2.f4197h == 0) ? 2 : 4;
                                }
                                os8Var3.d = i15;
                                g(le6Var11, i17, false, le6Var11.e());
                            }
                        }
                    }
                    if (b()) {
                        this.X = le6Var11.a.readDiscontinuity();
                        if (!le6Var11.g()) {
                            qe6Var4.n(le6Var11);
                            s(false);
                            z();
                        }
                    }
                }
            }
            boolean z6 = this.y;
            os8[] os8VarArr3 = this.a;
            qe6 qe6Var5 = this.r;
            le6 le6Var12 = qe6Var5.j;
            if (le6Var12 == null) {
                j = j5;
                i11 = 3;
            } else if (le6Var12.m == null || this.F) {
                j = -9223372036854775807L;
                i11 = 3;
                if (le6Var12.g.j || this.F) {
                    for (os8 os8Var4 : os8VarArr3) {
                        if (os8Var4.d(le6Var12) != null) {
                            tg0 tg0VarD = os8Var4.d(le6Var12);
                            tg0VarD.getClass();
                            if (tg0VarD.h()) {
                                long j11 = le6Var12.g.e;
                                long j12 = (j11 == C.TIME_UNSET || j11 == Long.MIN_VALUE) ? -9223372036854775807L : j11 + le6Var12.p;
                                tg0 tg0VarD2 = os8Var4.d(le6Var12);
                                tg0VarD2.getClass();
                                os8.m(tg0VarD2, j12);
                            }
                        }
                    }
                }
            } else {
                if (le6Var12.e) {
                    int i18 = 0;
                    while (true) {
                        if (i18 >= os8VarArr3.length) {
                            if (!b() || qe6Var5.k != qe6Var5.j) {
                                le6 le6Var13 = le6Var12.m;
                                if (!le6Var13.e && this.Q < le6Var13.e()) {
                                    break;
                                }
                                rha rhaVar3 = le6Var12.o;
                                le6 le6Var14 = qe6Var5.k;
                                le6 le6Var15 = qe6Var5.j;
                                if (le6Var14 == le6Var15) {
                                    bxb.n(le6Var15);
                                    qe6Var5.k = le6Var15.m;
                                }
                                le6 le6Var16 = qe6Var5.j;
                                bxb.n(le6Var16);
                                qe6Var5.j = le6Var16.m;
                                qe6Var5.l();
                                le6 le6Var17 = qe6Var5.j;
                                bxb.n(le6Var17);
                                rha rhaVar4 = le6Var17.o;
                                lda ldaVar = this.B.a;
                                u0(ldaVar, le6Var17.g.a, ldaVar, le6Var12.g.a, C.TIME_UNSET, false);
                                if (le6Var17.e && ((z6 && this.X != C.TIME_UNSET) || le6Var17.a.readDiscontinuity() != C.TIME_UNSET)) {
                                    this.X = C.TIME_UNSET;
                                    boolean z7 = z6 && !this.Y;
                                    if (z7) {
                                        for (int i19 = 0; i19 < os8VarArr3.length; i19++) {
                                            boolean zL2 = rhaVar4.l(i19);
                                            fg3[] fg3VarArr = (fg3[]) rhaVar4.e;
                                            if (zL2 && !rk6.a(fg3VarArr[i19].getSelectedFormat().n, fg3VarArr[i19].getSelectedFormat().k) && !os8VarArr3[i19].f()) {
                                                z7 = false;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z7) {
                                        long jE = le6Var17.e();
                                        for (os8 os8Var5 : os8VarArr3) {
                                            tg0 tg0Var3 = (tg0) os8Var5.f;
                                            tg0 tg0Var4 = (tg0) os8Var5.e;
                                            if (os8.h(tg0Var4) && (i14 = os8Var5.d) != 4 && i14 != 2) {
                                                os8.m(tg0Var4, jE);
                                            }
                                            if (tg0Var3 != null && tg0Var3.f4197h != 0 && os8Var5.d != 3) {
                                                os8.m(tg0Var3, jE);
                                            }
                                        }
                                        if (!le6Var17.g()) {
                                            qe6Var5.n(le6Var17);
                                            s(false);
                                            z();
                                            break;
                                        }
                                        break;
                                    }
                                    length = os8VarArr3.length;
                                    i12 = 0;
                                    while (i12 < length) {
                                        os8Var = os8VarArr3[i12];
                                        long jE2 = le6Var17.e();
                                        tg0 tg0Var5 = (tg0) os8Var.e;
                                        int i20 = os8Var.c;
                                        zL = rhaVar3.l(i20);
                                        boolean zL3 = rhaVar4.l(i20);
                                        tg0Var = (tg0) os8Var.f;
                                        if (tg0Var != null) {
                                            i13 = os8Var.d;
                                            j4 = j5;
                                            if (i13 != 3) {
                                            }
                                            if (!zL) {
                                            }
                                            i12++;
                                            j5 = j4;
                                        } else {
                                            j4 = j5;
                                        }
                                        tg0Var = tg0Var5;
                                        if (!zL) {
                                        }
                                        i12++;
                                        j5 = j4;
                                    }
                                    break;
                                    break;
                                }
                                length = os8VarArr3.length;
                                i12 = 0;
                                while (i12 < length) {
                                    os8Var = os8VarArr3[i12];
                                    long jE3 = le6Var17.e();
                                    tg0 tg0Var6 = (tg0) os8Var.e;
                                    int i21 = os8Var.c;
                                    zL = rhaVar3.l(i21);
                                    boolean zL4 = rhaVar4.l(i21);
                                    tg0Var = (tg0) os8Var.f;
                                    if (tg0Var != null) {
                                        i13 = os8Var.d;
                                        j4 = j5;
                                        if (i13 != 3 || (i13 == 0 && os8.h(tg0Var6))) {
                                        }
                                        if (!zL && !tg0Var.n) {
                                            boolean z8 = tg0Var6.b == -2;
                                            ms8 ms8Var = ((ms8[]) rhaVar3.d)[i21];
                                            ms8 ms8Var2 = ((ms8[]) rhaVar4.d)[i21];
                                            if (!zL4 || !Objects.equals(ms8Var2, ms8Var) || z8 || os8Var.f()) {
                                                os8.m(tg0Var, jE3);
                                            }
                                        }
                                        i12++;
                                        j5 = j4;
                                    } else {
                                        j4 = j5;
                                    }
                                    tg0Var = tg0Var6;
                                    if (!zL) {
                                    }
                                    i12++;
                                    j5 = j4;
                                }
                                break;
                            }
                            break;
                        }
                        os8 os8Var6 = os8VarArr3[i18];
                        if (!os8Var6.e(le6Var12, (tg0) os8Var6.e) || !os8Var6.e(le6Var12, (tg0) os8Var6.f)) {
                            break;
                        } else {
                            i18++;
                        }
                    }
                }
                j = j5;
                i11 = 3;
            }
            qe6 qe6Var6 = this.r;
            le6 le6Var18 = qe6Var6.j;
            if (le6Var18 != null && qe6Var6.f3958i != le6Var18 && !le6Var18.f3557h) {
                os8[] os8VarArr4 = this.a;
                rha rhaVar5 = le6Var18.o;
                boolean z9 = true;
                for (int i22 = 0; i22 < os8VarArr4.length; i22++) {
                    int iC = os8VarArr4[i22].c();
                    os8 os8Var7 = os8VarArr4[i22];
                    m92 m92Var = this.n;
                    int iK = os8Var7.k((tg0) os8Var7.e, le6Var18, rhaVar5, m92Var);
                    int iK2 = os8Var7.k((tg0) os8Var7.f, le6Var18, rhaVar5, m92Var);
                    if (iK == 1) {
                        iK = iK2;
                    }
                    if ((iK & 2) != 0 && (z5 = this.N) && z5) {
                        this.N = false;
                        if (this.B.p) {
                            this.f3206h.e(2);
                        }
                    }
                    this.O -= iC - os8VarArr4[i22].c();
                    z9 &= (iK & 1) != 0;
                }
                if (z9) {
                    for (int i23 = 0; i23 < os8VarArr4.length; i23++) {
                        if (rhaVar5.l(i23) && os8VarArr4[i23].d(le6Var18) == null) {
                            g(le6Var18, i23, false, le6Var18.e());
                        }
                    }
                }
                if (z9) {
                    qe6Var6.j.f3557h = true;
                }
            }
            os8[] os8VarArr5 = this.a;
            qe6 qe6Var7 = this.r;
            boolean z10 = false;
            while (k0() && !this.F && (le6Var3 = qe6Var7.f3958i) != null && (le6Var4 = le6Var3.m) != null && this.Q >= le6Var4.e() && le6Var4.f3557h) {
                if (z10) {
                    B();
                }
                this.Y = false;
                le6 le6VarA = qe6Var7.a();
                le6VarA.getClass();
                if (this.B.b.a.equals(le6VarA.g.a.a)) {
                    xe6 xe6Var = this.B.b;
                    if (xe6Var.b == -1) {
                        xe6 xe6Var2 = le6VarA.g.a;
                        if (xe6Var2.b != -1 || xe6Var.e == xe6Var2.e) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                    } else {
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
                oe6 oe6Var2 = le6VarA.g;
                xe6 xe6Var3 = oe6Var2.a;
                long j13 = oe6Var2.b;
                int i24 = i11;
                this.B = w(xe6Var3, j13, oe6Var2.c, j13, !z4, 0);
                M();
                t0();
                if (b() && le6VarA == qe6Var7.k) {
                    for (os8 os8Var8 : os8VarArr5) {
                        int i25 = os8Var8.d;
                        if (i25 == i24 || i25 == 4) {
                            boolean z11 = i25 == 4;
                            tg0 tg0Var7 = (tg0) os8Var8.e;
                            tg0 tg0Var8 = (tg0) os8Var8.f;
                            if (z11) {
                                tg0Var8.getClass();
                                tg0Var8.handleMessage(17, tg0Var7);
                            } else {
                                tg0Var8.getClass();
                                tg0Var7.handleMessage(17, tg0Var8);
                            }
                            os8Var8.d = os8Var8.d == 4 ? 0 : 1;
                        } else if (i25 == 2) {
                            os8Var8.d = 0;
                        }
                    }
                }
                if (this.B.e == i24) {
                    m0();
                }
                rha rhaVar6 = qe6Var7.f3958i.o;
                for (int i26 = 0; i26 < os8VarArr5.length; i26++) {
                    if (rhaVar6.l(i26)) {
                        os8 os8Var9 = os8VarArr5[i26];
                        tg0 tg0Var9 = (tg0) os8Var9.f;
                        tg0 tg0Var10 = (tg0) os8Var9.e;
                        if (os8.h(tg0Var10)) {
                            tg0Var10.e();
                        } else if (tg0Var9 != null && tg0Var9.f4197h != 0) {
                            tg0Var9.e();
                        }
                    }
                }
                z10 = true;
                i11 = i24;
            }
            i3 = i11;
            i2 = 1;
            i4 = 4;
            this.W.getClass();
        }
        int i27 = this.B.e;
        if (i27 == i2 || i27 == i4) {
            return;
        }
        le6 le6Var19 = this.r.f3958i;
        if (le6Var19 == null) {
            R(jUptimeMillis);
            return;
        }
        long j14 = jUptimeMillis;
        Trace.beginSection("doSomeWork");
        t0();
        if (le6Var19.e) {
            this.p.getClass();
            this.R = jya.O(SystemClock.elapsedRealtime());
            le6Var19.a.b(this.B.s - this.m);
            i5 = i2;
            i6 = i5;
            int i28 = 0;
            while (true) {
                os8[] os8VarArr6 = this.a;
                if (i28 >= os8VarArr6.length) {
                    break;
                }
                os8 os8Var10 = os8VarArr6[i28];
                if (os8Var10.c() == 0) {
                    D(i28, false);
                } else {
                    long j15 = this.Q;
                    long j16 = this.R;
                    tg0 tg0Var11 = (tg0) os8Var10.f;
                    tg0 tg0Var12 = (tg0) os8Var10.e;
                    if (os8.h(tg0Var12)) {
                        tg0Var12.u(j15, j16);
                    }
                    if (tg0Var11 != null && tg0Var11.f4197h != 0) {
                        tg0Var11.u(j15, j16);
                    }
                    if (i6 != 0) {
                        tg0 tg0Var13 = (tg0) os8Var10.f;
                        tg0 tg0Var14 = (tg0) os8Var10.e;
                        boolean zI = os8.h(tg0Var14) ? tg0Var14.i() : true;
                        if (tg0Var13 != null && tg0Var13.f4197h != 0) {
                            zI &= tg0Var13.i();
                        }
                        if (zI) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                    } else {
                        i6 = 0;
                    }
                    tg0 tg0VarD3 = os8Var10.d(le6Var19);
                    boolean z12 = tg0VarD3 == null || tg0VarD3.h() || tg0VarD3.k() || tg0VarD3.i();
                    D(i28, z12);
                    i5 = (i5 == 0 || !z12) ? 0 : 1;
                    if (!z12) {
                        C(i28);
                    }
                }
                i28++;
            }
        } else {
            le6Var19.a.maybeThrowPrepareError();
            i5 = 1;
            i6 = 1;
        }
        long j17 = le6Var19.g.e;
        boolean z13 = i6 != 0 && le6Var19.e && (j17 == j || j17 <= this.B.s);
        if (z13 && this.F) {
            this.F = false;
            int i29 = this.B.n;
            this.C.c(0);
            s0(this.z.c(this.B.e, false), i29, 5, false);
        }
        if (!z13 || !le6Var19.g.j) {
            xt7 xt7Var4 = this.B;
            if (xt7Var4.e == 2) {
                qe6 qe6Var8 = this.r;
                if (this.O == 0) {
                    zY = y();
                } else if (i5 != 0) {
                    if (xt7Var4.g) {
                        long j18 = l0(xt7Var4.a, qe6Var8.f3958i.g.a) ? this.t.f2922i : j;
                        le6 le6Var20 = qe6Var8.l;
                        boolean z14 = le6Var20.g() && le6Var20.g.j;
                        boolean z15 = le6Var20.g.a.b() && !le6Var20.e;
                        if (!z14 && !z15) {
                            long jN = n(le6Var20.d());
                            j92 j92Var = this.f;
                            lda ldaVar2 = this.B.a;
                            float f = this.n.getPlaybackParameters().a;
                            boolean z16 = this.B.l;
                            boolean z17 = this.G;
                            j92Var.getClass();
                            long jB = jya.B(jN, f);
                            long jMin = z17 ? j92Var.e : j92Var.d;
                            if (j18 != j) {
                                jMin = Math.min(j18 / 2, jMin);
                            }
                            if (jMin > 0 && jB < jMin) {
                                e52 e52Var2 = j92Var.a;
                                synchronized (e52Var2) {
                                    i8 = e52Var2.e * e52Var2.c;
                                }
                                if (i8 < j92Var.b()) {
                                    zY = false;
                                }
                            }
                        }
                    }
                    zY = true;
                } else {
                    zY = false;
                }
                if (zY) {
                    h0(i3);
                    this.U = null;
                    if (k0()) {
                        v0(false, false);
                        m92 m92Var2 = this.n;
                        z = true;
                        m92Var2.c = true;
                        ((zt9) m92Var2.d).e();
                        m0();
                    }
                } else {
                    z = true;
                    if (this.B.e == i3 && (this.O != 0 ? i5 == 0 : !y())) {
                        v0(k0(), false);
                        h0(2);
                        if (this.G) {
                            for (le6Var = this.r.f3958i; le6Var != null; le6Var = le6Var.m) {
                                for (fg3 fg3Var : (fg3[]) le6Var.o.e) {
                                    if (fg3Var != null) {
                                        fg3Var.b();
                                    }
                                }
                            }
                            h92Var = this.t;
                            j2 = h92Var.f2922i;
                            if (j2 != j) {
                                long j19 = j2 + h92Var.c;
                                h92Var.f2922i = j19;
                                j3 = h92Var.f2921h;
                                if (j3 != j && j19 > j3) {
                                    h92Var.f2922i = j3;
                                }
                                h92Var.m = j;
                            }
                        }
                        o0();
                    }
                }
            } else {
                z = true;
                if (this.B.e == i3) {
                    v0(k0(), false);
                    h0(2);
                    if (this.G) {
                        while (le6Var != null) {
                            while (i7 < r7) {
                                if (fg3Var != null) {
                                    fg3Var.b();
                                }
                            }
                        }
                        h92Var = this.t;
                        j2 = h92Var.f2922i;
                        if (j2 != j) {
                            long j110 = j2 + h92Var.c;
                            h92Var.f2922i = j110;
                            j3 = h92Var.f2921h;
                            if (j3 != j) {
                                h92Var.f2922i = j3;
                            }
                            h92Var.m = j;
                        }
                    }
                    o0();
                }
            }
            if (this.B.e == 2) {
                i10 = 0;
                while (true) {
                    os8VarArr = this.a;
                    if (i10 < os8VarArr.length) {
                        break;
                    }
                    if (os8VarArr[i10].d(le6Var19) != null) {
                        C(i10);
                    }
                    i10++;
                }
                xt7Var2 = this.B;
                if (xt7Var2.g && xt7Var2.r < 500000 && x(this.r.l) && k0()) {
                    long j20 = this.V;
                    h5a h5aVar = this.p;
                    if (j20 == C.TIME_UNSET) {
                        h5aVar.getClass();
                        this.V = SystemClock.elapsedRealtime();
                    } else {
                        h5aVar.getClass();
                        if (SystemClock.elapsedRealtime() - this.V >= 4000) {
                            j2b.h("Playback stuck buffering and not loading");
                            return;
                        }
                    }
                } else {
                    this.V = C.TIME_UNSET;
                }
            } else {
                this.V = C.TIME_UNSET;
            }
            if (k0() || this.B.e != i3) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (this.N || !this.M || !z2) {
                z = false;
            }
            xt7Var = this.B;
            if (xt7Var.p != z) {
                z3 = z;
                this.B = new xt7(xt7Var.a, xt7Var.b, xt7Var.c, xt7Var.d, xt7Var.e, xt7Var.f, xt7Var.g, xt7Var.f4587h, xt7Var.f4588i, xt7Var.j, xt7Var.k, xt7Var.l, xt7Var.m, xt7Var.n, xt7Var.o, xt7Var.q, xt7Var.r, xt7Var.s, xt7Var.t, z3);
            } else {
                z3 = z;
            }
            this.M = false;
            if (!z3 && (i9 = this.B.e) != 4 && (z2 || i9 == 2 || (i9 == 3 && this.O != 0))) {
                R(j14);
            }
            Trace.endSection();
        }
        h0(i4);
        o0();
        z = true;
        if (this.B.e == 2) {
            i10 = 0;
            while (true) {
                os8VarArr = this.a;
                if (i10 < os8VarArr.length) {
                    break;
                    break;
                } else {
                    if (os8VarArr[i10].d(le6Var19) != null) {
                        C(i10);
                    }
                    i10++;
                }
            }
            xt7Var2 = this.B;
            if (xt7Var2.g) {
                this.V = C.TIME_UNSET;
            } else {
                this.V = C.TIME_UNSET;
            }
        } else {
            this.V = C.TIME_UNSET;
        }
        if (k0()) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (this.N) {
            z = false;
        } else {
            z = false;
        }
        xt7Var = this.B;
        if (xt7Var.p != z) {
            z3 = z;
            this.B = new xt7(xt7Var.a, xt7Var.b, xt7Var.c, xt7Var.d, xt7Var.e, xt7Var.f, xt7Var.g, xt7Var.f4587h, xt7Var.f4588i, xt7Var.j, xt7Var.k, xt7Var.l, xt7Var.m, xt7Var.n, xt7Var.o, xt7Var.q, xt7Var.r, xt7Var.s, xt7Var.t, z3);
        } else {
            z3 = z;
        }
        this.M = false;
        if (!z3) {
            R(j14);
        }
        Trace.endSection();
    }

    public final void f0(boolean z) {
        this.K = z;
        lda ldaVar = this.B.a;
        qe6 qe6Var = this.r;
        qe6Var.f3957h = z;
        int iR = qe6Var.r(ldaVar);
        if ((iR & 1) != 0) {
            S(true);
        } else if ((iR & 2) != 0) {
            d();
        }
        s(false);
    }

    public final void g(le6 le6Var, int i2, boolean z, long j) {
        os8 os8Var = this.a[i2];
        boolean zG = os8Var.g();
        tg0 tg0Var = (tg0) os8Var.e;
        if (zG) {
            return;
        }
        boolean z2 = le6Var == this.r.f3958i;
        rha rhaVar = le6Var.o;
        ms8 ms8Var = ((ms8[]) rhaVar.d)[i2];
        fg3 fg3Var = ((fg3[]) rhaVar.e)[i2];
        boolean z3 = k0() && this.B.e == 3;
        boolean z4 = !z && z3;
        this.O++;
        w49 w49Var = le6Var.c[i2];
        long j2 = le6Var.p;
        xe6 xe6Var = le6Var.g.a;
        tg0 tg0Var2 = (tg0) os8Var.f;
        int length = fg3Var != null ? fg3Var.length() : 0;
        b[] bVarArr = new b[length];
        for (int i3 = 0; i3 < length; i3++) {
            fg3Var.getClass();
            bVarArr[i3] = fg3Var.getFormat(i3);
        }
        int i4 = os8Var.d;
        m92 m92Var = this.n;
        if (i4 == 0 || i4 == 2 || i4 == 4) {
            os8Var.a = true;
            bxb.m(tg0Var.f4197h == 0);
            tg0Var.d = ms8Var;
            tg0Var.f4197h = 1;
            tg0Var.m(z4, z2);
            tg0Var.v(bVarArr, w49Var, j, j2, xe6Var);
            tg0Var.n = false;
            tg0Var.l = j;
            tg0Var.m = j;
            tg0Var.n(j, z4);
            m92Var.d(tg0Var);
        } else {
            os8Var.b = true;
            tg0Var2.getClass();
            bxb.m(tg0Var2.f4197h == 0);
            tg0Var2.d = ms8Var;
            tg0Var2.f4197h = 1;
            tg0Var2.m(z4, z2);
            tg0Var2.v(bVarArr, w49Var, j, j2, xe6Var);
            tg0Var2.n = false;
            tg0Var2.l = j;
            tg0Var2.m = j;
            tg0Var2.n(j, z4);
            m92Var.d(tg0Var2);
        }
        uf3 uf3Var = new uf3(this);
        tg0 tg0VarD = os8Var.d(le6Var);
        tg0VarD.getClass();
        tg0VarD.handleMessage(11, uf3Var);
        if (z3 && z2) {
            os8Var.n();
        }
    }

    public final void g0(ok9 ok9Var) throws Throwable {
        this.C.c(1);
        yf6 yf6Var = this.s;
        int size = ((ArrayList) yf6Var.b).size();
        if (ok9Var.b.length != size) {
            ok9Var = new ok9(new Random(ok9Var.a.nextLong())).a(size);
        }
        yf6Var.l = ok9Var;
        t(yf6Var.e(), false);
    }

    @Override // defpackage.ob9
    public final void h(pb9 pb9Var) {
        this.f3206h.a(9, (je6) pb9Var).b();
    }

    public final void h0(int i2) {
        xt7 xt7Var = this.B;
        if (xt7Var.e != i2) {
            if (i2 != 2) {
                this.V = C.TIME_UNSET;
            }
            this.B = xt7Var.h(i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0228  */
    /* JADX WARN: Code duplicated, block: B:124:0x022c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0241 A[LOOP:1: B:129:0x023b->B:131:0x0241, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x0290  */
    /* JADX WARN: Code duplicated, block: B:151:0x0245 A[EDGE_INSN: B:151:0x0245->B:132:0x0245 BREAK  A[LOOP:1: B:129:0x023b->B:131:0x0241], SYNTHETIC] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        ExoPlaybackException exoPlaybackException;
        int i2;
        le6 le6Var;
        le6 le6Var2;
        le6 le6Var3;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i4 = message.arg2;
                    this.C.c(1);
                    s0(this.z.c(this.B.e, z), i4 >> 4, i4 & 15, z);
                    break;
                case 2:
                    f();
                    break;
                case 3:
                    T((ag3) message.obj);
                    break;
                case 4:
                    b0((au7) message.obj);
                    break;
                case 5:
                    e0((o99) message.obj);
                    break;
                case 6:
                    n0(false, true);
                    break;
                case 7:
                    H();
                    return true;
                case 8:
                    u((je6) message.obj);
                    break;
                case 9:
                    q((je6) message.obj);
                    break;
                case 10:
                    K();
                    break;
                case 11:
                    d0(message.arg1);
                    break;
                case 12:
                    f0(message.arg1 != 0);
                    break;
                case 13:
                    Y(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    V((jy7) message.obj);
                    break;
                case 15:
                    W((jy7) message.obj);
                    break;
                case 16:
                    au7 au7Var = (au7) message.obj;
                    v(au7Var, au7Var.a, true, false);
                    break;
                case 17:
                    Z((wf3) message.obj);
                    break;
                case 18:
                    a((wf3) message.obj, message.arg1);
                    break;
                case 19:
                    yz0.o(message.obj);
                    F();
                    throw null;
                case 20:
                    J(message.arg1, message.arg2, (ok9) message.obj);
                    break;
                case 21:
                    g0((ok9) message.obj);
                    break;
                case 22:
                    E();
                    break;
                case 23:
                    a0(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    c();
                    break;
                case 26:
                    K();
                    S(true);
                    break;
                case 27:
                    r0(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    c0((cf3) message.obj);
                    break;
                case 29:
                    G();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    i0(pair.first, (AtomicBoolean) pair.second);
                    break;
                case 31:
                    X((d20) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    j0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    o(message.arg1);
                    break;
                case 34:
                    p();
                    break;
            }
        } catch (ParserException e) {
            int i5 = e.dataType;
            if (i5 == 1) {
                i3 = e.contentIsMalformed ? 3001 : 3003;
            } else if (i5 == 4) {
                i3 = e.contentIsMalformed ? 3002 : 3004;
            }
            r(e, i3);
        } catch (DataSourceException e2) {
            r(e2, e2.reason);
        } catch (ExoPlaybackException e3) {
            e = e3;
            int i6 = e.type;
            os8[] os8VarArr = this.a;
            qe6 qe6Var = this.r;
            if (i6 == 1 && (le6Var2 = qe6Var.j) != null) {
                int i7 = e.rendererIndex;
                e = e.copyWithMediaPeriodId(((!os8VarArr[i7 % os8VarArr.length].i(i7) || (le6Var3 = le6Var2.m) == null) ? le6Var2.g : le6Var3.g).a);
            }
            int i8 = e.type;
            m5a m5aVar = this.f3206h;
            if (i8 == 1) {
                int i9 = e.rendererIndex;
                if (os8VarArr[i9 % os8VarArr.length].i(i9)) {
                    this.Y = true;
                    d();
                    le6 le6VarG = qe6Var.g();
                    le6 le6Var4 = qe6Var.f3958i;
                    if (le6Var4 != le6VarG) {
                        while (le6Var4 != null) {
                            le6 le6Var5 = le6Var4.m;
                            if (le6Var5 == le6VarG) {
                                break;
                            }
                            le6Var4 = le6Var5;
                        }
                    }
                    qe6Var.n(le6Var4);
                    if (this.B.e != 4) {
                        z();
                        m5aVar.e(2);
                    }
                } else {
                    exoPlaybackException = this.U;
                    if (exoPlaybackException != null) {
                        exoPlaybackException.addSuppressed(e);
                        e = this.U;
                    }
                    if (e.type == 1 && qe6Var.f3958i != qe6Var.j) {
                        while (true) {
                            le6Var = qe6Var.f3958i;
                            if (le6Var != qe6Var.j) {
                                break;
                            }
                            qe6Var.a();
                        }
                        bxb.k(le6Var);
                        B();
                        oe6 oe6Var = le6Var.g;
                        xe6 xe6Var = oe6Var.a;
                        long j = oe6Var.b;
                        this.B = w(xe6Var, j, oe6Var.c, j, true, 0);
                    }
                    if (e.isRecoverable || !(this.U == null || (i2 = e.errorCode) == 5004 || i2 == 5003)) {
                        te6.c0("ExoPlayerImplInternal", "Playback error", e);
                        n0(true, false);
                        this.B = this.B.f(e);
                    } else {
                        te6.K0("Recoverable renderer error", e);
                        if (this.U == null) {
                            this.U = e;
                        }
                        k5a k5aVarA = m5aVar.a(25, e);
                        Handler handler = m5aVar.a;
                        Message message2 = k5aVarA.a;
                        message2.getClass();
                        handler.sendMessageAtFrontOfQueue(message2);
                        k5aVarA.a();
                    }
                }
            } else {
                exoPlaybackException = this.U;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.U;
                }
                if (e.type == 1) {
                    while (true) {
                        le6Var = qe6Var.f3958i;
                        if (le6Var != qe6Var.j) {
                            break;
                            break;
                        }
                        qe6Var.a();
                    }
                    bxb.k(le6Var);
                    B();
                    oe6 oe6Var2 = le6Var.g;
                    xe6 xe6Var2 = oe6Var2.a;
                    long j2 = oe6Var2.b;
                    this.B = w(xe6Var2, j2, oe6Var2.c, j2, true, 0);
                }
                if (e.isRecoverable) {
                    te6.c0("ExoPlayerImplInternal", "Playback error", e);
                    n0(true, false);
                    this.B = this.B.f(e);
                } else {
                    te6.c0("ExoPlayerImplInternal", "Playback error", e);
                    n0(true, false);
                    this.B = this.B.f(e);
                }
            }
        } catch (DrmSession$DrmSessionException e4) {
            r(e4, e4.errorCode);
        } catch (BehindLiveWindowException e5) {
            r(e5, 1002);
        } catch (IOException e6) {
            r(e6, 2000);
        } catch (RuntimeException e7) {
            ExoPlaybackException exoPlaybackExceptionCreateForUnexpected = ExoPlaybackException.createForUnexpected(e7, ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) ? 1004 : 1000);
            te6.c0("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForUnexpected);
            n0(true, false);
            this.B = this.B.f(exoPlaybackExceptionCreateForUnexpected);
        }
        B();
        return true;
    }

    public final void i(boolean[] zArr, long j) {
        os8[] os8VarArr;
        a aVar;
        long j2;
        le6 le6Var = this.r.j;
        rha rhaVar = le6Var.o;
        int i2 = 0;
        while (true) {
            os8VarArr = this.a;
            if (i2 >= os8VarArr.length) {
                break;
            }
            if (!rhaVar.l(i2)) {
                os8VarArr[i2].l();
            }
            i2++;
        }
        int i3 = 0;
        while (i3 < os8VarArr.length) {
            if (rhaVar.l(i3) && os8VarArr[i3].d(le6Var) == null) {
                aVar = this;
                j2 = j;
                aVar.g(le6Var, i3, zArr[i3], j2);
            } else {
                aVar = this;
                j2 = j;
            }
            i3++;
            this = aVar;
            j = j2;
        }
    }

    public final void i0(Object obj, AtomicBoolean atomicBoolean) {
        for (os8 os8Var : this.a) {
            tg0 tg0Var = (tg0) os8Var.e;
            if (tg0Var.b == 2) {
                int i2 = os8Var.d;
                if (i2 == 4 || i2 == 1) {
                    tg0 tg0Var2 = (tg0) os8Var.f;
                    tg0Var2.getClass();
                    tg0Var2.handleMessage(1, obj);
                } else {
                    tg0Var.handleMessage(1, obj);
                }
            }
        }
        int i3 = this.B.e;
        if (i3 == 3 || i3 == 2) {
            this.f3206h.e(2);
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final long j(lda ldaVar, Object obj, long j) {
        gda gdaVar = this.l;
        int i2 = ldaVar.g(obj, gdaVar).c;
        ida idaVar = this.k;
        ldaVar.n(i2, idaVar);
        return (idaVar.e != C.TIME_UNSET && idaVar.a() && idaVar.f3014h) ? jya.O(jya.z(idaVar.f) - idaVar.e) - (j + gdaVar.e) : C.TIME_UNSET;
    }

    public final void j0(float f) {
        this.Z = f;
        float f2 = f * this.z.g;
        for (os8 os8Var : this.a) {
            tg0 tg0Var = (tg0) os8Var.e;
            if (tg0Var.b == 1) {
                tg0Var.handleMessage(2, Float.valueOf(f2));
                tg0 tg0Var2 = (tg0) os8Var.f;
                if (tg0Var2 != null) {
                    tg0Var2.handleMessage(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final long k(le6 le6Var) {
        if (le6Var == null) {
            return 0L;
        }
        long jMax = le6Var.p;
        if (!le6Var.e) {
            return jMax;
        }
        int i2 = 0;
        while (true) {
            os8[] os8VarArr = this.a;
            if (i2 >= os8VarArr.length) {
                return jMax;
            }
            if (os8VarArr[i2].d(le6Var) != null) {
                tg0 tg0VarD = os8VarArr[i2].d(le6Var);
                Objects.requireNonNull(tg0VarD);
                long j = tg0VarD.m;
                if (j == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jMax = Math.max(j, jMax);
            }
            i2++;
        }
    }

    public final boolean k0() {
        xt7 xt7Var = this.B;
        return xt7Var.l && xt7Var.n == 0;
    }

    @Override // defpackage.he6
    public final void l(je6 je6Var) {
        this.f3206h.a(8, je6Var).b();
    }

    public final boolean l0(lda ldaVar, xe6 xe6Var) {
        if (xe6Var.b() || ldaVar.p()) {
            return false;
        }
        int i2 = ldaVar.g(xe6Var.a, this.l).c;
        ida idaVar = this.k;
        ldaVar.n(i2, idaVar);
        return idaVar.a() && idaVar.f3014h && idaVar.e != C.TIME_UNSET;
    }

    public final Pair m(lda ldaVar) {
        long j = 0;
        if (ldaVar.p()) {
            return Pair.create(xt7.u, 0L);
        }
        int iA = ldaVar.a(this.K);
        Pair pairI = ldaVar.i(this.k, this.l, iA, C.TIME_UNSET);
        xe6 xe6VarP = this.r.p(ldaVar, pairI.first, 0L);
        long jLongValue = ((Long) pairI.second).longValue();
        if (xe6VarP.b()) {
            Object obj = xe6VarP.a;
            gda gdaVar = this.l;
            ldaVar.g(obj, gdaVar);
            if (xe6VarP.c == gdaVar.e(xe6VarP.b)) {
                gdaVar.g.getClass();
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(xe6VarP, Long.valueOf(j));
    }

    public final void m0() {
        le6 le6Var = this.r.f3958i;
        if (le6Var == null) {
            return;
        }
        rha rhaVar = le6Var.o;
        int i2 = 0;
        while (true) {
            os8[] os8VarArr = this.a;
            if (i2 >= os8VarArr.length) {
                return;
            }
            if (rhaVar.l(i2)) {
                os8VarArr[i2].n();
            }
            i2++;
        }
    }

    public final long n(long j) {
        le6 le6Var = this.r.l;
        if (le6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.Q - le6Var.p));
    }

    public final void n0(boolean z, boolean z2) {
        L(z || !this.L, false, true, false);
        this.C.c(z2 ? 1 : 0);
        j92 j92Var = this.f;
        if (j92Var.f3380h.remove(this.v) != null) {
            j92Var.d();
        }
        this.z.c(1, this.B.l);
        h0(1);
    }

    public final void o(int i2) {
        xt7 xt7Var = this.B;
        s0(i2, xt7Var.n, xt7Var.m, xt7Var.l);
    }

    public final void o0() {
        m92 m92Var = this.n;
        m92Var.c = false;
        zt9 zt9Var = (zt9) m92Var.d;
        if (zt9Var.b) {
            zt9Var.d(zt9Var.getPositionUs());
            zt9Var.b = false;
        }
        for (os8 os8Var : this.a) {
            tg0 tg0Var = (tg0) os8Var.f;
            tg0 tg0Var2 = (tg0) os8Var.e;
            if (os8.h(tg0Var2)) {
                os8.b(tg0Var2);
            }
            if (tg0Var != null && tg0Var.f4197h != 0) {
                os8.b(tg0Var);
            }
        }
    }

    public final void p() {
        j0(this.Z);
    }

    public final void p0() {
        le6 le6Var = this.r.l;
        boolean z = this.I || (le6Var != null && le6Var.a.isLoading());
        xt7 xt7Var = this.B;
        if (z != xt7Var.g) {
            this.B = xt7Var.b(z);
        }
    }

    public final void q(je6 je6Var) {
        qe6 qe6Var = this.r;
        le6 le6Var = qe6Var.l;
        if (le6Var != null && le6Var.a == je6Var) {
            qe6Var.m(this.Q);
            z();
            return;
        }
        le6 le6Var2 = qe6Var.m;
        if (le6Var2 == null || le6Var2.a != je6Var) {
            return;
        }
        A();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void q0(rha rhaVar) {
        le6 le6Var = this.r.l;
        le6Var.getClass();
        n(le6Var.d());
        if (l0(this.B.a, le6Var.g.a)) {
            long j = this.t.f2922i;
        }
        lda ldaVar = this.B.a;
        float f = this.n.getPlaybackParameters().a;
        boolean z = this.B.l;
        fg3[] fg3VarArr = (fg3[]) rhaVar.e;
        j92 j92Var = this.f;
        i92 i92Var = (i92) j92Var.f3380h.get(this.v);
        i92Var.getClass();
        int iMax = j92Var.f;
        if (iMax == -1) {
            int length = fg3VarArr.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = C.DEFAULT_VIDEO_BUFFER_SIZE;
                if (i2 >= length) {
                    iMax = Math.max(C.DEFAULT_VIDEO_BUFFER_SIZE, i3);
                    break;
                }
                fg3 fg3Var = fg3VarArr[i2];
                if (fg3Var != null) {
                    switch (fg3Var.getTrackGroup().c) {
                        case -2:
                            i4 = 0;
                            i3 += i4;
                            break;
                        case -1:
                        case 1:
                            i3 += i4;
                            break;
                        case 0:
                            i4 = 144310272;
                            i3 += i4;
                            break;
                        case 2:
                            i4 = 131072000;
                            i3 += i4;
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            i4 = 131072;
                            i3 += i4;
                            break;
                        default:
                            gx8.c();
                            break;
                    }
                    return;
                }
                i2++;
            }
        }
        i92Var.b = iMax;
        j92Var.d();
    }

    public final void r(IOException iOException, int i2) {
        ExoPlaybackException exoPlaybackExceptionCreateForSource = ExoPlaybackException.createForSource(iOException, i2);
        le6 le6Var = this.r.f3958i;
        if (le6Var != null) {
            exoPlaybackExceptionCreateForSource = exoPlaybackExceptionCreateForSource.copyWithMediaPeriodId(le6Var.g.a);
        }
        te6.c0("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForSource);
        n0(false, false);
        this.B = this.B.f(exoPlaybackExceptionCreateForSource);
    }

    public final void r0(int i2, int i3, List list) throws Throwable {
        this.C.c(1);
        yf6 yf6Var = this.s;
        yf6Var.getClass();
        ArrayList arrayList = (ArrayList) yf6Var.b;
        bxb.h(i2 >= 0 && i2 <= i3 && i3 <= arrayList.size());
        bxb.h(list.size() == i3 - i2);
        for (int i4 = i2; i4 < i3; i4++) {
            ((wf6) arrayList.get(i4)).a.s((ud6) list.get(i4 - i2));
        }
        t(yf6Var.e(), false);
    }

    public final void s(boolean z) {
        le6 le6Var = this.r.l;
        xe6 xe6Var = le6Var == null ? this.B.b : le6Var.g.a;
        boolean zEquals = this.B.k.equals(xe6Var);
        if (!zEquals) {
            this.B = this.B.c(xe6Var);
        }
        xt7 xt7Var = this.B;
        xt7Var.q = le6Var == null ? xt7Var.s : le6Var.d();
        xt7 xt7Var2 = this.B;
        xt7Var2.r = n(xt7Var2.q);
        if ((!zEquals || z) && le6Var != null && le6Var.e) {
            q0(le6Var.o);
        }
    }

    public final void s0(int i2, int i3, int i4, boolean z) {
        boolean z2 = z && i2 != -1;
        if (i2 == -1) {
            i4 = 2;
        } else if (i4 == 2) {
            i4 = 1;
        }
        if (i2 == 0) {
            i3 = 1;
        } else if (i3 == 1) {
            i3 = 0;
        }
        xt7 xt7Var = this.B;
        if (xt7Var.l == z2 && xt7Var.n == i3 && xt7Var.m == i4) {
            return;
        }
        this.B = xt7Var.e(i4, i3, z2);
        v0(false, false);
        qe6 qe6Var = this.r;
        for (le6 le6Var = qe6Var.f3958i; le6Var != null; le6Var = le6Var.m) {
            for (fg3 fg3Var : (fg3[]) le6Var.o.e) {
                if (fg3Var != null) {
                    fg3Var.c(z2);
                }
            }
        }
        if (!k0()) {
            o0();
            t0();
            qe6Var.m(this.Q);
            return;
        }
        int i5 = this.B.e;
        m5a m5aVar = this.f3206h;
        if (i5 != 3) {
            if (i5 == 2) {
                m5aVar.e(2);
            }
        } else {
            m92 m92Var = this.n;
            m92Var.c = true;
            ((zt9) m92Var.d).e();
            m0();
            m5aVar.e(2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:202:0x0372  */
    /* JADX WARN: Code duplicated, block: B:203:0x0375  */
    /* JADX WARN: Code duplicated, block: B:208:0x038a  */
    /* JADX WARN: Code duplicated, block: B:210:0x0394 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:216:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:219:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:221:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:225:0x03db  */
    /* JADX WARN: Code duplicated, block: B:230:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:231:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:234:0x0401  */
    /* JADX WARN: Code duplicated, block: B:236:0x0409  */
    /* JADX WARN: Code duplicated, block: B:238:0x0413 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:244:0x0428  */
    /* JADX WARN: Code duplicated, block: B:247:0x0434  */
    /* JADX WARN: Code duplicated, block: B:249:0x0439  */
    /* JADX WARN: Code duplicated, block: B:253:0x045a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [lda] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v42 */
    /* JADX WARN: Type inference failed for: r2v24, types: [lda] */
    /* JADX WARN: Type inference failed for: r2v29, types: [xt7] */
    /* JADX WARN: Type inference failed for: r2v50, types: [qe6] */
    /* JADX WARN: Type inference failed for: r38v0, types: [io.bidmachine.media3.exoplayer.a] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v34, types: [lda] */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void t(lda ldaVar, boolean z) throws Throwable {
        ida idaVar;
        Object obj;
        int iA;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        gda gdaVar;
        lda ldaVar2;
        long j;
        long j2;
        zf3 zf3Var;
        int i4;
        long jLongValue;
        boolean z6;
        int i5;
        boolean z7;
        boolean z8;
        long j3;
        int iA2;
        boolean z9;
        ?? r11;
        xe6 xe6Var;
        long jU;
        ?? r15;
        boolean z10;
        long j4;
        xe6 xe6Var2;
        Object obj2;
        ?? r9;
        int i6;
        boolean z11;
        int i7;
        char c;
        char c2;
        boolean z12;
        boolean z13;
        char c3;
        ?? r8;
        lda ldaVar3;
        int i8;
        le6 le6Var;
        boolean z14;
        boolean z15;
        long j5;
        xe6 xe6Var3;
        Object obj3;
        boolean z16;
        int i9;
        xt7 xt7Var = this.B;
        ag3 ag3Var = this.P;
        qe6 qe6Var = this.r;
        int i10 = this.J;
        boolean z17 = this.K;
        ida idaVar2 = this.k;
        gda gdaVar2 = this.l;
        if (ldaVar.p()) {
            jU = 0;
            z12 = false;
            ldaVar2 = ldaVar;
            zf3Var = new zf3(xt7.u, 0L, C.TIME_UNSET, false, true, false);
        } else {
            xe6 xe6Var4 = xt7Var.b;
            Object obj4 = xe6Var4.a;
            lda ldaVar4 = xt7Var.a;
            boolean z18 = ldaVar4.p() || ldaVar4.g(xe6Var4.a, gdaVar2).f;
            long jLongValue2 = (xt7Var.b.b() || z18) ? xt7Var.c : xt7Var.s;
            if (ag3Var != null) {
                Pair pairP = P(ldaVar, ag3Var, true, i10, z17, idaVar2, gdaVar2);
                if (pairP == null) {
                    iA2 = ldaVar.a(z17);
                    j3 = jLongValue2;
                    obj = obj4;
                    z8 = false;
                    z9 = true;
                    z7 = false;
                } else {
                    long j6 = ag3Var.c;
                    obj = pairP.first;
                    if (j6 == C.TIME_UNSET) {
                        int i11 = ldaVar.g(obj, gdaVar2).c;
                        jLongValue = jLongValue2;
                        obj = obj4;
                        z6 = false;
                        i5 = i11;
                    } else {
                        jLongValue = ((Long) pairP.second).longValue();
                        z6 = true;
                        i5 = -1;
                    }
                    z7 = z6;
                    z8 = xt7Var.e == 4;
                    j3 = jLongValue;
                    iA2 = i5;
                    z9 = false;
                }
                z2 = z8;
                z3 = z9;
                z4 = z7;
                iA = iA2;
                jLongValue2 = j3;
                idaVar = idaVar2;
                z18 = z18;
                i2 = -1;
            } else {
                if (xt7Var.a.p()) {
                    iA = ldaVar.a(z17);
                    idaVar = idaVar2;
                    obj = obj4;
                } else if (ldaVar.b(obj4) == -1) {
                    int iQ = Q(idaVar2, gdaVar2, i10, z17, obj, xt7Var.a, ldaVar);
                    idaVar = idaVar2;
                    if (iQ == -1) {
                        obj = obj4;
                        gdaVar2 = gdaVar2;
                        iQ = ldaVar.a(z17);
                        z5 = true;
                    } else {
                        obj = obj4;
                        gdaVar2 = gdaVar2;
                        z5 = false;
                    }
                    iA = iQ;
                    z3 = z5;
                    jLongValue2 = jLongValue2;
                    z18 = z18;
                    i2 = -1;
                    z2 = false;
                    z4 = false;
                } else {
                    idaVar = idaVar2;
                    if (jLongValue2 == C.TIME_UNSET) {
                        obj = obj4;
                        iA = ldaVar.g(obj, gdaVar2).c;
                    } else if (z18) {
                        xt7Var.a.g(xe6Var4.a, gdaVar2);
                        z18 = z18;
                        if (xt7Var.a.m(gdaVar2.c, idaVar, 0L).m == xt7Var.a.b(xe6Var4.a)) {
                            Pair pairI = ldaVar.i(idaVar, gdaVar2, ldaVar.g(obj, gdaVar2).c, gdaVar2.e + jLongValue2);
                            obj = pairI.first;
                            jLongValue2 = ((Long) pairI.second).longValue();
                        } else {
                            jLongValue2 = jLongValue2;
                        }
                        iA = -1;
                        i2 = -1;
                        z2 = false;
                        z3 = false;
                        z4 = true;
                    } else {
                        z18 = z18;
                        jLongValue2 = jLongValue2;
                        iA = -1;
                        i2 = -1;
                        z2 = false;
                        z3 = false;
                        z4 = false;
                    }
                }
                i2 = -1;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            if (iA != i2) {
                int i12 = iA;
                gda gdaVar3 = gdaVar2;
                i3 = i2;
                ldaVar2 = ldaVar;
                Pair pairI2 = ldaVar2.i(idaVar, gdaVar3, i12, C.TIME_UNSET);
                gdaVar = gdaVar3;
                obj = pairI2.first;
                jLongValue2 = ((Long) pairI2.second).longValue();
                j = -9223372036854775807L;
            } else {
                gda gdaVar4 = gdaVar2;
                i3 = i2;
                gdaVar = gdaVar4;
                ldaVar2 = ldaVar;
                j = jLongValue2;
            }
            xe6 xe6VarP = qe6Var.p(ldaVar2, obj, jLongValue2);
            int i13 = xe6VarP.e;
            boolean z19 = xe6Var4.a.equals(obj) && !xe6Var4.b() && !xe6VarP.b() && (i13 == i3 || ((i4 = xe6Var4.e) != i3 && i13 >= i4));
            gda gdaVarG = ldaVar2.g(obj, gdaVar);
            if (!z18 && jLongValue2 == j) {
                Object obj5 = xe6Var4.a;
                int i14 = xe6Var4.b;
                if (obj5.equals(xe6VarP.a)) {
                    if (xe6Var4.b()) {
                        gdaVarG.g(i14);
                    }
                    if (xe6VarP.b()) {
                        gdaVarG.g(xe6VarP.b);
                    }
                }
            }
            if (z19) {
                xe6VarP = xe6Var4;
            }
            if (!xe6VarP.b()) {
                j2 = jLongValue2;
            } else if (xe6VarP.equals(xe6Var4)) {
                jLongValue2 = xt7Var.s;
                j2 = jLongValue2;
            } else {
                ldaVar2.g(xe6VarP.a, gdaVar);
                if (xe6VarP.c == gdaVar.e(xe6VarP.b)) {
                    gdaVar.g.getClass();
                }
                j2 = 0;
            }
            zf3Var = new zf3(xe6VarP, j2, j, z2, z3, z4);
        }
        xe6 xe6Var5 = (xe6) zf3Var.f;
        long j7 = zf3Var.b;
        boolean z20 = zf3Var.c;
        long j8 = zf3Var.a;
        boolean z21 = (this.B.b.equals(xe6Var5) && j8 == this.B.s) ? false : true;
        try {
            if (zf3Var.d) {
                try {
                    z11 = true;
                    z11 = true;
                    if (this.B.e != 1) {
                        c = 4;
                        try {
                            h0(4);
                        } catch (Throwable th) {
                            th = th;
                            r11 = ldaVar2;
                            xe6Var = xe6Var5;
                            jU = j8;
                            z10 = true;
                            r15 = 0;
                        }
                    } else {
                        c = 4;
                    }
                    i7 = 0;
                    try {
                        L(false, false, false, true);
                        c2 = c;
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = ldaVar2;
                        xe6Var = xe6Var5;
                        jU = j8;
                        z10 = z11;
                        r15 = i7;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z11 = true;
                    i7 = 0;
                    r11 = ldaVar2;
                    xe6Var = xe6Var5;
                    jU = j8;
                    z10 = z11;
                    r15 = i7;
                }
            } else {
                z11 = true;
                i7 = 0;
                c2 = 4;
            }
            os8[] os8VarArr = this.a;
            int length = os8VarArr.length;
            int i15 = i7;
            ?? r10 = z11;
            char c4 = c2;
            while (i15 < length) {
                os8 os8Var = os8VarArr[i15];
                tg0 tg0Var = (tg0) os8Var.e;
                if (!Objects.equals(tg0Var.p, ldaVar2)) {
                    tg0Var.p = ldaVar2;
                }
                tg0 tg0Var2 = (tg0) os8Var.f;
                if (tg0Var2 != null && !Objects.equals(tg0Var2.p, ldaVar2)) {
                    tg0Var2.p = ldaVar2;
                }
                i15++;
                r10 = 1;
                c4 = 4;
            }
            try {
                if (z21) {
                    r10 = ldaVar2;
                    jU = j8;
                    z15 = false;
                    z15 = false;
                    c3 = 0;
                    c4 = 0;
                    i8 = 2;
                    z14 = true;
                    z14 = true;
                    z13 = true;
                    z12 = true;
                    if (r10.p()) {
                        xe6Var = xe6Var5;
                    } else {
                        for (le6 le6Var2 = this.r.f3958i; le6Var2 != null; le6Var2 = le6Var2.m) {
                            if (le6Var2.g.a.equals(xe6Var5)) {
                                le6Var2.g = this.r.h(r10, le6Var2.g);
                                le6Var2.k();
                            }
                        }
                        try {
                            qe6 qe6Var2 = this.r;
                            xe6Var = xe6Var5;
                            try {
                                jU = U(xe6Var, jU, qe6Var2.f3958i != qe6Var2.j, z20);
                            } catch (Throwable th4) {
                                th = th4;
                                jU = jU;
                                r8 = r10;
                                r11 = r8;
                                r15 = c3;
                                z10 = z13;
                                xt7 xt7Var2 = this.B;
                                lda ldaVar5 = xt7Var2.a;
                                xe6 xe6Var6 = xt7Var2.b;
                                if (zf3Var.e) {
                                    j4 = jU;
                                } else {
                                    j4 = -9223372036854775807L;
                                }
                                xe6Var2 = xe6Var;
                                u0(r11, xe6Var2, ldaVar5, xe6Var6, j4, false);
                                if (z21) {
                                    xt7 xt7Var3 = this.B;
                                    obj2 = xt7Var3.b.a;
                                    lda ldaVar6 = xt7Var3.a;
                                    if (z21) {
                                        r9 = r15;
                                    } else {
                                        r9 = r15;
                                    }
                                    long j9 = this.B.d;
                                    if (r11.b(obj2) == -1) {
                                        i6 = 4;
                                    } else {
                                        i6 = 3;
                                    }
                                    this.B = w(xe6Var2, jU, j7, j9, r9, i6);
                                } else {
                                    xt7 xt7Var4 = this.B;
                                    obj2 = xt7Var4.b.a;
                                    lda ldaVar7 = xt7Var4.a;
                                    if (z21) {
                                        r9 = r15;
                                    } else {
                                        r9 = r15;
                                    }
                                    long j10 = this.B.d;
                                    if (r11.b(obj2) == -1) {
                                        i6 = 4;
                                    } else {
                                        i6 = 3;
                                    }
                                    this.B = w(xe6Var2, jU, j7, j10, r9, i6);
                                }
                                M();
                                O(r11, this.B.a);
                                this.B = this.B.i(r11);
                                if (!r11.p()) {
                                    this.P = null;
                                }
                                s(r15);
                                this.f3206h.e(2);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            xe6Var = xe6Var5;
                            r8 = r10;
                            c3 = c4;
                            z13 = z12;
                            r11 = r8;
                            r15 = c3;
                            z10 = z13;
                            xt7 xt7Var5 = this.B;
                            lda ldaVar8 = xt7Var5.a;
                            xe6 xe6Var7 = xt7Var5.b;
                            if (zf3Var.e) {
                                j4 = jU;
                            } else {
                                j4 = -9223372036854775807L;
                            }
                            xe6Var2 = xe6Var;
                            u0(r11, xe6Var2, ldaVar8, xe6Var7, j4, false);
                            if (z21) {
                                xt7 xt7Var6 = this.B;
                                obj2 = xt7Var6.b.a;
                                lda ldaVar9 = xt7Var6.a;
                                if (z21) {
                                    r9 = r15;
                                } else {
                                    r9 = r15;
                                }
                                long j11 = this.B.d;
                                if (r11.b(obj2) == -1) {
                                    i6 = 4;
                                } else {
                                    i6 = 3;
                                }
                                this.B = w(xe6Var2, jU, j7, j11, r9, i6);
                            } else {
                                xt7 xt7Var7 = this.B;
                                obj2 = xt7Var7.b.a;
                                lda ldaVar10 = xt7Var7.a;
                                if (z21) {
                                    r9 = r15;
                                } else {
                                    r9 = r15;
                                }
                                long j12 = this.B.d;
                                if (r11.b(obj2) == -1) {
                                    i6 = 4;
                                } else {
                                    i6 = 3;
                                }
                                this.B = w(xe6Var2, jU, j7, j12, r9, i6);
                            }
                            M();
                            O(r11, this.B.a);
                            this.B = this.B.i(r11);
                            if (!r11.p()) {
                                this.P = null;
                            }
                            s(r15);
                            this.f3206h.e(2);
                            throw th;
                        }
                    }
                    xt7 xt7Var8 = this.B;
                    lda ldaVar11 = xt7Var8.a;
                    xe6 xe6Var8 = xt7Var8.b;
                    if (zf3Var.e) {
                        j5 = jU;
                    } else {
                        j5 = -9223372036854775807L;
                    }
                    xe6Var3 = xe6Var;
                    u0(ldaVar, xe6Var3, ldaVar11, xe6Var8, j5, false);
                    if (z21) {
                        xt7 xt7Var9 = this.B;
                        obj3 = xt7Var9.b.a;
                        lda ldaVar12 = xt7Var9.a;
                        if (z21) {
                            z16 = z15;
                        } else {
                            z16 = z15;
                        }
                        long j13 = this.B.d;
                        if (ldaVar.b(obj3) == -1) {
                            i9 = 4;
                        } else {
                            i9 = 3;
                        }
                        this.B = w(xe6Var3, jU, j7, j13, z16, i9);
                    } else {
                        xt7 xt7Var10 = this.B;
                        obj3 = xt7Var10.b.a;
                        lda ldaVar13 = xt7Var10.a;
                        if (z21) {
                            z16 = z15;
                        } else {
                            z16 = z15;
                        }
                        long j14 = this.B.d;
                        if (ldaVar.b(obj3) == -1) {
                            i9 = 4;
                        } else {
                            i9 = 3;
                        }
                        this.B = w(xe6Var3, jU, j7, j14, z16, i9);
                    }
                    M();
                    O(ldaVar, this.B.a);
                    this.B = this.B.i(ldaVar);
                    if (!ldaVar.p()) {
                        this.P = null;
                    }
                    s(z15);
                    this.f3206h.e(i8);
                    return;
                }
                try {
                    le6 le6Var3 = this.r.j;
                    try {
                        jU = j8;
                        try {
                            c4 = 0;
                            z15 = false;
                            z15 = false;
                            z15 = false;
                            i8 = 2;
                            z12 = true;
                            z14 = true;
                            z14 = true;
                            z14 = true;
                            try {
                                int iS = this.r.s(ldaVar, this.Q, le6Var3 == null ? 0L : k(le6Var3), (!b() || (le6Var = this.r.k) == null) ? 0L : k(le6Var));
                                if ((iS & 1) != 0) {
                                    S(false);
                                } else if ((iS & 2) != 0) {
                                    d();
                                }
                                xe6Var = xe6Var5;
                                xt7 xt7Var11 = this.B;
                                lda ldaVar14 = xt7Var11.a;
                                xe6 xe6Var9 = xt7Var11.b;
                                if (zf3Var.e) {
                                    j5 = jU;
                                } else {
                                    j5 = -9223372036854775807L;
                                }
                                xe6Var3 = xe6Var;
                                u0(ldaVar, xe6Var3, ldaVar14, xe6Var9, j5, false);
                                if (z21 || j7 != this.B.c) {
                                    xt7 xt7Var12 = this.B;
                                    obj3 = xt7Var12.b.a;
                                    lda ldaVar15 = xt7Var12.a;
                                    if (z21 || !z || ldaVar15.p() || ldaVar15.g(obj3, this.l).f) {
                                        z16 = z15;
                                    } else {
                                        z16 = z14;
                                    }
                                    long j15 = this.B.d;
                                    if (ldaVar.b(obj3) == -1) {
                                        i9 = 4;
                                    } else {
                                        i9 = 3;
                                    }
                                    this.B = w(xe6Var3, jU, j7, j15, z16, i9);
                                }
                                M();
                                O(ldaVar, this.B.a);
                                this.B = this.B.i(ldaVar);
                                if (!ldaVar.p()) {
                                    this.P = null;
                                }
                                s(z15);
                                this.f3206h.e(i8);
                                return;
                            } catch (Throwable th6) {
                                th = th6;
                                r10 = ldaVar;
                                xe6Var = xe6Var5;
                                r8 = r10;
                                c3 = c4;
                                z13 = z12;
                                r11 = r8;
                                r15 = c3;
                                z10 = z13;
                                xt7 xt7Var13 = this.B;
                                lda ldaVar16 = xt7Var13.a;
                                xe6 xe6Var10 = xt7Var13.b;
                                if (zf3Var.e) {
                                    j4 = jU;
                                } else {
                                    j4 = -9223372036854775807L;
                                }
                                xe6Var2 = xe6Var;
                                u0(r11, xe6Var2, ldaVar16, xe6Var10, j4, false);
                                if (z21) {
                                    xt7 xt7Var14 = this.B;
                                    obj2 = xt7Var14.b.a;
                                    lda ldaVar17 = xt7Var14.a;
                                    if (z21) {
                                        r9 = r15;
                                    } else {
                                        r9 = r15;
                                    }
                                    long j16 = this.B.d;
                                    if (r11.b(obj2) == -1) {
                                        i6 = 4;
                                    } else {
                                        i6 = 3;
                                    }
                                    this.B = w(xe6Var2, jU, j7, j16, r9, i6);
                                } else {
                                    xt7 xt7Var15 = this.B;
                                    obj2 = xt7Var15.b.a;
                                    lda ldaVar18 = xt7Var15.a;
                                    if (z21) {
                                        r9 = r15;
                                    } else {
                                        r9 = r15;
                                    }
                                    long j17 = this.B.d;
                                    if (r11.b(obj2) == -1) {
                                        i6 = 4;
                                    } else {
                                        i6 = 3;
                                    }
                                    this.B = w(xe6Var2, jU, j7, j17, r9, i6);
                                }
                                M();
                                O(r11, this.B.a);
                                this.B = this.B.i(r11);
                                if (!r11.p()) {
                                    this.P = null;
                                }
                                s(r15);
                                this.f3206h.e(2);
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            r10 = ldaVar;
                            c4 = 0;
                            z12 = true;
                            xe6Var = xe6Var5;
                            r8 = r10;
                            c3 = c4;
                            z13 = z12;
                            r11 = r8;
                            r15 = c3;
                            z10 = z13;
                            xt7 xt7Var16 = this.B;
                            lda ldaVar19 = xt7Var16.a;
                            xe6 xe6Var11 = xt7Var16.b;
                            if (zf3Var.e) {
                                j4 = jU;
                            } else {
                                j4 = -9223372036854775807L;
                            }
                            xe6Var2 = xe6Var;
                            u0(r11, xe6Var2, ldaVar19, xe6Var11, j4, false);
                            if (z21) {
                                xt7 xt7Var17 = this.B;
                                obj2 = xt7Var17.b.a;
                                lda ldaVar110 = xt7Var17.a;
                                if (z21) {
                                    r9 = r15;
                                } else {
                                    r9 = r15;
                                }
                                long j18 = this.B.d;
                                if (r11.b(obj2) == -1) {
                                    i6 = 4;
                                } else {
                                    i6 = 3;
                                }
                                this.B = w(xe6Var2, jU, j7, j18, r9, i6);
                            } else {
                                xt7 xt7Var18 = this.B;
                                obj2 = xt7Var18.b.a;
                                lda ldaVar111 = xt7Var18.a;
                                if (z21) {
                                    r9 = r15;
                                } else {
                                    r9 = r15;
                                }
                                long j19 = this.B.d;
                                if (r11.b(obj2) == -1) {
                                    i6 = 4;
                                } else {
                                    i6 = 3;
                                }
                                this.B = w(xe6Var2, jU, j7, j19, r9, i6);
                            }
                            M();
                            O(r11, this.B.a);
                            this.B = this.B.i(r11);
                            if (!r11.p()) {
                                this.P = null;
                            }
                            s(r15);
                            this.f3206h.e(2);
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        ldaVar3 = ldaVar;
                        jU = j8;
                        r10 = ldaVar3;
                        c4 = 0;
                        z12 = true;
                        xe6Var = xe6Var5;
                        r8 = r10;
                        c3 = c4;
                        z13 = z12;
                        r11 = r8;
                        r15 = c3;
                        z10 = z13;
                        xt7 xt7Var19 = this.B;
                        lda ldaVar112 = xt7Var19.a;
                        xe6 xe6Var12 = xt7Var19.b;
                        if (zf3Var.e) {
                            j4 = jU;
                        } else {
                            j4 = -9223372036854775807L;
                        }
                        xe6Var2 = xe6Var;
                        u0(r11, xe6Var2, ldaVar112, xe6Var12, j4, false);
                        if (z21) {
                            xt7 xt7Var110 = this.B;
                            obj2 = xt7Var110.b.a;
                            lda ldaVar113 = xt7Var110.a;
                            if (z21) {
                                r9 = r15;
                            } else {
                                r9 = r15;
                            }
                            long j110 = this.B.d;
                            if (r11.b(obj2) == -1) {
                                i6 = 4;
                            } else {
                                i6 = 3;
                            }
                            this.B = w(xe6Var2, jU, j7, j110, r9, i6);
                        } else {
                            xt7 xt7Var111 = this.B;
                            obj2 = xt7Var111.b.a;
                            lda ldaVar114 = xt7Var111.a;
                            if (z21) {
                                r9 = r15;
                            } else {
                                r9 = r15;
                            }
                            long j111 = this.B.d;
                            if (r11.b(obj2) == -1) {
                                i6 = 4;
                            } else {
                                i6 = 3;
                            }
                            this.B = w(xe6Var2, jU, j7, j111, r9, i6);
                        }
                        M();
                        O(r11, this.B.a);
                        this.B = this.B.i(r11);
                        if (!r11.p()) {
                            this.P = null;
                        }
                        s(r15);
                        this.f3206h.e(2);
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    ldaVar3 = ldaVar2;
                }
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (Throwable th11) {
            th = th11;
            r11 = ldaVar2;
            xe6Var = xe6Var5;
            jU = j8;
            r15 = 0;
            z10 = true;
        }
        xt7 xt7Var112 = this.B;
        lda ldaVar115 = xt7Var112.a;
        xe6 xe6Var13 = xt7Var112.b;
        if (zf3Var.e) {
            j4 = jU;
        } else {
            j4 = -9223372036854775807L;
        }
        xe6Var2 = xe6Var;
        u0(r11, xe6Var2, ldaVar115, xe6Var13, j4, false);
        if (z21 || j7 != this.B.c) {
            xt7 xt7Var113 = this.B;
            obj2 = xt7Var113.b.a;
            lda ldaVar116 = xt7Var113.a;
            if (z21 || !z || ldaVar116.p() || ldaVar116.g(obj2, this.l).f) {
                r9 = r15;
            } else {
                r9 = z10;
            }
            long j112 = this.B.d;
            if (r11.b(obj2) == -1) {
                i6 = 4;
            } else {
                i6 = 3;
            }
            this.B = w(xe6Var2, jU, j7, j112, r9, i6);
        }
        M();
        O(r11, this.B.a);
        this.B = this.B.i(r11);
        if (!r11.p()) {
            this.P = null;
        }
        s(r15);
        this.f3206h.e(2);
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ce  */
    public final void t0() {
        au7 playbackParameters;
        long j;
        float f;
        le6 le6Var = this.r.f3958i;
        if (le6Var == null) {
            return;
        }
        long discontinuity = le6Var.e ? le6Var.a.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != C.TIME_UNSET) {
            if (!le6Var.g()) {
                this.r.n(le6Var);
                s(false);
                z();
            }
            N(discontinuity);
            if (discontinuity != this.B.s) {
                xt7 xt7Var = this.B;
                this.B = w(xt7Var.b, discontinuity, xt7Var.c, discontinuity, true, 5);
            }
        } else {
            m92 m92Var = this.n;
            boolean z = le6Var != this.r.j;
            zt9 zt9Var = (zt9) m92Var.d;
            tg0 tg0Var = (tg0) m92Var.f;
            if (tg0Var == null || tg0Var.i() || ((z && ((tg0) m92Var.f).f4197h != 2) || (!((tg0) m92Var.f).k() && (z || ((tg0) m92Var.f).h())))) {
                m92Var.b = true;
                if (m92Var.c) {
                    zt9Var.e();
                }
            } else {
                mb6 mb6Var = (mb6) m92Var.g;
                mb6Var.getClass();
                long positionUs = mb6Var.getPositionUs();
                if (!m92Var.b) {
                    zt9Var.d(positionUs);
                    playbackParameters = mb6Var.getPlaybackParameters();
                    if (!playbackParameters.equals((au7) zt9Var.f)) {
                        zt9Var.b(playbackParameters);
                        ((a) m92Var.e).f3206h.a(16, playbackParameters).b();
                    }
                } else if (positionUs >= zt9Var.getPositionUs()) {
                    m92Var.b = false;
                    if (m92Var.c) {
                        zt9Var.e();
                    }
                    zt9Var.d(positionUs);
                    playbackParameters = mb6Var.getPlaybackParameters();
                    if (!playbackParameters.equals((au7) zt9Var.f)) {
                        zt9Var.b(playbackParameters);
                        ((a) m92Var.e).f3206h.a(16, playbackParameters).b();
                    }
                } else if (zt9Var.b) {
                    zt9Var.d(zt9Var.getPositionUs());
                    zt9Var.b = false;
                }
            }
            long positionUs2 = m92Var.getPositionUs();
            this.Q = positionUs2;
            long j2 = positionUs2 - le6Var.p;
            long j3 = this.B.s;
            if (!this.o.isEmpty() && !this.B.b.b()) {
                if (this.T) {
                    this.T = false;
                }
                xt7 xt7Var2 = this.B;
                xt7Var2.a.b(xt7Var2.b.a);
                int iMin = Math.min(this.S, this.o.size());
                if (iMin > 0 && this.o.get(iMin - 1) != null) {
                    j2b.c();
                    return;
                } else {
                    if (iMin < this.o.size() && this.o.get(iMin) != null) {
                        j2b.c();
                        return;
                    }
                    this.S = iMin;
                }
            }
            if (this.n.c()) {
                boolean z2 = !this.C.d;
                xt7 xt7Var3 = this.B;
                this.B = w(xt7Var3.b, j2, xt7Var3.c, j2, z2, 6);
            } else {
                xt7 xt7Var4 = this.B;
                xt7Var4.s = j2;
                xt7Var4.t = SystemClock.elapsedRealtime();
            }
        }
        this.B.q = this.r.l.d();
        xt7 xt7Var5 = this.B;
        xt7Var5.r = n(xt7Var5.q);
        xt7 xt7Var6 = this.B;
        if (xt7Var6.l && xt7Var6.e == 3 && l0(xt7Var6.a, xt7Var6.b)) {
            xt7 xt7Var7 = this.B;
            float f2 = 1.0f;
            if (xt7Var7.o.a == 1.0f) {
                h92 h92Var = this.t;
                long j4 = j(xt7Var7.a, xt7Var7.b.a, xt7Var7.s);
                long j5 = this.B.r;
                if (h92Var.d != C.TIME_UNSET) {
                    long j6 = j4 - j5;
                    long j7 = h92Var.n;
                    if (j7 == C.TIME_UNSET) {
                        h92Var.n = j6;
                        h92Var.o = 0L;
                    } else {
                        long jMax = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                        h92Var.n = jMax;
                        h92Var.o = (long) ((9.999871E-4f * Math.abs(j6 - jMax)) + (h92Var.o * 0.999f));
                    }
                    if (h92Var.m != C.TIME_UNSET) {
                        j = 1000;
                        if (SystemClock.elapsedRealtime() - h92Var.m < 1000) {
                            f2 = h92Var.l;
                        }
                    } else {
                        j = 1000;
                    }
                    h92Var.m = SystemClock.elapsedRealtime();
                    long j8 = (h92Var.o * 3) + h92Var.n;
                    if (h92Var.f2922i > j8) {
                        float fO = jya.O(j);
                        f = 1.0E-7f;
                        h92Var.f2922i = jna.K(j8, h92Var.f, h92Var.f2922i - (((long) ((h92Var.l - 1.0f) * fO)) + ((long) ((h92Var.j - 1.0f) * fO))));
                    } else {
                        f = 1.0E-7f;
                        long jI = jya.i(j4 - ((long) (Math.max(0.0f, h92Var.l - 1.0f) / 1.0E-7f)), h92Var.f2922i, j8);
                        h92Var.f2922i = jI;
                        long j9 = h92Var.f2921h;
                        if (j9 != C.TIME_UNSET && jI > j9) {
                            h92Var.f2922i = j9;
                        }
                    }
                    long j10 = j4 - h92Var.f2922i;
                    if (Math.abs(j10) < h92Var.b) {
                        h92Var.l = 1.0f;
                    } else {
                        h92Var.l = jya.g((f * j10) + 1.0f, h92Var.k, h92Var.j);
                    }
                    f2 = h92Var.l;
                }
                if (this.n.getPlaybackParameters().a != f2) {
                    au7 au7Var = new au7(f2, this.B.o.b);
                    this.f3206h.d(16);
                    this.n.b(au7Var);
                    v(this.B.o, this.n.getPlaybackParameters().a, false, false);
                }
            }
        }
    }

    public final void u(je6 je6Var) {
        le6 le6Var;
        a aVar;
        qe6 qe6Var = this.r;
        le6 le6Var2 = qe6Var.l;
        m92 m92Var = this.n;
        if (le6Var2 != null && le6Var2.a == je6Var) {
            le6Var2.getClass();
            if (!le6Var2.e) {
                float f = m92Var.getPlaybackParameters().a;
                xt7 xt7Var = this.B;
                le6Var2.f(f, xt7Var.a, xt7Var.l);
            }
            q0(le6Var2.o);
            if (le6Var2 == qe6Var.f3958i) {
                N(le6Var2.g.b);
                i(new boolean[this.a.length], qe6Var.j.e());
                le6Var2.f3557h = true;
                xt7 xt7Var2 = this.B;
                xe6 xe6Var = xt7Var2.b;
                long j = le6Var2.g.b;
                aVar = this;
                aVar.B = w(xe6Var, j, xt7Var2.c, j, false, 5);
            } else {
                aVar = this;
            }
            aVar.z();
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= qe6Var.q.size()) {
                le6Var = null;
                break;
            }
            le6Var = (le6) qe6Var.q.get(i2);
            if (le6Var.a == je6Var) {
                break;
            } else {
                i2++;
            }
        }
        if (le6Var != null) {
            bxb.m(!le6Var.e);
            float f2 = m92Var.getPlaybackParameters().a;
            xt7 xt7Var3 = this.B;
            le6Var.f(f2, xt7Var3.a, xt7Var3.l);
            le6 le6Var3 = qe6Var.m;
            if (le6Var3 == null || le6Var3.a != je6Var) {
                return;
            }
            A();
        }
    }

    public final void u0(lda ldaVar, xe6 xe6Var, lda ldaVar2, xe6 xe6Var2, long j, boolean z) {
        boolean zL0 = l0(ldaVar, xe6Var);
        Object obj = xe6Var.a;
        if (!zL0) {
            au7 au7Var = xe6Var.b() ? au7.d : this.B.o;
            m92 m92Var = this.n;
            if (m92Var.getPlaybackParameters().equals(au7Var)) {
                return;
            }
            this.f3206h.d(16);
            m92Var.b(au7Var);
            v(this.B.o, au7Var.a, false, false);
            return;
        }
        gda gdaVar = this.l;
        int i2 = ldaVar.g(obj, gdaVar).c;
        ida idaVar = this.k;
        ldaVar.n(i2, idaVar);
        ld6 ld6Var = idaVar.f3015i;
        h92 h92Var = this.t;
        h92Var.getClass();
        h92Var.d = jya.O(ld6Var.a);
        h92Var.g = jya.O(ld6Var.b);
        h92Var.f2921h = jya.O(ld6Var.c);
        float f = ld6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        h92Var.k = f;
        float f2 = ld6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        h92Var.j = f2;
        if (f == 1.0f && f2 == 1.0f) {
            h92Var.d = C.TIME_UNSET;
        }
        h92Var.a();
        if (j != C.TIME_UNSET) {
            h92Var.e = j(ldaVar, obj, j);
            h92Var.a();
            return;
        }
        if (!Objects.equals(!ldaVar2.p() ? ldaVar2.m(ldaVar2.g(xe6Var2.a, gdaVar).c, idaVar, 0L).a : null, idaVar.a) || z) {
            h92Var.e = C.TIME_UNSET;
            h92Var.a();
        }
    }

    public final void v(au7 au7Var, float f, boolean z, boolean z2) {
        int i2;
        if (z) {
            if (z2) {
                this.C.c(1);
            }
            this.B = this.B.g(au7Var);
        }
        float f2 = au7Var.a;
        le6 le6Var = this.r.f3958i;
        while (true) {
            i2 = 0;
            if (le6Var == null) {
                break;
            }
            fg3[] fg3VarArr = (fg3[]) le6Var.o.e;
            int length = fg3VarArr.length;
            while (i2 < length) {
                fg3 fg3Var = fg3VarArr[i2];
                if (fg3Var != null) {
                    fg3Var.onPlaybackSpeed(f2);
                }
                i2++;
            }
            le6Var = le6Var.m;
        }
        os8[] os8VarArr = this.a;
        int length2 = os8VarArr.length;
        while (i2 < length2) {
            os8 os8Var = os8VarArr[i2];
            float f3 = au7Var.a;
            ((tg0) os8Var.e).w(f, f3);
            tg0 tg0Var = (tg0) os8Var.f;
            if (tg0Var != null) {
                tg0Var.w(f, f3);
            }
            i2++;
        }
    }

    public final void v0(boolean z, boolean z2) {
        long jElapsedRealtime;
        this.G = z;
        if (!z || z2) {
            jElapsedRealtime = C.TIME_UNSET;
        } else {
            this.p.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.H = jElapsedRealtime;
    }

    public final xt7 w(xe6 xe6Var, long j, long j2, long j3, boolean z, int i2) {
        boolean z2;
        this.T = (!this.T && j == this.B.s && xe6Var.equals(this.B.b)) ? false : true;
        M();
        xt7 xt7Var = this.B;
        wga wgaVar = xt7Var.f4587h;
        rha rhaVar = xt7Var.f4588i;
        List listOf = xt7Var.j;
        if (this.s.g) {
            le6 le6Var = this.r.f3958i;
            wgaVar = le6Var == null ? wga.d : le6Var.n;
            rhaVar = le6Var == null ? this.e : le6Var.o;
            fg3[] fg3VarArr = (fg3[]) rhaVar.e;
            ev4 ev4Var = new ev4(4);
            boolean z3 = false;
            for (fg3 fg3Var : fg3VarArr) {
                if (fg3Var != null) {
                    uj6 uj6Var = fg3Var.getFormat(0).l;
                    if (uj6Var == null) {
                        ev4Var.d(new uj6(new tj6[0]));
                    } else {
                        ev4Var.d(uj6Var);
                        z3 = true;
                    }
                }
            }
            listOf = z3 ? ev4Var.b() : ImmutableList.of();
            if (le6Var != null) {
                oe6 oe6Var = le6Var.g;
                if (oe6Var.c != j2) {
                    le6Var.g = oe6Var.a(j2);
                }
            }
            os8[] os8VarArr = this.a;
            qe6 qe6Var = this.r;
            le6 le6Var2 = qe6Var.f3958i;
            if (le6Var2 == qe6Var.j && le6Var2 != null) {
                rha rhaVar2 = le6Var2.o;
                int i3 = 0;
                boolean z4 = false;
                while (true) {
                    if (i3 >= os8VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (rhaVar2.l(i3)) {
                        if (((tg0) os8VarArr[i3].e).b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((ms8[]) rhaVar2.d)[i3].a != 0) {
                            z4 = true;
                        }
                    }
                    i3++;
                }
                boolean z5 = z4 && z2;
                if (z5 != this.N) {
                    this.N = z5;
                    if (!z5 && this.B.p) {
                        this.f3206h.e(2);
                    }
                }
            }
        } else if (!xe6Var.equals(xt7Var.b)) {
            wgaVar = wga.d;
            rhaVar = this.e;
            listOf = ImmutableList.of();
        }
        rha rhaVar3 = rhaVar;
        List list = listOf;
        wga wgaVar2 = wgaVar;
        if (z) {
            eu6 eu6Var = this.C;
            if (!eu6Var.d || eu6Var.f == 5) {
                eu6Var.c = true;
                eu6Var.d = true;
                eu6Var.f = i2;
            } else {
                bxb.h(i2 == 5);
            }
        }
        xt7 xt7Var2 = this.B;
        return xt7Var2.d(xe6Var, j, j2, j3, n(xt7Var2.q), wgaVar2, rhaVar3, list);
    }

    public final synchronized void w0(k2a k2aVar, long j) {
        this.p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        boolean z = false;
        while (!((Boolean) k2aVar.get()).booleanValue() && j > 0) {
            try {
                this.p.getClass();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            this.p.getClass();
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public final boolean y() {
        le6 le6Var = this.r.f3958i;
        long j = le6Var.g.e;
        if (le6Var.e) {
            return j == C.TIME_UNSET || this.B.s < j || !k0();
        }
        return false;
    }

    public final void z() {
        boolean zC;
        if (x(this.r.l)) {
            le6 le6Var = this.r.l;
            long jN = n(!le6Var.e ? 0L : le6Var.a.getNextLoadPositionUs());
            le6 le6Var2 = this.r.f3958i;
            long j = l0(this.B.a, le6Var.g.a) ? this.t.f2922i : -9223372036854775807L;
            zx7 zx7Var = this.v;
            lda ldaVar = this.B.a;
            float f = this.n.getPlaybackParameters().a;
            boolean z = this.B.l;
            wv5 wv5Var = new wv5(zx7Var, jN, f, this.G, j);
            zC = this.f.c(wv5Var);
            le6 le6Var3 = this.r.f3958i;
            if (!zC && le6Var3.e && jN < 500000 && this.m > 0) {
                le6Var3.a.b(this.B.s);
                zC = this.f.c(wv5Var);
            }
        } else {
            zC = false;
        }
        this.I = zC;
        if (zC) {
            le6 le6Var4 = this.r.l;
            le6Var4.getClass();
            yw5 yw5Var = new yw5();
            yw5Var.a = this.Q - le6Var4.p;
            float f2 = this.n.getPlaybackParameters().a;
            bxb.h(f2 > 0.0f || f2 == -3.4028235E38f);
            yw5Var.b = f2;
            long j2 = this.H;
            bxb.h(j2 >= 0 || j2 == C.TIME_UNSET);
            yw5Var.c = j2;
            zw5 zw5Var = new zw5(yw5Var);
            bxb.m(le6Var4.m == null);
            le6Var4.a.i(zw5Var);
        }
        p0();
    }
}
