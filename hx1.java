package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hx1 implements k1a {
    public static final c2 c = c2.natural().onResultOf(new qh1(25));
    public final ImmutableList a;
    public final long[] b;

    /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
    /* JADX WARN: Multi-variable type inference failed */
    public hx1(ImmutableList immutableList) {
        if (immutableList.size() == 1) {
            gx1 gx1Var = (gx1) l55.G(immutableList);
            long j = gx1Var.b;
            long j2 = gx1Var.c;
            long j3 = j == C.TIME_UNSET ? 0L : j;
            ImmutableList immutableList2 = gx1Var.a;
            if (j2 == C.TIME_UNSET) {
                this.a = ImmutableList.of(immutableList2);
                this.b = new long[]{j3};
                return;
            } else {
                this.a = ImmutableList.of(immutableList2, ImmutableList.of());
                this.b = new long[]{j3, j2 + j3};
                return;
            }
        }
        long[] jArr = new long[immutableList.size() * 2];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        ImmutableList immutableListSortedCopyOf = ImmutableList.sortedCopyOf(c, immutableList);
        int i2 = 0;
        for (int i3 = 0; i3 < immutableListSortedCopyOf.size(); i3++) {
            gx1 gx1Var2 = (gx1) immutableListSortedCopyOf.get(i3);
            long j4 = gx1Var2.b;
            long j5 = gx1Var2.c;
            ImmutableList immutableList3 = gx1Var2.a;
            j4 = j4 == C.TIME_UNSET ? 0L : j4;
            long j6 = j4 + j5;
            if (i2 != 0) {
                int i4 = i2 - 1;
                long j7 = this.b[i4];
                if (j7 < j4) {
                    this.b[i2] = j4;
                    arrayList.add(immutableList3);
                    i2++;
                } else if (j7 == j4 && ((ImmutableList) arrayList.get(i4)).isEmpty()) {
                    arrayList.set(i4, immutableList3);
                } else {
                    te6.J0("Truncating unsupported overlapping cues.");
                    this.b[i4] = j4;
                    arrayList.set(i4, immutableList3);
                }
            } else {
                this.b[i2] = j4;
                arrayList.add(immutableList3);
                i2++;
            }
            if (j5 != C.TIME_UNSET) {
                this.b[i2] = j6;
                arrayList.add(ImmutableList.of());
                i2++;
            }
        }
        this.a = ImmutableList.copyOf((Collection) arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.k1a
    public final List getCues(long j) {
        int iE = jya.e(this.b, j, false);
        return iE == -1 ? ImmutableList.of() : (ImmutableList) this.a.get(iE);
    }

    @Override // defpackage.k1a
    public final long getEventTime(int i2) {
        bxb.h(i2 < this.a.size());
        return this.b[i2];
    }

    @Override // defpackage.k1a
    public final int getEventTimeCount() {
        return this.a.size();
    }

    @Override // defpackage.k1a
    public final int getNextEventTimeIndex(long j) {
        int iA = jya.a(this.b, j, false);
        if (iA < this.a.size()) {
            return iA;
        }
        return -1;
    }
}
