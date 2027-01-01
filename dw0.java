package defpackage;

import java.util.Arrays;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class dw0 {
    public static final Lazy c = a.b(new xc0(14));
    public final int a;
    public final int b;

    public dw0(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!dw0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        dw0 dw0Var = (dw0) obj;
        return this.a == dw0Var.a && this.b == dw0Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return String.format(null, "%s-%s", Arrays.copyOf(new Object[]{ol4.x(this.a), ol4.x(this.b)}, 2));
    }
}
