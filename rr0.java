package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rr0 {
    public final float a;
    public final float b;
    public final Integer c;
    public final Float d;
    public final Float e;
    public final Boolean f;

    public rr0(float f, float f2, Integer num, Float f3, Float f4, Boolean bool) {
        this.a = f;
        this.b = f2;
        this.c = num;
        this.d = f3;
        this.e = f4;
        this.f = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr0)) {
            return false;
        }
        rr0 rr0Var = (rr0) obj;
        return Float.compare(this.a, rr0Var.a) == 0 && Float.compare(this.b, rr0Var.b) == 0 && Intrinsics.b(this.c, rr0Var.c) && Intrinsics.b(this.d, rr0Var.d) && Intrinsics.b(this.e, rr0Var.e) && Intrinsics.b(this.f, rr0Var.f);
    }

    public final int hashCode() {
        int iA = js1.a(this.b, Float.hashCode(this.a) * 31, 31);
        Integer num = this.c;
        int iHashCode = (iA + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.d;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.e;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Boolean bool = this.f;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "BoxShadow(offsetX=" + this.a + ", offsetY=" + this.b + ", color=" + this.c + ", blurRadius=" + this.d + ", spreadDistance=" + this.e + ", inset=" + this.f + ")";
    }
}
