package androidx.compose.runtime;

import android.os.Trace;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ag7;
import defpackage.al1;
import defpackage.am1;
import defpackage.aw9;
import defpackage.bl1;
import defpackage.c41;
import defpackage.cg7;
import defpackage.ck6;
import defpackage.co6;
import defpackage.dg7;
import defpackage.dv9;
import defpackage.e69;
import defpackage.ec4;
import defpackage.eg7;
import defpackage.ek;
import defpackage.el1;
import defpackage.es6;
import defpackage.f69;
import defpackage.f94;
import defpackage.fg7;
import defpackage.gc1;
import defpackage.gd1;
import defpackage.gf8;
import defpackage.gg7;
import defpackage.gl1;
import defpackage.gr6;
import defpackage.hg7;
import defpackage.i0;
import defpackage.i05;
import defpackage.ig7;
import defpackage.ipa;
import defpackage.ir6;
import defpackage.iw6;
import defpackage.jg7;
import defpackage.jpa;
import defpackage.kf7;
import defpackage.kg7;
import defpackage.ln9;
import defpackage.lp3;
import defpackage.lza;
import defpackage.m10;
import defpackage.mg7;
import defpackage.mn9;
import defpackage.n39;
import defpackage.n55;
import defpackage.ng7;
import defpackage.on9;
import defpackage.oz;
import defpackage.pb8;
import defpackage.pg7;
import defpackage.qh1;
import defpackage.qhc;
import defpackage.qi5;
import defpackage.qr6;
import defpackage.rg7;
import defpackage.si5;
import defpackage.sr6;
import defpackage.sr8;
import defpackage.to8;
import defpackage.tr6;
import defpackage.tr8;
import defpackage.ug7;
import defpackage.ur6;
import defpackage.vg7;
import defpackage.vl5;
import defpackage.vr6;
import defpackage.xl1;
import defpackage.xla;
import defpackage.yg7;
import defpackage.yl1;
import defpackage.yo7;
import defpackage.yr;
import defpackage.yz0;
import defpackage.zg7;
import defpackage.zk1;
import defpackage.zn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements al1 {
    public int A;
    public boolean B;
    public final gl1 C;
    public final yr D;
    public boolean E;
    public ln9 F;
    public mn9 G;
    public on9 H;
    public boolean I;
    public yo7 J;
    public c41 K;
    public final bl1 L;
    public ek M;
    public lp3 N;
    public boolean O;
    public int P;
    public final i0 a;
    public final yl1 b;
    public final mn9 c;
    public final vr6 d;
    public final c41 e;
    public final c41 f;
    public final am1 g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f118i;
    public int j;
    public int k;
    public int l;
    public int[] n;
    public gr6 o;
    public boolean p;
    public boolean q;
    public zn u;
    public boolean v;
    public boolean x;
    public int z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final yr f117h = new yr(3);
    public final m10 m = new m10(8);
    public final ArrayList r = new ArrayList();
    public final m10 s = new m10(8);
    public yo7 t = yo7.g;
    public final m10 w = new m10(8);
    public int y = -1;

    public d(i0 i0Var, yl1 yl1Var, mn9 mn9Var, vr6 vr6Var, c41 c41Var, c41 c41Var2, am1 am1Var) {
        this.a = i0Var;
        this.b = yl1Var;
        this.c = mn9Var;
        this.d = vr6Var;
        this.e = c41Var;
        this.f = c41Var2;
        this.g = am1Var;
        this.B = yl1Var.e() || yl1Var.c();
        this.C = new gl1(this, 0);
        this.D = new yr(3);
        ln9 ln9VarE = mn9Var.e();
        ln9VarE.c();
        this.F = ln9VarE;
        mn9 mn9Var2 = new mn9();
        if (yl1Var.e()) {
            mn9Var2.c();
        }
        if (yl1Var.c()) {
            mn9Var2.j = new ir6();
        }
        this.G = mn9Var2;
        on9 on9VarF = mn9Var2.f();
        on9VarF.e(true);
        this.H = on9VarF;
        this.L = new bl1(this, c41Var);
        ln9 ln9VarE2 = this.G.e();
        try {
            ek ekVarA = ln9VarE2.a(0);
            ln9VarE2.c();
            this.M = ekVarA;
            this.N = new lp3();
        } catch (Throwable th) {
            ln9VarE2.c();
            throw th;
        }
    }

    public static final int H(d dVar, int i2, boolean z, int i3) {
        ln9 ln9Var = dVar.F;
        bl1 bl1Var = dVar.L;
        int[] iArr = ln9Var.b;
        int i4 = i2 * 5;
        if ((iArr[i4 + 1] & 134217728) != 0) {
            int i5 = iArr[i4];
            Object objJ = ln9Var.j(i2, iArr);
            if (i5 == 206 && Intrinsics.b(objJ, iw6.f)) {
                Object objG = ln9Var.g(i2, 0);
                el1 el1Var = objG instanceof el1 ? (el1) objG : null;
                if (el1Var != null) {
                    for (d dVar2 : el1Var.a.e) {
                        bl1 bl1Var2 = dVar2.L;
                        mn9 mn9Var = dVar2.c;
                        if (mn9Var.b > 0 && qhc.a(0, mn9Var.a)) {
                            c41 c41Var = new c41();
                            dVar2.K = c41Var;
                            ln9 ln9VarE = mn9Var.e();
                            try {
                                dVar2.F = ln9VarE;
                                c41 c41Var2 = bl1Var2.b;
                                try {
                                    bl1Var2.b = c41Var;
                                    dVar2.G(0);
                                    bl1Var2.b();
                                    if (bl1Var2.c) {
                                        bl1Var2.b.f403i.h0(rg7.c);
                                        if (bl1Var2.c) {
                                            bl1Var2.d(false);
                                            bl1Var2.d(false);
                                            bl1Var2.b.f403i.h0(dg7.c);
                                            bl1Var2.c = false;
                                        }
                                    }
                                    bl1Var2.b = c41Var2;
                                    Unit unit = Unit.a;
                                    ln9VarE.c();
                                } catch (Throwable th) {
                                    bl1Var2.b = c41Var2;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                ln9VarE.c();
                                throw th2;
                            }
                        }
                        dVar.b.l(dVar2.g);
                    }
                }
                return qhc.h(i2, iArr);
            }
            if (!qhc.f(i2, iArr)) {
                return qhc.h(i2, iArr);
            }
        } else if (qhc.a(i2, iArr)) {
            int i6 = iArr[i4 + 3] + i2;
            int iH = 0;
            for (int i7 = i2 + 1; i7 < i6; i7 += iArr[(i7 * 5) + 3]) {
                boolean zF = qhc.f(i7, iArr);
                if (zF) {
                    bl1Var.c();
                    Object objI = ln9Var.i(i7);
                    bl1Var.c();
                    bl1Var.f362h.a.add(objI);
                }
                iH += H(dVar, i7, zF || z, zF ? 0 : i3 + iH);
                if (zF) {
                    bl1Var.c();
                    bl1Var.a();
                }
            }
            if (!qhc.f(i2, iArr)) {
                return iH;
            }
        } else if (!qhc.f(i2, iArr)) {
            return qhc.h(i2, iArr);
        }
        return 1;
    }

    public final int A(int i2) {
        int i3 = this.F.b[(i2 * 5) + 2] + 1;
        int i4 = 0;
        while (i3 < i2) {
            if (!qhc.e(i3, this.F.b)) {
                i4++;
            }
            i3 += this.F.b[(i3 * 5) + 3];
        }
        return i4;
    }

    public final boolean B(si5 si5Var) {
        zg7 zg7Var = this.e.f403i;
        if (!zg7Var.e0()) {
            iw6.o("Expected applyChanges() to have been called");
            throw null;
        }
        if (((sr6) si5Var.b).e <= 0 && this.r.isEmpty()) {
            return false;
        }
        m(si5Var, null);
        return zg7Var.f0();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x0125  */
    /* JADX WARN: Code duplicated, block: B:57:0x0139  */
    /* JADX WARN: Code duplicated, block: B:64:0x0170  */
    /* JADX WARN: Code duplicated, block: B:65:0x0172  */
    /* JADX WARN: Code duplicated, block: B:68:0x0177  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:69:0x0185
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void C() {
        /*
            Method dump skipped, instruction units count: 796
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.d.C():void");
    }

    public final void D() {
        G(this.F.g);
        bl1 bl1Var = this.L;
        bl1Var.d(false);
        m10 m10Var = bl1Var.d;
        d dVar = bl1Var.a;
        ln9 ln9Var = dVar.F;
        if (ln9Var.c > 0) {
            int i2 = ln9Var.f3579i;
            int i3 = m10Var.b;
            if ((i3 > 0 ? ((int[]) m10Var.c)[i3 - 1] : -2) != i2) {
                if (!bl1Var.c && bl1Var.e) {
                    bl1Var.d(false);
                    bl1Var.b.f403i.h0(gg7.c);
                    bl1Var.c = true;
                }
                if (i2 > 0) {
                    ek ekVarA = ln9Var.a(i2);
                    m10Var.s(i2);
                    bl1Var.d(false);
                    zg7 zg7Var = bl1Var.b.f403i;
                    fg7 fg7Var = fg7.c;
                    int i4 = fg7Var.b;
                    zg7Var.i0(fg7Var);
                    f94.L(zg7Var, 0, ekVarA);
                    int i5 = zg7Var.o;
                    int i6 = fg7Var.a;
                    if (i5 != zg7.b0(zg7Var, i6) || zg7Var.p != zg7.b0(zg7Var, i4)) {
                        StringBuilder sb = new StringBuilder();
                        int i7 = 0;
                        for (int i8 = 0; i8 < i6; i8++) {
                            if (((1 << i8) & zg7Var.o) != 0) {
                                if (i7 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(fg7Var.b(i8));
                                i7++;
                            }
                        }
                        String string = sb.toString();
                        StringBuilder sb2 = new StringBuilder();
                        int i9 = 0;
                        for (int i10 = 0; i10 < i4; i10++) {
                            if (((1 << i10) & zg7Var.p) != 0) {
                                if (i7 > 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(fg7Var.c(i10));
                                i9++;
                            }
                        }
                        String string2 = sb2.toString();
                        StringBuilder sb3 = new StringBuilder("Error while pushing ");
                        sb3.append(fg7Var);
                        sb3.append(". Not all arguments were provided. Missing ");
                        sb3.append(i7);
                        sb3.append(" int arguments (");
                        yz0.l(i9, string, ") and ", " object arguments (", sb3);
                        yz0.s(sb3, string2, ").");
                        throw null;
                    }
                    bl1Var.c = true;
                }
            }
        }
        bl1Var.b.f403i.h0(ng7.c);
        int i11 = bl1Var.f;
        ln9 ln9Var2 = dVar.F;
        bl1Var.f = ln9Var2.b[(ln9Var2.g * 5) + 3] + i11;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    public final void E(int i2, int i3, int i4) {
        ln9 ln9Var = this.F;
        if (i2 == i3) {
            i4 = i2;
        } else if (i2 != i4 && i3 != i4) {
            int[] iArr = ln9Var.b;
            int[] iArr2 = ln9Var.b;
            int i5 = iArr[(i2 * 5) + 2];
            if (i5 == i3) {
                i4 = i3;
            } else {
                int i6 = iArr[(i3 * 5) + 2];
                if (i6 == i2) {
                    i4 = i2;
                } else if (i5 == i6) {
                    i4 = i5;
                } else {
                    int i7 = i2;
                    int i8 = 0;
                    while (i7 > 0 && i7 != i4) {
                        i7 = iArr2[(i7 * 5) + 2];
                        i8++;
                    }
                    int i9 = i3;
                    int i10 = 0;
                    while (i9 > 0 && i9 != i4) {
                        i9 = iArr2[(i9 * 5) + 2];
                        i10++;
                    }
                    int i11 = i8 - i10;
                    int i12 = i2;
                    for (int i13 = 0; i13 < i11; i13++) {
                        i12 = iArr[(i12 * 5) + 2];
                    }
                    int i14 = i10 - i8;
                    int i15 = i3;
                    for (int i16 = 0; i16 < i14; i16++) {
                        i15 = iArr[(i15 * 5) + 2];
                    }
                    i4 = i12;
                    for (int i17 = i15; i4 != i17; i17 = iArr[(i17 * 5) + 2]) {
                        i4 = iArr[(i4 * 5) + 2];
                    }
                }
            }
        }
        while (i2 > 0 && i2 != i4) {
            if (qhc.f(i2, ln9Var.b)) {
                this.L.a();
            }
            i2 = ln9Var.b[(i2 * 5) + 2];
        }
        n(i3, i4);
    }

    public final Object F() {
        if (!this.O) {
            Object objH = this.F.h();
            if (!this.x || (objH instanceof el1)) {
                return objH instanceof tr8 ? ((tr8) objH).a : objH;
            }
        } else if (this.q) {
            iw6.o("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return zk1.a;
    }

    public final void G(int i2) {
        H(this, i2, false, 0);
        this.L.c();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    public final void I() {
        int iRotateLeft;
        if (this.r.isEmpty()) {
            this.k = this.F.l() + this.k;
            return;
        }
        ln9 ln9Var = this.F;
        int iF = ln9Var.f();
        int[] iArr = ln9Var.b;
        int i2 = ln9Var.g;
        Object objJ = i2 < ln9Var.f3578h ? ln9Var.j(i2, iArr) : null;
        Object objE = ln9Var.e();
        int i3 = this.l;
        ck6 ck6Var = zk1.a;
        if (objJ == null) {
            if (objE == null || iF != 207 || objE.equals(ck6Var)) {
                iRotateLeft = Integer.rotateLeft(Integer.rotateLeft(this.P, 3) ^ iF, 3) ^ i3;
            } else {
                this.P = Integer.rotateLeft(objE.hashCode() ^ Integer.rotateLeft(this.P, 3), 3) ^ i3;
            }
            M(null, qhc.f(ln9Var.g, iArr));
            C();
            ln9Var.d();
            if (objJ != null) {
                if (objJ instanceof Enum) {
                    this.P = Integer.rotateRight(Integer.hashCode(((Enum) objJ).ordinal()) ^ Integer.rotateRight(this.P, 3), 3);
                } else {
                    this.P = Integer.rotateRight(Integer.hashCode(objJ.hashCode()) ^ Integer.rotateRight(this.P, 3), 3);
                }
            }
            if (objE != null || iF != 207 || objE.equals(ck6Var)) {
                this.P = Integer.rotateRight(Integer.rotateRight(this.P ^ i3, 3) ^ Integer.hashCode(iF), 3);
            } else {
                this.P = Integer.rotateRight(Integer.hashCode(objE.hashCode()) ^ Integer.rotateRight(this.P ^ i3, 3), 3);
                return;
            }
        }
        iRotateLeft = Integer.rotateLeft((objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode()) ^ Integer.rotateLeft(this.P, 3), 3);
        this.P = iRotateLeft;
        M(null, qhc.f(ln9Var.g, iArr));
        C();
        ln9Var.d();
        if (objJ != null) {
            if (objE != null) {
            }
            this.P = Integer.rotateRight(Integer.rotateRight(this.P ^ i3, 3) ^ Integer.hashCode(iF), 3);
        } else if (objJ instanceof Enum) {
            this.P = Integer.rotateRight(Integer.hashCode(((Enum) objJ).ordinal()) ^ Integer.rotateRight(this.P, 3), 3);
        } else {
            this.P = Integer.rotateRight(Integer.hashCode(objJ.hashCode()) ^ Integer.rotateRight(this.P, 3), 3);
        }
    }

    public final void J() {
        if (this.k != 0) {
            iw6.o("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        to8 to8VarV = v();
        if (to8VarV != null) {
            to8VarV.a |= 16;
        }
        if (!this.r.isEmpty()) {
            C();
            return;
        }
        ln9 ln9Var = this.F;
        int i2 = ln9Var.f3579i;
        this.k = i2 >= 0 ? qhc.h(i2, ln9Var.b) : 0;
        this.F.m();
    }

    /* JADX WARN: Code duplicated, block: B:219:0x0450  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:222:0x046b  */
    /* JADX WARN: Code duplicated, block: B:223:0x0471 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x0473 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x0475  */
    /* JADX WARN: Code duplicated, block: B:227:0x047b  */
    /* JADX WARN: Code duplicated, block: B:229:0x047e  */
    /* JADX WARN: Code duplicated, block: B:233:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:234:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:236:0x04b1 A[PHI: r0
      0x04b1: PHI (r0v2 androidx.compose.runtime.d) = (r0v0 androidx.compose.runtime.d), (r0v4 androidx.compose.runtime.d) binds: [B:76:0x014d, B:216:0x0437] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0105  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0114  */
    /* JADX WARN: Code duplicated, block: B:71:0x0126  */
    /* JADX WARN: Code duplicated, block: B:72:0x012b  */
    /* JADX WARN: Code duplicated, block: B:77:0x014f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0157  */
    /* JADX WARN: Code duplicated, block: B:80:0x0161  */
    /* JADX WARN: Code duplicated, block: B:83:0x0175  */
    /* JADX WARN: Code duplicated, block: B:85:0x017b  */
    /* JADX WARN: Code duplicated, block: B:87:0x018a  */
    /* JADX WARN: Code duplicated, block: B:89:0x018f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0196  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [int] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v5, types: [yo7] */
    public final void K(int i2, Object obj, int i3, yo7 yo7Var) {
        int iRotateLeft;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        k kVar;
        k kVar2;
        ArrayList arrayList;
        ir6 ir6Var;
        int i4;
        Object objValueOf;
        sr6 sr6Var;
        Object objE;
        ?? r3;
        on9 on9Var;
        int i5;
        int i6;
        int i7;
        Object[] objArr;
        int i8;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i9;
        List listB;
        ln9 ln9Var;
        int[] iArr;
        ArrayList arrayList2;
        int i10;
        boolean z6;
        ?? H;
        ln9 ln9Var2;
        int i11;
        Object objJ;
        on9 on9Var2;
        int i12;
        k kVar3;
        d dVar = this;
        Object obj2 = obj;
        Throwable th = null;
        if (dVar.q) {
            iw6.o("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        int i13 = dVar.l;
        ck6 ck6Var = zk1.a;
        if (obj2 == null) {
            if (yo7Var == null || i2 != 207 || yo7Var.equals(ck6Var)) {
                iRotateLeft = i13 ^ Integer.rotateLeft(Integer.rotateLeft(dVar.P, 3) ^ i2, 3);
            } else {
                dVar.P = i13 ^ Integer.rotateLeft(yo7Var.hashCode() ^ Integer.rotateLeft(dVar.P, 3), 3);
            }
            z = true;
            if (obj2 == null) {
                dVar.l++;
            }
            if (i3 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (dVar.O) {
                dVar.F.k++;
                on9Var2 = dVar.H;
                i12 = on9Var2.s;
                if (z2) {
                    on9Var2.F(ck6Var, i2, ck6Var, true);
                } else if (yo7Var != null) {
                    if (obj2 == null) {
                        obj2 = ck6Var;
                    }
                    on9Var2.F(obj2, i2, yo7Var, false);
                } else {
                    if (obj2 == null) {
                        obj2 = ck6Var;
                    }
                    on9Var2.F(obj2, i2, ck6Var, false);
                }
                kVar3 = dVar.f118i;
                if (kVar3 != null) {
                    int i14 = (-2) - i12;
                    vl5 vl5Var = new vl5(i2, i14, -1, -1);
                    kVar3.e.d(i14, new ec4(-1, dVar.j - kVar3.b, 0));
                    kVar3.d.add(vl5Var);
                }
                dVar.t(z2, null);
                return;
            }
            if (i3 != 1 && dVar.x) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (dVar.f118i == null) {
                int iF = dVar.F.f();
                if (!z3 && iF == i2) {
                    ln9Var2 = dVar.F;
                    i11 = ln9Var2.g;
                    if (i11 < ln9Var2.f3578h) {
                        objJ = ln9Var2.j(i11, ln9Var2.b);
                    } else {
                        objJ = null;
                    }
                    if (Intrinsics.b(obj2, objJ)) {
                        dVar.M(yo7Var, z2);
                        z4 = z3;
                        z5 = true;
                        th = null;
                    }
                }
                ln9Var = dVar.F;
                iArr = ln9Var.b;
                arrayList2 = new ArrayList();
                if (ln9Var.k > 0) {
                    i10 = ln9Var.g;
                    while (i10 < ln9Var.f3578h) {
                        int i15 = i10 * 5;
                        z6 = z;
                        int i16 = iArr[i15];
                        Object objJ2 = ln9Var.j(i10, iArr);
                        if (qhc.f(i10, iArr)) {
                            H = z6;
                        } else {
                            H = qhc.h(i10, iArr);
                        }
                        arrayList2.add(new vl5(i16, i10, H, objJ2));
                        i10 += iArr[i15 + 3];
                        z3 = z3;
                        z = z6;
                    }
                }
                z4 = z3;
                z5 = z;
                dVar.f118i = new k(arrayList2, dVar.j);
            } else {
                z4 = z3;
                z5 = true;
                th = null;
            }
            kVar = dVar.f118i;
            if (kVar != null) {
                arrayList = kVar.d;
                ir6Var = kVar.e;
                i4 = kVar.b;
                if (obj2 != null) {
                    objValueOf = new qi5(Integer.valueOf(i2), obj2);
                } else {
                    objValueOf = Integer.valueOf(i2);
                }
                sr6Var = ((tr6) kVar.f.getValue()).a;
                objE = sr6Var.e(objValueOf);
                if (objE != null) {
                    if (xla.g(objE)) {
                        listB = xla.b(objE);
                        Object objRemove = listB.remove(0);
                        if (listB.isEmpty()) {
                            sr6Var.g(objValueOf);
                        }
                        objE = objRemove;
                    } else {
                        sr6Var.g(objValueOf);
                    }
                    objE.getClass();
                } else {
                    objE = th;
                }
                vl5 vl5Var2 = (vl5) objE;
                if (!z4 || vl5Var2 == null) {
                    dVar.F.k++;
                    dVar.O = true;
                    r3 = th;
                    dVar.J = r3;
                    if (dVar.H.v) {
                        on9 on9VarF = dVar.G.f();
                        dVar.H = on9VarF;
                        on9VarF.B();
                        dVar.I = false;
                        dVar.J = r3;
                    }
                    dVar.H.d();
                    on9Var = dVar.H;
                    int i17 = on9Var.s;
                    if (z2) {
                        on9Var.F(ck6Var, i2, ck6Var, true);
                        i5 = 0;
                    } else if (yo7Var != null) {
                        if (obj2 == null) {
                            obj2 = ck6Var;
                        }
                        i5 = 0;
                        on9Var.F(obj2, i2, yo7Var, false);
                    } else {
                        i5 = 0;
                        if (obj2 == null) {
                            obj2 = ck6Var;
                        }
                        on9Var.F(obj2, i2, ck6Var, false);
                    }
                    dVar.M = dVar.H.b(i17);
                    int i18 = (-2) - i17;
                    vl5 vl5Var3 = new vl5(i2, i18, -1, -1);
                    ir6Var.d(i18, new ec4(-1, dVar.j - i4, i5));
                    arrayList.add(vl5Var3);
                    ArrayList arrayList3 = new ArrayList();
                    if (z2) {
                        i6 = i5;
                    } else {
                        i6 = dVar.j;
                    }
                    kVar2 = new k(arrayList3, i6);
                } else {
                    int i19 = vl5Var2.c;
                    arrayList.add(vl5Var2);
                    ec4 ec4Var = (ec4) ir6Var.b(i19);
                    dVar.j = (ec4Var != null ? ec4Var.b : -1) + i4;
                    ec4 ec4Var2 = (ec4) ir6Var.b(i19);
                    int i20 = ec4Var2 != null ? ec4Var2.a : -1;
                    int i21 = kVar.c;
                    int i22 = i20 - i21;
                    int i23 = 8;
                    if (i20 > i21) {
                        Object[] objArr5 = ir6Var.c;
                        long[] jArr = ir6Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i24 = 0;
                            while (true) {
                                long j = jArr[i24];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i25 = 8 - ((~(i24 - length)) >>> 31);
                                    int i26 = 0;
                                    while (i26 < i25) {
                                        if ((j & 255) < 128) {
                                            i9 = i23;
                                            ec4 ec4Var3 = (ec4) objArr5[(i24 << 3) + i26];
                                            objArr4 = objArr5;
                                            int i27 = ec4Var3.a;
                                            if (i27 == i20) {
                                                ec4Var3.a = i21;
                                            } else if (i21 <= i27 && i27 < i20) {
                                                ec4Var3.a = i27 + 1;
                                            }
                                        } else {
                                            objArr4 = objArr5;
                                            i9 = i23;
                                        }
                                        j >>= i9;
                                        i26++;
                                        objArr5 = objArr4;
                                        i23 = i9;
                                    }
                                    objArr3 = objArr5;
                                    if (i25 != i23) {
                                        break;
                                    }
                                } else {
                                    objArr3 = objArr5;
                                }
                                if (i24 == length) {
                                    break;
                                }
                                i24++;
                                objArr5 = objArr3;
                                i23 = 8;
                            }
                        }
                    } else if (i21 > i20) {
                        Object[] objArr6 = ir6Var.c;
                        long[] jArr2 = ir6Var.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i28 = 0;
                            while (true) {
                                long j2 = jArr2[i28];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i29 = 8 - ((~(i28 - length2)) >>> 31);
                                    int i30 = 0;
                                    while (i30 < i29) {
                                        if ((j2 & 255) < 128) {
                                            ec4 ec4Var4 = (ec4) objArr6[(i28 << 3) + i30];
                                            objArr2 = objArr6;
                                            int i31 = ec4Var4.a;
                                            if (i31 == i20) {
                                                ec4Var4.a = i21;
                                                i8 = i20;
                                            } else {
                                                i8 = i20;
                                                if (i8 + 1 <= i31 && i31 < i21) {
                                                    ec4Var4.a = i31 - 1;
                                                }
                                            }
                                        } else {
                                            i8 = i20;
                                            objArr2 = objArr6;
                                        }
                                        j2 >>= 8;
                                        i30++;
                                        objArr6 = objArr2;
                                        i20 = i8;
                                    }
                                    i7 = i20;
                                    objArr = objArr6;
                                    if (i29 != 8) {
                                        break;
                                    }
                                } else {
                                    i7 = i20;
                                    objArr = objArr6;
                                }
                                if (i28 == length2) {
                                    break;
                                }
                                i28++;
                                objArr6 = objArr;
                                i20 = i7;
                            }
                        }
                    }
                    bl1 bl1Var = dVar.L;
                    int i32 = bl1Var.f;
                    d dVar2 = bl1Var.a;
                    bl1Var.f = (i19 - dVar2.F.g) + i32;
                    dVar.F.k(i19);
                    if (i22 > 0) {
                        bl1Var.d(false);
                        m10 m10Var = bl1Var.d;
                        ln9 ln9Var3 = dVar2.F;
                        if (ln9Var3.c > 0) {
                            int i33 = ln9Var3.f3579i;
                            int i34 = m10Var.b;
                            if ((i34 > 0 ? ((int[]) m10Var.c)[i34 - 1] : -2) != i33) {
                                if (!bl1Var.c && bl1Var.e) {
                                    bl1Var.d(false);
                                    bl1Var.b.f403i.h0(gg7.c);
                                    bl1Var.c = z5;
                                }
                                if (i33 > 0) {
                                    ek ekVarA = ln9Var3.a(i33);
                                    m10Var.s(i33);
                                    bl1Var.d(false);
                                    zg7 zg7Var = bl1Var.b.f403i;
                                    fg7 fg7Var = fg7.c;
                                    int i35 = fg7Var.b;
                                    zg7Var.i0(fg7Var);
                                    f94.L(zg7Var, 0, ekVarA);
                                    int i36 = zg7Var.o;
                                    int i37 = fg7Var.a;
                                    if (i36 != zg7.b0(zg7Var, i37) || zg7Var.p != zg7.b0(zg7Var, i35)) {
                                        int i38 = 1;
                                        StringBuilder sb = new StringBuilder();
                                        int i39 = 0;
                                        int i40 = 0;
                                        while (i39 < i37) {
                                            if ((zg7Var.o & (i38 << i39)) != 0) {
                                                if (i40 > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(fg7Var.b(i39));
                                                i40++;
                                            }
                                            i39++;
                                            i38 = 1;
                                        }
                                        String string = sb.toString();
                                        StringBuilder sb2 = new StringBuilder();
                                        int i41 = 0;
                                        int i42 = 0;
                                        while (i41 < i35) {
                                            int i43 = i35;
                                            if ((zg7Var.p & (1 << i41)) != 0) {
                                                if (i40 > 0) {
                                                    sb2.append(", ");
                                                }
                                                sb2.append(fg7Var.c(i41));
                                                i42++;
                                            }
                                            i41++;
                                            i35 = i43;
                                        }
                                        String string2 = sb2.toString();
                                        StringBuilder sb3 = new StringBuilder("Error while pushing ");
                                        sb3.append(fg7Var);
                                        sb3.append(". Not all arguments were provided. Missing ");
                                        sb3.append(i40);
                                        sb3.append(" int arguments (");
                                        yz0.l(i42, string, ") and ", " object arguments (", sb3);
                                        yz0.s(sb3, string2, ").");
                                        throw th;
                                    }
                                    bl1Var.c = true;
                                }
                            }
                        }
                        zg7 zg7Var2 = bl1Var.b.f403i;
                        kg7 kg7Var = kg7.c;
                        int i44 = kg7Var.b;
                        zg7Var2.i0(kg7Var);
                        f94.K(zg7Var2, 0, i22);
                        int i45 = zg7Var2.o;
                        int i46 = kg7Var.a;
                        if (i45 != zg7.b0(zg7Var2, i46) || zg7Var2.p != zg7.b0(zg7Var2, i44)) {
                            StringBuilder sb4 = new StringBuilder();
                            int i47 = 0;
                            for (int i48 = 0; i48 < i46; i48++) {
                                if (((1 << i48) & zg7Var2.o) != 0) {
                                    if (i47 > 0) {
                                        sb4.append(", ");
                                    }
                                    sb4.append(kg7Var.b(i48));
                                    i47++;
                                }
                            }
                            String string3 = sb4.toString();
                            StringBuilder sb5 = new StringBuilder();
                            int i49 = 0;
                            int i50 = 0;
                            while (i49 < i44) {
                                int i51 = i44;
                                if ((zg7Var2.p & (1 << i49)) != 0) {
                                    if (i47 > 0) {
                                        sb5.append(", ");
                                    }
                                    sb5.append(kg7Var.c(i49));
                                    i50++;
                                }
                                i49++;
                                i44 = i51;
                            }
                            String string4 = sb5.toString();
                            StringBuilder sb6 = new StringBuilder("Error while pushing ");
                            sb6.append(kg7Var);
                            sb6.append(". Not all arguments were provided. Missing ");
                            sb6.append(i47);
                            sb6.append(" int arguments (");
                            yz0.l(i50, string3, ") and ", " object arguments (", sb6);
                            yz0.s(sb6, string4, ").");
                            throw th;
                        }
                    }
                    dVar = this;
                    dVar.M(yo7Var, z2);
                    kVar2 = null;
                }
            } else {
                kVar2 = null;
            }
            dVar.t(z2, kVar2);
        }
        iRotateLeft = Integer.rotateLeft((obj2 instanceof Enum ? ((Enum) obj2).ordinal() : obj2.hashCode()) ^ Integer.rotateLeft(dVar.P, 3), 3);
        dVar.P = iRotateLeft;
        z = true;
        if (obj2 == null) {
            dVar.l++;
        }
        if (i3 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (dVar.O) {
            dVar.F.k++;
            on9Var2 = dVar.H;
            i12 = on9Var2.s;
            if (z2) {
                on9Var2.F(ck6Var, i2, ck6Var, true);
            } else if (yo7Var != null) {
                if (obj2 == null) {
                    obj2 = ck6Var;
                }
                on9Var2.F(obj2, i2, yo7Var, false);
            } else {
                if (obj2 == null) {
                    obj2 = ck6Var;
                }
                on9Var2.F(obj2, i2, ck6Var, false);
            }
            kVar3 = dVar.f118i;
            if (kVar3 != null) {
                int i110 = (-2) - i12;
                vl5 vl5Var4 = new vl5(i2, i110, -1, -1);
                kVar3.e.d(i110, new ec4(-1, dVar.j - kVar3.b, 0));
                kVar3.d.add(vl5Var4);
            }
            dVar.t(z2, null);
            return;
        }
        if (i3 != 1) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (dVar.f118i == null) {
            int iF2 = dVar.F.f();
            if (!z3) {
                ln9Var2 = dVar.F;
                i11 = ln9Var2.g;
                if (i11 < ln9Var2.f3578h) {
                    objJ = ln9Var2.j(i11, ln9Var2.b);
                } else {
                    objJ = null;
                }
                if (Intrinsics.b(obj2, objJ)) {
                    dVar.M(yo7Var, z2);
                    z4 = z3;
                    z5 = true;
                    th = null;
                }
            }
            ln9Var = dVar.F;
            iArr = ln9Var.b;
            arrayList2 = new ArrayList();
            if (ln9Var.k > 0) {
                i10 = ln9Var.g;
                while (i10 < ln9Var.f3578h) {
                    int i111 = i10 * 5;
                    z6 = z;
                    int i112 = iArr[i111];
                    Object objJ3 = ln9Var.j(i10, iArr);
                    if (qhc.f(i10, iArr)) {
                        H = z6;
                    } else {
                        H = qhc.h(i10, iArr);
                    }
                    arrayList2.add(new vl5(i112, i10, H, objJ3));
                    i10 += iArr[i111 + 3];
                    z3 = z3;
                    z = z6;
                }
            }
            z4 = z3;
            z5 = z;
            dVar.f118i = new k(arrayList2, dVar.j);
        } else {
            z4 = z3;
            z5 = true;
            th = null;
        }
        kVar = dVar.f118i;
        if (kVar != null) {
            arrayList = kVar.d;
            ir6Var = kVar.e;
            i4 = kVar.b;
            if (obj2 != null) {
                objValueOf = new qi5(Integer.valueOf(i2), obj2);
            } else {
                objValueOf = Integer.valueOf(i2);
            }
            sr6Var = ((tr6) kVar.f.getValue()).a;
            objE = sr6Var.e(objValueOf);
            if (objE != null) {
                if (xla.g(objE)) {
                    listB = xla.b(objE);
                    Object objRemove2 = listB.remove(0);
                    if (listB.isEmpty()) {
                        sr6Var.g(objValueOf);
                    }
                    objE = objRemove2;
                } else {
                    sr6Var.g(objValueOf);
                }
                objE.getClass();
            } else {
                objE = th;
            }
            vl5 vl5Var5 = (vl5) objE;
            if (z4) {
            }
            dVar.F.k++;
            dVar.O = true;
            r3 = th;
            dVar.J = r3;
            if (dVar.H.v) {
                on9 on9VarF2 = dVar.G.f();
                dVar.H = on9VarF2;
                on9VarF2.B();
                dVar.I = false;
                dVar.J = r3;
            }
            dVar.H.d();
            on9Var = dVar.H;
            int i113 = on9Var.s;
            if (z2) {
                on9Var.F(ck6Var, i2, ck6Var, true);
                i5 = 0;
            } else if (yo7Var != null) {
                if (obj2 == null) {
                    obj2 = ck6Var;
                }
                i5 = 0;
                on9Var.F(obj2, i2, yo7Var, false);
            } else {
                i5 = 0;
                if (obj2 == null) {
                    obj2 = ck6Var;
                }
                on9Var.F(obj2, i2, ck6Var, false);
            }
            dVar.M = dVar.H.b(i113);
            int i114 = (-2) - i113;
            vl5 vl5Var6 = new vl5(i2, i114, -1, -1);
            ir6Var.d(i114, new ec4(-1, dVar.j - i4, i5));
            arrayList.add(vl5Var6);
            ArrayList arrayList4 = new ArrayList();
            if (z2) {
                i6 = i5;
            } else {
                i6 = dVar.j;
            }
            kVar2 = new k(arrayList4, i6);
        } else {
            kVar2 = null;
        }
        dVar.t(z2, kVar2);
    }

    public final void L() {
        K(-127, null, 0, null);
    }

    public final void M(Object obj, boolean z) {
        if (z) {
            ln9 ln9Var = this.F;
            if (ln9Var.k <= 0) {
                if (qhc.f(ln9Var.g, ln9Var.b)) {
                    ln9Var.n();
                    return;
                } else {
                    n39.J("Expected a node group");
                    throw null;
                }
            }
            return;
        }
        if (obj != null && this.F.e() != obj) {
            bl1 bl1Var = this.L;
            bl1Var.getClass();
            bl1Var.d(false);
            zg7 zg7Var = bl1Var.b.f403i;
            vg7 vg7Var = vg7.c;
            int i2 = vg7Var.b;
            zg7Var.i0(vg7Var);
            f94.L(zg7Var, 0, obj);
            int i3 = zg7Var.o;
            int i4 = vg7Var.a;
            if (i3 != zg7.b0(zg7Var, i4) || zg7Var.p != zg7.b0(zg7Var, i2)) {
                StringBuilder sb = new StringBuilder();
                int i5 = 0;
                for (int i6 = 0; i6 < i4; i6++) {
                    if (((1 << i6) & zg7Var.o) != 0) {
                        if (i5 > 0) {
                            sb.append(", ");
                        }
                        sb.append(vg7Var.b(i6));
                        i5++;
                    }
                }
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                int i7 = 0;
                for (int i8 = 0; i8 < i2; i8++) {
                    if (((1 << i8) & zg7Var.p) != 0) {
                        if (i5 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(vg7Var.c(i8));
                        i7++;
                    }
                }
                String string2 = sb2.toString();
                StringBuilder sb3 = new StringBuilder("Error while pushing ");
                sb3.append(vg7Var);
                sb3.append(". Not all arguments were provided. Missing ");
                sb3.append(i5);
                sb3.append(" int arguments (");
                yz0.l(i7, string, ") and ", " object arguments (", sb3);
                yz0.s(sb3, string2, ").");
                throw null;
            }
        }
        this.F.n();
    }

    public final void N(int i2) {
        int i3;
        int i4;
        if (this.f118i != null) {
            K(i2, null, 0, null);
            return;
        }
        if (this.q) {
            iw6.o("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        this.P = this.l ^ Integer.rotateLeft(Integer.rotateLeft(this.P, 3) ^ i2, 3);
        this.l++;
        ln9 ln9Var = this.F;
        boolean z = this.O;
        ck6 ck6Var = zk1.a;
        if (z) {
            ln9Var.k++;
            this.H.F(ck6Var, i2, ck6Var, false);
            t(false, null);
            return;
        }
        if (ln9Var.f() == i2 && ((i4 = ln9Var.g) >= ln9Var.f3578h || !qhc.e(i4, ln9Var.b))) {
            ln9Var.n();
            t(false, null);
            return;
        }
        if (ln9Var.k <= 0 && (i3 = ln9Var.g) != ln9Var.f3578h) {
            int i5 = this.j;
            D();
            this.L.e(i5, ln9Var.l());
            iw6.c(this.r, i3, ln9Var.g);
        }
        ln9Var.k++;
        this.O = true;
        this.J = null;
        if (this.H.v) {
            on9 on9VarF = this.G.f();
            this.H = on9VarF;
            on9VarF.B();
            this.I = false;
            this.J = null;
        }
        on9 on9Var = this.H;
        on9Var.d();
        int i6 = on9Var.s;
        on9Var.F(ck6Var, i2, ck6Var, false);
        this.M = on9Var.b(i6);
        t(false, null);
    }

    public final void O(int i2) {
        K(i2, null, 0, null);
    }

    public final d P(int i2) {
        to8 to8Var;
        N(i2);
        boolean z = this.O;
        yr yrVar = this.D;
        am1 am1Var = this.g;
        if (z) {
            to8 to8Var2 = new to8(am1Var);
            yrVar.a.add(to8Var2);
            W(to8Var2);
            to8Var2.e = this.A;
            to8Var2.a &= -17;
            return this;
        }
        int i3 = this.F.f3579i;
        ArrayList arrayList = this.r;
        int iU = iw6.u(i3, arrayList);
        n55 n55Var = iU >= 0 ? (n55) arrayList.remove(iU) : null;
        Object objH = this.F.h();
        if (Intrinsics.b(objH, zk1.a)) {
            to8Var = new to8(am1Var);
            W(to8Var);
        } else {
            objH.getClass();
            to8Var = (to8) objH;
        }
        boolean z2 = true;
        if (n55Var == null) {
            int i4 = to8Var.a;
            boolean z3 = (i4 & 64) != 0;
            if (z3) {
                to8Var.a = i4 & (-65);
            }
            if (!z3) {
                z2 = false;
            }
        }
        int i5 = to8Var.a;
        if (z2) {
            to8Var.a = i5 | 8;
        } else {
            to8Var.a = i5 & (-9);
        }
        yrVar.a.add(to8Var);
        to8Var.e = this.A;
        to8Var.a &= -17;
        return this;
    }

    public final void Q() {
        K(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, null, 2, null);
        this.q = true;
    }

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
    public final void R() {
        this.l = 0;
        mn9 mn9Var = this.c;
        this.F = mn9Var.e();
        K(100, null, 0, null);
        yl1 yl1Var = this.b;
        yl1Var.m();
        this.t = yl1Var.f();
        this.w.s(this.v ? 1 : 0);
        this.v = e(this.t);
        this.J = null;
        if (!this.p) {
            this.p = yl1Var.d();
        }
        if (!this.B) {
            this.B = yl1Var.e();
        }
        yo7 yo7Var = this.t;
        aw9 aw9Var = androidx.compose.runtime.tooling.a.a;
        aw9Var.getClass();
        Object obj = yo7Var.get(aw9Var);
        if (obj == null) {
            obj = aw9Var.a;
        }
        Set set = (Set) ((lza) obj).a(yo7Var);
        if (set != null) {
            set.add(mn9Var);
            yl1Var.j(set);
        }
        K(yl1Var.g(), null, 0, null);
    }

    public final boolean S(to8 to8Var, Object obj) {
        ek ekVar = to8Var.c;
        if (ekVar == null) {
            return false;
        }
        int iB = this.F.a.b(ekVar);
        if (!this.E || iB < this.F.g) {
            return false;
        }
        ArrayList arrayList = this.r;
        int iU = iw6.u(iB, arrayList);
        if (iU < 0) {
            int i2 = -(iU + 1);
            if (!(obj instanceof h)) {
                obj = null;
            }
            arrayList.add(i2, new n55(to8Var, iB, obj));
            return true;
        }
        n55 n55Var = (n55) arrayList.get(iU);
        if (!(obj instanceof h)) {
            n55Var.c = null;
            return true;
        }
        Object obj2 = n55Var.c;
        if (obj2 == null) {
            n55Var.c = obj;
            return true;
        }
        if (obj2 instanceof ur6) {
            ((ur6) obj2).d(obj);
            return true;
        }
        int i3 = f69.a;
        ur6 ur6Var = new ur6(2);
        ur6Var.b[ur6Var.f(obj2)] = obj2;
        ur6Var.b[ur6Var.f(obj)] = obj;
        n55Var.c = ur6Var;
        return true;
    }

    public final void T(int i2, int i3) {
        long j;
        long j2;
        long j3;
        int iNumberOfTrailingZeros;
        long[] jArr;
        int i4 = i2;
        if (X(i2) != i3) {
            if (i4 >= 0) {
                int[] iArr = this.n;
                if (iArr == null) {
                    int i5 = this.F.c;
                    int[] iArr2 = new int[i5];
                    Arrays.fill(iArr2, 0, i5, -1);
                    this.n = iArr2;
                    iArr = iArr2;
                }
                iArr[i2] = i3;
                return;
            }
            gr6 gr6Var = this.o;
            char c = 6;
            if (gr6Var == null) {
                gr6Var = new gr6();
                gr6Var.a = e69.a;
                int[] iArr3 = i05.a;
                gr6Var.b = iArr3;
                gr6Var.c = iArr3;
                gr6Var.c(e69.d(6));
                this.o = gr6Var;
            }
            int i6 = -862048943;
            int iHashCode = Integer.hashCode(i4) * (-862048943);
            int i7 = iHashCode ^ (iHashCode << 16);
            int i8 = i7 >>> 7;
            int i9 = i7 & 127;
            int i10 = gr6Var.d;
            int i11 = i8 & i10;
            int i12 = 0;
            loop0: while (true) {
                long[] jArr2 = gr6Var.a;
                int i13 = i11 >> 3;
                int i14 = (i11 & 7) << 3;
                char c2 = c;
                int i15 = i6;
                long j4 = (((-i14) >> 63) & (jArr2[i13 + 1] << (64 - i14))) | (jArr2[i13] >>> i14);
                long j5 = i9;
                long j6 = j4 ^ (j5 * 72340172838076673L);
                long j7 = (j6 - 72340172838076673L) & (~j6) & (-9187201950435737472L);
                while (true) {
                    if (j7 != 0) {
                        iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j7) >> 3) + i11) & i10;
                        if (gr6Var.b[iNumberOfTrailingZeros] == i4) {
                            break loop0;
                        } else {
                            j7 &= j7 - 1;
                        }
                    }
                }
                if ((j4 & ((~j4) << c2) & (-9187201950435737472L)) != 0) {
                    int iA = gr6Var.a(i8);
                    long j8 = 255;
                    if (gr6Var.f != 0 || ((gr6Var.a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                        j = j5;
                        j2 = 255;
                        j3 = 128;
                    } else {
                        int i16 = gr6Var.d;
                        if (i16 > 8) {
                            char c3 = 7;
                            long j9 = gr6Var.e;
                            ipa ipaVar = jpa.b;
                            j3 = 128;
                            if (Long.compare((j9 * 32) ^ Long.MIN_VALUE, (((long) i16) * 25) ^ Long.MIN_VALUE) <= 0) {
                                long[] jArr3 = gr6Var.a;
                                int i17 = gr6Var.d;
                                int[] iArr4 = gr6Var.b;
                                int[] iArr5 = gr6Var.c;
                                int i18 = (i17 + 7) >> 3;
                                int i19 = 0;
                                while (i19 < i18) {
                                    char c4 = c3;
                                    long j10 = jArr3[i19] & (-9187201950435737472L);
                                    jArr3[i19] = (-72340172838076674L) & ((~j10) + (j10 >>> c4));
                                    i19++;
                                    c3 = c4;
                                    j8 = j8;
                                    j5 = j5;
                                }
                                j = j5;
                                j2 = j8;
                                char c5 = c3;
                                int iZ = oz.z(jArr3);
                                int i20 = iZ - 1;
                                long j11 = 72057594037927935L;
                                jArr3[i20] = (jArr3[i20] & 72057594037927935L) | (-72057594037927936L);
                                jArr3[iZ] = jArr3[0];
                                int i21 = 0;
                                while (i21 != i17) {
                                    int i22 = i21 >> 3;
                                    int i23 = (i21 & 7) << 3;
                                    long j12 = (jArr3[i22] >> i23) & j2;
                                    if (j12 != 128 && j12 == 254) {
                                        int iHashCode2 = Integer.hashCode(iArr4[i21]) * i15;
                                        int i24 = iHashCode2 ^ (iHashCode2 << 16);
                                        int i25 = i24 >>> 7;
                                        int iA2 = gr6Var.a(i25);
                                        int i26 = i25 & i17;
                                        long j13 = j11;
                                        if (((iA2 - i26) & i17) / 8 == ((i21 - i26) & i17) / 8) {
                                            jArr3[i22] = (((long) (i24 & 127)) << i23) | (jArr3[i22] & (~(j2 << i23)));
                                            jArr3[jArr3.length - 1] = (jArr3[0] & j13) | Long.MIN_VALUE;
                                            i21++;
                                        } else {
                                            int i27 = iA2 >> 3;
                                            long j14 = jArr3[i27];
                                            int i28 = (iA2 & 7) << 3;
                                            if (((j14 >> i28) & j2) == 128) {
                                                jArr3[i27] = ((~(j2 << i28)) & j14) | (((long) (i24 & 127)) << i28);
                                                jArr3[i22] = (jArr3[i22] & (~(j2 << i23))) | (128 << i23);
                                                iArr4[iA2] = iArr4[i21];
                                                iArr4[i21] = 0;
                                                iArr5[iA2] = iArr5[i21];
                                                iArr5[i21] = 0;
                                            } else {
                                                jArr3[i27] = (((long) (i24 & 127)) << i28) | ((~(j2 << i28)) & j14);
                                                int i29 = iArr4[iA2];
                                                iArr4[iA2] = iArr4[i21];
                                                iArr4[i21] = i29;
                                                int i30 = iArr5[iA2];
                                                iArr5[iA2] = iArr5[i21];
                                                iArr5[i21] = i30;
                                                i21--;
                                            }
                                            jArr3[jArr3.length - 1] = (jArr3[0] & j13) | Long.MIN_VALUE;
                                            i21++;
                                        }
                                        c5 = c5;
                                        j11 = j13;
                                    } else {
                                        i21++;
                                    }
                                }
                                gr6Var.f = e69.a(gr6Var.d) - gr6Var.e;
                            }
                            iA = gr6Var.a(i8);
                        } else {
                            j3 = 128;
                        }
                        j = j5;
                        j2 = 255;
                        int iB = e69.b(gr6Var.d);
                        long[] jArr4 = gr6Var.a;
                        int[] iArr6 = gr6Var.b;
                        int[] iArr7 = gr6Var.c;
                        int i31 = gr6Var.d;
                        gr6Var.c(iB);
                        long[] jArr5 = gr6Var.a;
                        int[] iArr8 = gr6Var.b;
                        int[] iArr9 = gr6Var.c;
                        int i32 = gr6Var.d;
                        int i33 = 0;
                        while (i33 < i31) {
                            if (((jArr4[i33 >> 3] >> ((i33 & 7) << 3)) & 255) < j3) {
                                int i34 = iArr6[i33];
                                int iHashCode3 = Integer.hashCode(i34) * i15;
                                int i35 = iHashCode3 ^ (iHashCode3 << 16);
                                int iA3 = gr6Var.a(i35 >>> 7);
                                long j15 = i35 & 127;
                                int i36 = iA3 >> 3;
                                int i37 = (iA3 & 7) << 3;
                                jArr = jArr5;
                                long j16 = (jArr5[i36] & (~(255 << i37))) | (j15 << i37);
                                jArr[i36] = j16;
                                jArr[(((iA3 - 7) & i32) + (i32 & 7)) >> 3] = j16;
                                iArr8[iA3] = i34;
                                iArr9[iA3] = iArr7[i33];
                            } else {
                                jArr = jArr5;
                            }
                            i33++;
                            jArr4 = jArr4;
                            jArr5 = jArr;
                        }
                        iA = gr6Var.a(i8);
                    }
                    gr6Var.e++;
                    int i38 = gr6Var.f;
                    long[] jArr6 = gr6Var.a;
                    int i39 = iA >> 3;
                    long j17 = jArr6[i39];
                    int i40 = (iA & 7) << 3;
                    gr6Var.f = i38 - (((j17 >> i40) & j2) != j3 ? 0 : 1);
                    int i41 = gr6Var.d;
                    long j18 = (j17 & (~(j2 << i40))) | (j << i40);
                    jArr6[i39] = j18;
                    jArr6[(((iA - 7) & i41) + (i41 & 7)) >> 3] = j18;
                    iNumberOfTrailingZeros = ~iA;
                    break;
                }
                i12 += 8;
                i11 = (i11 + i12) & i10;
                i4 = i2;
                c = c2;
                i6 = i15;
            }
            if (iNumberOfTrailingZeros < 0) {
                iNumberOfTrailingZeros = ~iNumberOfTrailingZeros;
            }
            gr6Var.b[iNumberOfTrailingZeros] = i2;
            gr6Var.c[iNumberOfTrailingZeros] = i3;
        }
    }

    public final void U(int i2, int i3) {
        int iX = X(i2);
        if (iX != i3) {
            int i4 = i3 - iX;
            yr yrVar = this.f117h;
            int size = yrVar.a.size() - 1;
            while (i2 != -1) {
                int iX2 = X(i2) + i4;
                T(i2, iX2);
                for (int i5 = size; -1 < i5; i5--) {
                    k kVar = (k) yrVar.a.get(i5);
                    if (kVar != null && kVar.a(i2, iX2)) {
                        size = i5 - 1;
                        break;
                    }
                }
                ln9 ln9Var = this.F;
                if (i2 < 0) {
                    i2 = ln9Var.f3579i;
                } else if (qhc.f(i2, ln9Var.b)) {
                    return;
                } else {
                    i2 = this.F.b[(i2 * 5) + 2];
                }
            }
        }
    }

    public final void V(Object obj) {
        int i2;
        ln9 ln9Var;
        int i3;
        on9 on9Var;
        if (obj instanceof sr8) {
            ek ekVarA = null;
            if (this.O) {
                zg7 zg7Var = this.L.b.f403i;
                mg7 mg7Var = mg7.c;
                int i4 = mg7Var.b;
                zg7Var.i0(mg7Var);
                f94.L(zg7Var, 0, (sr8) obj);
                int i5 = zg7Var.o;
                int i6 = mg7Var.a;
                if (i5 != zg7.b0(zg7Var, i6) || zg7Var.p != zg7.b0(zg7Var, i4)) {
                    StringBuilder sb = new StringBuilder();
                    int i7 = 0;
                    for (int i8 = 0; i8 < i6; i8++) {
                        if (((1 << i8) & zg7Var.o) != 0) {
                            if (i7 > 0) {
                                sb.append(", ");
                            }
                            sb.append(mg7Var.b(i8));
                            i7++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    int i9 = 0;
                    for (int i10 = 0; i10 < i4; i10++) {
                        if (((1 << i10) & zg7Var.p) != 0) {
                            if (i7 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(mg7Var.c(i10));
                            i9++;
                        }
                    }
                    String string2 = sb2.toString();
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(mg7Var);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i7);
                    sb3.append(" int arguments (");
                    yz0.l(i9, string, ") and ", " object arguments (", sb3);
                    yz0.s(sb3, string2, ").");
                    throw null;
                }
            }
            this.d.add(obj);
            sr8 sr8Var = (sr8) obj;
            if (this.O) {
                on9 on9Var2 = this.H;
                int i11 = on9Var2.s;
                if (i11 > on9Var2.u + 1) {
                    int i12 = i11 - 1;
                    int iW = on9Var2.w(i12, on9Var2.b);
                    while (true) {
                        i3 = i12;
                        i12 = iW;
                        on9Var = this.H;
                        if (i12 == on9Var.u || i12 < 0) {
                            break;
                        } else {
                            iW = on9Var.w(i12, on9Var.b);
                        }
                    }
                    ekVarA = on9Var.b(i3);
                }
            } else {
                ln9 ln9Var2 = this.F;
                int i13 = ln9Var2.g;
                if (i13 > ln9Var2.f3579i + 1) {
                    int i14 = i13 - 1;
                    int i15 = ln9Var2.b[(i14 * 5) + 2];
                    while (true) {
                        i2 = i14;
                        i14 = i15;
                        ln9Var = this.F;
                        if (i14 == ln9Var.f3579i || i14 < 0) {
                            break;
                        } else {
                            i15 = ln9Var.b[(i14 * 5) + 2];
                        }
                    }
                    ekVarA = ln9Var.a(i2);
                }
            }
            tr8 tr8Var = new tr8();
            tr8Var.a = sr8Var;
            tr8Var.b = ekVarA;
            obj = tr8Var;
        }
        W(obj);
    }

    public final void W(Object obj) {
        int i2;
        int i3;
        int i4 = 1;
        if (this.O) {
            on9 on9Var = this.H;
            if (on9Var.n > 0) {
                on9Var.s(1, on9Var.u);
            }
            Object[] objArr = on9Var.c;
            int i5 = on9Var.f3824i;
            on9Var.f3824i = i5 + 1;
            Object obj2 = objArr[on9Var.g(i5)];
            int i6 = on9Var.f3824i;
            if (i6 <= on9Var.j) {
                on9Var.c[on9Var.g(i6 - 1)] = obj;
                return;
            } else {
                iw6.o("Writing to an invalid slot");
                throw null;
            }
        }
        ln9 ln9Var = this.F;
        boolean z = ln9Var.n;
        bl1 bl1Var = this.L;
        int i7 = 0;
        if (!z) {
            ek ekVarA = ln9Var.a(ln9Var.f3579i);
            zg7 zg7Var = bl1Var.b.f403i;
            ag7 ag7Var = ag7.c;
            int i8 = ag7Var.b;
            zg7Var.i0(ag7Var);
            f94.L(zg7Var, 0, ekVarA);
            f94.L(zg7Var, 1, obj);
            int i9 = zg7Var.o;
            int i10 = ag7Var.a;
            if (i9 == zg7.b0(zg7Var, i10) && zg7Var.p == zg7.b0(zg7Var, i8)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = i4;
                if (((i4 << i11) & zg7Var.o) != 0) {
                    if (i12 > 0) {
                        sb.append(", ");
                    }
                    sb.append(ag7Var.b(i11));
                    i12++;
                }
                i11++;
                i4 = i13;
            }
            int i14 = i4;
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            int i15 = 0;
            while (i7 < i8) {
                int i16 = i8;
                if ((zg7Var.p & (i14 << i7)) != 0) {
                    if (i12 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(ag7Var.c(i7));
                    i15++;
                }
                i7++;
                i8 = i16;
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(ag7Var);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i12);
            sb3.append(" int arguments (");
            yz0.l(i15, string, ") and ", " object arguments (", sb3);
            yz0.s(sb3, string2, ").");
            throw null;
        }
        int iJ = (ln9Var.l - qhc.j(ln9Var.f3579i, ln9Var.b)) - 1;
        if (bl1Var.a.F.f3579i - bl1Var.f >= 0) {
            bl1Var.d(true);
            zg7 zg7Var2 = bl1Var.b.f403i;
            hg7 hg7Var = hg7.g;
            zg7Var2.i0(hg7Var);
            f94.L(zg7Var2, 0, obj);
            f94.K(zg7Var2, 0, iJ);
            if (zg7Var2.o == zg7.b0(zg7Var2, 1) && zg7Var2.p == zg7.b0(zg7Var2, 1)) {
                return;
            }
            StringBuilder sb4 = new StringBuilder();
            if ((zg7Var2.o & 1) != 0) {
                sb4.append(hg7Var.b(0));
                i2 = 1;
            } else {
                i2 = 0;
            }
            String string3 = sb4.toString();
            StringBuilder sb5 = new StringBuilder();
            if ((zg7Var2.p & 1) != 0) {
                if (i2 > 0) {
                    sb5.append(", ");
                }
                sb5.append(hg7Var.c(0));
            } else {
                i4 = 0;
            }
            String string4 = sb5.toString();
            StringBuilder sb6 = new StringBuilder("Error while pushing ");
            sb6.append(hg7Var);
            sb6.append(". Not all arguments were provided. Missing ");
            sb6.append(i2);
            sb6.append(" int arguments (");
            yz0.l(i4, string3, ") and ", " object arguments (", sb6);
            yz0.s(sb6, string4, ").");
            throw null;
        }
        ln9 ln9Var2 = this.F;
        ek ekVarA2 = ln9Var2.a(ln9Var2.f3579i);
        zg7 zg7Var3 = bl1Var.b.f403i;
        hg7 hg7Var2 = hg7.f;
        zg7Var3.i0(hg7Var2);
        f94.L(zg7Var3, 0, obj);
        f94.L(zg7Var3, 1, ekVarA2);
        f94.K(zg7Var3, 0, iJ);
        if (zg7Var3.o == zg7.b0(zg7Var3, 1) && zg7Var3.p == zg7.b0(zg7Var3, 2)) {
            return;
        }
        StringBuilder sb7 = new StringBuilder();
        if ((zg7Var3.o & 1) != 0) {
            sb7.append(hg7Var2.b(0));
            i3 = 1;
        } else {
            i3 = 0;
        }
        String string5 = sb7.toString();
        StringBuilder sb8 = new StringBuilder();
        int i17 = 0;
        for (int i18 = 2; i7 < i18; i18 = 2) {
            if (((1 << i7) & zg7Var3.p) != 0) {
                if (i3 > 0) {
                    sb8.append(", ");
                }
                sb8.append(hg7Var2.c(i7));
                i17++;
            }
            i7++;
        }
        String string6 = sb8.toString();
        StringBuilder sb9 = new StringBuilder("Error while pushing ");
        sb9.append(hg7Var2);
        sb9.append(". Not all arguments were provided. Missing ");
        sb9.append(i3);
        sb9.append(" int arguments (");
        yz0.l(i17, string5, ") and ", " object arguments (", sb9);
        yz0.s(sb9, string6, ").");
        throw null;
    }

    public final int X(int i2) {
        int i3;
        if (i2 >= 0) {
            int[] iArr = this.n;
            return (iArr == null || (i3 = iArr[i2]) < 0) ? qhc.h(i2, this.F.b) : i3;
        }
        gr6 gr6Var = this.o;
        if (gr6Var != null && gr6Var.b(i2) >= 0) {
            int iB = gr6Var.b(i2);
            if (iB >= 0) {
                return gr6Var.c[iB];
            }
            qh1.d(dv9.h("Cannot find value for key ", i2));
        }
        return 0;
    }

    public final void Y() {
        if (!this.q) {
            iw6.o("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.q = false;
        if (this.O) {
            iw6.o("useNode() called while inserting");
            throw null;
        }
        ln9 ln9Var = this.F;
        Object objI = ln9Var.i(ln9Var.f3579i);
        bl1 bl1Var = this.L;
        bl1Var.c();
        bl1Var.f362h.a.add(objI);
    }

    public final void a() {
        h();
        this.f117h.a.clear();
        this.m.b = 0;
        this.s.b = 0;
        this.w.b = 0;
        this.u = null;
        lp3 lp3Var = this.N;
        lp3Var.j.c0();
        lp3Var.f3586i.c0();
        this.P = 0;
        this.z = 0;
        this.q = false;
        this.O = false;
        this.x = false;
        this.E = false;
        this.y = -1;
        ln9 ln9Var = this.F;
        if (!ln9Var.f) {
            ln9Var.c();
        }
        if (this.H.v) {
            return;
        }
        u();
    }

    public final boolean b(float f) {
        Object objZ = z();
        if ((objZ instanceof Float) && f == ((Number) objZ).floatValue()) {
            return false;
        }
        W(Float.valueOf(f));
        return true;
    }

    public final boolean c(int i2) {
        Object objZ = z();
        if ((objZ instanceof Integer) && i2 == ((Number) objZ).intValue()) {
            return false;
        }
        W(Integer.valueOf(i2));
        return true;
    }

    public final boolean d(long j) {
        Object objZ = z();
        if ((objZ instanceof Long) && j == ((Number) objZ).longValue()) {
            return false;
        }
        W(Long.valueOf(j));
        return true;
    }

    public final boolean e(Object obj) {
        if (Intrinsics.b(z(), obj)) {
            return false;
        }
        W(obj);
        return true;
    }

    public final boolean f(boolean z) {
        Object objZ = z();
        if ((objZ instanceof Boolean) && z == ((Boolean) objZ).booleanValue()) {
            return false;
        }
        W(Boolean.valueOf(z));
        return true;
    }

    public final boolean g(Object obj) {
        if (z() == obj) {
            return false;
        }
        W(obj);
        return true;
    }

    public final void h() {
        this.f118i = null;
        this.j = 0;
        this.k = 0;
        this.P = 0;
        this.q = false;
        bl1 bl1Var = this.L;
        bl1Var.c = false;
        bl1Var.d.b = 0;
        bl1Var.f = 0;
        this.D.a.clear();
        this.n = null;
        this.o = null;
    }

    public final int i(int i2, int i3, int i4, int i5) {
        int iHashCode;
        Object objB;
        if (i2 == i4) {
            return i5;
        }
        ln9 ln9Var = this.F;
        int[] iArr = ln9Var.b;
        if (qhc.e(i2, iArr)) {
            Object objJ = ln9Var.j(i2, iArr);
            if (objJ != null) {
                iHashCode = objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode();
            } else {
                iHashCode = 0;
            }
        } else {
            int i6 = ln9Var.b[i2 * 5];
            iHashCode = (i6 != 207 || (objB = ln9Var.b(i2, iArr)) == null || objB.equals(zk1.a)) ? i6 : objB.hashCode();
        }
        if (iHashCode == 126665345) {
            return iHashCode;
        }
        int i7 = this.F.b[(i2 * 5) + 2];
        if (i7 != i4) {
            i5 = i(i7, A(i7), i4, i5);
        }
        if (qhc.e(i2, this.F.b)) {
            i3 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i5, 3) ^ iHashCode, 3) ^ i3;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a3 A[DONT_INVERT, LOOP:1: B:38:0x00a3->B:51:0x00da, LOOP_START, PHI: r0
      0x00a3: PHI (r0v5 int) = (r0v3 int), (r0v8 int) binds: [B:37:0x00a1, B:51:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e3 A[SYNTHETIC] */
    public final Object j(pb8 pb8Var) {
        int[] iArr;
        int i2;
        yo7 yo7Var;
        Object obj;
        Object obj2;
        int i3;
        yo7 yo7Var2 = this.J;
        if (yo7Var2 == null) {
            int i4 = this.F.f3579i;
            kf7 kf7Var = iw6.d;
            if (this.O && this.I) {
                int iW = this.H.u;
                while (true) {
                    if (iW > 0) {
                        on9 on9Var = this.H;
                        if (on9Var.b[on9Var.p(iW) * 5] == 202) {
                            on9 on9Var2 = this.H;
                            int iP = on9Var2.p(iW);
                            int i5 = 0;
                            if (qhc.e(iP, on9Var2.b)) {
                                Object[] objArr = on9Var2.c;
                                int[] iArr2 = on9Var2.b;
                                int i6 = iP * 5;
                                int i7 = iArr2[i6 + 4];
                                switch (iArr2[i6 + 1] >> 30) {
                                    case 0:
                                        i3 = 0;
                                        break;
                                    case 1:
                                    case 2:
                                    case 4:
                                        i3 = 1;
                                        break;
                                    case 3:
                                    case 5:
                                    case 6:
                                        i3 = 2;
                                        break;
                                    default:
                                        i3 = 3;
                                        break;
                                }
                                obj = objArr[i3 + i7];
                            } else {
                                obj = null;
                            }
                            if (Intrinsics.b(obj, kf7Var)) {
                                on9 on9Var3 = this.H;
                                int iP2 = on9Var3.p(iW);
                                if (qhc.d(iP2, on9Var3.b)) {
                                    Object[] objArr2 = on9Var3.c;
                                    int[] iArr3 = on9Var3.b;
                                    int iF = on9Var3.f(iP2, iArr3);
                                    switch (iArr3[(iP2 * 5) + 1] >> 29) {
                                        case 0:
                                            break;
                                        case 1:
                                        case 2:
                                        case 4:
                                            i5 = 1;
                                            break;
                                        case 3:
                                        case 5:
                                        case 6:
                                            i5 = 2;
                                            break;
                                        default:
                                            i5 = 3;
                                            break;
                                    }
                                    obj2 = objArr2[i5 + iF];
                                } else {
                                    obj2 = zk1.a;
                                }
                                obj2.getClass();
                                yo7Var2 = (yo7) obj2;
                                this.J = yo7Var2;
                            }
                        }
                        on9 on9Var4 = this.H;
                        iW = on9Var4.w(iW, on9Var4.b);
                    } else if (this.F.c > 0) {
                        while (true) {
                            if (i4 > 0) {
                                ln9 ln9Var = this.F;
                                iArr = ln9Var.b;
                                i2 = i4 * 5;
                                if (iArr[i2] != 202) {
                                }
                                i4 = this.F.b[i2 + 2];
                            } else {
                                yo7Var2 = this.t;
                                this.J = yo7Var2;
                            }
                        }
                    } else {
                        yo7Var2 = this.t;
                        this.J = yo7Var2;
                    }
                }
            } else if (this.F.c > 0) {
                while (true) {
                    if (i4 > 0) {
                        ln9 ln9Var2 = this.F;
                        iArr = ln9Var2.b;
                        i2 = i4 * 5;
                        if (iArr[i2] != 202 && Intrinsics.b(ln9Var2.j(i4, iArr), kf7Var)) {
                            zn znVar = this.u;
                            if (znVar == null || (yo7Var = (yo7) znVar.a.get(i4)) == null) {
                                ln9 ln9Var3 = this.F;
                                Object objB = ln9Var3.b(i4, ln9Var3.b);
                                objB.getClass();
                                yo7Var2 = (yo7) objB;
                            } else {
                                yo7Var2 = yo7Var;
                            }
                            this.J = yo7Var2;
                            break;
                        }
                        i4 = this.F.b[i2 + 2];
                    } else {
                        yo7Var2 = this.t;
                        this.J = yo7Var2;
                    }
                }
            } else {
                yo7Var2 = this.t;
                this.J = yo7Var2;
            }
        }
        pb8Var.getClass();
        Object obj3 = yo7Var2.get(pb8Var);
        if (obj3 == null) {
            obj3 = pb8Var.a;
        }
        return ((lza) obj3).a(yo7Var2);
    }

    public final void k(Function0 function0) {
        int i2;
        int i3;
        if (!this.q) {
            iw6.o("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        int i4 = 0;
        this.q = false;
        if (!this.O) {
            iw6.o("createNode() can only be called when inserting");
            throw null;
        }
        m10 m10Var = this.m;
        int i5 = ((int[]) m10Var.c)[m10Var.b - 1];
        on9 on9Var = this.H;
        ek ekVarB = on9Var.b(on9Var.u);
        this.k++;
        lp3 lp3Var = this.N;
        zg7 zg7Var = lp3Var.f3586i;
        hg7 hg7Var = hg7.d;
        zg7Var.i0(hg7Var);
        f94.L(zg7Var, 0, function0);
        f94.K(zg7Var, 0, i5);
        f94.L(zg7Var, 1, ekVarB);
        if (zg7Var.o != zg7.b0(zg7Var, 1) || zg7Var.p != zg7.b0(zg7Var, 2)) {
            StringBuilder sb = new StringBuilder();
            if ((1 & zg7Var.o) != 0) {
                sb.append(hg7Var.b(0));
                i2 = 1;
            } else {
                i2 = 0;
            }
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            int i6 = 0;
            for (int i7 = 2; i4 < i7; i7 = 2) {
                if (((1 << i4) & zg7Var.p) != 0) {
                    if (i2 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(hg7Var.c(i4));
                    i6++;
                }
                i4++;
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(hg7Var);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i2);
            sb3.append(" int arguments (");
            yz0.l(i6, string, ") and ", " object arguments (", sb3);
            yz0.s(sb3, string2, ").");
            throw null;
        }
        zg7 zg7Var2 = lp3Var.j;
        hg7 hg7Var2 = hg7.e;
        zg7Var2.i0(hg7Var2);
        f94.K(zg7Var2, 0, i5);
        f94.L(zg7Var2, 0, ekVarB);
        if (zg7Var2.o == zg7.b0(zg7Var2, 1) && zg7Var2.p == zg7.b0(zg7Var2, 1)) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        if ((zg7Var2.o & 1) != 0) {
            sb4.append(hg7Var2.b(0));
            i3 = 1;
        } else {
            i3 = 0;
        }
        String string3 = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        if ((zg7Var2.p & 1) != 0) {
            if (i3 > 0) {
                sb5.append(", ");
            }
            sb5.append(hg7Var2.c(0));
            i4 = 1;
        }
        String string4 = sb5.toString();
        StringBuilder sb6 = new StringBuilder("Error while pushing ");
        sb6.append(hg7Var2);
        sb6.append(". Not all arguments were provided. Missing ");
        sb6.append(i3);
        sb6.append(" int arguments (");
        yz0.l(i4, string3, ") and ", " object arguments (", sb6);
        yz0.s(sb6, string4, ").");
        throw null;
    }

    public final void l() {
        Trace.beginSection("Compose:Composer.dispose");
        try {
            this.b.n(this);
            this.D.a.clear();
            this.r.clear();
            this.e.f403i.c0();
            this.u = null;
            this.a.a();
            Unit unit = Unit.a;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    public final void m(si5 si5Var, androidx.compose.runtime.internal.a aVar) {
        long[] jArr;
        kf7 kf7Var = iw6.b;
        if (this.E) {
            iw6.o("Reentrant composition is not supported");
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.A = androidx.compose.runtime.snapshots.c.k().d();
            this.u = null;
            sr6 sr6Var = (sr6) si5Var.b;
            Object[] objArr = sr6Var.b;
            Object[] objArr2 = sr6Var.c;
            long[] jArr2 = sr6Var.a;
            int length = jArr2.length - 2;
            ArrayList arrayList = this.r;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr2[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8;
                        int i4 = 8 - ((~(i2 - length)) >>> 31);
                        int i5 = 0;
                        while (i5 < i4) {
                            if ((j & 255) < 128) {
                                int i6 = (i2 << 3) + i5;
                                Object obj = objArr[i6];
                                Object obj2 = objArr2[i6];
                                obj.getClass();
                                ek ekVar = ((to8) obj).c;
                                if (ekVar != null) {
                                    int i7 = ekVar.a;
                                    to8 to8Var = (to8) obj;
                                    if (obj2 == gc1.d) {
                                        obj2 = null;
                                    }
                                    arrayList.add(new n55(to8Var, i7, obj2));
                                }
                            }
                            j >>= i3;
                            i5++;
                            jArr2 = jArr2;
                            i3 = i3;
                        }
                        jArr = jArr2;
                        if (i4 != i3) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                    jArr2 = jArr;
                }
            }
            gd1.r(arrayList, iw6.g);
            this.j = 0;
            this.E = true;
            try {
                R();
                Object objZ = z();
                if (objZ != aVar && aVar != null) {
                    W(aVar);
                }
                gl1 gl1Var = this.C;
                es6 es6VarD = e.d();
                try {
                    es6VarD.b(gl1Var);
                    if (aVar != null) {
                        K(200, kf7Var, 0, null);
                        gf8.C(this, aVar);
                        p(false);
                    } else if (!this.v || objZ == null || objZ.equals(zk1.a)) {
                        I();
                    } else {
                        K(200, kf7Var, 0, null);
                        xla.e(2, objZ);
                        gf8.C(this, (Function2) objZ);
                        p(false);
                    }
                    es6VarD.m(es6VarD.c - 1);
                    s();
                    this.E = false;
                    arrayList.clear();
                    iw6.U(this.H.v);
                    u();
                    Unit unit = Unit.a;
                    Trace.endSection();
                } catch (Throwable th) {
                    es6VarD.m(es6VarD.c - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                this.E = false;
                arrayList.clear();
                a();
                iw6.U(this.H.v);
                u();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public final void n(int i2, int i3) {
        if (i2 <= 0 || i2 == i3) {
            return;
        }
        n(this.F.b[(i2 * 5) + 2], i3);
        if (qhc.f(i2, this.F.b)) {
            Object objI = this.F.i(i2);
            bl1 bl1Var = this.L;
            bl1Var.c();
            bl1Var.f362h.a.add(objI);
        }
    }

    public final void o() {
        this.x = this.y >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:248:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:250:0x05f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:256:0x060f  */
    /* JADX WARN: Code duplicated, block: B:258:0x061a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:259:0x061c  */
    /* JADX WARN: Code duplicated, block: B:300:0x072b  */
    /* JADX WARN: Code duplicated, block: B:372:0x08db  */
    /* JADX WARN: Code duplicated, block: B:455:0x05ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:458:0x0628 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void p(boolean z) {
        int iHashCode;
        m10 m10Var;
        int i2;
        int i3;
        Throwable th;
        d dVar;
        int i4;
        int i5;
        zg7 zg7Var;
        ig7 ig7Var;
        int i6;
        int i7;
        int i8;
        StringBuilder sb;
        int i9;
        int i10;
        StringBuilder sb2;
        int i11;
        int i12;
        int i13;
        m10 m10Var2;
        int i14;
        k kVar;
        HashSet hashSet;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList;
        int i18;
        int i19;
        int i20;
        Object[] objArr;
        int i21;
        int i22;
        Object[] objArr2;
        long[] jArr;
        long j;
        long[] jArr2;
        Object obj;
        Object obj2;
        int iHashCode2;
        int i23;
        int i24;
        d dVar2 = this;
        m10 m10Var3 = dVar2.m;
        int i25 = 2;
        int i26 = ((int[]) m10Var3.c)[m10Var3.b - 2] - 1;
        boolean z2 = dVar2.O;
        ck6 ck6Var = zk1.a;
        if (z2) {
            on9 on9Var = dVar2.H;
            int i27 = on9Var.u;
            int i28 = on9Var.b[on9Var.p(i27) * 5];
            on9 on9Var2 = dVar2.H;
            int iP = on9Var2.p(i27);
            if (qhc.e(iP, on9Var2.b)) {
                Object[] objArr3 = on9Var2.c;
                int[] iArr = on9Var2.b;
                int i29 = iP * 5;
                int i30 = iArr[i29 + 4];
                switch (iArr[i29 + 1] >> 30) {
                    case 0:
                        i24 = 0;
                        break;
                    case 1:
                    case 2:
                    case 4:
                        i24 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                        i24 = 2;
                        break;
                    default:
                        i24 = 3;
                        break;
                }
                obj = objArr3[i24 + i30];
            } else {
                obj = null;
            }
            on9 on9Var3 = dVar2.H;
            int iP2 = on9Var3.p(i27);
            if (qhc.d(iP2, on9Var3.b)) {
                Object[] objArr4 = on9Var3.c;
                int[] iArr2 = on9Var3.b;
                int iF = on9Var3.f(iP2, iArr2);
                switch (iArr2[(iP2 * 5) + 1] >> 29) {
                    case 0:
                        i23 = 0;
                        break;
                    case 1:
                    case 2:
                    case 4:
                        i23 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                        i23 = 2;
                        break;
                    default:
                        i23 = 3;
                        break;
                }
                obj2 = objArr4[i23 + iF];
            } else {
                obj2 = ck6Var;
            }
            if (obj != null) {
                iHashCode2 = Integer.hashCode(obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode()) ^ Integer.rotateRight(dVar2.P, 3);
            } else if (obj2 == null || i28 != 207 || obj2.equals(ck6Var)) {
                iHashCode2 = Integer.rotateRight(i26 ^ dVar2.P, 3) ^ Integer.hashCode(i28);
            } else {
                dVar2.P = Integer.rotateRight(Integer.rotateRight(i26 ^ dVar2.P, 3) ^ Integer.hashCode(obj2.hashCode()), 3);
            }
            dVar2.P = Integer.rotateRight(iHashCode2, 3);
        } else {
            ln9 ln9Var = dVar2.F;
            int i31 = ln9Var.f3579i;
            int[] iArr3 = ln9Var.b;
            int i32 = iArr3[i31 * 5];
            Object objJ = ln9Var.j(i31, iArr3);
            ln9 ln9Var2 = dVar2.F;
            Object objB = ln9Var2.b(i31, ln9Var2.b);
            if (objJ != null) {
                iHashCode = Integer.hashCode(objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode()) ^ Integer.rotateRight(dVar2.P, 3);
            } else if (objB == null || i32 != 207 || objB.equals(ck6Var)) {
                iHashCode = Integer.rotateRight(i26 ^ dVar2.P, 3) ^ Integer.hashCode(i32);
            } else {
                dVar2.P = Integer.rotateRight(Integer.rotateRight(i26 ^ dVar2.P, 3) ^ Integer.hashCode(objB.hashCode()), 3);
            }
            dVar2.P = Integer.rotateRight(iHashCode, 3);
        }
        int i33 = dVar2.k;
        k kVar2 = dVar2.f118i;
        ArrayList arrayList2 = dVar2.r;
        bl1 bl1Var = dVar2.L;
        if (kVar2 != null) {
            ir6 ir6Var = kVar2.e;
            int i34 = kVar2.b;
            ArrayList arrayList3 = kVar2.a;
            if (arrayList3.size() > 0) {
                ArrayList arrayList4 = kVar2.d;
                i3 = -1;
                th = null;
                HashSet hashSet2 = new HashSet(arrayList4.size());
                int size = arrayList4.size();
                int i35 = 0;
                while (i35 < size) {
                    hashSet2.add(arrayList4.get(i35));
                    i35++;
                    i25 = i25;
                }
                i2 = i25;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size2 = arrayList4.size();
                int size3 = arrayList3.size();
                int i36 = 0;
                int i37 = 0;
                int i38 = 0;
                while (i36 < size3) {
                    vl5 vl5Var = (vl5) arrayList3.get(i36);
                    if (hashSet2.contains(vl5Var)) {
                        m10Var2 = m10Var3;
                        i14 = i36;
                        if (!linkedHashSet.contains(vl5Var)) {
                            int i39 = i37;
                            if (i39 < size2) {
                                vl5 vl5Var2 = (vl5) arrayList4.get(i39);
                                if (vl5Var2 != vl5Var) {
                                    ec4 ec4Var = (ec4) ir6Var.b(vl5Var2.c);
                                    int i40 = ec4Var != null ? ec4Var.b : -1;
                                    linkedHashSet.add(vl5Var2);
                                    i18 = i38;
                                    if (i40 != i18) {
                                        ec4 ec4Var2 = (ec4) ir6Var.b(vl5Var2.c);
                                        int i41 = ec4Var2 != null ? ec4Var2.c : vl5Var2.d;
                                        kVar = kVar2;
                                        int i42 = i40 + i34;
                                        hashSet = hashSet2;
                                        int i43 = i18 + i34;
                                        if (i41 > 0) {
                                            i15 = size2;
                                            int i44 = bl1Var.l;
                                            if (i44 > 0) {
                                                i16 = size3;
                                                if (bl1Var.j == i42 - i44 && bl1Var.k == i43 - i44) {
                                                    bl1Var.l = i44 + i41;
                                                }
                                            } else {
                                                i16 = size3;
                                            }
                                            bl1Var.c();
                                            bl1Var.j = i42;
                                            bl1Var.k = i43;
                                            bl1Var.l = i41;
                                        } else {
                                            i15 = size2;
                                            i16 = size3;
                                            bl1Var.getClass();
                                        }
                                        if (i40 <= i18) {
                                            int i45 = i41;
                                            i17 = i34;
                                            arrayList = arrayList3;
                                            if (i18 > i40) {
                                                Object[] objArr5 = ir6Var.c;
                                                long[] jArr3 = ir6Var.a;
                                                int length = jArr3.length - 2;
                                                if (length >= 0) {
                                                    int i46 = 0;
                                                    while (true) {
                                                        long j2 = jArr3[i46];
                                                        Object[] objArr6 = objArr5;
                                                        long[] jArr4 = jArr3;
                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i47 = 8 - ((~(i46 - length)) >>> 31);
                                                            int i48 = 0;
                                                            while (i48 < i47) {
                                                                if ((j2 & 255) < 128) {
                                                                    i21 = i48;
                                                                    ec4 ec4Var3 = (ec4) objArr6[(i46 << 3) + i48];
                                                                    objArr2 = objArr6;
                                                                    int i49 = ec4Var3.b;
                                                                    i22 = i40;
                                                                    if (i40 <= i49 && i49 < i22 + i45) {
                                                                        ec4Var3.b = (i49 - i22) + i18;
                                                                    } else if (i22 + 1 <= i49 && i49 < i18) {
                                                                        ec4Var3.b = i49 - i45;
                                                                    }
                                                                } else {
                                                                    i21 = i48;
                                                                    i22 = i40;
                                                                    objArr2 = objArr6;
                                                                }
                                                                j2 >>= 8;
                                                                i48 = i21 + 1;
                                                                objArr6 = objArr2;
                                                                i40 = i22;
                                                            }
                                                            i20 = i40;
                                                            objArr = objArr6;
                                                            if (i47 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            i20 = i40;
                                                            objArr = objArr6;
                                                        }
                                                        if (i46 == length) {
                                                            break;
                                                        }
                                                        i46++;
                                                        jArr3 = jArr4;
                                                        objArr5 = objArr;
                                                        i40 = i20;
                                                    }
                                                }
                                            }
                                        } else {
                                            Object[] objArr7 = ir6Var.c;
                                            long[] jArr5 = ir6Var.a;
                                            int length2 = jArr5.length - 2;
                                            if (length2 >= 0) {
                                                int i50 = i41;
                                                int i51 = 0;
                                                while (true) {
                                                    long j3 = jArr5[i51];
                                                    i17 = i34;
                                                    arrayList = arrayList3;
                                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i52 = 8 - ((~(i51 - length2)) >>> 31);
                                                        int i53 = 0;
                                                        while (i53 < i52) {
                                                            if ((j3 & 255) < 128) {
                                                                j = j3;
                                                                ec4 ec4Var4 = (ec4) objArr7[(i51 << 3) + i53];
                                                                int i54 = ec4Var4.b;
                                                                jArr2 = jArr5;
                                                                if (i40 <= i54 && i54 < i40 + i50) {
                                                                    ec4Var4.b = (i54 - i40) + i18;
                                                                } else if (i18 <= i54 && i54 < i40) {
                                                                    ec4Var4.b = i54 + i50;
                                                                }
                                                            } else {
                                                                j = j3;
                                                                jArr2 = jArr5;
                                                            }
                                                            j3 = j >> 8;
                                                            i53++;
                                                            jArr5 = jArr2;
                                                        }
                                                        jArr = jArr5;
                                                        if (i52 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr = jArr5;
                                                    }
                                                    if (i51 == length2) {
                                                        break;
                                                    }
                                                    i51++;
                                                    i34 = i17;
                                                    arrayList3 = arrayList;
                                                    jArr5 = jArr;
                                                }
                                            }
                                        }
                                        i19 = i14;
                                    } else {
                                        kVar = kVar2;
                                        hashSet = hashSet2;
                                        i15 = size2;
                                        i16 = size3;
                                    }
                                    i17 = i34;
                                    arrayList = arrayList3;
                                    i19 = i14;
                                } else {
                                    kVar = kVar2;
                                    hashSet = hashSet2;
                                    i15 = size2;
                                    i16 = size3;
                                    i17 = i34;
                                    arrayList = arrayList3;
                                    i18 = i38;
                                    i19 = i14 + 1;
                                }
                                i37 = i39 + 1;
                                ec4 ec4Var5 = (ec4) ir6Var.b(vl5Var2.c);
                                int i55 = i18 + (ec4Var5 != null ? ec4Var5.c : vl5Var2.d);
                                i36 = i19;
                                linkedHashSet = linkedHashSet;
                                kVar2 = kVar;
                                hashSet2 = hashSet;
                                size2 = i15;
                                size3 = i16;
                                i34 = i17;
                                arrayList3 = arrayList;
                                i38 = i55;
                                m10Var3 = m10Var2;
                            } else {
                                i37 = i39;
                                m10Var3 = m10Var2;
                                i36 = i14;
                            }
                        }
                    } else {
                        m10Var2 = m10Var3;
                        ec4 ec4Var6 = (ec4) ir6Var.b(vl5Var.c);
                        int i56 = ec4Var6 != null ? ec4Var6.b : -1;
                        int i57 = vl5Var.c;
                        i14 = i36;
                        bl1Var.e(i56 + i34, vl5Var.d);
                        kVar2.a(i57, 0);
                        bl1Var.f = (i57 - bl1Var.a.F.g) + bl1Var.f;
                        dVar2.F.k(i57);
                        dVar2.D();
                        dVar2.F.l();
                        iw6.c(arrayList2, i57, dVar2.F.b[(i57 * 5) + 3] + i57);
                    }
                    i36 = i14 + 1;
                    m10Var3 = m10Var2;
                }
                m10Var = m10Var3;
                bl1Var.c();
                if (arrayList3.size() > 0) {
                    ln9 ln9Var3 = dVar2.F;
                    bl1Var.f = (ln9Var3.f3578h - bl1Var.a.F.g) + bl1Var.f;
                    ln9Var3.m();
                }
            } else {
                m10Var = m10Var3;
                i2 = 2;
                i3 = -1;
                th = null;
            }
        } else {
            m10Var = m10Var3;
            i2 = 2;
            i3 = -1;
            th = null;
        }
        int i58 = dVar2.j;
        while (true) {
            ln9 ln9Var4 = dVar2.F;
            if (ln9Var4.k > 0 || (i13 = ln9Var4.g) == ln9Var4.f3578h) {
                break;
            }
            d dVar3 = dVar2;
            dVar3.D();
            bl1Var.e(i58, dVar3.F.l());
            iw6.c(arrayList2, i13, dVar3.F.g);
            dVar2 = dVar3;
        }
        boolean z3 = dVar2.O;
        if (z3) {
            if (z) {
                lp3 lp3Var = dVar2.N;
                zg7 zg7Var2 = lp3Var.j;
                if (!zg7Var2.f0()) {
                    iw6.o("Cannot end node insertion, there are no pending operations that can be realized.");
                    throw th;
                }
                zg7 zg7Var3 = lp3Var.f3586i;
                if (zg7Var2.e0()) {
                    qh1.d("Cannot pop(), because the stack is empty.");
                    return;
                }
                yg7[] yg7VarArr = zg7Var2.f4736i;
                int i59 = zg7Var2.j - 1;
                zg7Var2.j = i59;
                yg7 yg7Var = yg7VarArr[i59];
                yg7Var.getClass();
                int i60 = yg7Var.a;
                int i61 = yg7Var.b;
                i4 = -2;
                zg7Var2.f4736i[zg7Var2.j] = th;
                zg7Var3.i0(yg7Var);
                int i62 = zg7Var2.n;
                int i63 = zg7Var3.n;
                int i64 = 0;
                while (i64 < i61) {
                    i63--;
                    int i65 = i62 - 1;
                    Object[] objArr8 = zg7Var3.m;
                    Object[] objArr9 = zg7Var2.m;
                    objArr8[i63] = objArr9[i65];
                    objArr9[i65] = th;
                    i64++;
                    i62 = i65;
                }
                int i66 = zg7Var2.l;
                int i67 = zg7Var3.l;
                int i68 = 0;
                while (i68 < i60) {
                    i67--;
                    int i69 = i66 - 1;
                    int[] iArr4 = zg7Var3.k;
                    int[] iArr5 = zg7Var2.k;
                    iArr4[i67] = iArr5[i69];
                    iArr5[i69] = 0;
                    i68++;
                    i66 = i69;
                }
                zg7Var2.n -= i61;
                zg7Var2.l -= i60;
                i33 = 1;
            } else {
                i4 = -2;
            }
            ln9 ln9Var5 = dVar2.F;
            int i70 = ln9Var5.k;
            if (i70 <= 0) {
                n39.J("Unbalanced begin/end empty");
                throw th;
            }
            ln9Var5.k = i70 - 1;
            on9 on9Var4 = dVar2.H;
            int i71 = on9Var4.u;
            on9Var4.i();
            if (dVar2.F.k > 0) {
                dVar = dVar2;
            } else {
                int i72 = (-2) - i71;
                dVar2.H.j();
                dVar2.H.e(true);
                ek ekVar = dVar2.M;
                boolean zE0 = dVar2.N.f3586i.e0();
                mn9 mn9Var = dVar2.G;
                if (zE0) {
                    bl1Var.b();
                    bl1Var.d(false);
                    m10 m10Var4 = bl1Var.d;
                    ln9 ln9Var6 = bl1Var.a.F;
                    if (ln9Var6.c > 0) {
                        int i73 = ln9Var6.f3579i;
                        i5 = i33;
                        int i74 = m10Var4.b;
                        if ((i74 > 0 ? ((int[]) m10Var4.c)[i74 - 1] : i4) != i73) {
                            if (!bl1Var.c && bl1Var.e) {
                                bl1Var.d(false);
                                bl1Var.b.f403i.h0(gg7.c);
                                bl1Var.c = true;
                            }
                            if (i73 > 0) {
                                ek ekVarA = ln9Var6.a(i73);
                                m10Var4.s(i73);
                                bl1Var.d(false);
                                zg7 zg7Var4 = bl1Var.b.f403i;
                                fg7 fg7Var = fg7.c;
                                int i75 = fg7Var.b;
                                zg7Var4.i0(fg7Var);
                                f94.L(zg7Var4, 0, ekVarA);
                                int i76 = zg7Var4.o;
                                int i77 = fg7Var.a;
                                if (i76 != zg7.b0(zg7Var4, i77) || zg7Var4.p != zg7.b0(zg7Var4, i75)) {
                                    int i78 = 1;
                                    StringBuilder sb3 = new StringBuilder();
                                    int i79 = 0;
                                    int i80 = 0;
                                    while (i79 < i77) {
                                        if ((zg7Var4.o & (i78 << i79)) != 0) {
                                            if (i80 > 0) {
                                                sb3.append(", ");
                                            }
                                            sb3.append(fg7Var.b(i79));
                                            i80++;
                                        }
                                        i79++;
                                        i78 = 1;
                                    }
                                    String string = sb3.toString();
                                    StringBuilder sb4 = new StringBuilder();
                                    int i81 = 0;
                                    for (int i82 = 0; i82 < i75; i82++) {
                                        if (((1 << i82) & zg7Var4.p) != 0) {
                                            if (i80 > 0) {
                                                sb4.append(", ");
                                            }
                                            sb4.append(fg7Var.c(i82));
                                            i81++;
                                        }
                                    }
                                    String string2 = sb4.toString();
                                    StringBuilder sb5 = new StringBuilder("Error while pushing ");
                                    sb5.append(fg7Var);
                                    sb5.append(". Not all arguments were provided. Missing ");
                                    sb5.append(i80);
                                    sb5.append(" int arguments (");
                                    yz0.l(i81, string, ") and ", " object arguments (", sb5);
                                    yz0.s(sb5, string2, ").");
                                    throw th;
                                }
                                bl1Var.c = true;
                            }
                        }
                        bl1Var.c();
                        zg7Var = bl1Var.b.f403i;
                        ig7Var = ig7.c;
                        i6 = ig7Var.b;
                        zg7Var.i0(ig7Var);
                        f94.L(zg7Var, 0, ekVar);
                        f94.L(zg7Var, 1, mn9Var);
                        i7 = zg7Var.o;
                        i8 = ig7Var.a;
                        if (i7 == zg7.b0(zg7Var, i8) || zg7Var.p != zg7.b0(zg7Var, i6)) {
                            sb = new StringBuilder();
                            i10 = 0;
                            for (i9 = 0; i9 < i8; i9++) {
                                if (((1 << i9) & zg7Var.o) == 0) {
                                    if (i10 > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ig7Var.b(i9));
                                    i10++;
                                }
                            }
                            String string3 = sb.toString();
                            sb2 = new StringBuilder();
                            i11 = 0;
                            i12 = 0;
                            while (i11 < i6) {
                                int i83 = i6;
                                if ((zg7Var.p & (1 << i11)) == 0) {
                                    if (i10 > 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(ig7Var.c(i11));
                                    i12++;
                                }
                                i11++;
                                i6 = i83;
                            }
                            String string4 = sb2.toString();
                            StringBuilder sb6 = new StringBuilder("Error while pushing ");
                            sb6.append(ig7Var);
                            sb6.append(". Not all arguments were provided. Missing ");
                            sb6.append(i10);
                            sb6.append(" int arguments (");
                            yz0.l(i12, string3, ") and ", " object arguments (", sb6);
                            yz0.s(sb6, string4, ").");
                            throw th;
                        }
                        dVar = this;
                    } else {
                        i5 = i33;
                    }
                    i72 = i72;
                    bl1Var.c();
                    zg7Var = bl1Var.b.f403i;
                    ig7Var = ig7.c;
                    i6 = ig7Var.b;
                    zg7Var.i0(ig7Var);
                    f94.L(zg7Var, 0, ekVar);
                    f94.L(zg7Var, 1, mn9Var);
                    i7 = zg7Var.o;
                    i8 = ig7Var.a;
                    if (i7 == zg7.b0(zg7Var, i8)) {
                    }
                    sb = new StringBuilder();
                    i10 = 0;
                    while (i9 < i8) {
                        if (((1 << i9) & zg7Var.o) == 0) {
                            if (i10 > 0) {
                                sb.append(", ");
                            }
                            sb.append(ig7Var.b(i9));
                            i10++;
                        }
                    }
                    String string5 = sb.toString();
                    sb2 = new StringBuilder();
                    i11 = 0;
                    i12 = 0;
                    while (i11 < i6) {
                        int i84 = i6;
                        if ((zg7Var.p & (1 << i11)) == 0) {
                            if (i10 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(ig7Var.c(i11));
                            i12++;
                        }
                        i11++;
                        i6 = i84;
                    }
                    String string6 = sb2.toString();
                    StringBuilder sb7 = new StringBuilder("Error while pushing ");
                    sb7.append(ig7Var);
                    sb7.append(". Not all arguments were provided. Missing ");
                    sb7.append(i10);
                    sb7.append(" int arguments (");
                    yz0.l(i12, string5, ") and ", " object arguments (", sb7);
                    yz0.s(sb7, string6, ").");
                    throw th;
                }
                i5 = i33;
                i72 = i72;
                lp3 lp3Var2 = dVar2.N;
                bl1Var.b();
                bl1Var.d(false);
                m10 m10Var5 = bl1Var.d;
                ln9 ln9Var7 = bl1Var.a.F;
                if (ln9Var7.c > 0) {
                    int i85 = ln9Var7.f3579i;
                    int i86 = m10Var5.b;
                    if ((i86 > 0 ? ((int[]) m10Var5.c)[i86 - 1] : i4) != i85) {
                        if (!bl1Var.c && bl1Var.e) {
                            bl1Var.d(false);
                            bl1Var.b.f403i.h0(gg7.c);
                            bl1Var.c = true;
                        }
                        if (i85 > 0) {
                            ek ekVarA2 = ln9Var7.a(i85);
                            m10Var5.s(i85);
                            bl1Var.d(false);
                            zg7 zg7Var5 = bl1Var.b.f403i;
                            fg7 fg7Var2 = fg7.c;
                            int i87 = fg7Var2.b;
                            zg7Var5.i0(fg7Var2);
                            f94.L(zg7Var5, 0, ekVarA2);
                            int i88 = zg7Var5.o;
                            int i89 = fg7Var2.a;
                            if (i88 != zg7.b0(zg7Var5, i89) || zg7Var5.p != zg7.b0(zg7Var5, i87)) {
                                int i90 = 1;
                                StringBuilder sb8 = new StringBuilder();
                                int i91 = 0;
                                int i92 = 0;
                                while (i91 < i89) {
                                    if ((zg7Var5.o & (i90 << i91)) != 0) {
                                        if (i92 > 0) {
                                            sb8.append(", ");
                                        }
                                        sb8.append(fg7Var2.b(i91));
                                        i92++;
                                    }
                                    i91++;
                                    i90 = 1;
                                }
                                String string7 = sb8.toString();
                                StringBuilder sb9 = new StringBuilder();
                                int i93 = 0;
                                for (int i94 = 0; i94 < i87; i94++) {
                                    if (((1 << i94) & zg7Var5.p) != 0) {
                                        if (i92 > 0) {
                                            sb9.append(", ");
                                        }
                                        sb9.append(fg7Var2.c(i94));
                                        i93++;
                                    }
                                }
                                String string8 = sb9.toString();
                                StringBuilder sb10 = new StringBuilder("Error while pushing ");
                                sb10.append(fg7Var2);
                                sb10.append(". Not all arguments were provided. Missing ");
                                sb10.append(i92);
                                sb10.append(" int arguments (");
                                yz0.l(i93, string7, ") and ", " object arguments (", sb10);
                                yz0.s(sb10, string8, ").");
                                throw th;
                            }
                            bl1Var.c = true;
                        }
                    }
                }
                bl1Var.c();
                zg7 zg7Var6 = bl1Var.b.f403i;
                jg7 jg7Var = jg7.c;
                int i95 = jg7Var.b;
                zg7Var6.i0(jg7Var);
                f94.L(zg7Var6, 0, ekVar);
                f94.L(zg7Var6, 1, mn9Var);
                f94.L(zg7Var6, i2, lp3Var2);
                int i96 = zg7Var6.o;
                int i97 = jg7Var.a;
                if (i96 != zg7.b0(zg7Var6, i97) || zg7Var6.p != zg7.b0(zg7Var6, i95)) {
                    StringBuilder sb11 = new StringBuilder();
                    int i98 = 0;
                    for (int i99 = 0; i99 < i97; i99++) {
                        if (((1 << i99) & zg7Var6.o) != 0) {
                            if (i98 > 0) {
                                sb11.append(", ");
                            }
                            sb11.append(jg7Var.b(i99));
                            i98++;
                        }
                    }
                    String string9 = sb11.toString();
                    StringBuilder sb12 = new StringBuilder();
                    int i100 = 0;
                    int i101 = 0;
                    while (i100 < i95) {
                        int i102 = i95;
                        if ((zg7Var6.p & (1 << i100)) != 0) {
                            if (i98 > 0) {
                                sb12.append(", ");
                            }
                            sb12.append(jg7Var.c(i100));
                            i101++;
                        }
                        i100++;
                        i95 = i102;
                    }
                    String string10 = sb12.toString();
                    StringBuilder sb13 = new StringBuilder("Error while pushing ");
                    sb13.append(jg7Var);
                    sb13.append(". Not all arguments were provided. Missing ");
                    sb13.append(i98);
                    sb13.append(" int arguments (");
                    yz0.l(i101, string9, ") and ", " object arguments (", sb13);
                    yz0.s(sb13, string10, ").");
                    throw th;
                }
                dVar = this;
                dVar.N = new lp3();
                dVar.O = false;
                if (dVar.c.b == 0) {
                    i33 = i5;
                } else {
                    int i103 = i72;
                    dVar.T(i103, 0);
                    i33 = i5;
                    dVar.U(i103, i33);
                }
            }
        } else {
            dVar = dVar2;
            z3 = z3;
            if (z) {
                bl1Var.a();
            }
            ln9 ln9Var8 = dVar.F;
            int i104 = ln9Var8.m - ln9Var8.l;
            if (i104 <= 0) {
                i33 = i33;
            } else if (i104 > 0) {
                bl1Var.d(false);
                m10 m10Var6 = bl1Var.d;
                ln9 ln9Var9 = bl1Var.a.F;
                if (ln9Var9.c > 0) {
                    int i105 = ln9Var9.f3579i;
                    int i106 = m10Var6.b;
                    if ((i106 > 0 ? ((int[]) m10Var6.c)[i106 - 1] : -2) != i105) {
                        if (!bl1Var.c && bl1Var.e) {
                            bl1Var.d(false);
                            bl1Var.b.f403i.h0(gg7.c);
                            bl1Var.c = true;
                        }
                        if (i105 > 0) {
                            ek ekVarA3 = ln9Var9.a(i105);
                            m10Var6.s(i105);
                            bl1Var.d(false);
                            zg7 zg7Var7 = bl1Var.b.f403i;
                            fg7 fg7Var3 = fg7.c;
                            int i107 = fg7Var3.b;
                            zg7Var7.i0(fg7Var3);
                            f94.L(zg7Var7, 0, ekVarA3);
                            int i108 = zg7Var7.o;
                            int i109 = fg7Var3.a;
                            if (i108 != zg7.b0(zg7Var7, i109) || zg7Var7.p != zg7.b0(zg7Var7, i107)) {
                                int i110 = 1;
                                StringBuilder sb14 = new StringBuilder();
                                int i111 = 0;
                                int i112 = 0;
                                while (i111 < i109) {
                                    if ((zg7Var7.o & (i110 << i111)) != 0) {
                                        if (i112 > 0) {
                                            sb14.append(", ");
                                        }
                                        sb14.append(fg7Var3.b(i111));
                                        i112++;
                                    }
                                    i111++;
                                    i110 = 1;
                                }
                                String string11 = sb14.toString();
                                StringBuilder sb15 = new StringBuilder();
                                int i113 = 0;
                                for (int i114 = 0; i114 < i107; i114++) {
                                    if (((1 << i114) & zg7Var7.p) != 0) {
                                        if (i112 > 0) {
                                            sb15.append(", ");
                                        }
                                        sb15.append(fg7Var3.c(i114));
                                        i113++;
                                    }
                                }
                                String string12 = sb15.toString();
                                StringBuilder sb16 = new StringBuilder("Error while pushing ");
                                sb16.append(fg7Var3);
                                sb16.append(". Not all arguments were provided. Missing ");
                                sb16.append(i112);
                                sb16.append(" int arguments (");
                                yz0.l(i113, string11, ") and ", " object arguments (", sb16);
                                yz0.s(sb16, string12, ").");
                                throw th;
                            }
                            bl1Var.c = true;
                        }
                    }
                }
                zg7 zg7Var8 = bl1Var.b.f403i;
                ug7 ug7Var = ug7.c;
                int i115 = ug7Var.b;
                zg7Var8.i0(ug7Var);
                f94.K(zg7Var8, 0, i104);
                int i116 = zg7Var8.o;
                int i117 = ug7Var.a;
                if (i116 != zg7.b0(zg7Var8, i117) || zg7Var8.p != zg7.b0(zg7Var8, i115)) {
                    StringBuilder sb17 = new StringBuilder();
                    int i118 = 0;
                    for (int i119 = 0; i119 < i117; i119++) {
                        if (((1 << i119) & zg7Var8.o) != 0) {
                            if (i118 > 0) {
                                sb17.append(", ");
                            }
                            sb17.append(ug7Var.b(i119));
                            i118++;
                        }
                    }
                    String string13 = sb17.toString();
                    StringBuilder sb18 = new StringBuilder();
                    int i120 = 0;
                    int i121 = 0;
                    while (i120 < i115) {
                        int i122 = i115;
                        if ((zg7Var8.p & (1 << i120)) != 0) {
                            if (i118 > 0) {
                                sb18.append(", ");
                            }
                            sb18.append(ug7Var.c(i120));
                            i121++;
                        }
                        i120++;
                        i115 = i122;
                    }
                    String string14 = sb18.toString();
                    StringBuilder sb19 = new StringBuilder("Error while pushing ");
                    sb19.append(ug7Var);
                    sb19.append(". Not all arguments were provided. Missing ");
                    sb19.append(i118);
                    sb19.append(" int arguments (");
                    yz0.l(i121, string13, ") and ", " object arguments (", sb19);
                    yz0.s(sb19, string14, ").");
                    throw th;
                }
            } else {
                i33 = i33;
                bl1Var.getClass();
            }
            int i123 = bl1Var.a.F.f3579i;
            m10 m10Var7 = bl1Var.d;
            int i124 = m10Var7.b;
            if ((i124 > 0 ? ((int[]) m10Var7.c)[i124 - 1] : i3) > i123) {
                iw6.o("Missed recording an endGroup");
                throw th;
            }
            if ((i124 > 0 ? ((int[]) m10Var7.c)[i124 - 1] : i3) == i123) {
                bl1Var.d(false);
                m10Var7.r();
                bl1Var.b.f403i.h0(dg7.c);
            }
            int i125 = dVar.F.f3579i;
            i33 = i33;
            if (i33 != dVar.X(i125)) {
                dVar.U(i125, i33);
            }
            if (z) {
                i33 = 1;
            }
            dVar.F.d();
            bl1Var.c();
        }
        ArrayList arrayList5 = dVar.f117h.a;
        k kVar3 = (k) arrayList5.remove(arrayList5.size() - 1);
        if (kVar3 != null && !z3) {
            kVar3.c++;
        }
        dVar.f118i = kVar3;
        dVar.j = m10Var.r() + i33;
        dVar.l = m10Var.r();
        dVar.k = m10Var.r() + i33;
    }

    public final void q() {
        p(false);
        to8 to8VarV = v();
        if (to8VarV != null) {
            int i2 = to8VarV.a;
            if ((i2 & 1) != 0) {
                to8VarV.a = i2 | 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:79:0x016a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final to8 r() {
        final to8 to8Var;
        Throwable th;
        to8 to8Var2;
        ek ekVarA;
        Object obj;
        yr yrVar = this.D;
        if (yrVar.a.isEmpty()) {
            to8Var = null;
        } else {
            ArrayList arrayList = yrVar.a;
            to8Var = (to8) arrayList.remove(arrayList.size() - 1);
        }
        if (to8Var != null) {
            to8Var.a &= -9;
        }
        if (to8Var != null) {
            final int i2 = this.A;
            final qr6 qr6Var = to8Var.f;
            if (qr6Var == null || (to8Var.a & 16) != 0) {
                th = null;
                obj = th;
                break;
            }
            Object[] objArr = qr6Var.b;
            int[] iArr = qr6Var.c;
            long[] jArr = qr6Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                loop0: while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        int i5 = 0;
                        th = null;
                        while (true) {
                            if (i5 < i4) {
                                if ((j & 255) < 128) {
                                    int i6 = (i3 << 3) + i5;
                                    Object obj2 = objArr[i6];
                                    if (iArr[i6] != i2) {
                                        obj = new Function1<xl1, Unit>() { // from class: androidx.compose.runtime.RecomposeScopeImpl$end$1$2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            public final void invoke(@NotNull xl1 xl1Var) {
                                                int i7;
                                                xl1 xl1Var2 = xl1Var;
                                                to8 to8Var3 = to8Var;
                                                if (to8Var3.e != i2 || !Intrinsics.b(qr6Var, to8Var3.f) || !(xl1Var2 instanceof am1)) {
                                                    return;
                                                }
                                                qr6 qr6Var2 = qr6Var;
                                                int i8 = i2;
                                                to8 to8Var4 = to8Var;
                                                long[] jArr2 = qr6Var2.a;
                                                int length2 = jArr2.length - 2;
                                                if (length2 < 0) {
                                                    return;
                                                }
                                                int i9 = 0;
                                                while (true) {
                                                    long j2 = jArr2[i9];
                                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i10 = 8;
                                                        int i11 = 8 - ((~(i9 - length2)) >>> 31);
                                                        int i12 = 0;
                                                        while (i12 < i11) {
                                                            if ((255 & j2) < 128) {
                                                                int i13 = (i9 << 3) + i12;
                                                                Object obj3 = qr6Var2.b[i13];
                                                                boolean z = qr6Var2.c[i13] != i8;
                                                                if (z) {
                                                                    am1 am1Var = (am1) xl1Var2;
                                                                    i7 = i10;
                                                                    si5 si5Var = am1Var.g;
                                                                    si5Var.B(obj3, to8Var4);
                                                                    if (obj3 instanceof h) {
                                                                        h hVar = (h) obj3;
                                                                        if (!((sr6) si5Var.b).b(hVar)) {
                                                                            am1Var.j.C(hVar);
                                                                        }
                                                                        sr6 sr6Var = to8Var4.g;
                                                                        if (sr6Var != null) {
                                                                            sr6Var.g(obj3);
                                                                        }
                                                                    }
                                                                } else {
                                                                    i7 = i10;
                                                                }
                                                                if (z) {
                                                                    qr6Var2.e(i13);
                                                                }
                                                            } else {
                                                                i7 = i10;
                                                            }
                                                            j2 >>= i7;
                                                            i12++;
                                                            xl1Var2 = xl1Var;
                                                            i10 = i7;
                                                        }
                                                        if (i11 != i10) {
                                                            return;
                                                        }
                                                    }
                                                    if (i9 == length2) {
                                                        return;
                                                    }
                                                    i9++;
                                                    xl1Var2 = xl1Var;
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                                invoke((xl1) obj3);
                                                return Unit.a;
                                            }
                                        };
                                        break loop0;
                                    }
                                }
                                j >>= 8;
                                i5++;
                            } else if (i4 == 8) {
                            }
                        }
                    } else {
                        th = null;
                    }
                    if (i3 != length) {
                        i3++;
                    }
                }
            } else {
                th = null;
            }
            obj = th;
            break;
            if (obj != null) {
                zg7 zg7Var = this.L.b.f403i;
                cg7 cg7Var = cg7.c;
                int i7 = cg7Var.b;
                zg7Var.i0(cg7Var);
                f94.L(zg7Var, 0, obj);
                f94.L(zg7Var, 1, this.g);
                int i8 = zg7Var.o;
                int i9 = cg7Var.a;
                if (i8 != zg7.b0(zg7Var, i9) || zg7Var.p != zg7.b0(zg7Var, i7)) {
                    StringBuilder sb = new StringBuilder();
                    int i10 = 0;
                    for (int i11 = 0; i11 < i9; i11++) {
                        if (((1 << i11) & zg7Var.o) != 0) {
                            if (i10 > 0) {
                                sb.append(", ");
                            }
                            sb.append(cg7Var.b(i11));
                            i10++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    int i12 = 0;
                    for (int i13 = 0; i13 < i7; i13++) {
                        if (((1 << i13) & zg7Var.p) != 0) {
                            if (i10 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(cg7Var.c(i13));
                            i12++;
                        }
                    }
                    String string2 = sb2.toString();
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(cg7Var);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i10);
                    sb3.append(" int arguments (");
                    yz0.l(i12, string, ") and ", " object arguments (", sb3);
                    yz0.s(sb3, string2, ").");
                    throw th;
                }
            }
        } else {
            th = null;
        }
        if (to8Var != null) {
            int i14 = to8Var.a;
            if ((i14 & 16) == 0 && ((i14 & 1) != 0 || this.p)) {
                if (to8Var.c == null) {
                    if (this.O) {
                        on9 on9Var = this.H;
                        ekVarA = on9Var.b(on9Var.u);
                    } else {
                        ln9 ln9Var = this.F;
                        ekVarA = ln9Var.a(ln9Var.f3579i);
                    }
                    to8Var.c = ekVarA;
                }
                to8Var.a &= -5;
                to8Var2 = to8Var;
            } else {
                to8Var2 = th;
            }
        } else {
            to8Var2 = th;
        }
        p(false);
        return to8Var2;
    }

    public final void s() {
        p(false);
        this.b.b();
        p(false);
        bl1 bl1Var = this.L;
        if (bl1Var.c) {
            bl1Var.d(false);
            bl1Var.d(false);
            bl1Var.b.f403i.h0(dg7.c);
            bl1Var.c = false;
        }
        bl1Var.b();
        if (bl1Var.d.b != 0) {
            iw6.o("Missed recording an endGroup()");
            throw null;
        }
        if (!this.f117h.a.isEmpty()) {
            iw6.o("Start/end imbalance");
            throw null;
        }
        h();
        this.F.c();
        this.v = this.w.r() != 0;
    }

    public final void t(boolean z, k kVar) {
        this.f117h.a.add(this.f118i);
        this.f118i = kVar;
        int i2 = this.k;
        m10 m10Var = this.m;
        m10Var.s(i2);
        m10Var.s(this.l);
        m10Var.s(this.j);
        if (z) {
            this.j = 0;
        }
        this.k = 0;
        this.l = 0;
    }

    public final void u() {
        mn9 mn9Var = new mn9();
        if (this.B) {
            mn9Var.c();
        }
        if (this.b.c()) {
            mn9Var.j = new ir6();
        }
        this.G = mn9Var;
        on9 on9VarF = mn9Var.f();
        on9VarF.e(true);
        this.H = on9VarF;
    }

    public final to8 v() {
        if (this.z != 0) {
            return null;
        }
        yr yrVar = this.D;
        if (yrVar.a.isEmpty()) {
            return null;
        }
        return (to8) yz0.e(1, yrVar.a);
    }

    public final boolean w() {
        if (!x() || this.v) {
            return true;
        }
        to8 to8VarV = v();
        return (to8VarV == null || (to8VarV.a & 4) == 0) ? false : true;
    }

    public final boolean x() {
        to8 to8VarV;
        return (this.O || this.x || this.v || (to8VarV = v()) == null || (to8VarV.a & 8) != 0) ? false : true;
    }

    public final void y(ArrayList arrayList) {
        c41 c41Var = this.f;
        bl1 bl1Var = this.L;
        c41 c41Var2 = bl1Var.b;
        try {
            bl1Var.b = c41Var;
            c41Var.f403i.h0(pg7.c);
            if (arrayList.size() <= 0) {
                bl1Var.b.f403i.h0(eg7.c);
                bl1Var.f = 0;
                bl1Var.b = c41Var2;
            } else {
                Pair pair = (Pair) arrayList.get(0);
                co6 co6Var = (co6) pair.component1();
                co6Var.getClass();
                throw null;
            }
        } catch (Throwable th) {
            bl1Var.b = c41Var2;
            throw th;
        }
    }

    public final Object z() {
        if (!this.O) {
            Object objH = this.F.h();
            if (!this.x || (objH instanceof el1)) {
                return objH;
            }
        } else if (this.q) {
            iw6.o("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return zk1.a;
    }
}
