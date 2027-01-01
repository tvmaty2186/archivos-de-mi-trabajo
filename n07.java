package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class n07 {
    public final Long a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    public n07(Long l, boolean z, boolean z2, int i2, int i3) {
        this.a = l;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n07)) {
            return false;
        }
        n07 n07Var = (n07) obj;
        return Intrinsics.b(this.a, n07Var.a) && this.b == n07Var.b && this.c == n07Var.c && this.d == n07Var.d && this.e == n07Var.e;
    }

    public final int hashCode() {
        Long l = this.a;
        return Integer.hashCode(this.e) + ij6.d(this.d, qub.a(qub.a((l == null ? 0 : l.hashCode()) * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkState(networkHandle=");
        sb.append(this.a);
        sb.append(", connected=");
        sb.append(this.b);
        sb.append(", available=");
        sb.append(this.c);
        sb.append(", type=");
        sb.append(this.d);
        sb.append(", subtype=");
        return js1.k(sb, ")", this.e);
    }
}
