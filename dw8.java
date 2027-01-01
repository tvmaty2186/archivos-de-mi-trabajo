package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class dw8 {
    public final int a;
    public final int b;

    public dw8(int i2, int i3) {
        this.a = i2;
        this.b = i3;
        if (i2 <= 0) {
            j2b.h("Check failed.");
            throw null;
        }
        if (i3 > 0) {
            return;
        }
        j2b.h("Check failed.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dw8)) {
            return false;
        }
        dw8 dw8Var = (dw8) obj;
        return this.a == dw8Var.a && this.b == dw8Var.b;
    }

    public final int hashCode() {
        return ((this.a + 31) * 31) + this.b;
    }

    public final String toString() {
        return String.format(null, "%dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)}, 2));
    }
}
