package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qu7 implements ku0 {
    public final Object a;
    public final int b;
    public final td6 c;
    public final Object d;
    public final int e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3992i;

    public qu7(Object obj, int i2, td6 td6Var, Object obj2, int i3, long j, long j2, int i4, int i5) {
        this.a = obj;
        this.b = i2;
        this.c = td6Var;
        this.d = obj2;
        this.e = i3;
        this.f = j;
        this.g = j2;
        this.f3991h = i4;
        this.f3992i = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qu7.class == obj.getClass()) {
            qu7 qu7Var = (qu7) obj;
            if (this.b == qu7Var.b && this.e == qu7Var.e && this.f == qu7Var.f && this.g == qu7Var.g && this.f3991h == qu7Var.f3991h && this.f3992i == qu7Var.f3992i && hya.y(this.a, qu7Var.a) && hya.y(this.d, qu7Var.d) && hya.y(this.c, qu7Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), this.c, this.d, Integer.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), Integer.valueOf(this.f3991h), Integer.valueOf(this.f3992i)});
    }
}
