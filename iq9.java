package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class iq9 {
    public final String a;
    public final String b;

    public iq9(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iq9)) {
            return false;
        }
        iq9 iq9Var = (iq9) obj;
        return Intrinsics.b(this.a, iq9Var.a) && this.b.equals(iq9Var.b);
    }

    public final int hashCode() {
        return y02.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return jl5.i("SourceBean(url=", this.a, ", uuid=", this.b, ", defaultBit=null)");
    }
}
