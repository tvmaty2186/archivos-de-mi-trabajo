package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class au0 {
    public static final Regex d = new Regex("^[A-Za-z0-9-]+$");
    public final String a;
    public final String b;
    public final String c;

    public au0(String str, String str2, String str3) {
        qub.D(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean a() {
        return n39.s(this.a) && n39.s(this.b);
    }

    public final String b() {
        return n39.u(this.a, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof au0)) {
            return false;
        }
        au0 au0Var = (au0) obj;
        return Intrinsics.b(this.a, au0Var.a) && Intrinsics.b(this.b, au0Var.b) && Intrinsics.b(this.c, au0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + y02.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return dv9.l(dv9.o("BundleKey(biz=", this.a, ", entry=", this.b, ", version="), this.c, ")");
    }
}
