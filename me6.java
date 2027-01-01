package defpackage;

import android.os.Looper;
import android.util.Pair;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;
import com.google.common.primitives.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class me6 {
    public final ke6 a;
    public final Object b;
    public final x49[] c;
    public boolean d;
    public boolean e;
    public pe6 f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f3633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ug0[] f3634i;
    public final dc2 j;
    public final yf6 k;
    public me6 l;
    public xga m;
    public rha n;
    public long o;

    public me6(ug0[] ug0VarArr, long j, dc2 dc2Var, e52 e52Var, yf6 yf6Var, pe6 pe6Var, rha rhaVar) {
        this.f3634i = ug0VarArr;
        this.o = j;
        this.j = dc2Var;
        this.k = yf6Var;
        ye6 ye6Var = pe6Var.a;
        this.b = ye6Var.a;
        this.f = pe6Var;
        this.m = xga.d;
        this.n = rhaVar;
        this.c = new x49[ug0VarArr.length];
        this.f3633h = new boolean[ug0VarArr.length];
        long j2 = pe6Var.b;
        long j3 = pe6Var.d;
        yf6Var.getClass();
        Pair pair = (Pair) ye6Var.a;
        Object obj = pair.first;
        ye6 ye6VarB = ye6Var.b(pair.second);
        xf6 xf6Var = (xf6) ((HashMap) yf6Var.d).get(obj);
        xf6Var.getClass();
        ((HashSet) yf6Var.f).add(xf6Var);
        vf6 vf6Var = (vf6) ((HashMap) yf6Var.e).get(xf6Var);
        if (vf6Var != null) {
            vf6Var.a.d(vf6Var.b);
        }
        xf6Var.c.add(ye6VarB);
        ke6 ke6VarA = xf6Var.a.a(ye6VarB, e52Var, j2);
        ((IdentityHashMap) yf6Var.c).put(ke6VarA, xf6Var);
        yf6Var.f();
        this.a = j3 != C.TIME_UNSET ? new la1(ke6VarA, true, 0L, j3) : ke6VarA;
    }

    public final long a(rha rhaVar, long j, boolean z, boolean[] zArr) {
        ug0[] ug0VarArr;
        x49[] x49VarArr;
        int i2 = 0;
        while (true) {
            boolean z2 = true;
            if (i2 >= rhaVar.b) {
                break;
            }
            if (z || !rhaVar.h(this.n, i2)) {
                z2 = false;
            }
            this.f3633h[i2] = z2;
            i2++;
        }
        int i3 = 0;
        while (true) {
            ug0VarArr = this.f3634i;
            int length = ug0VarArr.length;
            x49VarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ug0VarArr[i3].a == -2) {
                x49VarArr[i3] = null;
            }
            i3++;
        }
        b();
        this.n = rhaVar;
        c();
        long jD = this.a.d((gg3[]) rhaVar.e, this.f3633h, this.c, zArr, j);
        for (int i4 = 0; i4 < ug0VarArr.length; i4++) {
            if (ug0VarArr[i4].a == -2 && this.n.l(i4)) {
                x49VarArr[i4] = new v57(9);
            }
        }
        this.e = false;
        for (int i5 = 0; i5 < x49VarArr.length; i5++) {
            if (x49VarArr[i5] != null) {
                jna.h(rhaVar.l(i5));
                if (ug0VarArr[i5].a != -2) {
                    this.e = true;
                }
            } else {
                jna.h(((gg3[]) rhaVar.e)[i5] == null);
            }
        }
        return jD;
    }

    public final void b() {
        if (this.l != null) {
            return;
        }
        int i2 = 0;
        while (true) {
            rha rhaVar = this.n;
            if (i2 >= rhaVar.b) {
                return;
            }
            boolean zL = rhaVar.l(i2);
            gg3 gg3Var = ((gg3[]) this.n.e)[i2];
            if (zL && gg3Var != null) {
                gg3Var.disable();
            }
            i2++;
        }
    }

    public final void c() {
        if (this.l != null) {
            return;
        }
        int i2 = 0;
        while (true) {
            rha rhaVar = this.n;
            if (i2 >= rhaVar.b) {
                return;
            }
            boolean zL = rhaVar.l(i2);
            gg3 gg3Var = ((gg3[]) this.n.e)[i2];
            if (zL && gg3Var != null) {
                gg3Var.enable();
            }
            i2++;
        }
    }

    public final long d() {
        if (!this.d) {
            return this.f.b;
        }
        long bufferedPositionUs = this.e ? this.a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.f.e : bufferedPositionUs;
    }

    public final long e() {
        return this.f.b + this.o;
    }

    public final void f() {
        b();
        ke6 ke6Var = this.a;
        try {
            boolean z = ke6Var instanceof la1;
            yf6 yf6Var = this.k;
            if (z) {
                yf6Var.m(((la1) ke6Var).a);
            } else {
                yf6Var.m(ke6Var);
            }
        } catch (RuntimeException e) {
            hw6.X("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02e9  */
    /* JADX WARN: Multi-variable type inference failed */
    public final rha g(float f, kda kdaVar) {
        qb2 qb2Var;
        int i2;
        boolean z;
        String str;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        ag agVar;
        int i5;
        int[] iArr;
        Object obj;
        eg3 eg3Var;
        int i6;
        vga vgaVar;
        int i7;
        tb2 tb2Var;
        int[] iArr2;
        dc2 dc2Var = this.j;
        ug0[] ug0VarArr = this.f3634i;
        xga xgaVar = this.m;
        dc2Var.getClass();
        int i8 = 1;
        int[] iArr3 = new int[ug0VarArr.length + 1];
        int length = ug0VarArr.length + 1;
        vga[][] vgaVarArr = new vga[length][];
        int[][][] iArr4 = new int[ug0VarArr.length + 1][][];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = xgaVar.a;
            vgaVarArr[i9] = new vga[i10];
            iArr4[i9] = new int[i10][];
        }
        int length2 = ug0VarArr.length;
        int[] iArr5 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr5[i11] = ug0VarArr[i11].v();
        }
        int i12 = 0;
        while (i12 < xgaVar.a) {
            vga vgaVarA = xgaVar.a(i12);
            int i13 = vgaVarA.c == 5 ? i8 : 0;
            int length3 = ug0VarArr.length;
            int i14 = i8;
            int i15 = 0;
            int i16 = 0;
            while (i15 < ug0VarArr.length) {
                ug0 ug0Var = ug0VarArr[i15];
                xga xgaVar2 = xgaVar;
                int[] iArr6 = iArr3;
                int i17 = i8;
                int iMax = 0;
                for (int i18 = 0; i18 < vgaVarA.a; i18++) {
                    iMax = Math.max(iMax, ug0Var.u(vgaVarA.d[i18]) & 7);
                }
                int i19 = iArr6[i15] == 0 ? i17 : 0;
                if (iMax > i16 || (iMax == i16 && i13 != 0 && i14 == 0 && i19 != 0)) {
                    i16 = iMax;
                    i14 = i19;
                    length3 = i15;
                }
                i15++;
                i8 = i17;
                xgaVar = xgaVar2;
                iArr3 = iArr6;
            }
            xga xgaVar3 = xgaVar;
            int[] iArr7 = iArr3;
            int i20 = i8;
            if (length3 == ug0VarArr.length) {
                iArr2 = new int[vgaVarA.a];
            } else {
                ug0 ug0Var2 = ug0VarArr[length3];
                int[] iArr8 = new int[vgaVarA.a];
                for (int i21 = 0; i21 < vgaVarA.a; i21++) {
                    iArr8[i21] = ug0Var2.u(vgaVarA.d[i21]);
                }
                iArr2 = iArr8;
            }
            int i22 = iArr7[length3];
            vgaVarArr[length3][i22] = vgaVarA;
            iArr4[length3][i22] = iArr2;
            iArr7[length3] = i22 + 1;
            i12++;
            i8 = i20;
            xgaVar = xgaVar3;
            iArr3 = iArr7;
        }
        int[] iArr9 = iArr3;
        int i23 = i8;
        int i24 = 0;
        xga[] xgaVarArr = new xga[ug0VarArr.length];
        String[] strArr = new String[ug0VarArr.length];
        int[] iArr10 = new int[ug0VarArr.length];
        for (int i25 = 0; i25 < ug0VarArr.length; i25++) {
            int i26 = iArr9[i25];
            xgaVarArr[i25] = new xga((vga[]) iya.A(vgaVarArr[i25], i26));
            iArr4[i25] = (int[][]) iya.A(iArr4[i25], i26);
            strArr[i25] = ug0VarArr[i25].e();
            iArr10[i25] = ug0VarArr[i25].a;
        }
        h76 h76Var = new h76(iArr10, xgaVarArr, iArr5, iArr4, new xga((vga[]) iya.A(vgaVarArr[ug0VarArr.length], iArr9[ug0VarArr.length])));
        synchronized (dc2Var.c) {
            try {
                qb2Var = dc2Var.g;
                i2 = 32;
                if (qb2Var.J && iya.a >= 32 && (tb2Var = dc2Var.f2608h) != null) {
                    Looper looperMyLooper = Looper.myLooper();
                    jna.i(looperMyLooper);
                    tb2Var.c(dc2Var, looperMyLooper);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i27 = h76Var.a;
        eg3[] eg3VarArr = new eg3[i27];
        int i28 = 2;
        Pair pairG = dc2.g(2, h76Var, iArr4, new j(20, qb2Var, iArr5), new u(16));
        if (pairG != null) {
            eg3VarArr[((Integer) pairG.second).intValue()] = (eg3) pairG.first;
        }
        int i29 = 0;
        while (true) {
            if (i29 >= h76Var.a) {
                z = 0;
                break;
            }
            if (2 == iArr10[i29] && xgaVarArr[i29].a > 0) {
                z = i23;
                break;
            }
            i29++;
        }
        Pair pairG2 = dc2.g(i23, h76Var, iArr4, new fb2(dc2Var, qb2Var, z), new u(18));
        if (pairG2 != null) {
            eg3VarArr[((Integer) pairG2.second).intValue()] = (eg3) pairG2.first;
        }
        if (pairG2 == null) {
            str = null;
        } else {
            eg3 eg3Var2 = (eg3) pairG2.first;
            str = eg3Var2.a.d[eg3Var2.b[0]].c;
        }
        int i30 = 3;
        Pair pairG3 = dc2.g(3, h76Var, iArr4, new j(21, (Object) qb2Var, str), new u(20));
        if (pairG3 != null) {
            eg3VarArr[((Integer) pairG3.second).intValue()] = (eg3) pairG3.first;
        }
        int i31 = 0;
        while (i31 < i27) {
            int i32 = iArr10[i31];
            if (i32 == i28 || i32 == 1 || i32 == i30) {
                i6 = i31;
            } else {
                xga xgaVar4 = xgaVarArr[i31];
                int[][] iArr11 = iArr4[i31];
                int i33 = i24;
                int i34 = i33;
                vga vgaVar2 = null;
                mb2 mb2Var = null;
                while (i33 < xgaVar4.a) {
                    vga vgaVarA2 = xgaVar4.a(i33);
                    int[] iArr12 = iArr11[i33];
                    mb2 mb2Var2 = mb2Var;
                    int i35 = i34;
                    vga vgaVar3 = vgaVar2;
                    int i36 = i24;
                    while (i36 < vgaVarA2.a) {
                        int i37 = i31;
                        if (dc2.d(iArr12[i36], qb2Var.K)) {
                            vgaVar = vgaVarA2;
                            mb2 mb2Var3 = new mb2(vgaVarA2.d[i36], iArr12[i36]);
                            if (mb2Var2 != null) {
                                i7 = i33;
                                if (ri1.a.e(mb2Var3.b, mb2Var2.b).e(mb2Var3.a, mb2Var2.a).g() > 0) {
                                }
                            } else {
                                i7 = i33;
                            }
                            mb2Var2 = mb2Var3;
                            i35 = i36;
                            vgaVar3 = vgaVar;
                        } else {
                            vgaVar = vgaVarA2;
                            i7 = i33;
                        }
                        i36++;
                        i31 = i37;
                        vgaVarA2 = vgaVar;
                        i33 = i7;
                    }
                    i33++;
                    vgaVar2 = vgaVar3;
                    i34 = i35;
                    mb2Var = mb2Var2;
                }
                i6 = i31;
                eg3VarArr[i6] = vgaVar2 == null ? null : new eg3(i24, vgaVar2, new int[]{i34});
            }
            i31 = i6 + 1;
            i2 = i2;
            i24 = 0;
            i30 = 3;
            i28 = 2;
        }
        int i38 = i2;
        Object obj2 = null;
        int i39 = h76Var.a;
        xga[] xgaVarArr2 = h76Var.c;
        HashMap map = new HashMap();
        for (int i40 = 0; i40 < i39; i40++) {
            dc2.a(xgaVarArr2[i40], qb2Var, map);
        }
        dc2.a(h76Var.f, qb2Var, map);
        for (int i41 = 0; i41 < i39; i41++) {
            iha ihaVar = (iha) map.get(Integer.valueOf(h76Var.b[i41]));
            if (ihaVar != null) {
                vga vgaVar4 = ihaVar.a;
                ImmutableList immutableList = ihaVar.b;
                if (immutableList.isEmpty()) {
                    eg3Var = null;
                } else {
                    int iIndexOf = xgaVarArr2[i41].b.indexOf(vgaVar4);
                    if (iIndexOf < 0) {
                        iIndexOf = -1;
                    }
                    if (iIndexOf != -1) {
                        eg3Var = new eg3(0, vgaVar4, a.f(immutableList));
                    } else {
                        eg3Var = null;
                    }
                }
                eg3VarArr[i41] = eg3Var;
            }
        }
        int i42 = h76Var.a;
        for (int i43 = 0; i43 < i42; i43++) {
            xga xgaVar5 = h76Var.c[i43];
            Map map2 = (Map) qb2Var.N.get(i43);
            if (map2 != null && map2.containsKey(xgaVar5)) {
                Map map3 = (Map) qb2Var.N.get(i43);
                if (map3 != null) {
                }
                eg3VarArr[i43] = null;
            }
        }
        for (int i44 = 0; i44 < i27; i44++) {
            int i45 = h76Var.b[i44];
            if (qb2Var.O.get(i44) || qb2Var.z.contains(Integer.valueOf(i45))) {
                eg3VarArr[i44] = null;
            }
        }
        mf9 mf9Var = dc2Var.e;
        jna.i(dc2Var.b);
        mf9Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i46 = 0;
        while (i46 < eg3VarArr.length) {
            eg3 eg3Var3 = eg3VarArr[i46];
            if (eg3Var3 == null || eg3Var3.b.length <= 1) {
                obj = obj2;
                arrayList.add(obj);
            } else {
                ev4 ev4VarBuilder = ImmutableList.builder();
                ev4VarBuilder.d(new yf(0L, 0L));
                arrayList.add(ev4VarBuilder);
                obj = obj2;
            }
            i46++;
            obj2 = obj;
        }
        int length4 = eg3VarArr.length;
        long[][] jArr = new long[length4][];
        for (int i47 = 0; i47 < eg3VarArr.length; i47++) {
            eg3 eg3Var4 = eg3VarArr[i47];
            if (eg3Var4 == null) {
                jArr[i47] = new long[0];
            } else {
                int[] iArr13 = eg3Var4.b;
                jArr[i47] = new long[iArr13.length];
                for (int i48 = 0; i48 < iArr13.length; i48++) {
                    long j = eg3Var4.a.d[iArr13[i48]].f3847h;
                    long[] jArr2 = jArr[i47];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i48] = j;
                }
                Arrays.sort(jArr[i47]);
            }
        }
        int[] iArr14 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i49 = 0; i49 < length4; i49++) {
            long[] jArr4 = jArr[i49];
            jArr3[i49] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        ag.d(arrayList, jArr3);
        c2 c2VarNatural = c2.natural();
        c2VarNatural.getClass();
        pu5 pu5VarX = new nq6(c2VarNatural).c().X();
        int i50 = 0;
        while (i50 < length4) {
            long[] jArr5 = jArr[i50];
            if (jArr5.length <= 1) {
                i5 = length4;
                iArr = iArr14;
            } else {
                int length5 = jArr5.length;
                double[] dArr = new double[length5];
                int i51 = 0;
                while (true) {
                    long[] jArr6 = jArr[i50];
                    i5 = length4;
                    double dLog = 0.0d;
                    if (i51 >= jArr6.length) {
                        break;
                    }
                    int[] iArr15 = iArr14;
                    long j2 = jArr6[i51];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i51] = dLog;
                    i51++;
                    length4 = i5;
                    iArr14 = iArr15;
                }
                iArr = iArr14;
                int i52 = length5 - 1;
                double d = dArr[i52] - dArr[0];
                int i53 = 0;
                while (i53 < i52) {
                    double d2 = dArr[i53];
                    i53++;
                    pu5VarX.put(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i53]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i50));
                    d = d;
                }
            }
            i50++;
            length4 = i5;
            iArr14 = iArr;
        }
        int[] iArr16 = iArr14;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(pu5VarX.values());
        for (int i54 = 0; i54 < immutableListCopyOf.size(); i54++) {
            int iIntValue = ((Integer) immutableListCopyOf.get(i54)).intValue();
            int i55 = iArr16[iIntValue] + 1;
            iArr16[iIntValue] = i55;
            jArr3[iIntValue] = jArr[iIntValue][i55];
            ag.d(arrayList, jArr3);
        }
        for (int i56 = 0; i56 < eg3VarArr.length; i56++) {
            if (arrayList.get(i56) != null) {
                jArr3[i56] = jArr3[i56] * 2;
            }
        }
        ag.d(arrayList, jArr3);
        ev4 ev4VarBuilder2 = ImmutableList.builder();
        for (int i57 = 0; i57 < arrayList.size(); i57++) {
            ev4 ev4Var = (ev4) arrayList.get(i57);
            ev4VarBuilder2.d(ev4Var == null ? ImmutableList.of() : ev4Var.b());
        }
        ImmutableList immutableListB = ev4VarBuilder2.b();
        gg3[] gg3VarArr = new gg3[eg3VarArr.length];
        for (int i58 = 0; i58 < eg3VarArr.length; i58++) {
            eg3 eg3Var5 = eg3VarArr[i58];
            if (eg3Var5 != null) {
                int[] iArr17 = eg3Var5.b;
                if (iArr17.length != 0) {
                    int length6 = iArr17.length;
                    vga vgaVar5 = eg3Var5.a;
                    if (length6 == 1) {
                        agVar = new ag(1, vgaVar5, new int[]{iArr17[0]});
                    } else {
                        ImmutableList immutableList2 = (ImmutableList) immutableListB.get(i58);
                        ag agVar2 = new ag(0, vgaVar5, iArr17);
                        ImmutableList.copyOf((Collection) immutableList2);
                        agVar = agVar2;
                    }
                    gg3VarArr[i58] = agVar;
                }
            }
        }
        ns8[] ns8VarArr = new ns8[i27];
        for (int i59 = 0; i59 < i27; i59++) {
            ns8VarArr[i59] = (qb2Var.O.get(i59) || qb2Var.z.contains(Integer.valueOf(h76Var.b[i59])) || (h76Var.b[i59] != -2 && gg3VarArr[i59] == null)) ? null : ns8.b;
        }
        if (qb2Var.L) {
            int i60 = -1;
            int i61 = -1;
            int i62 = 0;
            while (true) {
                if (i62 >= h76Var.a) {
                    i3 = -1;
                    z3 = true;
                    break;
                }
                int i63 = h76Var.b[i62];
                gg3 gg3Var = gg3VarArr[i62];
                if ((i63 == 1 || i63 == 2) && gg3Var != null) {
                    int[][] iArr18 = iArr4[i62];
                    int iIndexOf2 = h76Var.c[i62].b.indexOf(gg3Var.getTrackGroup());
                    if (iIndexOf2 < 0) {
                        iIndexOf2 = -1;
                    }
                    int i64 = 0;
                    while (true) {
                        if (i64 >= gg3Var.length()) {
                            i4 = i38;
                            if (i63 != 1) {
                                i3 = -1;
                                if (i60 == -1) {
                                    i60 = i62;
                                    break;
                                }
                                z3 = false;
                                break;
                            }
                            i3 = -1;
                            if (i61 == -1) {
                                i61 = i62;
                                break;
                            }
                            z3 = false;
                            break;
                        }
                        i4 = i38;
                        if ((iArr18[iIndexOf2][gg3Var.getIndexInTrackGroup(i64)] & 32) == i4) {
                            i64++;
                            i38 = i4;
                        }
                    }
                    i62++;
                    i38 = i4;
                } else {
                    i4 = i38;
                }
                i62++;
                i38 = i4;
            }
            if (((i61 == i3 || i60 == i3) ? false : true) & z3) {
                ns8 ns8Var = new ns8(true);
                ns8VarArr[i61] = ns8Var;
                ns8VarArr[i60] = ns8Var;
            }
        }
        Pair pairCreate = Pair.create(ns8VarArr, gg3VarArr);
        gg3[] gg3VarArr2 = (gg3[]) pairCreate.second;
        List[] listArr = new List[gg3VarArr2.length];
        for (int i65 = 0; i65 < gg3VarArr2.length; i65++) {
            gg3 gg3Var2 = gg3VarArr2[i65];
            listArr[i65] = gg3Var2 != null ? ImmutableList.of(gg3Var2) : ImmutableList.of();
        }
        int i66 = 4;
        ev4 ev4Var2 = new ev4(4);
        int i67 = 0;
        while (true) {
            int i68 = h76Var.a;
            xga[] xgaVarArr3 = h76Var.c;
            if (i67 >= i68) {
                break;
            }
            xga xgaVar6 = xgaVarArr3[i67];
            List list = listArr[i67];
            int i69 = 0;
            while (i69 < xgaVar6.a) {
                vga vgaVarA3 = xgaVar6.a(i69);
                int i70 = xgaVarArr3[i67].a(i69).a;
                int[] iArr19 = new int[i70];
                int i71 = 0;
                for (int i72 = 0; i72 < i70; i72++) {
                    if ((h76Var.e[i67][i69][i72] & 7) == i66) {
                        iArr19[i71] = i72;
                        i71++;
                    }
                }
                int[] iArrCopyOf = Arrays.copyOf(iArr19, i71);
                List[] listArr2 = listArr;
                String str2 = null;
                int i73 = 0;
                boolean z4 = false;
                int i74 = 0;
                int iMin = 16;
                while (i73 < iArrCopyOf.length) {
                    String str3 = xgaVarArr3[i67].a(i69).d[iArrCopyOf[i73]].l;
                    int i75 = i74 + 1;
                    if (i74 == 0) {
                        str2 = str3;
                    } else {
                        z4 = (!iya.a(str2, str3)) | z4;
                    }
                    iMin = Math.min(iMin, h76Var.e[i67][i69][i73] & 24);
                    i73++;
                    i74 = i75;
                }
                if (z4) {
                    iMin = Math.min(iMin, h76Var.d[i67]);
                }
                boolean z5 = iMin != 0;
                int i76 = vgaVarA3.a;
                int[] iArr20 = new int[i76];
                boolean[] zArr = new boolean[i76];
                for (int i77 = 0; i77 < vgaVarA3.a; i77++) {
                    iArr20[i77] = h76Var.e[i67][i69][i77] & 7;
                    int i78 = 0;
                    while (true) {
                        if (i78 >= list.size()) {
                            z2 = false;
                            break;
                        }
                        gg3 gg3Var3 = (gg3) list.get(i78);
                        if (gg3Var3.getTrackGroup().equals(vgaVarA3) && gg3Var3.indexOf(i77) != -1) {
                            z2 = true;
                            break;
                        }
                        i78++;
                    }
                    zArr[i77] = z2;
                }
                ev4Var2.d(new xha(vgaVarA3, z5, iArr20, zArr));
                i69++;
                listArr = listArr2;
                i66 = 4;
            }
            i67++;
            i66 = 4;
        }
        xga xgaVar7 = h76Var.f;
        for (int i79 = 0; i79 < xgaVar7.a; i79++) {
            vga vgaVarA4 = xgaVar7.a(i79);
            int[] iArr21 = new int[vgaVarA4.a];
            Arrays.fill(iArr21, 0);
            ev4Var2.d(new xha(vgaVarA4, false, iArr21, new boolean[vgaVarA4.a]));
        }
        rha rhaVar = new rha((ns8[]) pairCreate.first, (gg3[]) pairCreate.second, new yha(ev4Var2.b()), h76Var);
        for (gg3 gg3Var4 : (gg3[]) rhaVar.e) {
            if (gg3Var4 != null) {
                gg3Var4.onPlaybackSpeed(f);
            }
        }
        return rhaVar;
    }

    public final void h() {
        ke6 ke6Var = this.a;
        if (ke6Var instanceof la1) {
            long j = this.f.d;
            if (j == C.TIME_UNSET) {
                j = Long.MIN_VALUE;
            }
            la1 la1Var = (la1) ke6Var;
            la1Var.e = 0L;
            la1Var.f = j;
        }
    }
}
