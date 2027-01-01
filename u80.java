package defpackage;

import com.google.android.datatransport.Priority;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class u80 {
    public final Object a;
    public final Priority b;
    public final n90 c;

    public u80(Object obj, Priority priority, n90 n90Var) {
        if (obj == null) {
            j2b.o("Null payload");
            throw null;
        }
        this.a = obj;
        if (priority == null) {
            j2b.o("Null priority");
            throw null;
        }
        this.b = priority;
        this.c = n90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u80) {
            u80 u80Var = (u80) obj;
            if (this.a.equals(u80Var.a) && this.b.equals(u80Var.b)) {
                n90 n90Var = u80Var.c;
                n90 n90Var2 = this.c;
                if (n90Var2 != null ? n90Var2.equals(n90Var) : n90Var == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((1000003 * 1000003) ^ this.a.hashCode()) * 1000003) ^ this.b.hashCode()) * 1000003;
        n90 n90Var = this.c;
        return ((n90Var == null ? 0 : n90Var.hashCode()) ^ iHashCode) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.a + ", priority=" + this.b + ", productData=" + this.c + ", eventContext=null}";
    }
}
