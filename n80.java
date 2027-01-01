package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n80 extends yu1 {
    public final List a;

    public n80(List list) {
        this.a = list;
    }

    @Override // defpackage.yu1
    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yu1)) {
            return false;
        }
        return this.a.equals(((n80) ((yu1) obj)).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return dv9.m(new StringBuilder("RolloutsState{rolloutAssignments="), this.a, "}");
    }
}
