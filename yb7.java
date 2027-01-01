package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class yb7 {
    public final String a;
    public final String b;
    public final wb7 c;
    public final uq d;
    public final ts e;
    public final long f;

    public yb7(String str, uq uqVar, ts tsVar, long j) {
        xb7 xb7Var = new xb7();
        str.getClass();
        this.a = str;
        this.b = "0.2.3";
        this.c = xb7Var;
        this.d = uqVar;
        this.e = tsVar;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yb7)) {
            return false;
        }
        yb7 yb7Var = (yb7) obj;
        return Intrinsics.b(this.a, yb7Var.a) && Intrinsics.b(this.b, yb7Var.b) && Intrinsics.b(this.c, yb7Var.c) && Intrinsics.b(this.d, yb7Var.d) && Intrinsics.b(this.e, yb7Var.e) && this.f == yb7Var.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + y02.d(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ObservabilityInstallConfig(appId=");
        sb.append(this.a);
        sb.append(", sdkVersion=");
        sb.append(this.b);
        sb.append(", contextProvider=");
        sb.append(this.c);
        sb.append(", apmConnection=");
        sb.append(this.d);
        sb.append(", stability=");
        sb.append(this.e);
        sb.append(", launchDurationMillis=");
        return js1.j(sb, this.f, ')');
    }
}
