package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ni6 implements fx1 {
    public static final c2 b = c2.natural().onResultOf(new ed6(4)).compound(c2.natural().reverse().onResultOf(new ed6(5)));
    public final ArrayList a = new ArrayList();

    @Override // defpackage.fx1
    public final boolean a(gx1 gx1Var, long j) {
        long j2 = gx1Var.b;
        bxb.h(j2 != C.TIME_UNSET);
        bxb.h(gx1Var.c != C.TIME_UNSET);
        boolean z = j2 <= j && j < gx1Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((gx1) arrayList.get(size)).b) {
                arrayList.add(size + 1, gx1Var);
                return z;
            }
        }
        arrayList.add(0, gx1Var);
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fx1
    public final ImmutableList b(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((gx1) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    gx1 gx1Var = (gx1) arrayList.get(i2);
                    if (j >= gx1Var.b && j < gx1Var.d) {
                        arrayList2.add(gx1Var);
                    }
                    if (j < gx1Var.b) {
                        break;
                    }
                }
                ImmutableList immutableListSortedCopyOf = ImmutableList.sortedCopyOf(b, arrayList2);
                ev4 ev4VarBuilder = ImmutableList.builder();
                for (int i3 = 0; i3 < immutableListSortedCopyOf.size(); i3++) {
                    ev4VarBuilder.f(((gx1) immutableListSortedCopyOf.get(i3)).a);
                }
                return ev4VarBuilder.b();
            }
        }
        return ImmutableList.of();
    }

    @Override // defpackage.fx1
    public final long c(long j) {
        int i2 = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i2 >= arrayList.size()) {
                break;
            }
            long j2 = ((gx1) arrayList.get(i2)).b;
            long j3 = ((gx1) arrayList.get(i2)).d;
            if (j < j2) {
                if (jMin != C.TIME_UNSET) {
                    jMin = Math.min(jMin, j2);
                    break;
                }
                jMin = j2;
                break;
            }
            if (j < j3) {
                jMin = jMin == C.TIME_UNSET ? j3 : Math.min(jMin, j3);
            }
            i2++;
        }
        if (jMin != C.TIME_UNSET) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.fx1
    public final void clear() {
        this.a.clear();
    }

    @Override // defpackage.fx1
    public final void d(long j) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i2 >= arrayList.size()) {
                return;
            }
            long j2 = ((gx1) arrayList.get(i2)).b;
            if (j > j2 && j > ((gx1) arrayList.get(i2)).d) {
                arrayList.remove(i2);
                i2--;
            } else if (j < j2) {
                return;
            }
            i2++;
        }
    }

    @Override // defpackage.fx1
    public final long e(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return C.TIME_UNSET;
        }
        if (j < ((gx1) arrayList.get(0)).b) {
            return C.TIME_UNSET;
        }
        long jMax = ((gx1) arrayList.get(0)).b;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            long j2 = ((gx1) arrayList.get(i2)).b;
            long j3 = ((gx1) arrayList.get(i2)).d;
            if (j3 > j) {
                if (j2 > j) {
                    break;
                }
                jMax = Math.max(jMax, j2);
            } else {
                jMax = Math.max(jMax, j3);
            }
        }
        return jMax;
    }
}
