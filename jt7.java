package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jt7 {
    public final String a;
    public final String b;
    public final String c;
    public final ss7 d;

    public jt7(String str, String str2, String str3, ss7 ss7Var) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = ss7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jt7)) {
            return false;
        }
        jt7 jt7Var = (jt7) obj;
        return Intrinsics.b(this.a, jt7Var.a) && this.b.equals(jt7Var.b) && this.c.equals(jt7Var.c) && this.d.equals(jt7Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("ChapterKey(user=", this.a, ", book=", this.b, ", chapter=");
        sbO.append(this.c);
        sbO.append(", activity=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
