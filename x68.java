package defpackage;

import androidx.compose.animation.core.b;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class x68 implements fx1, mo {
    public final ArrayList a;

    public x68(lo loVar, float f) {
        IntRange intRangeJ = jg8.j(0, loVar.b());
        ArrayList arrayList = new ArrayList(dd1.o(intRangeJ, 10));
        e05 it = intRangeJ.iterator();
        while (it.c) {
            arrayList.add(new b(f, loVar.a(it.nextInt())));
        }
        this.a = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    @Override // defpackage.fx1
    public boolean a(gx1 gx1Var, long j) {
        boolean z;
        long j2 = gx1Var.b;
        bxb.h(j2 != C.TIME_UNSET);
        if (j2 <= j) {
            long j3 = gx1Var.d;
            if (j3 == C.TIME_UNSET || j < j3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((gx1) arrayList.get(size)).b) {
                arrayList.add(size + 1, gx1Var);
                return z;
            }
            if (((gx1) arrayList.get(size)).b <= j) {
                z = false;
            }
        }
        arrayList.add(0, gx1Var);
        return z;
    }

    @Override // defpackage.fx1
    public ImmutableList b(long j) {
        int iG = g(j);
        if (iG == 0) {
            return ImmutableList.of();
        }
        gx1 gx1Var = (gx1) this.a.get(iG - 1);
        long j2 = gx1Var.d;
        return (j2 == C.TIME_UNSET || j < j2) ? gx1Var.a : ImmutableList.of();
    }

    @Override // defpackage.fx1
    public long c(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((gx1) arrayList.get(0)).b) {
            return ((gx1) arrayList.get(0)).b;
        }
        for (int i2 = 1; i2 < arrayList.size(); i2++) {
            gx1 gx1Var = (gx1) arrayList.get(i2);
            long j2 = gx1Var.b;
            long j3 = gx1Var.b;
            if (j < j2) {
                long j4 = ((gx1) arrayList.get(i2 - 1)).d;
                return (j4 == C.TIME_UNSET || j4 <= j || j4 >= j3) ? j3 : j4;
            }
        }
        long j5 = ((gx1) l55.E(arrayList)).d;
        if (j5 == C.TIME_UNSET || j >= j5) {
            return Long.MIN_VALUE;
        }
        return j5;
    }

    @Override // defpackage.fx1
    public void clear() {
        this.a.clear();
    }

    @Override // defpackage.fx1
    public void d(long j) {
        int iG = g(j);
        if (iG == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        long j2 = ((gx1) arrayList.get(iG - 1)).d;
        if (j2 == C.TIME_UNSET || j2 >= j) {
            iG--;
        }
        arrayList.subList(0, iG).clear();
    }

    @Override // defpackage.fx1
    public long e(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((gx1) arrayList.get(0)).b) {
            return C.TIME_UNSET;
        }
        for (int i2 = 1; i2 < arrayList.size(); i2++) {
            long j2 = ((gx1) arrayList.get(i2)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                gx1 gx1Var = (gx1) arrayList.get(i2 - 1);
                long j3 = gx1Var.d;
                return (j3 == C.TIME_UNSET || j3 > j) ? gx1Var.b : j3;
            }
        }
        gx1 gx1Var2 = (gx1) l55.E(arrayList);
        long j4 = gx1Var2.d;
        return (j4 == C.TIME_UNSET || j < j4) ? gx1Var2.b : j4;
    }

    public void f(int i2) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || !(((Number) arrayList.get(0)).intValue() == i2 || ((Number) yz0.e(1, arrayList)).intValue() == i2)) {
            int size = arrayList.size();
            arrayList.add(Integer.valueOf(i2));
            while (size > 0) {
                int i3 = ((size + 1) >>> 1) - 1;
                int iIntValue = ((Number) arrayList.get(i3)).intValue();
                if (i2 <= iIntValue) {
                    break;
                }
                arrayList.set(size, Integer.valueOf(iIntValue));
                size = i3;
            }
            arrayList.set(size, Integer.valueOf(i2));
        }
    }

    public int g(long j) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i2 >= arrayList.size()) {
                return arrayList.size();
            }
            if (j < ((gx1) arrayList.get(i2)).b) {
                return i2;
            }
            i2++;
        }
    }

    @Override // defpackage.mo
    public iq3 get(int i2) {
        return (b) this.a.get(i2);
    }

    public synchronized ArrayList h(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            hia hiaVar = (hia) obj;
            if ((hiaVar.a.isAssignableFrom(cls) && cls2.isAssignableFrom(hiaVar.b)) && !arrayList.contains(hiaVar.b)) {
                arrayList.add(hiaVar.b);
            }
        }
        return arrayList;
    }

    public int i() {
        int iIntValue;
        ArrayList arrayList = this.a;
        if (arrayList.size() <= 0) {
            iw6.o("Set is empty");
            throw null;
        }
        int iIntValue2 = ((Number) arrayList.get(0)).intValue();
        while (!arrayList.isEmpty() && ((Number) arrayList.get(0)).intValue() == iIntValue2) {
            arrayList.set(0, CollectionsKt.V(arrayList));
            arrayList.remove(arrayList.size() - 1);
            int size = arrayList.size();
            int size2 = arrayList.size() >>> 1;
            int i2 = 0;
            while (i2 < size2) {
                int iIntValue3 = ((Number) arrayList.get(i2)).intValue();
                int i3 = (i2 + 1) * 2;
                int i4 = i3 - 1;
                int iIntValue4 = ((Number) arrayList.get(i4)).intValue();
                if (i3 < size && (iIntValue = ((Number) arrayList.get(i3)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    arrayList.set(i2, Integer.valueOf(iIntValue));
                    arrayList.set(i3, Integer.valueOf(iIntValue3));
                    i2 = i3;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    arrayList.set(i2, Integer.valueOf(iIntValue4));
                    arrayList.set(i4, Integer.valueOf(iIntValue3));
                    i2 = i4;
                }
            }
        }
        return iIntValue2;
    }

    public x68(int i2) {
        switch (i2) {
            case 1:
                this.a = new ArrayList();
                break;
            case 2:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }
}
