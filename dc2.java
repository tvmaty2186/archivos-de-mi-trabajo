package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.a;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class dc2 {
    public static final c2 j = c2.from(new u(12));
    public static final c2 k = c2.from(new u(14));
    public a a;
    public n62 b;
    public final Object c;
    public final Context d;
    public final mf9 e;
    public final boolean f;
    public qb2 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final tb2 f2608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c20 f2609i;

    public dc2(Context context) {
        mf9 mf9Var = new mf9(4);
        int i2 = qb2.P;
        qb2 qb2Var = new qb2(new ob2(context));
        this.c = new Object();
        this.d = context != null ? context.getApplicationContext() : null;
        this.e = mf9Var;
        this.g = qb2Var;
        this.f2609i = c20.g;
        boolean z = context != null && iya.x(context);
        this.f = z;
        if (!z && context != null && iya.a >= 32) {
            this.f2608h = tb2.g(context);
        }
        if (this.g.J && context == null) {
            hw6.u0();
        }
    }

    public static void a(xga xgaVar, qb2 qb2Var, HashMap map) {
        for (int i2 = 0; i2 < xgaVar.a; i2++) {
            iha ihaVar = (iha) qb2Var.y.get(xgaVar.a(i2));
            if (ihaVar != null) {
                vga vgaVar = ihaVar.a;
                iha ihaVar2 = (iha) map.get(Integer.valueOf(vgaVar.c));
                if (ihaVar2 == null || (ihaVar2.b.isEmpty() && !ihaVar.b.isEmpty())) {
                    map.put(Integer.valueOf(vgaVar.c), ihaVar);
                }
            }
        }
    }

    public static int b(ox3 ox3Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(ox3Var.c)) {
            return 4;
        }
        String strF = f(str);
        String strF2 = f(ox3Var.c);
        if (strF2 == null || strF == null) {
            return (z && strF2 == null) ? 1 : 0;
        }
        if (strF2.startsWith(strF) || strF.startsWith(strF2)) {
            return 3;
        }
        int i2 = iya.a;
        return strF2.split("-", 2)[0].equals(strF.split("-", 2)[0]) ? 2 : 0;
    }

    public static boolean d(int i2, boolean z) {
        int i3 = i2 & 7;
        if (i3 != 4) {
            return z && i3 == 3;
        }
        return true;
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Pair g(int i2, h76 h76Var, int[][][] iArr, xb2 xb2Var, Comparator comparator) {
        int i3;
        RandomAccess randomAccessOf;
        h76 h76Var2 = h76Var;
        ArrayList arrayList = new ArrayList();
        int i4 = h76Var2.a;
        int i5 = 0;
        while (i5 < i4) {
            if (i2 == h76Var2.b[i5]) {
                xga xgaVar = h76Var2.c[i5];
                for (int i6 = 0; i6 < xgaVar.a; i6++) {
                    vga vgaVarA = xgaVar.a(i6);
                    ImmutableList immutableListB = xb2Var.b(i5, vgaVarA, iArr[i5][i6]);
                    int i7 = vgaVarA.a;
                    boolean[] zArr = new boolean[i7];
                    int i8 = 0;
                    while (i8 < i7) {
                        zb2 zb2Var = (zb2) immutableListB.get(i8);
                        int iA = zb2Var.a();
                        if (zArr[i8] || iA == 0) {
                            i3 = i4;
                        } else {
                            if (iA == 1) {
                                randomAccessOf = ImmutableList.of(zb2Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(zb2Var);
                                int i9 = i8 + 1;
                                while (i9 < i7) {
                                    zb2 zb2Var2 = (zb2) immutableListB.get(i9);
                                    int i10 = i4;
                                    if (zb2Var2.a() == 2 && zb2Var.b(zb2Var2)) {
                                        arrayList2.add(zb2Var2);
                                        zArr[i9] = true;
                                    }
                                    i9++;
                                    i4 = i10;
                                }
                                randomAccessOf = arrayList2;
                            }
                            i3 = i4;
                            arrayList.add(randomAccessOf);
                        }
                        i8++;
                        i4 = i3;
                    }
                }
            }
            i5++;
            h76Var2 = h76Var;
            i4 = i4;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            iArr2[i11] = ((zb2) list.get(i11)).c;
        }
        zb2 zb2Var3 = (zb2) list.get(0);
        return Pair.create(new eg3(0, zb2Var3.b, iArr2), Integer.valueOf(zb2Var3.a));
    }

    public final qb2 c() {
        qb2 qb2Var;
        synchronized (this.c) {
            qb2Var = this.g;
        }
        return qb2Var;
    }

    public final void e() {
        boolean z;
        a aVar;
        tb2 tb2Var;
        synchronized (this.c) {
            try {
                z = this.g.J && !this.f && iya.a >= 32 && (tb2Var = this.f2608h) != null && tb2Var.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || (aVar = this.a) == null) {
            return;
        }
        aVar.f968h.c(10);
    }

    public final void h(qb2 qb2Var) {
        boolean zEquals;
        qb2Var.getClass();
        synchronized (this.c) {
            zEquals = this.g.equals(qb2Var);
            this.g = qb2Var;
        }
        if (zEquals) {
            return;
        }
        if (qb2Var.J && this.d == null) {
            hw6.u0();
        }
        a aVar = this.a;
        if (aVar != null) {
            aVar.f968h.c(10);
        }
    }
}
