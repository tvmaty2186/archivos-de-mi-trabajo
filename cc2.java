package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class cc2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c2 f424i = c2.from(new u(21));
    public a a;
    public m62 b;
    public final Object c;
    public final Context d;
    public final ib9 e;
    public pb2 f;
    public tb2 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d20 f425h;

    public cc2(Context context) {
        ib9 ib9Var = new ib9(4);
        pb2 pb2Var = pb2.D;
        this.c = new Object();
        this.d = context != null ? context.getApplicationContext() : null;
        this.e = ib9Var;
        if (pb2Var != null) {
            this.f = pb2Var;
        } else {
            pb2Var.getClass();
            nb2 nb2Var = new nb2(pb2Var);
            nb2Var.b(pb2Var);
            this.f = new pb2(nb2Var);
        }
        this.f425h = d20.c;
        if (this.f.y && context == null) {
            te6.J0("Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(wga wgaVar, pb2 pb2Var, HashMap map) {
        for (int i2 = 0; i2 < wgaVar.a; i2++) {
            hha hhaVar = (hha) pb2Var.s.get(wgaVar.a(i2));
            if (hhaVar != null) {
                uga ugaVar = hhaVar.a;
                hha hhaVar2 = (hha) map.get(Integer.valueOf(ugaVar.c));
                if (hhaVar2 == null || (hhaVar2.b.isEmpty() && !hhaVar.b.isEmpty())) {
                    map.put(Integer.valueOf(ugaVar.c), hhaVar);
                }
            }
        }
    }

    public static int b(b bVar, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(bVar.d)) {
            return 4;
        }
        String strE = e(str);
        String strE2 = e(bVar.d);
        if (strE2 == null || strE == null) {
            return (z && strE2 == null) ? 1 : 0;
        }
        if (strE2.startsWith(strE) || strE.startsWith(strE2)) {
            return 3;
        }
        int i2 = jya.a;
        return strE2.split("-", 2)[0].equals(strE.split("-", 2)[0]) ? 2 : 0;
    }

    public static String e(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Pair f(int i2, g76 g76Var, int[][][] iArr, wb2 wb2Var, Comparator comparator) {
        int i3;
        RandomAccess randomAccessOf;
        g76 g76Var2 = g76Var;
        ArrayList arrayList = new ArrayList();
        int i4 = g76Var2.a;
        int i5 = 0;
        while (i5 < i4) {
            if (i2 == g76Var2.b[i5]) {
                wga wgaVar = g76Var2.c[i5];
                for (int i6 = 0; i6 < wgaVar.a; i6++) {
                    uga ugaVarA = wgaVar.a(i6);
                    ImmutableList immutableListC = wb2Var.c(i5, ugaVarA, iArr[i5][i6]);
                    int i7 = ugaVarA.a;
                    boolean[] zArr = new boolean[i7];
                    int i8 = 0;
                    while (i8 < i7) {
                        yb2 yb2Var = (yb2) immutableListC.get(i8);
                        int iA = yb2Var.a();
                        if (zArr[i8] || iA == 0) {
                            i3 = i4;
                        } else {
                            if (iA == 1) {
                                randomAccessOf = ImmutableList.of(yb2Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(yb2Var);
                                int i9 = i8 + 1;
                                while (i9 < i7) {
                                    yb2 yb2Var2 = (yb2) immutableListC.get(i9);
                                    int i10 = i4;
                                    if (yb2Var2.a() == 2 && yb2Var.b(yb2Var2)) {
                                        arrayList2.add(yb2Var2);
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
            g76Var2 = g76Var;
            i4 = i4;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            iArr2[i11] = ((yb2) list.get(i11)).c;
        }
        yb2 yb2Var3 = (yb2) list.get(0);
        return Pair.create(new dg3(yb2Var3.b, iArr2), Integer.valueOf(yb2Var3.a));
    }

    public final pb2 c() {
        pb2 pb2Var;
        synchronized (this.c) {
            pb2Var = this.f;
        }
        return pb2Var;
    }

    public final void d() {
        boolean z;
        a aVar;
        tb2 tb2Var;
        synchronized (this.c) {
            try {
                z = this.f.y && jya.a >= 32 && (tb2Var = this.g) != null && tb2Var.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || (aVar = this.a) == null) {
            return;
        }
        aVar.f3206h.e(10);
    }

    public final void g(pb2 pb2Var) {
        boolean zEquals;
        pb2Var.getClass();
        synchronized (this.c) {
            zEquals = this.f.equals(pb2Var);
            this.f = pb2Var;
        }
        if (zEquals) {
            return;
        }
        if (pb2Var.y && this.d == null) {
            te6.J0("Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        a aVar = this.a;
        if (aVar != null) {
            aVar.f3206h.e(10);
        }
    }
}
