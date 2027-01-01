package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class is5 {
    public final boolean a;
    public final long b;
    public final long c;
    public final long d;
    public final int e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3321i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;
    public final int n;
    public final int o;

    public is5(boolean z, long j, long j2, long j3, int i2, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, int i3, int i4) {
        this.a = z;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = i2;
        this.f = j4;
        this.g = j5;
        this.f3320h = j6;
        this.f3321i = j7;
        this.j = j8;
        this.k = j9;
        this.l = j10;
        this.m = j11;
        this.n = i3;
        this.o = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof is5)) {
            return false;
        }
        is5 is5Var = (is5) obj;
        return this.a == is5Var.a && this.b == is5Var.b && this.c == is5Var.c && this.d == is5Var.d && this.e == is5Var.e && this.f == is5Var.f && this.g == is5Var.g && this.f3320h == is5Var.f3320h && this.f3321i == is5Var.f3321i && this.j == is5Var.j && this.k == is5Var.k && this.l == is5Var.l && this.m == is5Var.m && this.n == is5Var.n && this.o == is5Var.o;
    }

    public final int hashCode() {
        return Integer.hashCode(this.o) + ij6.d(this.n, y02.c(y02.c(y02.c(y02.c(y02.c(y02.c(y02.c(y02.c(ij6.d(this.e, y02.c(y02.c(y02.c(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31, this.f), 31, this.g), 31, this.f3320h), 31, this.f3321i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31);
    }

    public final String toString() {
        Locale locale = Locale.US;
        long j = this.b;
        String str = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(j * 9.5367431640625E-7d)}, 1));
        long j2 = this.c;
        String str2 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(j2 * 9.5367431640625E-7d)}, 1));
        String str3 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j2 > 0 ? (j / j2) * 100.0f : 0.0f)}, 1));
        String str4 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(this.d * 9.5367431640625E-7d)}, 1));
        String str5 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(((double) this.e) * 9.765625E-4d)}, 1));
        String str6 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(this.f * 9.765625E-4d)}, 1));
        String str7 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(this.g * 9.765625E-4d)}, 1));
        String str8 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(this.f3320h * 9.765625E-4d)}, 1));
        String str9 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(this.f3321i * 9.5367431640625E-7d)}, 1));
        StringBuilder sbO = dv9.o("[Java=", str, "MB/", str2, "MB (");
        dv9.x(sbO, str3, "%), Native=", str4, "MB, Pss=");
        dv9.x(sbO, str5, "MB, Graphics=", str6, "MB, JavaHeap=");
        dv9.x(sbO, str7, "MB, NativeHeap=", str8, "MB, Avail=");
        return qub.e(this.a ? 1 : 0, str9, "MB, Low=", "]", sbO);
    }
}
