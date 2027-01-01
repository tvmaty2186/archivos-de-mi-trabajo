package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import io.bidmachine.media3.exoplayer.dash.DashManifestStaleException;
import io.bidmachine.media3.exoplayer.source.BehindLiveWindowException;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class j02 extends af0 {
    public mna A;
    public m62 B;
    public DashManifestStaleException C;
    public Handler D;
    public ld6 E;
    public Uri F;
    public final Uri G;
    public a02 H;
    public boolean I;
    public long J;
    public long K;
    public long L;
    public int M;
    public long N;
    public int O;
    public ud6 P;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z12 f3355i;
    public final wj1 j;
    public final k05 k;
    public final b23 l;
    public final mf9 m;
    public final ve9 n;
    public final long o;
    public final long p;
    public final u13 q;
    public final kl7 r;
    public final oz6 s;
    public final Object t;
    public final SparseArray u;
    public final f02 v;
    public final f02 w;
    public final gz6 x;
    public final qw5 y;
    public b22 z;

    static {
        wd6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [f02] */
    /* JADX WARN: Type inference failed for: r2v11, types: [f02] */
    public j02(ud6 ud6Var, z12 z12Var, kl7 kl7Var, wj1 wj1Var, k05 k05Var, b23 b23Var, mf9 mf9Var, long j, long j2) {
        this.P = ud6Var;
        this.E = ud6Var.c;
        nd6 nd6Var = ud6Var.b;
        nd6Var.getClass();
        Uri uri = nd6Var.a;
        this.F = uri;
        this.G = uri;
        this.H = null;
        this.f3355i = z12Var;
        this.r = kl7Var;
        this.j = wj1Var;
        this.l = b23Var;
        this.m = mf9Var;
        this.o = j;
        this.p = j2;
        this.k = k05Var;
        this.n = new ve9(7);
        final int i2 = 0;
        this.f3354h = false;
        this.q = a(null);
        this.t = new Object();
        this.u = new SparseArray();
        this.x = new gz6(this, 14);
        this.N = C.TIME_UNSET;
        this.L = C.TIME_UNSET;
        this.s = new oz6(this, 18);
        this.y = new wt9(this, 16);
        this.v = new Runnable(this) { // from class: f02
            public final /* synthetic */ j02 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                j02 j02Var = this.b;
                switch (i3) {
                    case 0:
                        j02Var.z();
                        break;
                    default:
                        j02Var.x(false);
                        break;
                }
            }
        };
        final int i3 = 1;
        this.w = new Runnable(this) { // from class: f02
            public final /* synthetic */ j02 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                j02 j02Var = this.b;
                switch (i4) {
                    case 0:
                        j02Var.z();
                        break;
                    default:
                        j02Var.x(false);
                        break;
                }
            }
        };
    }

    public static boolean t(bo7 bo7Var) {
        List list = bo7Var.c;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((mf) list.get(i2)).b;
            if (i3 == 1 || i3 == 2) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.af0
    public final je6 b(xe6 xe6Var, e52 e52Var, long j) {
        int iIntValue = ((Integer) xe6Var.a).intValue() - this.O;
        u13 u13VarA = a(xe6Var);
        u13 u13Var = new u13(this.d.c, 0, xe6Var);
        int i2 = this.O + iIntValue;
        a02 a02Var = this.H;
        m62 m62Var = this.B;
        long j2 = this.L;
        zx7 zx7Var = this.g;
        bxb.n(zx7Var);
        e02 e02Var = new e02(i2, a02Var, this.n, iIntValue, this.j, m62Var, this.l, u13Var, this.m, u13VarA, j2, this.y, e52Var, this.k, this.x, zx7Var);
        this.u.put(i2, e02Var);
        return e02Var;
    }

    @Override // defpackage.af0
    public final synchronized ud6 h() {
        return this.P;
    }

    @Override // defpackage.af0
    public final void j() {
        this.y.maybeThrowError();
    }

    @Override // defpackage.af0
    public final void l(m62 m62Var) {
        this.B = m62Var;
        Looper looperMyLooper = Looper.myLooper();
        zx7 zx7Var = this.g;
        bxb.n(zx7Var);
        b23 b23Var = this.l;
        b23Var.b(looperMyLooper, zx7Var);
        b23Var.prepare();
        if (this.f3354h) {
            x(false);
            return;
        }
        this.z = this.f3355i.createDataSource();
        this.A = new mna("DashMediaSource", 3);
        this.D = jya.o(null);
        z();
    }

    @Override // defpackage.af0
    public final void n(je6 je6Var) {
        e02 e02Var = (e02) je6Var;
        rx7 rx7Var = e02Var.m;
        rx7Var.f4083i = true;
        rx7Var.d.removeCallbacksAndMessages(null);
        for (y61 y61Var : e02Var.r) {
            y61Var.p(e02Var);
        }
        e02Var.q = null;
        this.u.remove(e02Var.a);
    }

    @Override // defpackage.af0
    public final void p() {
        this.I = false;
        this.z = null;
        mna mnaVar = this.A;
        if (mnaVar != null) {
            mnaVar.G(null);
            this.A = null;
        }
        this.J = 0L;
        this.K = 0L;
        this.F = this.G;
        this.C = null;
        Handler handler = this.D;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.D = null;
        }
        this.L = C.TIME_UNSET;
        this.M = 0;
        this.N = C.TIME_UNSET;
        this.u.clear();
        ve9 ve9Var = this.n;
        ((HashMap) ve9Var.b).clear();
        ((HashMap) ve9Var.c).clear();
        ((HashMap) ve9Var.d).clear();
        this.l.release();
    }

    @Override // defpackage.af0
    public final synchronized void s(ud6 ud6Var) {
        this.P = ud6Var;
    }

    public final void u() {
        boolean z;
        mna mnaVar = this.A;
        ab6 ab6Var = new ab6(this, 16);
        synchronized (bh7.g) {
            z = bh7.f351h;
        }
        if (z) {
            ab6Var.N();
            return;
        }
        if (mnaVar == null) {
            mnaVar = new mna("SntpClient", 3);
        }
        mnaVar.Q(new s62(16), new i02(ab6Var, 1), 1);
    }

    public final void v(ll7 ll7Var, long j) {
        long j2 = ll7Var.a;
        fw9 fw9Var = ll7Var.d;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j, fw9Var.d);
        this.m.getClass();
        this.q.c(ew5Var, ll7Var.c, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    public final void w(IOException iOException) {
        te6.c0("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.L = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        x(true);
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0291  */
    /* JADX WARN: Code duplicated, block: B:156:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:159:0x0301  */
    /* JADX WARN: Code duplicated, block: B:195:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:196:0x03bd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17, types: [int] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r15v10, types: [int] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r5v25, types: [fg3] */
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
    public final void x(boolean z) {
        long j;
        long jMax;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        long j4;
        long j5;
        int i2;
        long jMin;
        float f;
        float f2;
        long jB0;
        long jO;
        long jMin2;
        boolean z4;
        boolean z5 = false;
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.u;
            if (i3 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i3);
            if (iKeyAt >= this.O) {
                e02 e02Var = (e02) sparseArray.valueAt(i3);
                a02 a02Var = this.H;
                int i4 = iKeyAt - this.O;
                e02Var.u = a02Var;
                e02Var.v = i4;
                rx7 rx7Var = e02Var.m;
                rx7Var.f4082h = z5;
                rx7Var.f = a02Var;
                Iterator it = rx7Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < rx7Var.f.f12h) {
                        it.remove();
                    }
                }
                y61[] y61VarArr = e02Var.r;
                if (y61VarArr != null) {
                    int length = y61VarArr.length;
                    for (?? r10 = z5; r10 < length; r10++) {
                        a72 a72Var = y61VarArr[r10].e;
                        y62[] y62VarArr = a72Var.f37i;
                        try {
                            a72Var.k = a02Var;
                            a72Var.l = i4;
                            long jC = a02Var.c(i4);
                            ArrayList arrayListA = a72Var.a();
                            for (?? r15 = z5; r15 < y62VarArr.length; r15++) {
                                try {
                                    y62VarArr[r15] = y62VarArr[r15].b(jC, (ku8) arrayListA.get(a72Var.j.getIndexInTrackGroup(r15)));
                                } catch (BehindLiveWindowException e) {
                                    e = e;
                                    a72Var.m = e;
                                }
                            }
                        } catch (BehindLiveWindowException e2) {
                            e = e2;
                        }
                        z5 = false;
                    }
                    z4 = true;
                    e02Var.q.h(e02Var);
                } else {
                    z4 = true;
                }
                e02Var.w = a02Var.a(i4).d;
                for (bd3 bd3Var : e02Var.s) {
                    for (dd3 dd3Var : e02Var.w) {
                        if (dd3Var.a().equals(bd3Var.e.a())) {
                            bd3Var.b(dd3Var, (a02Var.d && i4 == a02Var.m.size() + (-1)) ? z4 : false);
                            break;
                        }
                    }
                }
            }
            i3++;
            z5 = false;
        }
        int i5 = 1;
        bo7 bo7VarA = this.H.a(0);
        int size = this.H.m.size() - 1;
        bo7 bo7VarA2 = this.H.a(size);
        long jC2 = this.H.c(size);
        long jO2 = jya.O(jya.z(this.L));
        long jC3 = this.H.c(0);
        long j6 = bo7VarA.b;
        List list = bo7VarA.c;
        long jO3 = jya.O(j6);
        boolean zT = t(bo7VarA);
        long jMax2 = jO3;
        int i6 = 0;
        while (true) {
            long j7 = jO3;
            if (i6 >= list.size()) {
                j = 0;
                jMax = jMax2;
                break;
            }
            mf mfVar = (mf) list.get(i6);
            j = 0;
            List list2 = mfVar.c;
            int i7 = mfVar.b;
            boolean z6 = (i7 == i5 || i7 == 2) ? false : true;
            if ((!zT || !z6) && !list2.isEmpty()) {
                k02 k02VarB = ((ku8) list2.get(0)).b();
                if (k02VarB == null || k02VarB.O(jC3, jO2) == 0) {
                    jMax = j7;
                    break;
                }
                jMax2 = Math.max(jMax2, k02VarB.getTimeUs(k02VarB.e(jC3, jO2)) + j7);
            }
            i6++;
            jO3 = j7;
            i5 = 1;
        }
        long j8 = bo7VarA2.b;
        List list3 = bo7VarA2.c;
        long jO4 = jya.O(j8);
        boolean zT2 = t(bo7VarA2);
        long jMin3 = Long.MAX_VALUE;
        int i8 = 0;
        while (true) {
            if (i8 >= list3.size()) {
                j2 = jMin3;
                break;
            }
            mf mfVar2 = (mf) list3.get(i8);
            boolean z7 = zT2;
            List list4 = mfVar2.c;
            int i9 = mfVar2.b;
            long j9 = jO4;
            boolean z8 = (i9 == 1 || i9 == 2) ? false : true;
            if ((!z7 || !z8) && !list4.isEmpty()) {
                k02 k02VarB2 = ((ku8) list4.get(0)).b();
                if (k02VarB2 == null) {
                    j2 = j9 + jC2;
                    break;
                }
                long jO5 = k02VarB2.O(jC2, jO2);
                if (jO5 == j) {
                    j2 = j9;
                    break;
                } else {
                    long jE = (k02VarB2.e(jC2, jO2) + jO5) - 1;
                    jMin3 = Math.min(jMin3, k02VarB2.c(jE, jC2) + k02VarB2.getTimeUs(jE) + j9);
                }
            }
            i8++;
            zT2 = z7;
            jO4 = j9;
        }
        if (!this.H.d) {
            z2 = false;
            break;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= list3.size()) {
                z2 = true;
                break;
            }
            k02 k02VarB3 = ((ku8) ((mf) list3.get(i10)).c.get(0)).b();
            if (k02VarB3 == null || k02VarB3.M()) {
                z2 = false;
                break;
            }
            i10++;
        }
        if (z2) {
            long j10 = this.H.f;
            if (j10 != C.TIME_UNSET) {
                jMax = Math.max(jMax, j2 - jya.O(j10));
            }
        }
        long j11 = j2 - jMax;
        a02 a02Var2 = this.H;
        if (a02Var2.d) {
            bxb.m(a02Var2.a != C.TIME_UNSET);
            long jO6 = (jO2 - jya.O(this.H.a)) - jMax;
            ld6 ld6Var = h().c;
            long jB1 = jya.b0(jO6);
            long j12 = ld6Var.c;
            if (j12 != C.TIME_UNSET) {
                jMin = Math.min(jB1, j12);
            } else {
                kd6 kd6Var = this.H.j;
                if (kd6Var != null) {
                    long j13 = kd6Var.c;
                    if (j13 != C.TIME_UNSET) {
                        jMin = Math.min(jB1, j13);
                    } else {
                        jMin = jB1;
                    }
                } else {
                    jMin = jB1;
                }
            }
            long jB2 = jya.b0(jO6 - j11);
            if (jB2 < j && jMin > j) {
                jB2 = j;
            }
            j3 = -9223372036854775807L;
            long j14 = this.H.c;
            if (j14 != C.TIME_UNSET) {
                jB2 = Math.min(jB2 + j14, jB1);
            }
            long jI = jB2;
            long j15 = ld6Var.b;
            if (j15 != C.TIME_UNSET) {
                jI = jya.i(j15, jI, jB1);
            } else {
                kd6 kd6Var2 = this.H.j;
                if (kd6Var2 != null) {
                    long j16 = kd6Var2.b;
                    if (j16 != C.TIME_UNSET) {
                        jI = jya.i(j16, jI, jB1);
                    }
                }
            }
            long j17 = jI;
            long j18 = j17 > jMin ? j17 : jMin;
            long j19 = this.E.a;
            if (j19 == C.TIME_UNSET) {
                a02 a02Var3 = this.H;
                kd6 kd6Var3 = a02Var3.j;
                if (kd6Var3 != null) {
                    long j20 = kd6Var3.a;
                    if (j20 != C.TIME_UNSET) {
                        j19 = j20;
                    } else {
                        j19 = a02Var3.g;
                        if (j19 == C.TIME_UNSET) {
                            j19 = this.o;
                        }
                    }
                } else {
                    j19 = a02Var3.g;
                    if (j19 == C.TIME_UNSET) {
                        j19 = this.o;
                    }
                }
            }
            if (j19 < j17) {
                j19 = j17;
            }
            long j21 = this.p;
            long jI2 = j19 > j18 ? jya.i(jya.b0(jO6 - Math.min(j21, j11 / 2)), j17, j18) : j19;
            z3 = z2;
            long j22 = j18;
            float f3 = ld6Var.d;
            if (f3 == -3.4028235E38f) {
                kd6 kd6Var4 = this.H.j;
                f3 = kd6Var4 != null ? kd6Var4.d : -3.4028235E38f;
            }
            float f4 = ld6Var.e;
            if (f4 == -3.4028235E38f) {
                kd6 kd6Var5 = this.H.j;
                f4 = kd6Var5 != null ? kd6Var5.e : -3.4028235E38f;
            }
            if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                kd6 kd6Var6 = this.H.j;
                if (kd6Var6 == null || kd6Var6.a == C.TIME_UNSET) {
                    f2 = 1.0f;
                    f = 1.0f;
                }
                kd6 kd6Var7 = new kd6();
                kd6Var7.a = jI2;
                kd6Var7.b = j17;
                kd6Var7.c = j22;
                kd6Var7.d = f2;
                kd6Var7.e = f;
                this.E = new ld6(kd6Var7);
                jB0 = jya.b0(jMax) + this.H.a;
                jO = jO6 - jya.O(this.E.a);
                jMin2 = Math.min(j21, j11 / 2);
                if (jO < jMin2) {
                    j5 = jMin2;
                    j4 = jB0;
                } else {
                    j4 = jB0;
                    j5 = jO;
                }
            }
            f2 = f3;
            f = f4;
            kd6 kd6Var8 = new kd6();
            kd6Var8.a = jI2;
            kd6Var8.b = j17;
            kd6Var8.c = j22;
            kd6Var8.d = f2;
            kd6Var8.e = f;
            this.E = new ld6(kd6Var8);
            jB0 = jya.b0(jMax) + this.H.a;
            jO = jO6 - jya.O(this.E.a);
            jMin2 = Math.min(j21, j11 / 2);
            if (jO < jMin2) {
                j5 = jMin2;
                j4 = jB0;
            } else {
                j4 = jB0;
                j5 = jO;
            }
        } else {
            z3 = z2;
            j3 = -9223372036854775807L;
            j4 = -9223372036854775807L;
            j5 = j;
        }
        long jO7 = jMax - jya.O(bo7VarA.b);
        a02 a02Var4 = this.H;
        m(new g02(a02Var4.a, j4, this.L, this.O, jO7, j11, j5, a02Var4, h(), this.H.d ? this.E : null));
        if (this.f3354h) {
            return;
        }
        Handler handler = this.D;
        f02 f02Var = this.w;
        handler.removeCallbacks(f02Var);
        if (z3) {
            Handler handler2 = this.D;
            a02 a02Var5 = this.H;
            long jZ = jya.z(this.L);
            int size2 = a02Var5.m.size() - 1;
            bo7 bo7VarA3 = a02Var5.a(size2);
            long j23 = bo7VarA3.b;
            List list5 = bo7VarA3.c;
            long jO8 = jya.O(j23);
            long jC4 = a02Var5.c(size2);
            long jO9 = jya.O(jZ);
            long jO10 = jya.O(a02Var5.a);
            long jO11 = jya.O(a02Var5.e);
            if (jO11 == j3 || jO11 >= 5000000) {
                jO11 = 5000000;
            }
            int i11 = 0;
            while (i11 < list5.size()) {
                List list6 = ((mf) list5.get(i11)).c;
                if (list6.isEmpty()) {
                    i2 = i11;
                } else {
                    i2 = i11;
                    k02 k02VarB4 = ((ku8) list6.get(0)).b();
                    if (k02VarB4 != null) {
                        long jG = (k02VarB4.g(jC4, jO9) + (jO10 + jO8)) - jO9;
                        if (jG > j && (jG < jO11 - 100000 || (jG > jO11 && jG < jO11 + 100000))) {
                            jO11 = jG;
                        }
                    }
                }
                i11 = i2 + 1;
            }
            handler2.postDelayed(f02Var, mq5.s(jO11, 1000L, RoundingMode.CEILING));
        }
        if (this.I) {
            z();
            return;
        }
        if (z) {
            a02 a02Var6 = this.H;
            if (a02Var6.d) {
                long j24 = a02Var6.e;
                if (j24 != j3) {
                    if (j24 == j) {
                        j24 = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
                    }
                    this.D.postDelayed(this.v, Math.max(j, (this.J + j24) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    public final void y(f70 f70Var, kl7 kl7Var) {
        b22 b22Var = this.z;
        Uri uri = Uri.parse(f70Var.c);
        Map map = Collections.EMPTY_MAP;
        bxb.o(uri, "The uri must be set.");
        this.A.Q(new ll7(b22Var, new e22(uri, 1, null, map, 0L, -1L, null, 1), 5, kl7Var), new i02(this, 0), 1);
    }

    public final void z() {
        Uri uri;
        this.D.removeCallbacks(this.v);
        if (this.A.w()) {
            return;
        }
        if (this.A.A()) {
            this.I = true;
            return;
        }
        synchronized (this.t) {
            uri = this.F;
        }
        this.I = false;
        Map map = Collections.EMPTY_MAP;
        bxb.o(uri, "The uri must be set.");
        ll7 ll7Var = new ll7(this.z, new e22(uri, 1, null, map, 0L, -1L, null, 1), 4, this.r);
        oz6 oz6Var = this.s;
        this.m.getClass();
        this.A.Q(ll7Var, oz6Var, 3);
    }
}
