package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e29 {
    public final l1b a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public e29(l1b l1bVar, int i2, long j, long j2, long j3, long j4) {
        l1bVar.getClass();
        this.a = l1bVar;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
    }

    public static e29 a(e29 e29Var, int i2, long j, long j2, long j3, int i3) {
        l1b l1bVar = e29Var.a;
        if ((i3 & 2) != 0) {
            i2 = e29Var.b;
        }
        int i4 = i2;
        long j4 = e29Var.c;
        if ((i3 & 8) != 0) {
            j = e29Var.d;
        }
        long j5 = j;
        long j6 = (i3 & 32) != 0 ? e29Var.f : j3;
        l1bVar.getClass();
        return new e29(l1bVar, i4, j4, j5, j2, j6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e29)) {
            return false;
        }
        e29 e29Var = (e29) obj;
        return Intrinsics.b(this.a, e29Var.a) && this.b == e29Var.b && this.c == e29Var.c && this.d == e29Var.d && this.e == e29Var.e && this.f == e29Var.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + y02.c(y02.c(y02.c(ij6.d(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VersionMilestone(version=");
        sb.append(this.a);
        sb.append(", sessionCount=");
        sb.append(this.b);
        sb.append(", firstSessionTime=");
        sb.append(this.c);
        sb.append(", lastSessionTime=");
        sb.append(this.d);
        sb.append(", currentSessionDuration=");
        sb.append(this.e);
        sb.append(", lastSessionDuration=");
        return js1.j(sb, this.f, ')');
    }
}
