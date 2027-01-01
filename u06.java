package defpackage;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class u06 extends r06 {

    @NotNull
    public static final t06 e = new t06(null);

    public final Comparable b() {
        return Long.valueOf(this.b);
    }

    public final Comparable c() {
        return Long.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u06)) {
            return false;
        }
        if (isEmpty() && ((u06) obj).isEmpty()) {
            return true;
        }
        u06 u06Var = (u06) obj;
        return this.a == u06Var.a && this.b == u06Var.b;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.a;
        long j2 = 31 * (j ^ (j >>> 32));
        long j3 = this.b;
        return (int) (j2 + (j3 ^ (j3 >>> 32)));
    }

    public final boolean isEmpty() {
        return this.a > this.b;
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
