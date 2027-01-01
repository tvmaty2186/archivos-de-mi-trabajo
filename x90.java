package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class x90 {
    public final List a;

    public x90(List list) {
        if (list != null) {
            this.a = list;
        } else {
            j2b.o("Null entries");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x90) {
            return this.a.equals(((x90) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return dv9.m(new StringBuilder("Tracestate{entries="), this.a, "}");
    }
}
