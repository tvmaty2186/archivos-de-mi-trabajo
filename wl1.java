package defpackage;

import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wl1 implements pb9 {
    public final ImmutableList a;
    public long b;

    public wl1(List list, List list2) {
        ev4 ev4VarBuilder = ImmutableList.builder();
        bxb.h(list.size() == list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            ev4VarBuilder.d(new vl1((pb9) list.get(i2), (List) list2.get(i2)));
        }
        this.a = ev4VarBuilder.b();
        this.b = C.TIME_UNSET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pb9
    public final long getBufferedPositionUs() {
        int i2 = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            ImmutableList immutableList = this.a;
            if (i2 >= immutableList.size()) {
                break;
            }
            vl1 vl1Var = (vl1) immutableList.get(i2);
            long bufferedPositionUs = vl1Var.a.getBufferedPositionUs();
            ImmutableList immutableList2 = vl1Var.b;
            if ((immutableList2.contains(1) || immutableList2.contains(2) || immutableList2.contains(4)) && bufferedPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, bufferedPositionUs);
            }
            if (bufferedPositionUs != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, bufferedPositionUs);
            }
            i2++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.b;
        return j != C.TIME_UNSET ? j : jMin2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pb9
    public final long getNextLoadPositionUs() {
        int i2 = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            ImmutableList immutableList = this.a;
            if (i2 >= immutableList.size()) {
                break;
            }
            long nextLoadPositionUs = ((vl1) immutableList.get(i2)).a.getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, nextLoadPositionUs);
            }
            i2++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pb9
    public final boolean i(zw5 zw5Var) {
        boolean zI;
        boolean z = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                return z;
            }
            int i2 = 0;
            zI = false;
            while (true) {
                ImmutableList immutableList = this.a;
                if (i2 >= immutableList.size()) {
                    break;
                }
                long nextLoadPositionUs2 = ((vl1) immutableList.get(i2)).a.getNextLoadPositionUs();
                boolean z2 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= zw5Var.a;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z2) {
                    zI |= ((vl1) immutableList.get(i2)).a.i(zw5Var);
                }
                i2++;
            }
            z |= zI;
        } while (zI);
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pb9
    public final boolean isLoading() {
        int i2 = 0;
        while (true) {
            ImmutableList immutableList = this.a;
            if (i2 >= immutableList.size()) {
                return false;
            }
            if (((vl1) immutableList.get(i2)).a.isLoading()) {
                return true;
            }
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pb9
    public final void reevaluateBuffer(long j) {
        int i2 = 0;
        while (true) {
            ImmutableList immutableList = this.a;
            if (i2 >= immutableList.size()) {
                return;
            }
            ((vl1) immutableList.get(i2)).reevaluateBuffer(j);
            i2++;
        }
    }
}
