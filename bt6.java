package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bt6 {
    public final String a;
    public final int b;
    public final boolean c;

    public bt6(String str, int i2, boolean z) {
        str.getClass();
        this.a = str;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bt6)) {
            return false;
        }
        bt6 bt6Var = (bt6) obj;
        return Intrinsics.b(this.a, bt6Var.a) && this.b == bt6Var.b && this.c == bt6Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ij6.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return js1.l(v10.l(this.b, "MyListBooksRequest(tabKey=", this.a, ", generation=", ", refresh="), this.c, ")");
    }
}
