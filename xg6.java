package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class xg6 {
    public final String a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f4566i;
    public final int j;

    public xg6(String str, long j, long j2, boolean z, long j3, long j4, long j5, String str2, long j6, int i2) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = z;
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.f4565h = str2;
        this.f4566i = j6;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xg6)) {
            return false;
        }
        xg6 xg6Var = (xg6) obj;
        return this.a.equals(xg6Var.a) && this.b == xg6Var.b && this.c == xg6Var.c && this.d == xg6Var.d && this.e == xg6Var.e && this.f == xg6Var.f && this.g == xg6Var.g && this.f4565h.equals(xg6Var.f4565h) && this.f4566i == xg6Var.f4566i && this.j == xg6Var.j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + y02.c(y02.d(y02.c(y02.c(y02.c(qub.a(y02.c(y02.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.f4565h), 31, this.f4566i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(level=");
        sb.append(this.a);
        sb.append(", availableBytes=");
        sb.append(this.b);
        sb.append(", totalBytes=");
        sb.append(this.c);
        sb.append(", lowMemory=");
        sb.append(this.d);
        sb.append(", javaHeapUsedBytes=");
        sb.append(this.e);
        sb.append(", javaHeapLimitBytes=");
        sb.append(this.f);
        sb.append(", elapsedMs=");
        sb.append(this.g);
        sb.append(", source=");
        sb.append(this.f4565h);
        sb.append(", thresholdBytes=");
        sb.append(this.f4566i);
        sb.append(", orientation=");
        return v10.g(sb, this.j, ')');
    }
}
