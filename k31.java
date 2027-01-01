package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k31 implements k1a, l1a {
    public final /* synthetic */ int a = 1;
    public final List b;

    public k31(ArrayList arrayList) {
        this.b = Collections.unmodifiableList(arrayList);
    }

    @Override // defpackage.k1a
    public final List getCues(long j) {
        switch (this.a) {
            case 0:
                return j >= 0 ? this.b : Collections.EMPTY_LIST;
            default:
                return j >= 0 ? this.b : Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.k1a
    public final long getEventTime(int i2) {
        switch (this.a) {
            case 0:
                bxb.h(i2 == 0);
                break;
            default:
                jna.d(i2 == 0);
                break;
        }
        return 0L;
    }

    @Override // defpackage.k1a
    public final int getEventTimeCount() {
        switch (this.a) {
        }
        return 1;
    }

    @Override // defpackage.k1a
    public final int getNextEventTimeIndex(long j) {
        switch (this.a) {
            case 0:
                return j < 0 ? 0 : -1;
            default:
                return j < 0 ? 0 : -1;
        }
    }

    public k31(List list) {
        this.b = list;
    }
}
