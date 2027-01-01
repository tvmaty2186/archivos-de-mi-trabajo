package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class kp0 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;

    public kp0(String str, String str2, String str3, int i2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kp0)) {
            return false;
        }
        kp0 kp0Var = (kp0) obj;
        return Intrinsics.b(this.a, kp0Var.a) && Intrinsics.b(this.b, kp0Var.b) && Intrinsics.b(this.c, kp0Var.c) && this.d == kp0Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return qub.e(this.d, this.c, ", chapterOrderId=", ")", dv9.o("BookExitData(bookId=", this.a, ", chapterId=", this.b, ", volumeId="));
    }
}
