package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pg3 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final int e;
    public final int f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f3881i;
    public final int j;

    public pg3(String str, String str2, boolean z, int i2, int i3, int i4, float f, float f2, float f3, int i5) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = f;
        this.f3880h = f2;
        this.f3881i = f3;
        this.j = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pg3)) {
            return false;
        }
        pg3 pg3Var = (pg3) obj;
        return Intrinsics.b(this.a, pg3Var.a) && Intrinsics.b(this.b, pg3Var.b) && this.c == pg3Var.c && this.d == pg3Var.d && this.e == pg3Var.e && this.f == pg3Var.f && Float.compare(this.g, pg3Var.g) == 0 && Float.compare(this.f3880h, pg3Var.f3880h) == 0 && Float.compare(this.f3881i, pg3Var.f3881i) == 0 && this.j == pg3Var.j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + js1.a(this.f3881i, js1.a(this.f3880h, js1.a(this.g, ij6.d(this.f, ij6.d(this.e, ij6.d(this.d, qub.a(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("RenderKey(content=", this.a, ", collapseText=", this.b, ", expanded=");
        sbO.append(this.c);
        sbO.append(", availableWidth=");
        sbO.append(this.d);
        sbO.append(", layoutDirection=");
        dv9.r(this.e, this.f, ", textDirection=", ", textSize=", sbO);
        sbO.append(this.g);
        sbO.append(", actionTextSize=");
        sbO.append(this.f3880h);
        sbO.append(", letterSpacing=");
        sbO.append(this.f3881i);
        sbO.append(", typefaceIdentity=");
        sbO.append(this.j);
        sbO.append(")");
        return sbO.toString();
    }
}
