package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;
import com.google.common.primitives.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class le6 {
    public final je6 a;
    public final Object b;
    public final w49[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public oe6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean[] f3558i;
    public final tg0[] j;
    public final cc2 k;
    public final yf6 l;
    public le6 m;
    public wga n;
    public rha o;
    public long p;

    public le6(tg0[] tg0VarArr, long j, cc2 cc2Var, e52 e52Var, yf6 yf6Var, oe6 oe6Var, rha rhaVar) {
        this.j = tg0VarArr;
        this.p = j;
        this.k = cc2Var;
        this.l = yf6Var;
        xe6 xe6Var = oe6Var.a;
        this.b = xe6Var.a;
        this.g = oe6Var;
        this.n = wga.d;
        this.o = rhaVar;
        this.c = new w49[tg0VarArr.length];
        this.f3558i = new boolean[tg0VarArr.length];
        long j2 = oe6Var.b;
        long j3 = oe6Var.d;
        boolean z = oe6Var.f;
        yf6Var.getClass();
        Object obj = xe6Var.a;
        int i2 = g18.k;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        xe6 xe6VarA = xe6Var.a(pair.second);
        wf6 wf6Var = (wf6) ((HashMap) yf6Var.d).get(obj2);
        wf6Var.getClass();
        ((HashSet) yf6Var.f).add(wf6Var);
        uf6 uf6Var = (uf6) ((HashMap) yf6Var.e).get(wf6Var);
        if (uf6Var != null) {
            uf6Var.a.e(uf6Var.b);
        }
        wf6Var.c.add(xe6VarA);
        je6 je6VarB = wf6Var.a.b(xe6VarA, e52Var, j2);
        ((IdentityHashMap) yf6Var.c).put(je6VarB, wf6Var);
        yf6Var.f();
        this.a = j3 != C.TIME_UNSET ? new ka1(je6VarB, !z, 0L, j3) : je6VarB;
    }

    public final long a(rha rhaVar, long j, boolean z, boolean[] zArr) {
        tg0[] tg0VarArr;
        w49[] w49VarArr;
        int i2 = 0;
        while (true) {
            boolean z2 = true;
            if (i2 >= rhaVar.b) {
                break;
            }
            if (z || !rhaVar.g(this.o, i2)) {
                z2 = false;
            }
            this.f3558i[i2] = z2;
            i2++;
        }
        int i3 = 0;
        while (true) {
            tg0VarArr = this.j;
            int length = tg0VarArr.length;
            w49VarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (tg0VarArr[i3].b == -2) {
                w49VarArr[i3] = null;
            }
            i3++;
        }
        b();
        this.o = rhaVar;
        c();
        long jD = this.a.d((fg3[]) rhaVar.e, this.f3558i, this.c, zArr, j);
        for (int i4 = 0; i4 < tg0VarArr.length; i4++) {
            if (tg0VarArr[i4].b == -2 && this.o.l(i4)) {
                w49VarArr[i4] = new l83();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < w49VarArr.length; i5++) {
            if (w49VarArr[i5] != null) {
                bxb.m(rhaVar.l(i5));
                if (tg0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                bxb.m(((fg3[]) rhaVar.e)[i5] == null);
            }
        }
        return jD;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i2 = 0;
        while (true) {
            rha rhaVar = this.o;
            if (i2 >= rhaVar.b) {
                return;
            }
            boolean zL = rhaVar.l(i2);
            fg3 fg3Var = ((fg3[]) this.o.e)[i2];
            if (zL && fg3Var != null) {
                fg3Var.disable();
            }
            i2++;
        }
    }

    public final void c() {
        if (this.m != null) {
            return;
        }
        int i2 = 0;
        while (true) {
            rha rhaVar = this.o;
            if (i2 >= rhaVar.b) {
                return;
            }
            boolean zL = rhaVar.l(i2);
            fg3 fg3Var = ((fg3[]) this.o.e)[i2];
            if (zL && fg3Var != null) {
                fg3Var.enable();
            }
            i2++;
        }
    }

    public final long d() {
        if (!this.e) {
            return this.g.b;
        }
        long bufferedPositionUs = this.f ? this.a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.g.e : bufferedPositionUs;
    }

    public final long e() {
        return this.g.b + this.p;
    }

    public final void f(float f, lda ldaVar, boolean z) {
        this.e = true;
        this.n = this.a.getTrackGroups();
        rha rhaVarJ = j(f, ldaVar, z);
        oe6 oe6Var = this.g;
        long jMax = oe6Var.b;
        long j = oe6Var.e;
        if (j != C.TIME_UNSET && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = a(rhaVarJ, jMax, false, new boolean[this.j.length]);
        long j2 = this.p;
        oe6 oe6Var2 = this.g;
        this.p = (oe6Var2.b - jA) + j2;
        this.g = oe6Var2.b(jA);
    }

    public final boolean g() {
        if (this.e) {
            return !this.f || this.a.getBufferedPositionUs() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.e) {
            return g() || d() - this.g.b >= C.TIME_UNSET;
        }
        return false;
    }

    public final void i() {
        b();
        je6 je6Var = this.a;
        try {
            boolean z = je6Var instanceof ka1;
            yf6 yf6Var = this.l;
            if (z) {
                yf6Var.l(((ka1) je6Var).a);
            } else {
                yf6Var.l(je6Var);
            }
        } catch (RuntimeException e) {
            te6.c0("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final rha j(float f, lda ldaVar, boolean z) {
        pb2 pb2Var;
        boolean z2;
        String str;
        int[] iArr;
        wga[] wgaVarArr;
        Point point;
        String languageTag;
        boolean z3;
        int i2;
        int[] iArr2;
        Object obj;
        int i3;
        uga ugaVar;
        wga wgaVar;
        CaptioningManager captioningManager;
        Locale locale;
        Point point2;
        int[] iArr3;
        cc2 cc2Var = this.k;
        tg0[] tg0VarArr = this.j;
        wga wgaVar2 = this.n;
        cc2Var.getClass();
        int i4 = 1;
        int[] iArr4 = new int[tg0VarArr.length + 1];
        int length = tg0VarArr.length + 1;
        uga[][] ugaVarArr = new uga[length][];
        int[][][] iArr5 = new int[tg0VarArr.length + 1][][];
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = wgaVar2.a;
            ugaVarArr[i5] = new uga[i6];
            iArr5[i5] = new int[i6][];
        }
        int length2 = tg0VarArr.length;
        int[] iArr6 = new int[length2];
        for (int i7 = 0; i7 < length2; i7++) {
            iArr6[i7] = tg0VarArr[i7].y();
        }
        int i8 = 0;
        while (i8 < wgaVar2.a) {
            uga ugaVarA = wgaVar2.a(i8);
            int i9 = ugaVarA.c == 5 ? i4 : 0;
            int length3 = tg0VarArr.length;
            int i10 = i4;
            int i11 = 0;
            int i12 = 0;
            while (i11 < tg0VarArr.length) {
                tg0 tg0Var = tg0VarArr[i11];
                wga wgaVar3 = wgaVar2;
                int[] iArr7 = iArr4;
                int i13 = i4;
                int iMax = 0;
                for (int i14 = 0; i14 < ugaVarA.a; i14++) {
                    iMax = Math.max(iMax, tg0Var.x(ugaVarA.d[i14]) & 7);
                }
                int i15 = iArr7[i11] == 0 ? i13 : 0;
                if (iMax > i12 || (iMax == i12 && i9 != 0 && i10 == 0 && i15 != 0)) {
                    i12 = iMax;
                    i10 = i15;
                    length3 = i11;
                }
                i11++;
                i4 = i13;
                wgaVar2 = wgaVar3;
                iArr4 = iArr7;
            }
            wga wgaVar4 = wgaVar2;
            int[] iArr8 = iArr4;
            int i16 = i4;
            if (length3 == tg0VarArr.length) {
                iArr3 = new int[ugaVarA.a];
            } else {
                tg0 tg0Var2 = tg0VarArr[length3];
                int[] iArr9 = new int[ugaVarA.a];
                for (int i17 = 0; i17 < ugaVarA.a; i17++) {
                    iArr9[i17] = tg0Var2.x(ugaVarA.d[i17]);
                }
                iArr3 = iArr9;
            }
            int i18 = iArr8[length3];
            ugaVarArr[length3][i18] = ugaVarA;
            iArr5[length3][i18] = iArr3;
            iArr8[length3] = i18 + 1;
            i8++;
            i4 = i16;
            wgaVar2 = wgaVar4;
            iArr4 = iArr8;
        }
        int[] iArr10 = iArr4;
        int i19 = i4;
        wga[] wgaVarArr2 = new wga[tg0VarArr.length];
        String[] strArr = new String[tg0VarArr.length];
        int[] iArr11 = new int[tg0VarArr.length];
        for (int i20 = 0; i20 < tg0VarArr.length; i20++) {
            int i21 = iArr10[i20];
            wgaVarArr2[i20] = new wga((uga[]) jya.Q(ugaVarArr[i20], i21));
            iArr5[i20] = (int[][]) jya.Q(iArr5[i20], i21);
            strArr[i20] = tg0VarArr[i20].g();
            iArr11[i20] = tg0VarArr[i20].b;
        }
        g76 g76Var = new g76(iArr11, wgaVarArr2, iArr6, iArr5, new wga((uga[]) jya.Q(ugaVarArr[tg0VarArr.length], iArr10[tg0VarArr.length])));
        synchronized (cc2Var.c) {
            pb2Var = cc2Var.f;
        }
        if (pb2Var.y && jya.a >= 32 && cc2Var.g == null) {
            cc2Var.g = new tb2(cc2Var.d, cc2Var);
        }
        int i22 = g76Var.a;
        Context context = cc2Var.d;
        dg3[] dg3VarArr = new dg3[i22];
        int i23 = 0;
        while (true) {
            if (i23 >= g76Var.a) {
                z2 = 0;
                break;
            }
            if (2 == iArr11[i23] && wgaVarArr2[i23].a > 0) {
                z2 = i19;
                break;
            }
            i23++;
        }
        Pair pairF = cc2.f(i19, g76Var, iArr5, new eb2(z2, cc2Var, pb2Var, iArr6), new u(17));
        if (pairF != null) {
            dg3VarArr[((Integer) pairF.second).intValue()] = (dg3) pairF.first;
        }
        if (pairF == null) {
            str = null;
        } else {
            dg3 dg3Var = (dg3) pairF.first;
            str = dg3Var.a.d[dg3Var.b[0]].d;
        }
        pb2Var.o.getClass();
        Object obj2 = null;
        if (!pb2Var.g || context == null) {
            iArr = iArr11;
            wgaVarArr = wgaVarArr2;
            point = null;
        } else {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.getClass();
                display = windowManager.getDefaultDisplay();
            }
            int i24 = jya.a;
            if (display.getDisplayId() == 0 && jya.N(context)) {
                String strD = i24 < 28 ? jya.D("sys.display-size") : jya.D("vendor.display-size");
                if (TextUtils.isEmpty(strD)) {
                    iArr = iArr11;
                    wgaVarArr = wgaVarArr2;
                } else {
                    try {
                        iArr = iArr11;
                        wgaVarArr = wgaVarArr2;
                        try {
                            String[] strArrSplit = strD.trim().split("x", -1);
                            if (strArrSplit.length == 2) {
                                int i25 = Integer.parseInt(strArrSplit[0]);
                                int i26 = Integer.parseInt(strArrSplit[1]);
                                if (i25 > 0 && i26 > 0) {
                                    point = new Point(i25, i26);
                                }
                            }
                        } catch (NumberFormatException unused) {
                        }
                    } catch (NumberFormatException unused2) {
                        iArr = iArr11;
                        wgaVarArr = wgaVarArr2;
                    }
                    te6.b0("Util", "Invalid display size: " + strD);
                }
                if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                    point2 = new Point(3840, 2160);
                }
                point = point2;
            } else {
                iArr = iArr11;
                wgaVarArr = wgaVarArr2;
            }
            point2 = new Point();
            if (i24 >= 23) {
                Display.Mode mode = display.getMode();
                point2.x = mode.getPhysicalWidth();
                point2.y = mode.getPhysicalHeight();
            } else {
                display.getRealSize(point2);
            }
            point = point2;
        }
        int i27 = 2;
        Pair pairF2 = cc2.f(2, g76Var, iArr5, new p91(pb2Var, str, iArr6, point), new u(15));
        int i28 = 4;
        Pair pairF3 = pairF2 == null ? cc2.f(4, g76Var, iArr5, new l52(pb2Var, i27), new u(19)) : null;
        if (pairF3 != null) {
            dg3VarArr[((Integer) pairF3.second).intValue()] = (dg3) pairF3.first;
        } else if (pairF2 != null) {
            dg3VarArr[((Integer) pairF2.second).intValue()] = (dg3) pairF2.first;
        }
        if (!pb2Var.q || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            languageTag = null;
        } else {
            int i29 = jya.a;
            languageTag = locale.toLanguageTag();
        }
        int i30 = 3;
        Pair pairF4 = cc2.f(3, g76Var, iArr5, new cd(pb2Var, str, 5, languageTag), new u(13));
        if (pairF4 != null) {
            dg3VarArr[((Integer) pairF4.second).intValue()] = (dg3) pairF4.first;
        }
        int i31 = 0;
        while (i31 < i22) {
            int i32 = iArr[i31];
            if (i32 == 2 || i32 == 1 || i32 == i30 || i32 == i28) {
                i3 = i31;
            } else {
                wga wgaVar5 = wgaVarArr[i31];
                int[][] iArr12 = iArr5[i31];
                uga ugaVar2 = null;
                lb2 lb2Var = null;
                int i33 = 0;
                int i34 = 0;
                while (i33 < wgaVar5.a) {
                    uga ugaVarA2 = wgaVar5.a(i33);
                    int[] iArr13 = iArr12[i33];
                    lb2 lb2Var2 = lb2Var;
                    uga ugaVar3 = ugaVar2;
                    int i35 = i34;
                    int i36 = 0;
                    while (i36 < ugaVarA2.a) {
                        int i37 = i31;
                        if (tg0.j(iArr13[i36], pb2Var.z)) {
                            ugaVar = ugaVarA2;
                            lb2 lb2Var3 = new lb2(ugaVarA2.d[i36], iArr13[i36]);
                            if (lb2Var2 != null) {
                                wgaVar = wgaVar5;
                                if (ri1.a.e(lb2Var3.b, lb2Var2.b).e(lb2Var3.a, lb2Var2.a).g() > 0) {
                                }
                            } else {
                                wgaVar = wgaVar5;
                            }
                            lb2Var2 = lb2Var3;
                            i35 = i36;
                            ugaVar3 = ugaVar;
                        } else {
                            ugaVar = ugaVarA2;
                            wgaVar = wgaVar5;
                        }
                        i36++;
                        i31 = i37;
                        ugaVarA2 = ugaVar;
                        wgaVar5 = wgaVar;
                    }
                    i33++;
                    i34 = i35;
                    ugaVar2 = ugaVar3;
                    lb2Var = lb2Var2;
                }
                i3 = i31;
                dg3VarArr[i3] = ugaVar2 == null ? null : new dg3(ugaVar2, i34);
            }
            i31 = i3 + 1;
            i30 = 3;
            i28 = 4;
        }
        int i38 = g76Var.a;
        wga[] wgaVarArr3 = g76Var.c;
        HashMap map = new HashMap();
        for (int i39 = 0; i39 < i38; i39++) {
            cc2.a(wgaVarArr3[i39], pb2Var, map);
        }
        cc2.a(g76Var.f, pb2Var, map);
        for (int i40 = 0; i40 < i38; i40++) {
            hha hhaVar = (hha) map.get(Integer.valueOf(g76Var.b[i40]));
            if (hhaVar != null) {
                uga ugaVar4 = hhaVar.a;
                ImmutableList immutableList = hhaVar.b;
                dg3VarArr[i40] = (immutableList.isEmpty() || wgaVarArr3[i40].b(ugaVar4) == -1) ? null : new dg3(ugaVar4, a.f(immutableList));
            }
        }
        int i41 = g76Var.a;
        for (int i42 = 0; i42 < i41; i42++) {
            wga wgaVar6 = g76Var.c[i42];
            Map map2 = (Map) pb2Var.B.get(i42);
            if (map2 != null && map2.containsKey(wgaVar6)) {
                Map map3 = (Map) pb2Var.B.get(i42);
                if (map3 != null && map3.get(wgaVar6) != null) {
                    j2b.c();
                    return null;
                }
                dg3VarArr[i42] = null;
            }
        }
        for (int i43 = 0; i43 < i22; i43++) {
            int i44 = g76Var.b[i43];
            if (pb2Var.C.get(i43) || pb2Var.t.contains(Integer.valueOf(i44))) {
                dg3VarArr[i43] = null;
            }
        }
        ib9 ib9Var = cc2Var.e;
        m62 m62Var = cc2Var.b;
        bxb.n(m62Var);
        ib9Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i45 = 0;
        while (i45 < dg3VarArr.length) {
            dg3 dg3Var2 = dg3VarArr[i45];
            if (dg3Var2 == null || dg3Var2.b.length <= 1) {
                obj = obj2;
                arrayList.add(obj);
            } else {
                ev4 ev4VarBuilder = ImmutableList.builder();
                ev4VarBuilder.d(new xf(0L, 0L));
                arrayList.add(ev4VarBuilder);
                obj = obj2;
            }
            i45++;
            obj2 = obj;
        }
        int length4 = dg3VarArr.length;
        long[][] jArr = new long[length4][];
        for (int i46 = 0; i46 < dg3VarArr.length; i46++) {
            dg3 dg3Var3 = dg3VarArr[i46];
            if (dg3Var3 == null) {
                jArr[i46] = new long[0];
            } else {
                int[] iArr14 = dg3Var3.b;
                jArr[i46] = new long[iArr14.length];
                for (int i47 = 0; i47 < iArr14.length; i47++) {
                    long j = dg3Var3.a.d[iArr14[i47]].j;
                    long[] jArr2 = jArr[i46];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i47] = j;
                }
                Arrays.sort(jArr[i46]);
            }
        }
        int[] iArr15 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i48 = 0; i48 < length4; i48++) {
            long[] jArr4 = jArr[i48];
            jArr3[i48] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        zf.i(arrayList, jArr3);
        c2 c2VarNatural = c2.natural();
        c2VarNatural.getClass();
        pu5 pu5VarX = new nq6(c2VarNatural).c().X();
        int i49 = 0;
        while (i49 < length4) {
            long[] jArr5 = jArr[i49];
            if (jArr5.length <= 1) {
                i2 = length4;
                iArr2 = iArr15;
            } else {
                int length5 = jArr5.length;
                double[] dArr = new double[length5];
                int i50 = 0;
                while (true) {
                    long[] jArr6 = jArr[i49];
                    i2 = length4;
                    double dLog = 0.0d;
                    if (i50 >= jArr6.length) {
                        break;
                    }
                    int[] iArr16 = iArr15;
                    long j2 = jArr6[i50];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i50] = dLog;
                    i50++;
                    length4 = i2;
                    iArr15 = iArr16;
                }
                iArr2 = iArr15;
                int i51 = length5 - 1;
                double d = dArr[i51] - dArr[0];
                int i52 = 0;
                while (i52 < i51) {
                    double d2 = dArr[i52];
                    int i53 = i52 + 1;
                    pu5VarX.put(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i53]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i49));
                    i52 = i53;
                }
            }
            i49++;
            length4 = i2;
            iArr15 = iArr2;
            m62Var = m62Var;
        }
        m62 m62Var2 = m62Var;
        int[] iArr17 = iArr15;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(pu5VarX.values());
        for (int i54 = 0; i54 < immutableListCopyOf.size(); i54++) {
            int iIntValue = ((Integer) immutableListCopyOf.get(i54)).intValue();
            int i55 = iArr17[iIntValue] + 1;
            iArr17[iIntValue] = i55;
            jArr3[iIntValue] = jArr[iIntValue][i55];
            zf.i(arrayList, jArr3);
        }
        for (int i56 = 0; i56 < dg3VarArr.length; i56++) {
            if (arrayList.get(i56) != null) {
                jArr3[i56] = jArr3[i56] * 2;
            }
        }
        zf.i(arrayList, jArr3);
        ev4 ev4VarBuilder2 = ImmutableList.builder();
        for (int i57 = 0; i57 < arrayList.size(); i57++) {
            ev4 ev4Var = (ev4) arrayList.get(i57);
            ev4VarBuilder2.d(ev4Var == null ? ImmutableList.of() : ev4Var.b());
        }
        ImmutableList immutableListB = ev4VarBuilder2.b();
        fg3[] fg3VarArr = new fg3[dg3VarArr.length];
        for (int i58 = 0; i58 < dg3VarArr.length; i58++) {
            dg3 dg3Var4 = dg3VarArr[i58];
            if (dg3Var4 != null) {
                int[] iArr18 = dg3Var4.b;
                if (iArr18.length != 0) {
                    int length6 = iArr18.length;
                    uga ugaVar5 = dg3Var4.a;
                    fg3VarArr[i58] = length6 == 1 ? new kp3(ugaVar5, new int[]{iArr18[0]}) : new zf(ugaVar5, iArr18, m62Var2, 10000L, 25000L, 25000L, (ImmutableList) immutableListB.get(i58));
                }
            }
        }
        ms8[] ms8VarArr = new ms8[i22];
        for (int i59 = 0; i59 < i22; i59++) {
            ms8VarArr[i59] = (pb2Var.C.get(i59) || pb2Var.t.contains(Integer.valueOf(g76Var.b[i59])) || (g76Var.b[i59] != -2 && fg3VarArr[i59] == null)) ? null : ms8.c;
        }
        pb2Var.o.getClass();
        Pair pairCreate = Pair.create(ms8VarArr, fg3VarArr);
        fg3[] fg3VarArr2 = (fg3[]) pairCreate.second;
        List[] listArr = new List[fg3VarArr2.length];
        for (int i60 = 0; i60 < fg3VarArr2.length; i60++) {
            fg3 fg3Var = fg3VarArr2[i60];
            listArr[i60] = fg3Var != null ? ImmutableList.of(fg3Var) : ImmutableList.of();
        }
        ev4 ev4Var2 = new ev4(4);
        int i61 = 0;
        while (true) {
            int i62 = g76Var.a;
            wga[] wgaVarArr4 = g76Var.c;
            if (i61 >= i62) {
                break;
            }
            wga wgaVar7 = wgaVarArr4[i61];
            List list = listArr[i61];
            int i63 = 0;
            while (i63 < wgaVar7.a) {
                uga ugaVarA3 = wgaVar7.a(i63);
                int i64 = wgaVarArr4[i61].a(i63).a;
                int[] iArr19 = new int[i64];
                int i65 = 0;
                int i66 = 0;
                while (i65 < i64) {
                    List[] listArr2 = listArr;
                    if ((g76Var.e[i61][i63][i65] & 7) == 4) {
                        iArr19[i66] = i65;
                        i66++;
                    }
                    i65++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] iArrCopyOf = Arrays.copyOf(iArr19, i66);
                int iMin = 16;
                wga wgaVar8 = wgaVar7;
                String str2 = null;
                int i67 = 0;
                boolean z4 = false;
                int i68 = 0;
                while (i67 < iArrCopyOf.length) {
                    String str3 = wgaVarArr4[i61].a(i63).d[iArrCopyOf[i67]].n;
                    int i69 = i68 + 1;
                    if (i68 == 0) {
                        str2 = str3;
                    } else {
                        z4 = (!Objects.equals(str2, str3)) | z4;
                    }
                    iMin = Math.min(iMin, g76Var.e[i61][i63][i67] & 24);
                    i67++;
                    i68 = i69;
                }
                if (z4) {
                    iMin = Math.min(iMin, g76Var.d[i61]);
                }
                boolean z5 = iMin != 0;
                int i70 = ugaVarA3.a;
                int[] iArr20 = new int[i70];
                boolean[] zArr = new boolean[i70];
                for (int i71 = 0; i71 < ugaVarA3.a; i71++) {
                    iArr20[i71] = g76Var.e[i61][i63][i71] & 7;
                    int i72 = 0;
                    while (true) {
                        if (i72 >= list.size()) {
                            z3 = false;
                            break;
                        }
                        fg3 fg3Var2 = (fg3) list.get(i72);
                        if (fg3Var2.getTrackGroup().equals(ugaVarA3) && fg3Var2.indexOf(i71) != -1) {
                            z3 = true;
                            break;
                        }
                        i72++;
                    }
                    zArr[i71] = z3;
                }
                ev4Var2.d(new wha(ugaVarA3, z5, iArr20, zArr));
                i63++;
                listArr = listArr3;
                wgaVar7 = wgaVar8;
            }
            i61++;
        }
        wga wgaVar9 = g76Var.f;
        for (int i73 = 0; i73 < wgaVar9.a; i73++) {
            uga ugaVarA4 = wgaVar9.a(i73);
            int[] iArr21 = new int[ugaVarA4.a];
            Arrays.fill(iArr21, 0);
            ev4Var2.d(new wha(ugaVarA4, false, iArr21, new boolean[ugaVarA4.a]));
        }
        rha rhaVar = new rha((ms8[]) pairCreate.first, (fg3[]) pairCreate.second, new zha(ev4Var2.b()), g76Var);
        for (int i74 = 0; i74 < rhaVar.b; i74++) {
            boolean zL = rhaVar.l(i74);
            fg3[] fg3VarArr3 = (fg3[]) rhaVar.e;
            if (zL) {
                bxb.m(fg3VarArr3[i74] != null || this.j[i74].b == -2);
            } else {
                bxb.m(fg3VarArr3[i74] == null);
            }
        }
        for (fg3 fg3Var3 : (fg3[]) rhaVar.e) {
            if (fg3Var3 != null) {
                fg3Var3.onPlaybackSpeed(f);
                fg3Var3.c(z);
            }
        }
        return rhaVar;
    }

    public final void k() {
        je6 je6Var = this.a;
        if (je6Var instanceof ka1) {
            long j = this.g.d;
            if (j == C.TIME_UNSET) {
                j = Long.MIN_VALUE;
            }
            ka1 ka1Var = (ka1) je6Var;
            ka1Var.e = 0L;
            ka1Var.f = j;
        }
    }
}
