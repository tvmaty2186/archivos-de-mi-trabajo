package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yc8 {
    public final String a;
    public final int b;
    public final String c;
    public final int d;

    public yc8(String str, int i2, String str2, int i3) {
        str2.getClass();
        this.a = str;
        this.b = i2;
        this.c = str2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yc8)) {
            return false;
        }
        yc8 yc8Var = (yc8) obj;
        return Intrinsics.b(this.a, yc8Var.a) && this.b == yc8Var.b && Intrinsics.b(this.c, yc8Var.c) && this.d == yc8Var.d;
    }

    public final int hashCode() {
        String str = this.a;
        return Integer.hashCode(this.d) + y02.d(ij6.d(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.c);
    }

    public final String toString() {
        return qub.e(this.d, this.c, ", backPage=", ")", v10.l(this.b, "PushEnterPageParam(jumpType=", this.a, ", fromType=", ", pushId="));
    }
}
