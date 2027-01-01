package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f98 {
    public final int a;
    public final String b;
    public final String c;

    public f98(int i2, String str, String str2) {
        str2.getClass();
        this.a = i2;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f98)) {
            return false;
        }
        f98 f98Var = (f98) obj;
        return this.a == f98Var.a && this.b.equals(f98Var.b) && Intrinsics.b(this.c, f98Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + y02.d(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return dv9.l(dv9.n(this.a, "ProfileWalletAssetItem(iconRes=", ", value=", this.b, ", label="), this.c, ")");
    }
}
