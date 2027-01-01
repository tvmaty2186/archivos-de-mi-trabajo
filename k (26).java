package androidx.compose.runtime;

import defpackage.cd1;
import defpackage.ec4;
import defpackage.ir6;
import defpackage.n39;
import defpackage.qi5;
import defpackage.sr6;
import defpackage.tr6;
import defpackage.vl5;
import defpackage.xla;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    public final ArrayList a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final ir6 e;
    public final Lazy f;

    public k(ArrayList arrayList, int i2) {
        this.a = arrayList;
        this.b = i2;
        if (i2 < 0) {
            n39.J("Invalid start index");
            throw null;
        }
        this.d = new ArrayList();
        ir6 ir6Var = new ir6();
        int size = arrayList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            vl5 vl5Var = (vl5) this.a.get(i4);
            int i5 = vl5Var.c;
            int i6 = vl5Var.d;
            ir6Var.d(i5, new ec4(i4, i3, i6));
            i3 += i6;
        }
        this.e = ir6Var;
        this.f = kotlin.a.b(new Function0<tr6>() { // from class: androidx.compose.runtime.Pending$keyMap$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* synthetic */ Object invoke() {
                return new tr6(m54invokeSAeQiB4());
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, vl5] */
            /* JADX WARN: Type inference failed for: r4v3 */
            /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r4v6 */
            /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object[]] */
            /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object[]] */
            @NotNull
            /* JADX INFO: renamed from: invoke-SAeQiB4, reason: not valid java name */
            public final sr6 m54invokeSAeQiB4() {
                sr6 sr6Var = new sr6(this.this$0.a.size());
                k kVar = this.this$0;
                int size2 = kVar.a.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    ?? K = (vl5) kVar.a.get(i7);
                    Object obj = K.b;
                    int i8 = K.a;
                    Object qi5Var = obj != null ? new qi5(Integer.valueOf(i8), K.b) : Integer.valueOf(i8);
                    int iD = sr6Var.d(qi5Var);
                    boolean z = iD < 0;
                    Object obj2 = z ? null : sr6Var.c[iD];
                    if (obj2 != null) {
                        if (xla.g(obj2)) {
                            List listB = xla.b(obj2);
                            listB.add(K);
                            K = listB;
                        } else {
                            K = cd1.k(obj2, K);
                        }
                    }
                    if (z) {
                        int i9 = ~iD;
                        sr6Var.b[i9] = qi5Var;
                        sr6Var.c[i9] = K;
                    } else {
                        sr6Var.c[iD] = K;
                    }
                }
                return sr6Var;
            }
        });
    }

    public final boolean a(int i2, int i3) {
        ec4 ec4Var;
        int i4;
        int i5;
        ir6 ir6Var = this.e;
        ec4 ec4Var2 = (ec4) ir6Var.b(i2);
        if (ec4Var2 == null) {
            return false;
        }
        int i6 = ec4Var2.b;
        int i7 = i3 - ec4Var2.c;
        ec4Var2.c = i3;
        if (i7 == 0) {
            return true;
        }
        Object[] objArr = ir6Var.c;
        long[] jArr = ir6Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i8 = 0;
        while (true) {
            long j = jArr[i8];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8 - ((~(i8 - length)) >>> 31);
                for (int i10 = 0; i10 < i9; i10++) {
                    if ((255 & j) < 128 && (i4 = (ec4Var = (ec4) objArr[(i8 << 3) + i10]).b) >= i6 && ec4Var != ec4Var2 && (i5 = i4 + i7) >= 0) {
                        ec4Var.b = i5;
                    }
                    j >>= 8;
                }
                if (i9 != 8) {
                    return true;
                }
            }
            if (i8 == length) {
                return true;
            }
            i8++;
        }
    }
}
