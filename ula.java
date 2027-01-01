package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ula implements l1a {
    public static final ula b = new ula();
    public final List a;

    public ula(bx1 bx1Var) {
        this.a = Collections.singletonList(bx1Var);
    }

    @Override // defpackage.l1a
    public final List getCues(long j) {
        return j >= 0 ? this.a : Collections.EMPTY_LIST;
    }

    @Override // defpackage.l1a
    public final long getEventTime(int i2) {
        jna.d(i2 == 0);
        return 0L;
    }

    @Override // defpackage.l1a
    public final int getEventTimeCount() {
        return 1;
    }

    @Override // defpackage.l1a
    public final int getNextEventTimeIndex(long j) {
        return j < 0 ? 0 : -1;
    }

    public ula() {
        this.a = Collections.EMPTY_LIST;
    }
}
