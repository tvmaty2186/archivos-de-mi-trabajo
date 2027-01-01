package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class uw8 {
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final Integer e;

    public /* synthetic */ uw8(int i2, int i3, int i4, int i5) {
        this((i5 & 1) != 0, (i5 & 2) != 0 ? 10 : i2, (i5 & 4) != 0 ? 30 : i3, (i5 & 8) != 0 ? 30 : i4, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw8)) {
            return false;
        }
        uw8 uw8Var = (uw8) obj;
        return this.a == uw8Var.a && this.b == uw8Var.b && this.c == uw8Var.c && this.d == uw8Var.d && Intrinsics.b(this.e, uw8Var.e);
    }

    public final int hashCode() {
        int iD = ij6.d(this.d, ij6.d(this.c, ij6.d(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31);
        Integer num = this.e;
        return iD + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResourceRequestPolicy(enableBrotli=");
        sb.append(this.a);
        sb.append(", connectTimeoutSeconds=");
        sb.append(this.b);
        sb.append(", readTimeoutSeconds=");
        dv9.r(this.c, this.d, ", writeTimeoutSeconds=", ", callTimeoutSeconds=", sb);
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }

    public uw8(boolean z, int i2, int i3, int i4, Integer num) {
        this.a = z;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = num;
    }
}
