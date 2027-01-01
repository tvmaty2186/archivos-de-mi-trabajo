package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class oj9 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Function1 e;

    public oj9(String str, String str2, String str3, String str4, Function1 function1) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oj9)) {
            return false;
        }
        oj9 oj9Var = (oj9) obj;
        return this.a.equals(oj9Var.a) && Intrinsics.b(this.b, oj9Var.b) && this.c.equals(oj9Var.c) && Intrinsics.b(this.d, oj9Var.d) && this.e.equals(oj9Var.e);
    }

    public final int hashCode() {
        int iD = y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return this.e.hashCode() + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("SharedDataSubscription(id=", this.a, ", runtimeId=", this.b, ", scopePrefix=");
        dv9.x(sbO, this.c, ", key=", this.d, ", listener=");
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }
}
