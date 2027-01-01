package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class as5 {
    public final boolean a;
    public final long b;
    public final String c;
    public final long d;
    public final long e;
    public final long f;

    public as5(boolean z, long j, String str, long j2, long j3, long j4) {
        this.a = z;
        this.b = j;
        this.c = str;
        this.d = j2;
        this.e = j3;
        this.f = j4;
    }

    public static as5 a(as5 as5Var, boolean z, long j, String str, long j2, int i2) {
        if ((i2 & 1) != 0) {
            z = as5Var.a;
        }
        boolean z2 = z;
        if ((i2 & 2) != 0) {
            j = as5Var.b;
        }
        long j3 = j;
        String str2 = (i2 & 4) != 0 ? as5Var.c : str;
        long j4 = (i2 & 8) != 0 ? as5Var.d : j2;
        long j5 = as5Var.e;
        long j6 = as5Var.f;
        as5Var.getClass();
        return new as5(z2, j3, str2, j4, j5, j6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof as5)) {
            return false;
        }
        as5 as5Var = (as5) obj;
        return this.a == as5Var.a && this.b == as5Var.b && this.c.equals(as5Var.c) && this.d == as5Var.d && this.e == as5Var.e && this.f == as5Var.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + y02.c(y02.c(y02.d(y02.c(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(foreground=");
        sb.append(this.a);
        sb.append(", generation=");
        sb.append(this.b);
        sb.append(", page=");
        sb.append(this.c);
        sb.append(", changedElapsedMs=");
        sb.append(this.d);
        sb.append(", foregroundMs=");
        sb.append(this.e);
        sb.append(", backgroundMs=");
        return js1.j(sb, this.f, ')');
    }
}
