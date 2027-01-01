package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import io.bidmachine.media3.exoplayer.source.BehindLiveWindowException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class y61 implements w49, pb9, kw5, ow5 {
    public final int a;
    public final int[] b;
    public final b[] c;
    public final boolean[] d;
    public final a72 e;
    public final e02 f;
    public final u13 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mf9 f4613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mna f4614i = new mna("ChunkSampleStream", 3);
    public final eg0 j = new eg0();
    public final ArrayList k;
    public final List l;
    public final u49 m;
    public final u49[] n;
    public final pz o;
    public s61 p;
    public b q;
    public e02 r;
    public long s;
    public long t;
    public int u;
    public ye0 v;
    public boolean w;
    public boolean x;
    public boolean y;

    public y61(int i2, int[] iArr, b[] bVarArr, a72 a72Var, e02 e02Var, e52 e52Var, long j, b23 b23Var, u13 u13Var, mf9 mf9Var, u13 u13Var2, boolean z) {
        this.a = i2;
        this.b = iArr;
        this.c = bVarArr;
        this.e = a72Var;
        this.f = e02Var;
        this.g = u13Var2;
        this.f4613h = mf9Var;
        this.w = z;
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.l = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.n = new u49[length];
        this.d = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        u49[] u49VarArr = new u49[i3];
        b23Var.getClass();
        u49 u49Var = new u49(e52Var, b23Var, u13Var);
        this.m = u49Var;
        int i4 = 0;
        iArr2[0] = i2;
        u49VarArr[0] = u49Var;
        while (i4 < length) {
            u49 u49Var2 = new u49(e52Var, null, null);
            this.n[i4] = u49Var2;
            int i5 = i4 + 1;
            u49VarArr[i5] = u49Var2;
            iArr2[i5] = this.b[i4];
            i4 = i5;
        }
        this.o = new pz(iArr2, u49VarArr);
        this.s = j;
        this.t = j;
    }

    @Override // defpackage.w49
    public final int a(j72 j72Var, j42 j42Var, int i2) {
        if (k()) {
            return -3;
        }
        ye0 ye0Var = this.v;
        u49 u49Var = this.m;
        if (ye0Var != null && ye0Var.c(0) <= u49Var.p()) {
            return -3;
        }
        n();
        return u49Var.y(j72Var, j42Var, i2, this.y);
    }

    public final ye0 e(int i2) {
        ArrayList arrayList = this.k;
        ye0 ye0Var = (ye0) arrayList.get(i2);
        jya.T(arrayList, i2, arrayList.size());
        this.u = Math.max(this.u, arrayList.size());
        int i3 = 0;
        this.m.k(ye0Var.c(0));
        while (true) {
            u49[] u49VarArr = this.n;
            if (i3 >= u49VarArr.length) {
                return ye0Var;
            }
            u49 u49Var = u49VarArr[i3];
            i3++;
            u49Var.k(ye0Var.c(i3));
        }
    }

    public final ye0 f() {
        return (ye0) yz0.e(1, this.k);
    }

    @Override // defpackage.pb9
    public final long getBufferedPositionUs() {
        if (this.y) {
            return Long.MIN_VALUE;
        }
        if (k()) {
            return this.s;
        }
        long jMax = this.t;
        ye0 ye0VarF = f();
        if (!ye0VarF.b()) {
            ArrayList arrayList = this.k;
            ye0VarF = arrayList.size() > 1 ? (ye0) yz0.e(2, arrayList) : null;
        }
        if (ye0VarF != null) {
            jMax = Math.max(jMax, ye0VarF.f4096h);
        }
        return Math.max(jMax, this.m.n());
    }

    @Override // defpackage.pb9
    public final long getNextLoadPositionUs() {
        if (k()) {
            return this.s;
        }
        if (this.y) {
            return Long.MIN_VALUE;
        }
        return f().f4096h;
    }

    @Override // defpackage.kw5
    public final void h(nw5 nw5Var, long j, long j2, boolean z) {
        s61 s61Var = (s61) nw5Var;
        this.p = null;
        this.v = null;
        long j3 = s61Var.a;
        fw9 fw9Var = s61Var.f4097i;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        this.f4613h.getClass();
        this.g.c(ew5Var, s61Var.c, this.a, s61Var.d, s61Var.e, s61Var.f, s61Var.g, s61Var.f4096h);
        if (z) {
            return;
        }
        if (k()) {
            this.m.z(false);
            for (u49 u49Var : this.n) {
                u49Var.z(false);
            }
        } else if (s61Var instanceof ye0) {
            ArrayList arrayList = this.k;
            e(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.s = this.t;
            }
        }
        this.f.h(this);
    }

    /* JADX WARN: Code duplicated, block: B:180:0x0401  */
    /* JADX WARN: Code duplicated, block: B:183:0x0411  */
    /* JADX WARN: Code duplicated, block: B:185:0x0419 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x041d  */
    /* JADX WARN: Code duplicated, block: B:189:0x0425  */
    /* JADX WARN: Code duplicated, block: B:191:0x042a  */
    /* JADX WARN: Code duplicated, block: B:193:0x0432  */
    /* JADX WARN: Code duplicated, block: B:195:0x043c A[LOOP:0: B:194:0x043a->B:195:0x043c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:198:0x0449  */
    /* JADX WARN: Code duplicated, block: B:203:0x046e A[LOOP:1: B:201:0x046b->B:203:0x046e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:205:0x0482  */
    /* JADX WARN: Code duplicated, block: B:207:0x0486  */
    /* JADX WARN: Code duplicated, block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:193:0x0432, please report this as an issue */
    @Override // defpackage.pb9
    public final boolean i(zw5 zw5Var) {
        long j;
        List list;
        eg0 eg0Var;
        long j2;
        boolean z;
        long j3;
        List list2;
        kb6 kb6Var;
        y62[] y62VarArr;
        long jMax;
        mna mnaVar;
        eg0 eg0Var2;
        long j4;
        boolean z2;
        long j5;
        long jI;
        Object ep1Var;
        long jI2;
        boolean z3;
        boolean z4;
        s61 s61Var;
        boolean z5;
        pz pzVar;
        ye0 ye0Var;
        u49[] u49VarArr;
        int[] iArr;
        int i2;
        long j6;
        long j7;
        int i3;
        if (this.y) {
            return false;
        }
        mna mnaVar2 = this.f4614i;
        if (mnaVar2.A() || mnaVar2.w()) {
            return false;
        }
        boolean zK = k();
        if (zK) {
            list = Collections.EMPTY_LIST;
            j = this.s;
        } else {
            j = f().f4096h;
            list = this.l;
        }
        List list3 = list;
        a72 a72Var = this.e;
        BehindLiveWindowException behindLiveWindowException = a72Var.m;
        eg0 eg0Var3 = this.j;
        if (behindLiveWindowException == null) {
            eg0Var = eg0Var3;
            long j8 = zw5Var.a;
            j2 = -9223372036854775807L;
            long j9 = j - j8;
            long jO = jya.O(a72Var.k.a(a72Var.l).b) + jya.O(a72Var.k.a) + j;
            qx7 qx7Var = a72Var.f36h;
            if (qx7Var != null) {
                rx7 rx7Var = qx7Var.e;
                a02 a02Var = rx7Var.f;
                gz6 gz6Var = rx7Var.b;
                z = zK;
                if (!a02Var.d) {
                    j3 = j8;
                    z3 = false;
                } else if (rx7Var.f4082h) {
                    j3 = j8;
                    z3 = true;
                } else {
                    j3 = j8;
                    Map.Entry entryCeilingEntry = rx7Var.e.ceilingEntry(Long.valueOf(a02Var.f12h));
                    if (entryCeilingEntry == null || ((Long) entryCeilingEntry.getValue()).longValue() >= jO) {
                        z3 = false;
                    } else {
                        long jLongValue = ((Long) entryCeilingEntry.getKey()).longValue();
                        j02 j02Var = (j02) gz6Var.b;
                        long j10 = j02Var.N;
                        if (j10 == C.TIME_UNSET || j10 < jLongValue) {
                            j02Var.N = jLongValue;
                        }
                        z3 = true;
                    }
                    if (z3 && rx7Var.g) {
                        rx7Var.f4082h = true;
                        rx7Var.g = false;
                        j02 j02Var2 = (j02) gz6Var.b;
                        j02Var2.D.removeCallbacks(j02Var2.w);
                        j02Var2.z();
                    }
                }
                if (z3) {
                }
                z4 = eg0Var2.a;
                s61Var = (s61) eg0Var2.b;
                eg0Var2.b = null;
                eg0Var2.a = false;
                if (z4) {
                    this.s = j4;
                    this.y = true;
                    return true;
                }
                if (s61Var == null) {
                    return false;
                }
                this.p = s61Var;
                z5 = s61Var instanceof ye0;
                pzVar = this.o;
                if (z5) {
                    ye0Var = (ye0) s61Var;
                    if (z) {
                        j6 = ye0Var.g;
                        j7 = this.s;
                        if (j6 < j7) {
                            this.m.t = j7;
                            for (u49 u49Var : this.n) {
                                u49Var.t = this.s;
                            }
                            if (this.w) {
                                b bVar = ye0Var.d;
                                this.x = !rk6.a(bVar.n, bVar.k);
                            }
                        }
                        this.w = false;
                        this.s = C.TIME_UNSET;
                    }
                    ye0Var.m = pzVar;
                    u49VarArr = (u49[]) pzVar.b;
                    iArr = new int[u49VarArr.length];
                    for (i2 = 0; i2 < u49VarArr.length; i2++) {
                        u49 u49Var2 = u49VarArr[i2];
                        iArr[i2] = u49Var2.q + u49Var2.p;
                    }
                    ye0Var.n = iArr;
                    this.k.add(ye0Var);
                } else if (s61Var instanceof sx4) {
                    ((sx4) s61Var).k = pzVar;
                }
                mnaVar.Q(s61Var, this, this.f4613h.f(s61Var.c));
                return true;
            }
            z = zK;
            j3 = j8;
            long jO2 = jya.O(jya.z(a72Var.f));
            a02 a02Var2 = a72Var.k;
            long j11 = a02Var2.a;
            long jO3 = j11 == C.TIME_UNSET ? -9223372036854775807L : jO2 - jya.O(j11 + a02Var2.a(a72Var.l).b);
            if (list3.isEmpty()) {
                list2 = list3;
                kb6Var = null;
            } else {
                list2 = list3;
                kb6Var = (kb6) v10.c(1, list2);
            }
            int length = a72Var.j.length();
            lb6[] lb6VarArr = new lb6[length];
            long j12 = jO3;
            int i4 = 0;
            while (true) {
                y62VarArr = a72Var.f37i;
                if (i4 >= length) {
                    break;
                }
                y62 y62Var = y62VarArr[i4];
                k02 k02Var = (k02) y62Var.g;
                h36 h36Var = lb6.l9;
                if (k02Var == null) {
                    lb6VarArr[i4] = h36Var;
                    j9 = j9;
                } else {
                    long jC = y62Var.c(jO2);
                    long jD = y62Var.d(jO2);
                    if (kb6Var != null) {
                        jI2 = kb6Var.a();
                    } else {
                        k02 k02Var2 = (k02) y62Var.g;
                        bxb.n(k02Var2);
                        jI2 = jya.i(k02Var2.k(j, y62Var.b) + y62Var.c, jC, jD);
                    }
                    long j13 = jI2;
                    if (j13 < jC) {
                        lb6VarArr[i4] = h36Var;
                    } else {
                        lb6VarArr[i4] = new z62(a72Var.b(i4), j13, jD);
                    }
                }
                i4++;
                j9 = j9;
            }
            long j14 = j9;
            long j15 = 0;
            if (!a72Var.k.d || y62VarArr[0].e() == 0) {
                jMax = -9223372036854775807L;
            } else {
                long jF = y62VarArr[0].f(y62VarArr[0].d(jO2));
                a02 a02Var3 = a72Var.k;
                long j16 = a02Var3.a;
                long jMin = Math.min(j16 == C.TIME_UNSET ? -9223372036854775807L : jO2 - jya.O(j16 + a02Var3.a(a72Var.l).b), jF) - j3;
                j15 = 0;
                jMax = Math.max(0L, jMin);
            }
            mnaVar = mnaVar2;
            eg0Var2 = eg0Var;
            long j17 = j15;
            long j18 = j3;
            j4 = -9223372036854775807L;
            a72Var.j.h(j18, j14, jMax, list2, lb6VarArr);
            int selectedIndex = a72Var.j.getSelectedIndex();
            SystemClock.elapsedRealtime();
            y62 y62VarB = a72Var.b(selectedIndex);
            long j19 = y62VarB.b;
            long j20 = y62VarB.c;
            k02 k02Var3 = (k02) y62VarB.g;
            nh0 nh0Var = (nh0) y62VarB.f;
            nu0 nu0Var = (nu0) y62VarB.d;
            ku8 ku8Var = (ku8) y62VarB.e;
            if (nu0Var != null) {
                hg8 hg8Var = nu0Var.f3758i == null ? ku8Var.g : null;
                hg8 hg8VarD = k02Var3 == null ? ku8Var.d() : null;
                if (hg8Var != null || hg8VarD != null) {
                    b22 b22Var = a72Var.e;
                    b selectedFormat = a72Var.j.getSelectedFormat();
                    int selectionReason = a72Var.j.getSelectionReason();
                    Object selectionData = a72Var.j.getSelectionData();
                    if (hg8Var != null) {
                        hg8 hg8VarA = hg8Var.a(hg8VarD, nh0Var.a);
                        if (hg8VarA != null) {
                            hg8Var = hg8VarA;
                        }
                    } else {
                        hg8VarD.getClass();
                        hg8Var = hg8VarD;
                    }
                    eg0Var2.b = new sx4(b22Var, gf8.g(ku8Var, nh0Var.a, hg8Var, 0, ImmutableMap.of()), selectedFormat, selectionReason, selectionData, (nu0) y62VarB.d);
                }
                z4 = eg0Var2.a;
                s61Var = (s61) eg0Var2.b;
                eg0Var2.b = null;
                eg0Var2.a = false;
                if (z4) {
                    this.s = j4;
                    this.y = true;
                    return true;
                }
                if (s61Var == null) {
                    return false;
                }
                this.p = s61Var;
                z5 = s61Var instanceof ye0;
                pzVar = this.o;
                if (z5) {
                    ye0Var = (ye0) s61Var;
                    if (z) {
                        j6 = ye0Var.g;
                        j7 = this.s;
                        if (j6 < j7) {
                            this.m.t = j7;
                            while (i3 < r5) {
                                u49Var.t = this.s;
                            }
                            if (this.w) {
                                b bVar2 = ye0Var.d;
                                this.x = !rk6.a(bVar2.n, bVar2.k);
                            }
                        }
                        this.w = false;
                        this.s = C.TIME_UNSET;
                    }
                    ye0Var.m = pzVar;
                    u49VarArr = (u49[]) pzVar.b;
                    iArr = new int[u49VarArr.length];
                    while (i2 < u49VarArr.length) {
                        u49 u49Var3 = u49VarArr[i2];
                        iArr[i2] = u49Var3.q + u49Var3.p;
                    }
                    ye0Var.n = iArr;
                    this.k.add(ye0Var);
                } else if (s61Var instanceof sx4) {
                    ((sx4) s61Var).k = pzVar;
                }
                mnaVar.Q(s61Var, this, this.f4613h.f(s61Var.c));
                return true;
            }
            list2 = list2;
            a02 a02Var4 = a72Var.k;
            boolean z6 = a02Var4.d && a72Var.l == a02Var4.m.size() + (-1);
            boolean z7 = (z6 && j19 == C.TIME_UNSET) ? false : true;
            if (y62VarB.e() == j17) {
                eg0Var2.a = z7;
            } else {
                boolean z8 = z7;
                long jC2 = y62VarB.c(jO2);
                long jD2 = y62VarB.d(jO2);
                if (z6) {
                    long jF2 = y62VarB.f(jD2);
                    z2 = z8 & ((jF2 - y62VarB.g(jD2)) + jF2 >= j19);
                } else {
                    z2 = z8;
                }
                if (kb6Var != null) {
                    jI = kb6Var.a();
                    j5 = jD2;
                } else {
                    bxb.n(k02Var3);
                    j5 = jD2;
                    jI = jya.i(k02Var3.k(j, j19) + j20, jC2, j5);
                }
                long j21 = jI;
                if (j21 < jC2) {
                    a72Var.m = new BehindLiveWindowException();
                } else if (j21 <= j5) {
                    long j22 = j;
                    if (a72Var.n && j21 >= j5) {
                        eg0Var2.a = z2;
                    } else if (!z2 || y62VarB.g(j21) < j19) {
                        int iMin = (int) Math.min(a72Var.g, (j5 - j21) + 1);
                        if (j19 != C.TIME_UNSET) {
                            while (iMin > 1 && y62VarB.g((((long) iMin) + j21) - 1) >= j19) {
                                iMin--;
                            }
                        }
                        long j23 = list2.isEmpty() ? j22 : -9223372036854775807L;
                        b22 b22Var2 = a72Var.e;
                        int i5 = a72Var.d;
                        b selectedFormat2 = a72Var.j.getSelectedFormat();
                        int selectionReason2 = a72Var.j.getSelectionReason();
                        Object selectionData2 = a72Var.j.getSelectionData();
                        long jG = y62VarB.g(j21);
                        bxb.n(k02Var3);
                        hg8 hg8VarA2 = k02Var3.A(j21 - j20);
                        if (nu0Var == null) {
                            ep1Var = new em9(b22Var2, gf8.g(ku8Var, nh0Var.a, hg8VarA2, y62VarB.h(j21, j12) ? 0 : 8, ImmutableMap.of()), selectedFormat2, selectionReason2, selectionData2, jG, y62VarB.f(j21), j21, i5, selectedFormat2);
                        } else {
                            int i6 = 1;
                            int i7 = 1;
                            while (true) {
                                selectedFormat2 = selectedFormat2;
                                if (i6 >= iMin) {
                                    break;
                                }
                                bxb.n(k02Var3);
                                hg8 hg8VarA3 = hg8VarA2.a(k02Var3.A((j21 + ((long) i6)) - j20), nh0Var.a);
                                if (hg8VarA3 == null) {
                                    break;
                                }
                                i7++;
                                i6++;
                                hg8VarA2 = hg8VarA3;
                            }
                            long j24 = (j21 + ((long) i7)) - 1;
                            long jF3 = y62VarB.f(j24);
                            long j25 = (j19 == C.TIME_UNSET || j19 > jF3) ? -9223372036854775807L : j19;
                            e22 e22VarG = gf8.g(ku8Var, nh0Var.a, hg8VarA2, y62VarB.h(j24, j12) ? 0 : 8, ImmutableMap.of());
                            long j26 = -ku8Var.c;
                            if (rk6.m(selectedFormat2.n)) {
                                j26 += jG;
                            }
                            ep1Var = new ep1(b22Var2, e22VarG, selectedFormat2, selectionReason2, selectionData2, jG, jF3, j23, j25, j21, i7, j26, (nu0) y62VarB.d);
                        }
                        eg0Var2.b = ep1Var;
                    } else {
                        eg0Var2.a = true;
                    }
                } else {
                    eg0Var2.a = z2;
                }
            }
            z4 = eg0Var2.a;
            s61Var = (s61) eg0Var2.b;
            eg0Var2.b = null;
            eg0Var2.a = false;
            if (z4) {
                this.s = j4;
                this.y = true;
                return true;
            }
            if (s61Var == null) {
                return false;
            }
            this.p = s61Var;
            z5 = s61Var instanceof ye0;
            pzVar = this.o;
            if (z5) {
                ye0Var = (ye0) s61Var;
                if (z) {
                    j6 = ye0Var.g;
                    j7 = this.s;
                    if (j6 < j7) {
                        this.m.t = j7;
                        while (i3 < r5) {
                            u49Var.t = this.s;
                        }
                        if (this.w) {
                            b bVar3 = ye0Var.d;
                            this.x = !rk6.a(bVar3.n, bVar3.k);
                        }
                    }
                    this.w = false;
                    this.s = C.TIME_UNSET;
                }
                ye0Var.m = pzVar;
                u49VarArr = (u49[]) pzVar.b;
                iArr = new int[u49VarArr.length];
                while (i2 < u49VarArr.length) {
                    u49 u49Var4 = u49VarArr[i2];
                    iArr[i2] = u49Var4.q + u49Var4.p;
                }
                ye0Var.n = iArr;
                this.k.add(ye0Var);
            } else if (s61Var instanceof sx4) {
                ((sx4) s61Var).k = pzVar;
            }
            mnaVar.Q(s61Var, this, this.f4613h.f(s61Var.c));
            return true;
        }
        z = zK;
        eg0Var = eg0Var3;
        j2 = -9223372036854775807L;
        mnaVar = mnaVar2;
        eg0Var2 = eg0Var;
        j4 = j2;
        z4 = eg0Var2.a;
        s61Var = (s61) eg0Var2.b;
        eg0Var2.b = null;
        eg0Var2.a = false;
        if (z4) {
            this.s = j4;
            this.y = true;
            return true;
        }
        if (s61Var == null) {
            return false;
        }
        this.p = s61Var;
        z5 = s61Var instanceof ye0;
        pzVar = this.o;
        if (z5) {
            ye0Var = (ye0) s61Var;
            if (z) {
                j6 = ye0Var.g;
                j7 = this.s;
                if (j6 < j7) {
                    this.m.t = j7;
                    while (i3 < r5) {
                        u49Var.t = this.s;
                    }
                    if (this.w) {
                        b bVar4 = ye0Var.d;
                        this.x = !rk6.a(bVar4.n, bVar4.k);
                    }
                }
                this.w = false;
                this.s = C.TIME_UNSET;
            }
            ye0Var.m = pzVar;
            u49VarArr = (u49[]) pzVar.b;
            iArr = new int[u49VarArr.length];
            while (i2 < u49VarArr.length) {
                u49 u49Var5 = u49VarArr[i2];
                iArr[i2] = u49Var5.q + u49Var5.p;
            }
            ye0Var.n = iArr;
            this.k.add(ye0Var);
        } else if (s61Var instanceof sx4) {
            ((sx4) s61Var).k = pzVar;
        }
        mnaVar.Q(s61Var, this, this.f4613h.f(s61Var.c));
        return true;
    }

    @Override // defpackage.pb9
    public final boolean isLoading() {
        return this.f4614i.A();
    }

    @Override // defpackage.w49
    public final boolean isReady() {
        return !k() && this.m.t(this.y);
    }

    public final boolean j(int i2) {
        int iP;
        ye0 ye0Var = (ye0) this.k.get(i2);
        if (this.m.p() > ye0Var.c(0)) {
            return true;
        }
        int i3 = 0;
        do {
            u49[] u49VarArr = this.n;
            if (i3 >= u49VarArr.length) {
                return false;
            }
            iP = u49VarArr[i3].p();
            i3++;
        } while (iP <= ye0Var.c(i3));
        return true;
    }

    public final boolean k() {
        return this.s != C.TIME_UNSET;
    }

    @Override // defpackage.kw5
    public final void l(nw5 nw5Var, long j, long j2, int i2) {
        ew5 ew5Var;
        s61 s61Var = (s61) nw5Var;
        if (i2 == 0) {
            long j3 = s61Var.a;
            ew5Var = new ew5(s61Var.b);
        } else {
            long j4 = s61Var.a;
            fw9 fw9Var = s61Var.f4097i;
            Uri uri = fw9Var.c;
            ew5Var = new ew5(j2, fw9Var.d);
        }
        ew5 ew5Var2 = ew5Var;
        this.g.g(ew5Var2, s61Var.c, this.a, s61Var.d, s61Var.e, s61Var.f, s61Var.g, s61Var.f4096h, i2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023a  */
    /* JADX WARN: Code duplicated, block: B:102:0x0240  */
    /* JADX WARN: Code duplicated, block: B:103:0x0242  */
    /* JADX WARN: Code duplicated, block: B:106:0x024c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0251  */
    /* JADX WARN: Code duplicated, block: B:108:0x0256  */
    /* JADX WARN: Code duplicated, block: B:110:0x0259  */
    /* JADX WARN: Code duplicated, block: B:112:0x0264  */
    /* JADX WARN: Code duplicated, block: B:113:0x026c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0291  */
    /* JADX WARN: Code duplicated, block: B:120:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0126  */
    /* JADX WARN: Code duplicated, block: B:58:0x0149  */
    /* JADX WARN: Code duplicated, block: B:60:0x014f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0160 A[LOOP:1: B:63:0x015a->B:65:0x0160, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x018a A[LOOP:2: B:67:0x0184->B:69:0x018a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01be  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01db  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:90:0x020b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0219  */
    /* JADX WARN: Code duplicated, block: B:97:0x0234 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0236  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kw5
    public final dw5 m(nw5 nw5Var, long j, long j2, IOException iOException, int i2) {
        ew5 ew5Var;
        nh0 nh0Var;
        nh0 nh0VarZ;
        fg3 fg3Var;
        ImmutableList immutableList;
        boolean z;
        long jElapsedRealtime;
        boolean z2;
        int length;
        ArrayList arrayList;
        int i3;
        int i4;
        HashSet hashSet;
        int i5;
        cw5 cw5Var;
        HashSet hashSet2;
        ArrayList arrayListK;
        mf9 mf9Var;
        int i6;
        dw5 dw5VarD;
        long j3;
        int i7;
        boolean z3;
        long jElapsedRealtime2;
        String str;
        HashMap map;
        long jMax;
        int i8;
        boolean zG;
        Integer numValueOf;
        HashMap map2;
        dw5 dw5Var;
        boolean zA;
        mf9 mf9Var2;
        long j4;
        boolean z4;
        s61 s61Var = (s61) nw5Var;
        fw9 fw9Var = s61Var.f4097i;
        b bVar = s61Var.d;
        long j5 = s61Var.g;
        long j6 = fw9Var.b;
        boolean z5 = s61Var instanceof ye0;
        ArrayList arrayList2 = this.k;
        int size = arrayList2.size() - 1;
        boolean z6 = (j6 != 0 && z5 && j(size)) ? false : true;
        fw9 fw9Var2 = s61Var.f4097i;
        Uri uri = fw9Var2.c;
        ew5 ew5Var2 = new ew5(j2, fw9Var2.d);
        jya.b0(j5);
        jya.b0(s61Var.f4096h);
        m10 m10Var = new m10(iOException, i2, 10);
        a72 a72Var = this.e;
        y62[] y62VarArr = a72Var.f37i;
        ve9 ve9Var = a72Var.b;
        mf9 mf9Var3 = this.f4613h;
        if (z6) {
            ew5Var = ew5Var2;
            qx7 qx7Var = a72Var.f36h;
            if (qx7Var != null) {
                long j7 = qx7Var.d;
                boolean z7 = j7 != C.TIME_UNSET && j7 < j5;
                rx7 rx7Var = qx7Var.e;
                if (rx7Var.f.d) {
                    if (!rx7Var.f4082h) {
                        if (z7) {
                            if (rx7Var.g) {
                                rx7Var.f4082h = true;
                                rx7Var.g = false;
                                j02 j02Var = (j02) rx7Var.b.b;
                                j02Var.D.removeCallbacks(j02Var.w);
                                j02Var.z();
                            }
                        } else if (a72Var.k.d && (s61Var instanceof kb6) && (iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((HttpDataSource$InvalidResponseCodeException) iOException).responseCode == 404) {
                            y62 y62Var = y62VarArr[a72Var.j.e(s61Var.d)];
                            long jE = y62Var.e();
                            if (jE == -1 || jE == 0) {
                                y62 y62Var2 = y62VarArr[a72Var.j.e(bVar)];
                                ku8 ku8Var = (ku8) y62Var2.e;
                                nh0Var = (nh0) y62Var2.f;
                                nh0VarZ = ve9Var.Z(ku8Var.b);
                                if (nh0VarZ != null) {
                                }
                                fg3Var = a72Var.j;
                                immutableList = ((ku8) y62Var2.e).b;
                                z = z5;
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                z2 = z6;
                                length = fg3Var.length();
                                arrayList = arrayList2;
                                i4 = 0;
                                for (i3 = 0; i3 < length; i3++) {
                                    if (fg3Var.d(i3, jElapsedRealtime)) {
                                        i4++;
                                    }
                                }
                                hashSet = new HashSet();
                                for (i5 = 0; i5 < immutableList.size(); i5++) {
                                    hashSet.add(Integer.valueOf(((nh0) immutableList.get(i5)).c));
                                }
                                int size2 = hashSet.size();
                                hashSet2 = new HashSet();
                                arrayListK = ve9Var.k(immutableList);
                                mf9Var = mf9Var3;
                                for (i6 = 0; i6 < arrayListK.size(); i6++) {
                                    hashSet2.add(Integer.valueOf(((nh0) arrayListK.get(i6)).c));
                                }
                                cw5Var = new cw5(size2, size2 - hashSet2.size(), length, i4);
                                if (cw5Var.a(2)) {
                                    mf9Var.getClass();
                                    dw5VarD = mf9.d(cw5Var, m10Var);
                                    if (dw5VarD != null) {
                                        j3 = dw5VarD.b;
                                        i7 = dw5VarD.a;
                                        if (cw5Var.a(i7)) {
                                            if (i7 == 2) {
                                                fg3 fg3Var2 = a72Var.j;
                                                zG = fg3Var2.g(fg3Var2.e(bVar), j3);
                                                z3 = true;
                                            } else {
                                                z3 = true;
                                                if (i7 == 1) {
                                                    jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                                    str = nh0Var.b;
                                                    map = (HashMap) ve9Var.b;
                                                    if (map.containsKey(str)) {
                                                        Long l = (Long) map.get(str);
                                                        int i9 = jya.a;
                                                        jMax = Math.max(jElapsedRealtime2, l.longValue());
                                                    } else {
                                                        jMax = jElapsedRealtime2;
                                                    }
                                                    map.put(str, Long.valueOf(jMax));
                                                    i8 = nh0Var.c;
                                                    if (i8 != Integer.MIN_VALUE) {
                                                        numValueOf = Integer.valueOf(i8);
                                                        map2 = (HashMap) ve9Var.c;
                                                        if (map2.containsKey(numValueOf)) {
                                                            Long l2 = (Long) map2.get(numValueOf);
                                                            int i10 = jya.a;
                                                            jElapsedRealtime2 = Math.max(jElapsedRealtime2, l2.longValue());
                                                        }
                                                        map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                                    }
                                                    zG = true;
                                                }
                                            }
                                        }
                                        zG = false;
                                    }
                                } else {
                                    mf9Var.getClass();
                                    dw5VarD = mf9.d(cw5Var, m10Var);
                                    if (dw5VarD != null) {
                                        j3 = dw5VarD.b;
                                        i7 = dw5VarD.a;
                                        if (cw5Var.a(i7)) {
                                            if (i7 == 2) {
                                                fg3 fg3Var3 = a72Var.j;
                                                zG = fg3Var3.g(fg3Var3.e(bVar), j3);
                                                z3 = true;
                                            } else {
                                                z3 = true;
                                                if (i7 == 1) {
                                                    jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                                    str = nh0Var.b;
                                                    map = (HashMap) ve9Var.b;
                                                    if (map.containsKey(str)) {
                                                        Long l3 = (Long) map.get(str);
                                                        int i11 = jya.a;
                                                        jMax = Math.max(jElapsedRealtime2, l3.longValue());
                                                    } else {
                                                        jMax = jElapsedRealtime2;
                                                    }
                                                    map.put(str, Long.valueOf(jMax));
                                                    i8 = nh0Var.c;
                                                    if (i8 != Integer.MIN_VALUE) {
                                                        numValueOf = Integer.valueOf(i8);
                                                        map2 = (HashMap) ve9Var.c;
                                                        if (map2.containsKey(numValueOf)) {
                                                            Long l4 = (Long) map2.get(numValueOf);
                                                            int i12 = jya.a;
                                                            jElapsedRealtime2 = Math.max(jElapsedRealtime2, l4.longValue());
                                                        }
                                                        map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                                    }
                                                    zG = true;
                                                }
                                            }
                                        }
                                        zG = false;
                                    }
                                }
                            } else {
                                k02 k02Var = (k02) y62Var.g;
                                bxb.n(k02Var);
                                if (((kb6) s61Var).a() > ((k02Var.v() + y62Var.c) + jE) - 1) {
                                    a72Var.n = true;
                                } else {
                                    y62 y62Var3 = y62VarArr[a72Var.j.e(bVar)];
                                    ku8 ku8Var2 = (ku8) y62Var3.e;
                                    nh0Var = (nh0) y62Var3.f;
                                    nh0VarZ = ve9Var.Z(ku8Var2.b);
                                    if (nh0VarZ != null) {
                                    }
                                    fg3Var = a72Var.j;
                                    immutableList = ((ku8) y62Var3.e).b;
                                    z = z5;
                                    jElapsedRealtime = SystemClock.elapsedRealtime();
                                    z2 = z6;
                                    length = fg3Var.length();
                                    arrayList = arrayList2;
                                    i4 = 0;
                                    while (i3 < length) {
                                        if (fg3Var.d(i3, jElapsedRealtime)) {
                                            i4++;
                                        }
                                    }
                                    hashSet = new HashSet();
                                    while (i5 < immutableList.size()) {
                                        hashSet.add(Integer.valueOf(((nh0) immutableList.get(i5)).c));
                                    }
                                    int size3 = hashSet.size();
                                    hashSet2 = new HashSet();
                                    arrayListK = ve9Var.k(immutableList);
                                    mf9Var = mf9Var3;
                                    while (i6 < arrayListK.size()) {
                                        hashSet2.add(Integer.valueOf(((nh0) arrayListK.get(i6)).c));
                                    }
                                    cw5Var = new cw5(size3, size3 - hashSet2.size(), length, i4);
                                    if (cw5Var.a(2)) {
                                        mf9Var.getClass();
                                        dw5VarD = mf9.d(cw5Var, m10Var);
                                        if (dw5VarD != null) {
                                            j3 = dw5VarD.b;
                                            i7 = dw5VarD.a;
                                            if (cw5Var.a(i7)) {
                                                if (i7 == 2) {
                                                    fg3 fg3Var4 = a72Var.j;
                                                    zG = fg3Var4.g(fg3Var4.e(bVar), j3);
                                                    z3 = true;
                                                } else {
                                                    z3 = true;
                                                    if (i7 == 1) {
                                                        jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                                        str = nh0Var.b;
                                                        map = (HashMap) ve9Var.b;
                                                        if (map.containsKey(str)) {
                                                            Long l5 = (Long) map.get(str);
                                                            int i13 = jya.a;
                                                            jMax = Math.max(jElapsedRealtime2, l5.longValue());
                                                        } else {
                                                            jMax = jElapsedRealtime2;
                                                        }
                                                        map.put(str, Long.valueOf(jMax));
                                                        i8 = nh0Var.c;
                                                        if (i8 != Integer.MIN_VALUE) {
                                                            numValueOf = Integer.valueOf(i8);
                                                            map2 = (HashMap) ve9Var.c;
                                                            if (map2.containsKey(numValueOf)) {
                                                                Long l6 = (Long) map2.get(numValueOf);
                                                                int i14 = jya.a;
                                                                jElapsedRealtime2 = Math.max(jElapsedRealtime2, l6.longValue());
                                                            }
                                                            map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                                        }
                                                        zG = true;
                                                    }
                                                }
                                            }
                                            zG = false;
                                        }
                                    } else {
                                        mf9Var.getClass();
                                        dw5VarD = mf9.d(cw5Var, m10Var);
                                        if (dw5VarD != null) {
                                            j3 = dw5VarD.b;
                                            i7 = dw5VarD.a;
                                            if (cw5Var.a(i7)) {
                                                if (i7 == 2) {
                                                    fg3 fg3Var5 = a72Var.j;
                                                    zG = fg3Var5.g(fg3Var5.e(bVar), j3);
                                                    z3 = true;
                                                } else {
                                                    z3 = true;
                                                    if (i7 == 1) {
                                                        jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                                        str = nh0Var.b;
                                                        map = (HashMap) ve9Var.b;
                                                        if (map.containsKey(str)) {
                                                            Long l7 = (Long) map.get(str);
                                                            int i15 = jya.a;
                                                            jMax = Math.max(jElapsedRealtime2, l7.longValue());
                                                        } else {
                                                            jMax = jElapsedRealtime2;
                                                        }
                                                        map.put(str, Long.valueOf(jMax));
                                                        i8 = nh0Var.c;
                                                        if (i8 != Integer.MIN_VALUE) {
                                                            numValueOf = Integer.valueOf(i8);
                                                            map2 = (HashMap) ve9Var.c;
                                                            if (map2.containsKey(numValueOf)) {
                                                                Long l8 = (Long) map2.get(numValueOf);
                                                                int i16 = jya.a;
                                                                jElapsedRealtime2 = Math.max(jElapsedRealtime2, l8.longValue());
                                                            }
                                                            map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                                        }
                                                        zG = true;
                                                    }
                                                }
                                            }
                                            zG = false;
                                        }
                                    }
                                }
                            }
                        } else {
                            y62 y62Var4 = y62VarArr[a72Var.j.e(bVar)];
                            ku8 ku8Var3 = (ku8) y62Var4.e;
                            nh0Var = (nh0) y62Var4.f;
                            nh0VarZ = ve9Var.Z(ku8Var3.b);
                            if (nh0VarZ != null || nh0Var.equals(nh0VarZ)) {
                                fg3Var = a72Var.j;
                                immutableList = ((ku8) y62Var4.e).b;
                                z = z5;
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                z2 = z6;
                                length = fg3Var.length();
                                arrayList = arrayList2;
                                i4 = 0;
                                while (i3 < length) {
                                    if (fg3Var.d(i3, jElapsedRealtime)) {
                                        i4++;
                                    }
                                }
                                hashSet = new HashSet();
                                while (i5 < immutableList.size()) {
                                    hashSet.add(Integer.valueOf(((nh0) immutableList.get(i5)).c));
                                }
                                int size4 = hashSet.size();
                                hashSet2 = new HashSet();
                                arrayListK = ve9Var.k(immutableList);
                                mf9Var = mf9Var3;
                                while (i6 < arrayListK.size()) {
                                    hashSet2.add(Integer.valueOf(((nh0) arrayListK.get(i6)).c));
                                }
                                cw5Var = new cw5(size4, size4 - hashSet2.size(), length, i4);
                                if (cw5Var.a(2) || cw5Var.a(1)) {
                                    mf9Var.getClass();
                                    dw5VarD = mf9.d(cw5Var, m10Var);
                                    if (dw5VarD != null) {
                                        j3 = dw5VarD.b;
                                        i7 = dw5VarD.a;
                                        if (cw5Var.a(i7)) {
                                            if (i7 == 2) {
                                                fg3 fg3Var6 = a72Var.j;
                                                zG = fg3Var6.g(fg3Var6.e(bVar), j3);
                                                z3 = true;
                                            } else {
                                                z3 = true;
                                                if (i7 == 1) {
                                                    jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                                    str = nh0Var.b;
                                                    map = (HashMap) ve9Var.b;
                                                    if (map.containsKey(str)) {
                                                        Long l9 = (Long) map.get(str);
                                                        int i17 = jya.a;
                                                        jMax = Math.max(jElapsedRealtime2, l9.longValue());
                                                    } else {
                                                        jMax = jElapsedRealtime2;
                                                    }
                                                    map.put(str, Long.valueOf(jMax));
                                                    i8 = nh0Var.c;
                                                    if (i8 != Integer.MIN_VALUE) {
                                                        numValueOf = Integer.valueOf(i8);
                                                        map2 = (HashMap) ve9Var.c;
                                                        if (map2.containsKey(numValueOf)) {
                                                            Long l10 = (Long) map2.get(numValueOf);
                                                            int i18 = jya.a;
                                                            jElapsedRealtime2 = Math.max(jElapsedRealtime2, l10.longValue());
                                                        }
                                                        map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                                    }
                                                    zG = true;
                                                }
                                            }
                                        }
                                        zG = false;
                                    }
                                }
                            }
                        }
                    }
                    z2 = z6;
                    arrayList = arrayList2;
                    mf9Var = mf9Var3;
                    z = z5;
                    z3 = true;
                    zG = true;
                } else if (a72Var.k.d) {
                    y62 y62Var5 = y62VarArr[a72Var.j.e(bVar)];
                    ku8 ku8Var4 = (ku8) y62Var5.e;
                    nh0Var = (nh0) y62Var5.f;
                    nh0VarZ = ve9Var.Z(ku8Var4.b);
                    if (nh0VarZ != null) {
                    }
                    fg3Var = a72Var.j;
                    immutableList = ((ku8) y62Var5.e).b;
                    z = z5;
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    z2 = z6;
                    length = fg3Var.length();
                    arrayList = arrayList2;
                    i4 = 0;
                    while (i3 < length) {
                        if (fg3Var.d(i3, jElapsedRealtime)) {
                            i4++;
                        }
                    }
                    hashSet = new HashSet();
                    while (i5 < immutableList.size()) {
                        hashSet.add(Integer.valueOf(((nh0) immutableList.get(i5)).c));
                    }
                    int size5 = hashSet.size();
                    hashSet2 = new HashSet();
                    arrayListK = ve9Var.k(immutableList);
                    mf9Var = mf9Var3;
                    while (i6 < arrayListK.size()) {
                        hashSet2.add(Integer.valueOf(((nh0) arrayListK.get(i6)).c));
                    }
                    cw5Var = new cw5(size5, size5 - hashSet2.size(), length, i4);
                    if (cw5Var.a(2)) {
                        mf9Var.getClass();
                        dw5VarD = mf9.d(cw5Var, m10Var);
                        if (dw5VarD != null) {
                            j3 = dw5VarD.b;
                            i7 = dw5VarD.a;
                            if (cw5Var.a(i7)) {
                                if (i7 == 2) {
                                    fg3 fg3Var7 = a72Var.j;
                                    zG = fg3Var7.g(fg3Var7.e(bVar), j3);
                                    z3 = true;
                                } else {
                                    z3 = true;
                                    if (i7 == 1) {
                                        jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                        str = nh0Var.b;
                                        map = (HashMap) ve9Var.b;
                                        if (map.containsKey(str)) {
                                            Long l11 = (Long) map.get(str);
                                            int i19 = jya.a;
                                            jMax = Math.max(jElapsedRealtime2, l11.longValue());
                                        } else {
                                            jMax = jElapsedRealtime2;
                                        }
                                        map.put(str, Long.valueOf(jMax));
                                        i8 = nh0Var.c;
                                        if (i8 != Integer.MIN_VALUE) {
                                            numValueOf = Integer.valueOf(i8);
                                            map2 = (HashMap) ve9Var.c;
                                            if (map2.containsKey(numValueOf)) {
                                                Long l12 = (Long) map2.get(numValueOf);
                                                int i110 = jya.a;
                                                jElapsedRealtime2 = Math.max(jElapsedRealtime2, l12.longValue());
                                            }
                                            map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                        }
                                        zG = true;
                                    }
                                }
                            }
                            zG = false;
                        }
                    } else {
                        mf9Var.getClass();
                        dw5VarD = mf9.d(cw5Var, m10Var);
                        if (dw5VarD != null) {
                            j3 = dw5VarD.b;
                            i7 = dw5VarD.a;
                            if (cw5Var.a(i7)) {
                                if (i7 == 2) {
                                    fg3 fg3Var8 = a72Var.j;
                                    zG = fg3Var8.g(fg3Var8.e(bVar), j3);
                                    z3 = true;
                                } else {
                                    z3 = true;
                                    if (i7 == 1) {
                                        jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                        str = nh0Var.b;
                                        map = (HashMap) ve9Var.b;
                                        if (map.containsKey(str)) {
                                            Long l13 = (Long) map.get(str);
                                            int i111 = jya.a;
                                            jMax = Math.max(jElapsedRealtime2, l13.longValue());
                                        } else {
                                            jMax = jElapsedRealtime2;
                                        }
                                        map.put(str, Long.valueOf(jMax));
                                        i8 = nh0Var.c;
                                        if (i8 != Integer.MIN_VALUE) {
                                            numValueOf = Integer.valueOf(i8);
                                            map2 = (HashMap) ve9Var.c;
                                            if (map2.containsKey(numValueOf)) {
                                                Long l14 = (Long) map2.get(numValueOf);
                                                int i112 = jya.a;
                                                jElapsedRealtime2 = Math.max(jElapsedRealtime2, l14.longValue());
                                            }
                                            map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                        }
                                        zG = true;
                                    }
                                }
                            }
                            zG = false;
                        }
                    }
                } else {
                    y62 y62Var6 = y62VarArr[a72Var.j.e(bVar)];
                    ku8 ku8Var5 = (ku8) y62Var6.e;
                    nh0Var = (nh0) y62Var6.f;
                    nh0VarZ = ve9Var.Z(ku8Var5.b);
                    if (nh0VarZ != null) {
                    }
                    fg3Var = a72Var.j;
                    immutableList = ((ku8) y62Var6.e).b;
                    z = z5;
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    z2 = z6;
                    length = fg3Var.length();
                    arrayList = arrayList2;
                    i4 = 0;
                    while (i3 < length) {
                        if (fg3Var.d(i3, jElapsedRealtime)) {
                            i4++;
                        }
                    }
                    hashSet = new HashSet();
                    while (i5 < immutableList.size()) {
                        hashSet.add(Integer.valueOf(((nh0) immutableList.get(i5)).c));
                    }
                    int size6 = hashSet.size();
                    hashSet2 = new HashSet();
                    arrayListK = ve9Var.k(immutableList);
                    mf9Var = mf9Var3;
                    while (i6 < arrayListK.size()) {
                        hashSet2.add(Integer.valueOf(((nh0) arrayListK.get(i6)).c));
                    }
                    cw5Var = new cw5(size6, size6 - hashSet2.size(), length, i4);
                    if (cw5Var.a(2)) {
                        mf9Var.getClass();
                        dw5VarD = mf9.d(cw5Var, m10Var);
                        if (dw5VarD != null) {
                            j3 = dw5VarD.b;
                            i7 = dw5VarD.a;
                            if (cw5Var.a(i7)) {
                                if (i7 == 2) {
                                    fg3 fg3Var9 = a72Var.j;
                                    zG = fg3Var9.g(fg3Var9.e(bVar), j3);
                                    z3 = true;
                                } else {
                                    z3 = true;
                                    if (i7 == 1) {
                                        jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                        str = nh0Var.b;
                                        map = (HashMap) ve9Var.b;
                                        if (map.containsKey(str)) {
                                            Long l15 = (Long) map.get(str);
                                            int i113 = jya.a;
                                            jMax = Math.max(jElapsedRealtime2, l15.longValue());
                                        } else {
                                            jMax = jElapsedRealtime2;
                                        }
                                        map.put(str, Long.valueOf(jMax));
                                        i8 = nh0Var.c;
                                        if (i8 != Integer.MIN_VALUE) {
                                            numValueOf = Integer.valueOf(i8);
                                            map2 = (HashMap) ve9Var.c;
                                            if (map2.containsKey(numValueOf)) {
                                                Long l16 = (Long) map2.get(numValueOf);
                                                int i114 = jya.a;
                                                jElapsedRealtime2 = Math.max(jElapsedRealtime2, l16.longValue());
                                            }
                                            map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                        }
                                        zG = true;
                                    }
                                }
                            }
                            zG = false;
                        }
                    } else {
                        mf9Var.getClass();
                        dw5VarD = mf9.d(cw5Var, m10Var);
                        if (dw5VarD != null) {
                            j3 = dw5VarD.b;
                            i7 = dw5VarD.a;
                            if (cw5Var.a(i7)) {
                                if (i7 == 2) {
                                    fg3 fg3Var10 = a72Var.j;
                                    zG = fg3Var10.g(fg3Var10.e(bVar), j3);
                                    z3 = true;
                                } else {
                                    z3 = true;
                                    if (i7 == 1) {
                                        jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                        str = nh0Var.b;
                                        map = (HashMap) ve9Var.b;
                                        if (map.containsKey(str)) {
                                            Long l17 = (Long) map.get(str);
                                            int i115 = jya.a;
                                            jMax = Math.max(jElapsedRealtime2, l17.longValue());
                                        } else {
                                            jMax = jElapsedRealtime2;
                                        }
                                        map.put(str, Long.valueOf(jMax));
                                        i8 = nh0Var.c;
                                        if (i8 != Integer.MIN_VALUE) {
                                            numValueOf = Integer.valueOf(i8);
                                            map2 = (HashMap) ve9Var.c;
                                            if (map2.containsKey(numValueOf)) {
                                                Long l18 = (Long) map2.get(numValueOf);
                                                int i116 = jya.a;
                                                jElapsedRealtime2 = Math.max(jElapsedRealtime2, l18.longValue());
                                            }
                                            map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                        }
                                        zG = true;
                                    }
                                }
                            }
                            zG = false;
                        }
                    }
                }
            } else if (a72Var.k.d) {
                y62 y62Var7 = y62VarArr[a72Var.j.e(bVar)];
                ku8 ku8Var6 = (ku8) y62Var7.e;
                nh0Var = (nh0) y62Var7.f;
                nh0VarZ = ve9Var.Z(ku8Var6.b);
                if (nh0VarZ != null) {
                }
                fg3Var = a72Var.j;
                immutableList = ((ku8) y62Var7.e).b;
                z = z5;
                jElapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z6;
                length = fg3Var.length();
                arrayList = arrayList2;
                i4 = 0;
                while (i3 < length) {
                    if (fg3Var.d(i3, jElapsedRealtime)) {
                        i4++;
                    }
                }
                hashSet = new HashSet();
                while (i5 < immutableList.size()) {
                    hashSet.add(Integer.valueOf(((nh0) immutableList.get(i5)).c));
                }
                int size7 = hashSet.size();
                hashSet2 = new HashSet();
                arrayListK = ve9Var.k(immutableList);
                mf9Var = mf9Var3;
                while (i6 < arrayListK.size()) {
                    hashSet2.add(Integer.valueOf(((nh0) arrayListK.get(i6)).c));
                }
                cw5Var = new cw5(size7, size7 - hashSet2.size(), length, i4);
                if (cw5Var.a(2)) {
                    mf9Var.getClass();
                    dw5VarD = mf9.d(cw5Var, m10Var);
                    if (dw5VarD != null) {
                        j3 = dw5VarD.b;
                        i7 = dw5VarD.a;
                        if (cw5Var.a(i7)) {
                            if (i7 == 2) {
                                fg3 fg3Var11 = a72Var.j;
                                zG = fg3Var11.g(fg3Var11.e(bVar), j3);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (i7 == 1) {
                                    jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                    str = nh0Var.b;
                                    map = (HashMap) ve9Var.b;
                                    if (map.containsKey(str)) {
                                        Long l19 = (Long) map.get(str);
                                        int i117 = jya.a;
                                        jMax = Math.max(jElapsedRealtime2, l19.longValue());
                                    } else {
                                        jMax = jElapsedRealtime2;
                                    }
                                    map.put(str, Long.valueOf(jMax));
                                    i8 = nh0Var.c;
                                    if (i8 != Integer.MIN_VALUE) {
                                        numValueOf = Integer.valueOf(i8);
                                        map2 = (HashMap) ve9Var.c;
                                        if (map2.containsKey(numValueOf)) {
                                            Long l110 = (Long) map2.get(numValueOf);
                                            int i118 = jya.a;
                                            jElapsedRealtime2 = Math.max(jElapsedRealtime2, l110.longValue());
                                        }
                                        map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                    }
                                    zG = true;
                                }
                            }
                        }
                        zG = false;
                    }
                } else {
                    mf9Var.getClass();
                    dw5VarD = mf9.d(cw5Var, m10Var);
                    if (dw5VarD != null) {
                        j3 = dw5VarD.b;
                        i7 = dw5VarD.a;
                        if (cw5Var.a(i7)) {
                            if (i7 == 2) {
                                fg3 fg3Var12 = a72Var.j;
                                zG = fg3Var12.g(fg3Var12.e(bVar), j3);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (i7 == 1) {
                                    jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                    str = nh0Var.b;
                                    map = (HashMap) ve9Var.b;
                                    if (map.containsKey(str)) {
                                        Long l111 = (Long) map.get(str);
                                        int i119 = jya.a;
                                        jMax = Math.max(jElapsedRealtime2, l111.longValue());
                                    } else {
                                        jMax = jElapsedRealtime2;
                                    }
                                    map.put(str, Long.valueOf(jMax));
                                    i8 = nh0Var.c;
                                    if (i8 != Integer.MIN_VALUE) {
                                        numValueOf = Integer.valueOf(i8);
                                        map2 = (HashMap) ve9Var.c;
                                        if (map2.containsKey(numValueOf)) {
                                            Long l112 = (Long) map2.get(numValueOf);
                                            int i1110 = jya.a;
                                            jElapsedRealtime2 = Math.max(jElapsedRealtime2, l112.longValue());
                                        }
                                        map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                    }
                                    zG = true;
                                }
                            }
                        }
                        zG = false;
                    }
                }
            } else {
                y62 y62Var8 = y62VarArr[a72Var.j.e(bVar)];
                ku8 ku8Var7 = (ku8) y62Var8.e;
                nh0Var = (nh0) y62Var8.f;
                nh0VarZ = ve9Var.Z(ku8Var7.b);
                if (nh0VarZ != null) {
                }
                fg3Var = a72Var.j;
                immutableList = ((ku8) y62Var8.e).b;
                z = z5;
                jElapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z6;
                length = fg3Var.length();
                arrayList = arrayList2;
                i4 = 0;
                while (i3 < length) {
                    if (fg3Var.d(i3, jElapsedRealtime)) {
                        i4++;
                    }
                }
                hashSet = new HashSet();
                while (i5 < immutableList.size()) {
                    hashSet.add(Integer.valueOf(((nh0) immutableList.get(i5)).c));
                }
                int size8 = hashSet.size();
                hashSet2 = new HashSet();
                arrayListK = ve9Var.k(immutableList);
                mf9Var = mf9Var3;
                while (i6 < arrayListK.size()) {
                    hashSet2.add(Integer.valueOf(((nh0) arrayListK.get(i6)).c));
                }
                cw5Var = new cw5(size8, size8 - hashSet2.size(), length, i4);
                if (cw5Var.a(2)) {
                    mf9Var.getClass();
                    dw5VarD = mf9.d(cw5Var, m10Var);
                    if (dw5VarD != null) {
                        j3 = dw5VarD.b;
                        i7 = dw5VarD.a;
                        if (cw5Var.a(i7)) {
                            if (i7 == 2) {
                                fg3 fg3Var13 = a72Var.j;
                                zG = fg3Var13.g(fg3Var13.e(bVar), j3);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (i7 == 1) {
                                    jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                    str = nh0Var.b;
                                    map = (HashMap) ve9Var.b;
                                    if (map.containsKey(str)) {
                                        Long l113 = (Long) map.get(str);
                                        int i1111 = jya.a;
                                        jMax = Math.max(jElapsedRealtime2, l113.longValue());
                                    } else {
                                        jMax = jElapsedRealtime2;
                                    }
                                    map.put(str, Long.valueOf(jMax));
                                    i8 = nh0Var.c;
                                    if (i8 != Integer.MIN_VALUE) {
                                        numValueOf = Integer.valueOf(i8);
                                        map2 = (HashMap) ve9Var.c;
                                        if (map2.containsKey(numValueOf)) {
                                            Long l114 = (Long) map2.get(numValueOf);
                                            int i1112 = jya.a;
                                            jElapsedRealtime2 = Math.max(jElapsedRealtime2, l114.longValue());
                                        }
                                        map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                    }
                                    zG = true;
                                }
                            }
                        }
                        zG = false;
                    }
                } else {
                    mf9Var.getClass();
                    dw5VarD = mf9.d(cw5Var, m10Var);
                    if (dw5VarD != null) {
                        j3 = dw5VarD.b;
                        i7 = dw5VarD.a;
                        if (cw5Var.a(i7)) {
                            if (i7 == 2) {
                                fg3 fg3Var14 = a72Var.j;
                                zG = fg3Var14.g(fg3Var14.e(bVar), j3);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (i7 == 1) {
                                    jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                    str = nh0Var.b;
                                    map = (HashMap) ve9Var.b;
                                    if (map.containsKey(str)) {
                                        Long l115 = (Long) map.get(str);
                                        int i1113 = jya.a;
                                        jMax = Math.max(jElapsedRealtime2, l115.longValue());
                                    } else {
                                        jMax = jElapsedRealtime2;
                                    }
                                    map.put(str, Long.valueOf(jMax));
                                    i8 = nh0Var.c;
                                    if (i8 != Integer.MIN_VALUE) {
                                        numValueOf = Integer.valueOf(i8);
                                        map2 = (HashMap) ve9Var.c;
                                        if (map2.containsKey(numValueOf)) {
                                            Long l116 = (Long) map2.get(numValueOf);
                                            int i1114 = jya.a;
                                            jElapsedRealtime2 = Math.max(jElapsedRealtime2, l116.longValue());
                                        }
                                        map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                    }
                                    zG = true;
                                }
                            }
                        }
                        zG = false;
                    }
                }
            }
            if (!zG) {
                dw5Var = null;
            } else if (z2) {
                dw5Var = mna.f3660i;
                if (z) {
                    if (e(size) == s61Var) {
                        z4 = z3;
                    } else {
                        z4 = false;
                    }
                    bxb.m(z4);
                    if (arrayList.isEmpty()) {
                        this.s = this.t;
                    }
                }
            } else {
                te6.J0("Ignoring attempt to cancel non-cancelable load.");
                dw5Var = null;
            }
            if (dw5Var == null) {
                mf9Var.getClass();
                j4 = mf9.j(m10Var);
                if (j4 != C.TIME_UNSET) {
                    dw5Var = new dw5(0, j4, false);
                } else {
                    dw5Var = mna.j;
                }
            }
            dw5 dw5Var2 = dw5Var;
            zA = dw5Var2.a();
            mf9Var2 = mf9Var;
            this.g.e(ew5Var, s61Var.c, this.a, s61Var.d, s61Var.e, s61Var.f, s61Var.g, s61Var.f4096h, iOException, !zA);
            if (!zA) {
                this.p = null;
                mf9Var2.getClass();
                this.f.h(this);
            }
            return dw5Var2;
        }
        ew5Var = ew5Var2;
        z2 = z6;
        arrayList = arrayList2;
        mf9Var = mf9Var3;
        z = z5;
        z3 = true;
        zG = false;
        if (!zG) {
            dw5Var = null;
        } else if (z2) {
            dw5Var = mna.f3660i;
            if (z) {
                if (e(size) == s61Var) {
                    z4 = z3;
                } else {
                    z4 = false;
                }
                bxb.m(z4);
                if (arrayList.isEmpty()) {
                    this.s = this.t;
                }
            }
        } else {
            te6.J0("Ignoring attempt to cancel non-cancelable load.");
            dw5Var = null;
        }
        if (dw5Var == null) {
            mf9Var.getClass();
            j4 = mf9.j(m10Var);
            if (j4 != C.TIME_UNSET) {
                dw5Var = new dw5(0, j4, false);
            } else {
                dw5Var = mna.j;
            }
        }
        dw5 dw5Var3 = dw5Var;
        zA = dw5Var3.a();
        mf9Var2 = mf9Var;
        this.g.e(ew5Var, s61Var.c, this.a, s61Var.d, s61Var.e, s61Var.f, s61Var.g, s61Var.f4096h, iOException, !zA);
        if (!zA) {
            this.p = null;
            mf9Var2.getClass();
            this.f.h(this);
        }
        return dw5Var3;
    }

    @Override // defpackage.w49
    public final void maybeThrowError() throws BehindLiveWindowException {
        mna mnaVar = this.f4614i;
        mnaVar.maybeThrowError();
        this.m.v();
        if (mnaVar.A()) {
            return;
        }
        a72 a72Var = this.e;
        BehindLiveWindowException behindLiveWindowException = a72Var.m;
        if (behindLiveWindowException != null) {
            throw behindLiveWindowException;
        }
        a72Var.a.maybeThrowError();
    }

    public final void n() {
        int iO = o(this.m.p(), this.u - 1);
        while (true) {
            int i2 = this.u;
            if (i2 > iO) {
                return;
            }
            this.u = i2 + 1;
            ye0 ye0Var = (ye0) this.k.get(i2);
            b bVar = ye0Var.d;
            if (!bVar.equals(this.q)) {
                this.g.b(this.a, bVar, ye0Var.e, ye0Var.f, ye0Var.g);
            }
            this.q = bVar;
        }
    }

    public final int o(int i2, int i3) {
        ArrayList arrayList;
        do {
            i3++;
            arrayList = this.k;
            if (i3 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((ye0) arrayList.get(i3)).c(0) <= i2);
        return i3 - 1;
    }

    @Override // defpackage.ow5
    public final void onLoaderReleased() {
        u49 u49Var = this.m;
        u49Var.z(true);
        ab6 ab6Var = u49Var.f4260h;
        if (ab6Var != null) {
            ab6Var.O(u49Var.e);
            u49Var.f4260h = null;
            u49Var.g = null;
        }
        for (u49 u49Var2 : this.n) {
            u49Var2.z(true);
            ab6 ab6Var2 = u49Var2.f4260h;
            if (ab6Var2 != null) {
                ab6Var2.O(u49Var2.e);
                u49Var2.f4260h = null;
                u49Var2.g = null;
            }
        }
        for (y62 y62Var : this.e.f37i) {
            nu0 nu0Var = (nu0) y62Var.d;
            if (nu0Var != null) {
                nu0Var.a.release();
            }
        }
        e02 e02Var = this.r;
        if (e02Var != null) {
            synchronized (e02Var) {
                qx7 qx7Var = (qx7) e02Var.n.remove(this);
                if (qx7Var != null) {
                    u49 u49Var3 = qx7Var.a;
                    u49Var3.z(true);
                    ab6 ab6Var3 = u49Var3.f4260h;
                    if (ab6Var3 != null) {
                        ab6Var3.O(u49Var3.e);
                        u49Var3.f4260h = null;
                        u49Var3.g = null;
                    }
                }
            }
        }
    }

    public final void p(e02 e02Var) {
        this.r = e02Var;
        u49 u49Var = this.m;
        u49Var.h();
        ab6 ab6Var = u49Var.f4260h;
        if (ab6Var != null) {
            ab6Var.O(u49Var.e);
            u49Var.f4260h = null;
            u49Var.g = null;
        }
        for (u49 u49Var2 : this.n) {
            u49Var2.h();
            ab6 ab6Var2 = u49Var2.f4260h;
            if (ab6Var2 != null) {
                ab6Var2.O(u49Var2.e);
                u49Var2.f4260h = null;
                u49Var2.g = null;
            }
        }
        this.f4614i.G(this);
    }

    @Override // defpackage.pb9
    public final void reevaluateBuffer(long j) {
        mna mnaVar = this.f4614i;
        if (mnaVar.w() || k()) {
            return;
        }
        boolean zA = mnaVar.A();
        List list = this.l;
        a72 a72Var = this.e;
        ArrayList arrayList = this.k;
        if (zA) {
            s61 s61Var = this.p;
            s61Var.getClass();
            boolean z = s61Var instanceof ye0;
            if (z && j(arrayList.size() - 1)) {
                return;
            }
            if (a72Var.m == null ? a72Var.j.f(j, s61Var, list) : false) {
                mnaVar.n();
                if (z) {
                    this.v = (ye0) s61Var;
                    return;
                }
                return;
            }
            return;
        }
        int size = (a72Var.m != null || a72Var.j.length() < 2) ? list.size() : a72Var.j.evaluateQueueSize(j, list);
        if (size < arrayList.size()) {
            bxb.m(!mnaVar.A());
            int size2 = arrayList.size();
            while (true) {
                if (size >= size2) {
                    size = -1;
                    break;
                } else if (!j(size)) {
                    break;
                } else {
                    size++;
                }
            }
            if (size == -1) {
                return;
            }
            long j2 = f().f4096h;
            ye0 ye0VarE = e(size);
            if (arrayList.isEmpty()) {
                this.s = this.t;
            }
            this.y = false;
            this.g.h(this.a, ye0VarE.g, j2);
        }
    }

    @Override // defpackage.w49
    public final int skipData(long j) {
        if (k()) {
            return 0;
        }
        boolean z = this.y;
        u49 u49Var = this.m;
        int iR = u49Var.r(j, z);
        ye0 ye0Var = this.v;
        if (ye0Var != null) {
            iR = Math.min(iR, ye0Var.c(0) - u49Var.p());
        }
        u49Var.C(iR);
        n();
        return iR;
    }

    @Override // defpackage.kw5
    public final void u(nw5 nw5Var, long j, long j2) {
        s61 s61Var = (s61) nw5Var;
        this.p = null;
        a72 a72Var = this.e;
        y62[] y62VarArr = a72Var.f37i;
        if (s61Var instanceof sx4) {
            int iE = a72Var.j.e(((sx4) s61Var).d);
            y62 y62Var = y62VarArr[iE];
            if (((k02) y62Var.g) == null) {
                nu0 nu0Var = (nu0) y62Var.d;
                bxb.n(nu0Var);
                m99 m99Var = nu0Var.f3757h;
                t61 t61Var = m99Var instanceof t61 ? (t61) m99Var : null;
                if (t61Var != null) {
                    ku8 ku8Var = (ku8) y62Var.e;
                    y62VarArr[iE] = new y62(y62Var.b, ku8Var, (nh0) y62Var.f, (nu0) y62Var.d, y62Var.c, new e61(t61Var, ku8Var.c));
                }
            }
        }
        qx7 qx7Var = a72Var.f36h;
        if (qx7Var != null) {
            long j3 = qx7Var.d;
            if (j3 == C.TIME_UNSET || s61Var.f4096h > j3) {
                qx7Var.d = s61Var.f4096h;
            }
            qx7Var.e.g = true;
        }
        long j4 = s61Var.a;
        fw9 fw9Var = s61Var.f4097i;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        this.f4613h.getClass();
        this.g.d(ew5Var, s61Var.c, this.a, s61Var.d, s61Var.e, s61Var.f, s61Var.g, s61Var.f4096h);
        this.f.h(this);
    }
}
