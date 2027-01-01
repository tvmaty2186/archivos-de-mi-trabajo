package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import com.facebook.g0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.f1;
import com.google.common.primitives.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class e02 implements je6, ob9 {
    public final int a;
    public final wj1 b;
    public final m62 c;
    public final b23 d;
    public final mf9 e;
    public final ve9 f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qw5 f2650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e52 f2651i;
    public final wga j;
    public final d02[] k;
    public final k05 l;
    public final rx7 m;
    public final u13 o;
    public final u13 p;
    public he6 q;
    public wl1 t;
    public a02 u;
    public int v;
    public List w;
    public long y;
    public static final Pattern z = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern A = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public boolean x = true;
    public y61[] r = new y61[0];
    public bd3[] s = new bd3[0];
    public final IdentityHashMap n = new IdentityHashMap();

    /* JADX WARN: Code duplicated, block: B:35:0x0162  */
    public e02(int i2, a02 a02Var, ve9 ve9Var, int i3, wj1 wj1Var, m62 m62Var, b23 b23Var, u13 u13Var, mf9 mf9Var, u13 u13Var2, long j, qw5 qw5Var, e52 e52Var, k05 k05Var, gz6 gz6Var, zx7 zx7Var) {
        int i4;
        int i5;
        int[][] iArr;
        boolean[] zArr;
        b[][] bVarArr;
        b[] bVarArrJ;
        if2 if2VarA;
        int i6;
        HashMap map;
        String[] strArr;
        Integer num;
        this.a = i2;
        this.u = a02Var;
        this.f = ve9Var;
        this.v = i3;
        this.b = wj1Var;
        this.c = m62Var;
        this.d = b23Var;
        this.p = u13Var;
        this.e = mf9Var;
        this.o = u13Var2;
        this.g = j;
        this.f2650h = qw5Var;
        this.f2651i = e52Var;
        this.l = k05Var;
        boolean z2 = true;
        this.m = new rx7(a02Var, gz6Var, e52Var);
        int i7 = 0;
        k05Var.getClass();
        this.t = new wl1(ImmutableList.of(), ImmutableList.of());
        bo7 bo7VarA = a02Var.a(i3);
        List list = bo7VarA.d;
        this.w = list;
        List list2 = bo7VarA.c;
        int size = list2.size();
        HashMap map2 = new HashMap(qhc.n(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i8 = 0; i8 < size; i8++) {
            map2.put(Long.valueOf(((mf) list2.get(i8)).a), Integer.valueOf(i8));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i8));
            arrayList.add(arrayList2);
            sparseArray.put(i8, arrayList2);
        }
        int i9 = 0;
        while (i9 < size) {
            mf mfVar = (mf) list2.get(i9);
            List list3 = mfVar.e;
            List list4 = mfVar.f;
            boolean z3 = z2;
            if2 if2VarA2 = a("http://dashif.org/guidelines/trickmode", list3);
            if2VarA2 = if2VarA2 == null ? a("http://dashif.org/guidelines/trickmode", list4) : if2VarA2;
            int iIntValue = (if2VarA2 == null || (num = (Integer) map2.get(Long.valueOf(Long.parseLong(if2VarA2.b)))) == null) ? i9 : num.intValue();
            if (iIntValue == i9 && (if2VarA = a("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = if2VarA.b;
                int i10 = jya.a;
                String[] strArrSplit = str.split(",", -1);
                int length = strArrSplit.length;
                int i11 = i7;
                while (i11 < length) {
                    Integer num2 = (Integer) map2.get(Long.valueOf(Long.parseLong(strArrSplit[i11])));
                    if (num2 != null) {
                        mf mfVar2 = (mf) list2.get(num2.intValue());
                        i6 = size;
                        int i12 = mfVar.b;
                        map = map2;
                        List list5 = mfVar.c;
                        strArr = strArrSplit;
                        int i13 = mfVar2.b;
                        List list6 = mfVar2.c;
                        if (i12 == i13) {
                            if (list5.isEmpty() || list6.isEmpty()) {
                                iIntValue = Math.min(iIntValue, num2.intValue());
                            } else {
                                b bVar = ((ku8) list5.get(0)).a;
                                b bVar2 = ((ku8) list6.get(0)).a;
                                if (Objects.equals(bVar.d, bVar2.d) && bVar.f == bVar2.f) {
                                    iIntValue = Math.min(iIntValue, num2.intValue());
                                }
                            }
                        }
                    } else {
                        i6 = size;
                        map = map2;
                        strArr = strArrSplit;
                    }
                    i11++;
                    size = i6;
                    map2 = map;
                    strArrSplit = strArr;
                }
            }
            int i14 = size;
            HashMap map3 = map2;
            if (iIntValue != i9) {
                List list7 = (List) sparseArray.get(i9);
                List list8 = (List) sparseArray.get(iIntValue);
                list8.addAll(list7);
                sparseArray.put(i9, list8);
                arrayList.remove(list7);
            }
            i9++;
            z2 = z3;
            size = i14;
            map2 = map3;
            i7 = 0;
        }
        boolean z4 = z2;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i15 = 0; i15 < size2; i15++) {
            int[] iArrF = a.f((Collection) arrayList.get(i15));
            iArr2[i15] = iArrF;
            Arrays.sort(iArrF);
        }
        boolean[] zArr2 = new boolean[size2];
        b[][] bVarArr2 = new b[size2][];
        int i16 = 0;
        int i17 = 0;
        while (i16 < size2) {
            int[] iArr3 = iArr2[i16];
            int length2 = iArr3.length;
            int i18 = 0;
            while (true) {
                if (i18 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list9 = ((mf) list2.get(iArr3[i18])).c;
                iArr = iArr2;
                for (int i19 = 0; i19 < list9.size(); i19++) {
                    if (!((ku8) list9.get(i19)).d.isEmpty()) {
                        zArr2[i16] = z4;
                        i17++;
                        break;
                    }
                }
                i18++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i16];
            int length3 = iArr4.length;
            int i20 = 0;
            while (true) {
                if (i20 >= length3) {
                    zArr = zArr2;
                    bVarArr = bVarArr2;
                    bVarArrJ = new b[0];
                    break;
                }
                int i21 = iArr4[i20];
                mf mfVar3 = (mf) list2.get(i21);
                List list10 = ((mf) list2.get(i21)).d;
                int[] iArr5 = iArr4;
                int i22 = 0;
                while (i22 < list10.size()) {
                    if2 if2Var = (if2) list10.get(i22);
                    zArr = zArr2;
                    bVarArr = bVarArr2;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(if2Var.a)) {
                        mx3 mx3Var = new mx3();
                        mx3Var.m = rk6.p(MimeTypes.APPLICATION_CEA608);
                        mx3Var.a = jl5.g(mfVar3.a, ":cea608", new StringBuilder());
                        bVarArrJ = j(if2Var, z, new b(mx3Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(if2Var.a)) {
                        mx3 mx3Var2 = new mx3();
                        mx3Var2.m = rk6.p(MimeTypes.APPLICATION_CEA708);
                        mx3Var2.a = jl5.g(mfVar3.a, ":cea708", new StringBuilder());
                        bVarArrJ = j(if2Var, A, new b(mx3Var2));
                        break;
                    }
                    i22++;
                    bVarArr2 = bVarArr;
                    zArr2 = zArr;
                }
                i20++;
                iArr4 = iArr5;
            }
            bVarArr[i16] = bVarArrJ;
            if (bVarArrJ.length != 0) {
                i17++;
            }
            i16++;
            bVarArr2 = bVarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        b[][] bVarArr3 = bVarArr2;
        int size3 = list.size() + i17 + size2;
        uga[] ugaVarArr = new uga[size3];
        d02[] d02VarArr = new d02[size3];
        int i23 = 0;
        int i24 = 0;
        while (i23 < size2) {
            int[] iArr7 = iArr6[i23];
            ArrayList arrayList3 = new ArrayList();
            for (int i25 : iArr7) {
                arrayList3.addAll(((mf) list2.get(i25)).c);
            }
            int size4 = arrayList3.size();
            b[] bVarArr4 = new b[size4];
            int i26 = 0;
            while (i26 < size4) {
                int i27 = size2;
                b bVar3 = ((ku8) arrayList3.get(i26)).a;
                int i28 = i24;
                mx3 mx3VarA = bVar3.a();
                mx3VarA.L = b23Var.c(bVar3);
                bVarArr4[i26] = new b(mx3VarA);
                i26++;
                size2 = i27;
                i24 = i28;
            }
            int i29 = size2;
            int i30 = i24;
            mf mfVar4 = (mf) list2.get(iArr7[0]);
            long j2 = mfVar4.a;
            String string = j2 != -1 ? Long.toString(j2) : dv9.h("unset:", i23);
            int i31 = i30 + 1;
            if (zArr3[i23]) {
                i4 = i30 + 2;
            } else {
                i4 = i31;
                i31 = -1;
            }
            if (bVarArr3[i23].length != 0) {
                i5 = i4 + 1;
            } else {
                i5 = i4;
                i4 = -1;
            }
            f(wj1Var, bVarArr4);
            List list11 = list2;
            ugaVarArr[i30] = new uga(string, bVarArr4);
            d02VarArr[i30] = new d02(mfVar4.b, 0, iArr7, i30, i31, i4, -1, ImmutableList.of());
            int i32 = -1;
            if (i31 != -1) {
                String strI = do3.i(string, ":emsg");
                mx3 mx3Var3 = new mx3();
                mx3Var3.a = strI;
                mx3Var3.m = rk6.p(MimeTypes.APPLICATION_EMSG);
                ugaVarArr[i31] = new uga(strI, new b(mx3Var3));
                d02VarArr[i31] = new d02(5, 1, iArr7, i30, -1, -1, -1, ImmutableList.of());
                i32 = -1;
            }
            if (i4 != i32) {
                String strI2 = do3.i(string, ":cc");
                d02VarArr[i4] = new d02(3, 1, iArr7, i30, -1, -1, -1, ImmutableList.copyOf(bVarArr3[i23]));
                f(wj1Var, bVarArr3[i23]);
                ugaVarArr[i4] = new uga(strI2, bVarArr3[i23]);
            }
            i23++;
            size2 = i29;
            i24 = i5;
            list2 = list11;
        }
        int i33 = 0;
        while (i33 < list.size()) {
            dd3 dd3Var = (dd3) list.get(i33);
            mx3 mx3Var4 = new mx3();
            mx3Var4.a = dd3Var.a();
            mx3Var4.m = rk6.p(MimeTypes.APPLICATION_EMSG);
            ugaVarArr[i24] = new uga(dd3Var.a() + ":" + i33, new b(mx3Var4));
            d02VarArr[i24] = new d02(5, 2, new int[0], -1, -1, -1, i33, ImmutableList.of());
            i33++;
            i24++;
        }
        Pair pairCreate = Pair.create(new wga(ugaVarArr), d02VarArr);
        this.j = (wga) pairCreate.first;
        this.k = (d02[]) pairCreate.second;
    }

    public static if2 a(String str, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if2 if2Var = (if2) list.get(i2);
            if (str.equals(if2Var.a)) {
                return if2Var;
            }
        }
        return null;
    }

    public static void f(wj1 wj1Var, b[] bVarArr) {
        for (int i2 = 0; i2 < bVarArr.length; i2++) {
            b bVar = bVarArr[i2];
            j82 j82Var = (j82) wj1Var.d;
            if (j82Var.b && j82Var.a.c(bVar)) {
                mx3 mx3VarA = bVar.a();
                String str = bVar.k;
                mx3VarA.m = rk6.p("application/x-media3-cues");
                mx3VarA.I = j82Var.a.l(bVar);
                StringBuilder sb = new StringBuilder();
                sb.append(bVar.n);
                sb.append(str != null ? " ".concat(str) : "");
                mx3VarA.j = sb.toString();
                mx3VarA.r = Long.MAX_VALUE;
                bVar = new b(mx3VarA);
            }
            bVarArr[i2] = bVar;
        }
    }

    public static b[] j(if2 if2Var, Pattern pattern, b bVar) {
        String str = if2Var.b;
        if (str == null) {
            return new b[]{bVar};
        }
        int i2 = jya.a;
        String[] strArrSplit = str.split(";", -1);
        b[] bVarArr = new b[strArrSplit.length];
        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
            Matcher matcher = pattern.matcher(strArrSplit[i3]);
            if (!matcher.matches()) {
                return new b[]{bVar};
            }
            int i4 = Integer.parseInt(matcher.group(1));
            mx3 mx3VarA = bVar.a();
            mx3VarA.a = bVar.a + ":" + i4;
            mx3VarA.H = i4;
            mx3VarA.d = matcher.group(2);
            bVarArr[i3] = new b(mx3VarA);
        }
        return bVarArr;
    }

    @Override // defpackage.je6
    public final void b(long j) throws Throwable {
        long j2;
        for (y61 y61Var : this.r) {
            if (!y61Var.k()) {
                u49 u49Var = y61Var.m;
                int i2 = u49Var.q;
                u49Var.g(j, true);
                u49 u49Var2 = y61Var.m;
                int i3 = u49Var2.q;
                if (i3 > i2) {
                    synchronized (u49Var2) {
                        j2 = u49Var2.p == 0 ? Long.MIN_VALUE : u49Var2.n[u49Var2.r];
                    }
                    int i4 = 0;
                    while (true) {
                        u49[] u49VarArr = y61Var.n;
                        if (i4 >= u49VarArr.length) {
                            break;
                        }
                        u49VarArr[i4].g(j2, y61Var.d[i4]);
                        i4++;
                    }
                }
                int iMin = Math.min(y61Var.o(i3, 0), y61Var.u);
                if (iMin > 0) {
                    jya.T(y61Var.k, 0, iMin);
                    y61Var.u -= iMin;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    @Override // defpackage.je6
    public final long c(long j, o99 o99Var) {
        long jG;
        int i2 = 0;
        for (y61 y61Var : this.r) {
            if (y61Var.a == 2) {
                y62[] y62VarArr = y61Var.e.f37i;
                int length = y62VarArr.length;
                while (i2 < length) {
                    y62 y62Var = y62VarArr[i2];
                    k02 k02Var = (k02) y62Var.g;
                    long j2 = y62Var.c;
                    k02 k02Var2 = (k02) y62Var.g;
                    if (k02Var != null) {
                        long jE = y62Var.e();
                        if (jE != 0) {
                            bxb.n(k02Var2);
                            long jK = k02Var2.k(j, y62Var.b) + j2;
                            long jG2 = y62Var.g(jK);
                            if (jG2 >= j) {
                                jG = jG2;
                            } else {
                                if (jE != -1) {
                                    bxb.n(k02Var2);
                                    if (jK >= ((k02Var2.v() + j2) + jE) - 1) {
                                        jG = jG2;
                                    }
                                }
                                jG = y62Var.g(jK + 1);
                            }
                            return o99Var.a(j, jG2, jG);
                        }
                    }
                    i2++;
                    j = j;
                }
                break;
            }
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.je6
    public final long d(fg3[] fg3VarArr, boolean[] zArr, w49[] w49VarArr, boolean[] zArr2, long j) throws Throwable {
        int i2;
        boolean z2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        uga ugaVarA;
        int i6;
        qx7 qx7Var;
        boolean z3;
        int[] iArr2 = new int[fg3VarArr.length];
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= fg3VarArr.length) {
                break;
            }
            fg3 fg3Var = fg3VarArr[i8];
            if (fg3Var != null) {
                iArr2[i8] = this.j.b(fg3Var.getTrackGroup());
            } else {
                iArr2[i8] = -1;
            }
            i8++;
        }
        for (int i9 = 0; i9 < fg3VarArr.length; i9++) {
            if (fg3VarArr[i9] == null || !zArr[i9]) {
                w49 w49Var = w49VarArr[i9];
                if (w49Var instanceof y61) {
                    ((y61) w49Var).p(this);
                } else if (w49Var instanceof x61) {
                    x61 x61Var = (x61) w49Var;
                    boolean[] zArr3 = x61Var.e.d;
                    int i10 = x61Var.c;
                    bxb.m(zArr3[i10]);
                    zArr3[i10] = false;
                }
                w49VarArr[i9] = null;
            }
        }
        int i11 = 0;
        while (true) {
            z2 = true;
            if (i11 >= fg3VarArr.length) {
                break;
            }
            w49 w49Var2 = w49VarArr[i11];
            if ((w49Var2 instanceof l83) || (w49Var2 instanceof x61)) {
                int iE = e(i11, iArr2);
                if (iE == -1) {
                    z3 = w49VarArr[i11] instanceof l83;
                } else {
                    w49 w49Var3 = w49VarArr[i11];
                    z3 = (w49Var3 instanceof x61) && ((x61) w49Var3).a == w49VarArr[iE];
                }
                if (!z3) {
                    w49 w49Var4 = w49VarArr[i11];
                    if (w49Var4 instanceof x61) {
                        x61 x61Var2 = (x61) w49Var4;
                        boolean[] zArr4 = x61Var2.e.d;
                        int i12 = x61Var2.c;
                        bxb.m(zArr4[i12]);
                        zArr4[i12] = false;
                    }
                    w49VarArr[i11] = null;
                }
            }
            i11++;
        }
        int i13 = 0;
        while (i13 < fg3VarArr.length) {
            fg3 fg3Var2 = fg3VarArr[i13];
            if (fg3Var2 == null) {
                iArr = iArr2;
                i3 = i7;
                i4 = i13;
            } else {
                w49 w49Var5 = w49VarArr[i13];
                if (w49Var5 == null) {
                    zArr2[i13] = z2;
                    d02 d02Var = this.k[iArr2[i13]];
                    int i14 = d02Var.c;
                    if (i14 == 0) {
                        int i15 = d02Var.f;
                        boolean z4 = i15 != i2 ? z2 ? 1 : 0 : i7;
                        if (z4 != 0) {
                            ugaVarA = this.j.a(i15);
                            i5 = z2 ? 1 : 0;
                        } else {
                            i5 = i7;
                            ugaVarA = null;
                        }
                        int i16 = d02Var.g;
                        ImmutableList immutableListOf = i16 != i2 ? this.k[i16].f2581h : ImmutableList.of();
                        int size = immutableListOf.size() + i5;
                        b[] bVarArr = new b[size];
                        int[] iArr3 = new int[size];
                        if (z4 != 0) {
                            bVarArr[i7] = ugaVarA.d[i7];
                            iArr3[i7] = 5;
                            i6 = z2 ? 1 : 0;
                        } else {
                            i6 = i7;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i17 = i7; i17 < immutableListOf.size(); i17++) {
                            b bVar = (b) immutableListOf.get(i17);
                            bVarArr[i6] = bVar;
                            iArr3[i6] = 3;
                            arrayList.add(bVar);
                            i6 += z2 ? 1 : 0;
                        }
                        if (!this.u.d || z4 == 0) {
                            qx7Var = null;
                        } else {
                            rx7 rx7Var = this.m;
                            qx7Var = new qx7(rx7Var, rx7Var.a);
                        }
                        wj1 wj1Var = this.b;
                        qw5 qw5Var = this.f2650h;
                        a02 a02Var = this.u;
                        ve9 ve9Var = this.f;
                        int i18 = this.v;
                        int[] iArr4 = d02Var.a;
                        int i19 = d02Var.b;
                        iArr = iArr2;
                        long j2 = this.g;
                        m62 m62Var = this.c;
                        b22 b22VarCreateDataSource = ((z12) wj1Var.c).createDataSource();
                        if (m62Var != null) {
                            b22VarCreateDataSource.d(m62Var);
                        }
                        qx7 qx7Var2 = qx7Var;
                        i3 = 0;
                        i4 = i13;
                        y61 y61Var = new y61(d02Var.b, iArr3, bVarArr, new a72((j82) wj1Var.d, qw5Var, a02Var, ve9Var, i18, iArr4, fg3Var2, i19, b22VarCreateDataSource, j2, wj1Var.b, z4, arrayList, qx7Var), this, this.f2651i, j, this.d, this.p, this.e, this.o, this.x);
                        synchronized (this) {
                            this.n.put(y61Var, qx7Var2);
                        }
                        w49VarArr[i4] = y61Var;
                    } else {
                        iArr = iArr2;
                        i3 = i7;
                        i4 = i13;
                        if (i14 == 2) {
                            w49VarArr[i4] = new bd3((dd3) this.w.get(d02Var.d), fg3Var2.getTrackGroup().d[i3], this.u.d);
                        }
                    }
                } else {
                    iArr = iArr2;
                    i3 = i7;
                    i4 = i13;
                    if (w49Var5 instanceof y61) {
                        ((y61) w49Var5).e.j = fg3Var2;
                    }
                }
            }
            i13 = i4 + 1;
            i7 = i3;
            iArr2 = iArr;
            i2 = -1;
            z2 = true;
        }
        int[] iArr5 = iArr2;
        boolean z5 = i7;
        int i20 = z5 ? 1 : 0;
        while (i20 < fg3VarArr.length) {
            if (w49VarArr[i20] == null && fg3VarArr[i20] != null) {
                d02 d02Var2 = this.k[iArr5[i20]];
                if (d02Var2.c == 1) {
                    iArr5 = iArr5;
                    int iE2 = e(i20, iArr5);
                    if (iE2 == -1) {
                        w49VarArr[i20] = new l83();
                    } else {
                        y61 y61Var2 = (y61) w49VarArr[iE2];
                        int i21 = d02Var2.b;
                        boolean[] zArr5 = y61Var2.d;
                        u49[] u49VarArr = y61Var2.n;
                        int i22 = z5 ? 1 : 0;
                        while (true) {
                            if (i22 >= u49VarArr.length) {
                                g0.e();
                                return 0L;
                            }
                            if (y61Var2.b[i22] == i21) {
                                bxb.m(!zArr5[i22]);
                                zArr5[i22] = true;
                                u49VarArr[i22].B(j, true);
                                w49VarArr[i20] = new x61(y61Var2, y61Var2, u49VarArr[i22], i22);
                                break;
                            }
                            i22++;
                        }
                    }
                }
                i20++;
                iArr5 = iArr5;
            }
            i20++;
            iArr5 = iArr5;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int length = w49VarArr.length;
        for (int i23 = z5 ? 1 : 0; i23 < length; i23++) {
            w49 w49Var6 = w49VarArr[i23];
            if (w49Var6 instanceof y61) {
                arrayList2.add((y61) w49Var6);
            } else if (w49Var6 instanceof bd3) {
                arrayList3.add((bd3) w49Var6);
            }
        }
        y61[] y61VarArr = new y61[arrayList2.size()];
        this.r = y61VarArr;
        arrayList2.toArray(y61VarArr);
        bd3[] bd3VarArr = new bd3[arrayList3.size()];
        this.s = bd3VarArr;
        arrayList3.toArray(bd3VarArr);
        k05 k05Var = this.l;
        AbstractList abstractListC = f1.c(arrayList2, new qh1(26));
        k05Var.getClass();
        this.t = new wl1(arrayList2, abstractListC);
        if (this.x) {
            this.x = z5;
            this.y = j;
        }
        return j;
    }

    public final int e(int i2, int[] iArr) {
        int i3 = iArr[i2];
        if (i3 != -1) {
            d02[] d02VarArr = this.k;
            int i4 = d02VarArr[i3].e;
            for (int i5 = 0; i5 < iArr.length; i5++) {
                int i6 = iArr[i5];
                if (i6 == i4 && d02VarArr[i6].c == 0) {
                    return i5;
                }
            }
        }
        return -1;
    }

    @Override // defpackage.je6
    public final void g(he6 he6Var, long j) {
        this.q = he6Var;
        he6Var.l(this);
    }

    @Override // defpackage.pb9
    public final long getBufferedPositionUs() {
        return this.t.getBufferedPositionUs();
    }

    @Override // defpackage.pb9
    public final long getNextLoadPositionUs() {
        return this.t.getNextLoadPositionUs();
    }

    @Override // defpackage.je6
    public final wga getTrackGroups() {
        return this.j;
    }

    @Override // defpackage.ob9
    public final void h(pb9 pb9Var) {
        this.q.h(this);
    }

    @Override // defpackage.pb9
    public final boolean i(zw5 zw5Var) {
        return this.t.i(zw5Var);
    }

    @Override // defpackage.pb9
    public final boolean isLoading() {
        return this.t.isLoading();
    }

    @Override // defpackage.je6
    public final void maybeThrowPrepareError() {
        this.f2650h.maybeThrowError();
    }

    @Override // defpackage.je6
    public final long readDiscontinuity() {
        for (y61 y61Var : this.r) {
            y61Var.getClass();
            try {
                boolean z2 = y61Var.x;
                y61Var.x = false;
                if (z2) {
                    return this.y;
                }
            } catch (Throwable th) {
                y61Var.x = false;
                throw th;
            }
        }
        return C.TIME_UNSET;
    }

    @Override // defpackage.pb9
    public final void reevaluateBuffer(long j) {
        for (y61 y61Var : this.r) {
            if (!y61Var.f4614i.A()) {
                long jC = this.u.c(this.v);
                u49 u49Var = y61Var.m;
                bxb.m(!y61Var.f4614i.A());
                if (!y61Var.k() && jC != C.TIME_UNSET && !y61Var.k.isEmpty()) {
                    ye0 ye0VarF = y61Var.f();
                    long j2 = ye0VarF.l;
                    if (j2 == C.TIME_UNSET) {
                        j2 = ye0VarF.f4096h;
                    }
                    if (j2 > jC) {
                        long jN = u49Var.n();
                        if (jN > jC) {
                            u49Var.i(jC);
                            for (u49 u49Var2 : y61Var.n) {
                                u49Var2.i(jC);
                            }
                            y61Var.g.h(y61Var.a, jC, jN);
                        }
                    }
                }
            }
        }
        this.t.reevaluateBuffer(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    @Override // defpackage.je6
    public final long seekToUs(long j) throws Throwable {
        int i2;
        ye0 ye0Var;
        boolean z2;
        y61[] y61VarArr = this.r;
        int length = y61VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            y61 y61Var = y61VarArr[i3];
            u49[] u49VarArr = y61Var.n;
            u49 u49Var = y61Var.m;
            mna mnaVar = y61Var.f4614i;
            ?? r14 = y61Var.k;
            y61Var.t = j;
            y61Var.w = z3;
            if (y61Var.k()) {
                y61Var.s = j;
                z2 = z3;
                i2 = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        ye0Var = (ye0) r14.get(r15);
                        long j2 = ye0Var.g;
                        i2 = i3;
                        if (j2 == j && ye0Var.k == C.TIME_UNSET) {
                            break;
                        }
                        if (j2 <= j) {
                            i3 = i2;
                            r15++;
                        }
                    } else {
                        i2 = i3;
                    }
                    ye0Var = null;
                    break;
                }
                if (ye0Var != null ? u49Var.A(ye0Var.c(0)) : u49Var.B(j, j < y61Var.getNextLoadPositionUs())) {
                    y61Var.u = y61Var.o(u49Var.p(), 0);
                    for (u49 u49Var2 : u49VarArr) {
                        u49Var2.B(j, true);
                    }
                } else {
                    y61Var.s = j;
                    y61Var.y = false;
                    r14.clear();
                    y61Var.u = 0;
                    if (mnaVar.A()) {
                        u49Var.h();
                        for (u49 u49Var3 : u49VarArr) {
                            u49Var3.h();
                        }
                        mnaVar.n();
                    } else {
                        mnaVar.d = null;
                        z2 = false;
                        u49Var.z(false);
                        for (u49 u49Var4 : y61Var.n) {
                            u49Var4.z(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i2 + 1;
            z3 = z2;
        }
        bd3[] bd3VarArr = this.s;
        int length2 = bd3VarArr.length;
        for (?? r5 = z3; r5 < length2; r5++) {
            bd3 bd3Var = bd3VarArr[r5];
            int iA = jya.a(bd3Var.c, j, true);
            bd3Var.g = iA;
            bd3Var.f333h = (bd3Var.d && iA == bd3Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }
}
