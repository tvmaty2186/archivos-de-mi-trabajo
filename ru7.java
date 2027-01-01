package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ru7 {
    public final Object a;
    public final int b;
    public final ud6 c;
    public final Object d;
    public final int e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4076i;

    static {
        js1.p(0, 1, 2, 3, 4);
        jya.J(5);
        jya.J(6);
    }

    public ru7(Object obj, int i2, ud6 ud6Var, Object obj2, int i3, long j, long j2, int i4, int i5) {
        this.a = obj;
        this.b = i2;
        this.c = ud6Var;
        this.d = obj2;
        this.e = i3;
        this.f = j;
        this.g = j2;
        this.f4075h = i4;
        this.f4076i = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ru7.class == obj.getClass()) {
            ru7 ru7Var = (ru7) obj;
            if (this.b == ru7Var.b && this.e == ru7Var.e && this.f == ru7Var.f && this.g == ru7Var.g && this.f4075h == ru7Var.f4075h && this.f4076i == ru7Var.f4076i && Objects.equals(this.c, ru7Var.c) && Objects.equals(this.a, ru7Var.a) && Objects.equals(this.d, ru7Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), this.c, this.d, Integer.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), Integer.valueOf(this.f4075h), Integer.valueOf(this.f4076i));
    }
}
