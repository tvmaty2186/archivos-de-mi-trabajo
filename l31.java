package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l31 implements l1a {
    public final List a;

    public l31(ArrayList arrayList) {
        this.a = Collections.unmodifiableList(arrayList);
    }

    @Override // defpackage.l1a
    public List getCues(long j) {
        return j >= 0 ? this.a : Collections.EMPTY_LIST;
    }

    @Override // defpackage.l1a
    public long getEventTime(int i2) {
        jna.d(i2 == 0);
        return 0L;
    }

    @Override // defpackage.l1a
    public int getEventTimeCount() {
        return 1;
    }

    @Override // defpackage.l1a
    public int getNextEventTimeIndex(long j) {
        return j < 0 ? 0 : -1;
    }

    public l31(List list) {
        this.a = list;
    }
}
