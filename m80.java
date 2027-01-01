package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class m80 implements l1a {
    public List a;

    public n80 a() {
        List list = this.a;
        if (list != null) {
            return new n80(list);
        }
        j2b.h("Missing required properties: rolloutAssignments");
        return null;
    }

    public void b(List list) {
        if (list != null) {
            this.a = list;
        } else {
            j2b.o("Null rolloutAssignments");
        }
    }

    @Override // defpackage.l1a
    public List getCues(long j) {
        return this.a;
    }

    @Override // defpackage.l1a
    public long getEventTime(int i2) {
        return 0L;
    }

    @Override // defpackage.l1a
    public int getEventTimeCount() {
        return 1;
    }

    @Override // defpackage.l1a
    public int getNextEventTimeIndex(long j) {
        return -1;
    }
}
