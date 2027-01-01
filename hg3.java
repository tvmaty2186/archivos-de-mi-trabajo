package defpackage;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hg3 implements l1a {
    public final long a;
    public final ImmutableList b;

    public /* synthetic */ hg3(long j, ImmutableList immutableList) {
        this.a = j;
        this.b = immutableList;
    }

    @Override // defpackage.l1a
    public List getCues(long j) {
        return j >= this.a ? this.b : ImmutableList.of();
    }

    @Override // defpackage.l1a
    public long getEventTime(int i2) {
        jna.d(i2 == 0);
        return this.a;
    }

    @Override // defpackage.l1a
    public int getEventTimeCount() {
        return 1;
    }

    @Override // defpackage.l1a
    public int getNextEventTimeIndex(long j) {
        return this.a > j ? 0 : -1;
    }
}
