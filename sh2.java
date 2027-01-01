package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class sh2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public sh2(String str, String str2, String str3, String str4) {
        str.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh2)) {
            return false;
        }
        sh2 sh2Var = (sh2) obj;
        return Intrinsics.b(this.a, sh2Var.a) && this.b.equals(sh2Var.b) && Intrinsics.b(this.c, sh2Var.c) && this.d.equals(sh2Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceIdResult(deviceId=");
        sb.append(this.a);
        sb.append(", gsfId=");
        sb.append(this.b);
        sb.append(", androidId=");
        sb.append(this.c);
        sb.append(", mediaDrmId=");
        return ij6.i(')', this.d, sb);
    }
}
