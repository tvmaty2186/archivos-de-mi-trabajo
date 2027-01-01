package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xl5 {
    public static final xl5 c = new xl5("COMPOSITION");
    public final List a;
    public yl5 b;

    public xl5(xl5 xl5Var) {
        this.a = new ArrayList(xl5Var.a);
        this.b = xl5Var.b;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007e A[RETURN] */
    public final boolean a(int i2, String str) {
        List list = this.a;
        if (i2 < list.size()) {
            boolean z = i2 == list.size() - 1;
            String str2 = (String) list.get(i2);
            if (!str2.equals("**")) {
                boolean z2 = str2.equals(str) || str2.equals(Marker.ANY_MARKER);
                if ((z || (i2 == list.size() - 2 && ((String) v10.c(1, list)).equals("**"))) && z2) {
                    return true;
                }
            } else {
                if (z || !((String) list.get(i2 + 1)).equals(str)) {
                    if (!z) {
                        int i3 = i2 + 1;
                        if (i3 >= list.size() - 1) {
                            return ((String) list.get(i3)).equals(str);
                        }
                    }
                    return true;
                }
                if (i2 == list.size() - 2 || (i2 == list.size() - 3 && ((String) v10.c(1, list)).equals("**"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int b(int i2, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List list = this.a;
        if (((String) list.get(i2)).equals("**")) {
            return (i2 != list.size() - 1 && ((String) list.get(i2 + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public final boolean c(int i2, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.a;
        if (i2 >= list.size()) {
            return false;
        }
        return ((String) list.get(i2)).equals(str) || ((String) list.get(i2)).equals("**") || ((String) list.get(i2)).equals(Marker.ANY_MARKER);
    }

    public final boolean d(int i2, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.a;
        return i2 < list.size() - 1 || ((String) list.get(i2)).equals("**");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xl5.class == obj.getClass()) {
            xl5 xl5Var = (xl5) obj;
            if (!this.a.equals(xl5Var.a)) {
                return false;
            }
            yl5 yl5Var = this.b;
            yl5 yl5Var2 = xl5Var.b;
            if (yl5Var != null) {
                return yl5Var.equals(yl5Var2);
            }
            if (yl5Var2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        yl5 yl5Var = this.b;
        return iHashCode + (yl5Var != null ? yl5Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyPath{keys=");
        sb.append(this.a);
        sb.append(",resolved=");
        return v10.k(sb, this.b != null, '}');
    }

    public xl5(String... strArr) {
        this.a = Arrays.asList(strArr);
    }
}
