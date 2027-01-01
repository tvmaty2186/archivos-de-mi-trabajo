package defpackage;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qq0 {
    public vq5 a;
    public vq5 b;
    public vq5 c;
    public vq5 d;
    public vq5 e;
    public vq5 f;
    public vq5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public vq5 f3985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public vq5 f3986i;
    public vq5 j;
    public vq5 k;
    public vq5 l;
    public vq5 m;

    public static fm1 a(fs1 fs1Var, fs1 fs1Var2, fs1 fs1Var3, fs1 fs1Var4, float f, float f2) {
        float f3 = fs1Var.b;
        float f4 = fs1Var3.b;
        float f5 = f3 + f4;
        float f6 = fs1Var.a;
        float f7 = fs1Var2.a;
        float f8 = f6 + f7;
        float f9 = fs1Var2.b;
        float f10 = fs1Var4.b;
        float f11 = f9 + f10;
        float f12 = fs1Var3.a;
        float f13 = fs1Var4.a;
        float f14 = f12 + f13;
        float fMin = f5 > 0.0f ? Math.min(f2 / f5, 1.0f) : 0.0f;
        float fMin2 = f8 > 0.0f ? Math.min(f / f8, 1.0f) : 0.0f;
        float fMin3 = f11 > 0.0f ? Math.min(f2 / f11, 1.0f) : 0.0f;
        float fMin4 = f14 > 0.0f ? Math.min(f / f14, 1.0f) : 0.0f;
        return new fm1(new fs1(Math.min(fMin2, fMin) * f6, Math.min(fMin2, fMin) * f3), new fs1(Math.min(fMin3, fMin2) * f7, Math.min(fMin3, fMin2) * f9), new fs1(Math.min(fMin4, fMin) * f12, Math.min(fMin4, fMin) * f4), new fs1(Math.min(fMin4, fMin3) * f13, Math.min(fMin4, fMin3) * f10));
    }

    public final boolean b() {
        return (this.a == null && this.b == null && this.c == null && this.d == null && this.e == null && this.f == null && this.g == null && this.f3985h == null && this.f3986i == null && this.j == null && this.k == null && this.l == null && this.m == null) ? false : true;
    }

    public final fm1 c(int i2, Context context, float f, float f2) {
        context.getClass();
        fs1 fs1Var = new fs1(0.0f, 0.0f);
        if (i2 == 0) {
            vq5 vq5Var = this.j;
            if (vq5Var == null && (vq5Var = this.f) == null && (vq5Var = this.b) == null) {
                vq5Var = this.a;
            }
            fs1 fs1Var2 = vq5Var != null ? new fs1(vq5Var, f, f2) : fs1Var;
            vq5 vq5Var2 = this.l;
            if (vq5Var2 == null && (vq5Var2 = this.g) == null && (vq5Var2 = this.c) == null) {
                vq5Var2 = this.a;
            }
            fs1 fs1Var3 = vq5Var2 != null ? new fs1(vq5Var2, f, f2) : fs1Var;
            vq5 vq5Var3 = this.k;
            if (vq5Var3 == null && (vq5Var3 = this.f3985h) == null && (vq5Var3 = this.d) == null) {
                vq5Var3 = this.a;
            }
            fs1 fs1Var4 = vq5Var3 != null ? new fs1(vq5Var3, f, f2) : fs1Var;
            vq5 vq5Var4 = this.m;
            if (vq5Var4 == null && (vq5Var4 = this.f3986i) == null && (vq5Var4 = this.e) == null) {
                vq5Var4 = this.a;
            }
            if (vq5Var4 != null) {
                fs1Var = new fs1(vq5Var4, f, f2);
            }
            return a(fs1Var2, fs1Var3, fs1Var4, fs1Var, f, f2);
        }
        if (i2 != 1) {
            zg0.p("Expected?.resolved layout direction");
            return null;
        }
        boolean z = context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true);
        vq5 vq5Var5 = this.l;
        if (z) {
            if (vq5Var5 == null && (vq5Var5 = this.g) == null && (vq5Var5 = this.c) == null) {
                vq5Var5 = this.a;
            }
            fs1 fs1Var5 = vq5Var5 != null ? new fs1(vq5Var5, f, f2) : fs1Var;
            vq5 vq5Var6 = this.j;
            if (vq5Var6 == null && (vq5Var6 = this.f) == null && (vq5Var6 = this.b) == null) {
                vq5Var6 = this.a;
            }
            fs1 fs1Var6 = vq5Var6 != null ? new fs1(vq5Var6, f, f2) : fs1Var;
            vq5 vq5Var7 = this.m;
            if (vq5Var7 == null && (vq5Var7 = this.f3986i) == null && (vq5Var7 = this.e) == null) {
                vq5Var7 = this.a;
            }
            fs1 fs1Var7 = vq5Var7 != null ? new fs1(vq5Var7, f, f2) : fs1Var;
            vq5 vq5Var8 = this.k;
            if (vq5Var8 == null && (vq5Var8 = this.f3985h) == null && (vq5Var8 = this.d) == null) {
                vq5Var8 = this.a;
            }
            if (vq5Var8 != null) {
                fs1Var = new fs1(vq5Var8, f, f2);
            }
            return a(fs1Var5, fs1Var6, fs1Var7, fs1Var, f, f2);
        }
        if (vq5Var5 == null && (vq5Var5 = this.g) == null && (vq5Var5 = this.b) == null) {
            vq5Var5 = this.a;
        }
        fs1 fs1Var8 = vq5Var5 != null ? new fs1(vq5Var5, f, f2) : fs1Var;
        vq5 vq5Var9 = this.j;
        if (vq5Var9 == null && (vq5Var9 = this.f) == null && (vq5Var9 = this.c) == null) {
            vq5Var9 = this.a;
        }
        fs1 fs1Var9 = vq5Var9 != null ? new fs1(vq5Var9, f, f2) : fs1Var;
        vq5 vq5Var10 = this.m;
        if (vq5Var10 == null && (vq5Var10 = this.f3985h) == null && (vq5Var10 = this.d) == null) {
            vq5Var10 = this.a;
        }
        fs1 fs1Var10 = vq5Var10 != null ? new fs1(vq5Var10, f, f2) : fs1Var;
        vq5 vq5Var11 = this.k;
        if (vq5Var11 == null && (vq5Var11 = this.f3986i) == null && (vq5Var11 = this.e) == null) {
            vq5Var11 = this.a;
        }
        if (vq5Var11 != null) {
            fs1Var = new fs1(vq5Var11, f, f2);
        }
        return a(fs1Var8, fs1Var9, fs1Var10, fs1Var, f, f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qq0)) {
            return false;
        }
        qq0 qq0Var = (qq0) obj;
        return Intrinsics.b(this.a, qq0Var.a) && Intrinsics.b(this.b, qq0Var.b) && Intrinsics.b(this.c, qq0Var.c) && Intrinsics.b(this.d, qq0Var.d) && Intrinsics.b(this.e, qq0Var.e) && Intrinsics.b(this.f, qq0Var.f) && Intrinsics.b(this.g, qq0Var.g) && Intrinsics.b(this.f3985h, qq0Var.f3985h) && Intrinsics.b(this.f3986i, qq0Var.f3986i) && Intrinsics.b(this.j, qq0Var.j) && Intrinsics.b(this.k, qq0Var.k) && Intrinsics.b(this.l, qq0Var.l) && Intrinsics.b(this.m, qq0Var.m);
    }

    public final int hashCode() {
        vq5 vq5Var = this.a;
        int iHashCode = (vq5Var == null ? 0 : vq5Var.hashCode()) * 31;
        vq5 vq5Var2 = this.b;
        int iHashCode2 = (iHashCode + (vq5Var2 == null ? 0 : vq5Var2.hashCode())) * 31;
        vq5 vq5Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (vq5Var3 == null ? 0 : vq5Var3.hashCode())) * 31;
        vq5 vq5Var4 = this.d;
        int iHashCode4 = (iHashCode3 + (vq5Var4 == null ? 0 : vq5Var4.hashCode())) * 31;
        vq5 vq5Var5 = this.e;
        int iHashCode5 = (iHashCode4 + (vq5Var5 == null ? 0 : vq5Var5.hashCode())) * 31;
        vq5 vq5Var6 = this.f;
        int iHashCode6 = (iHashCode5 + (vq5Var6 == null ? 0 : vq5Var6.hashCode())) * 31;
        vq5 vq5Var7 = this.g;
        int iHashCode7 = (iHashCode6 + (vq5Var7 == null ? 0 : vq5Var7.hashCode())) * 31;
        vq5 vq5Var8 = this.f3985h;
        int iHashCode8 = (iHashCode7 + (vq5Var8 == null ? 0 : vq5Var8.hashCode())) * 31;
        vq5 vq5Var9 = this.f3986i;
        int iHashCode9 = (iHashCode8 + (vq5Var9 == null ? 0 : vq5Var9.hashCode())) * 31;
        vq5 vq5Var10 = this.j;
        int iHashCode10 = (iHashCode9 + (vq5Var10 == null ? 0 : vq5Var10.hashCode())) * 31;
        vq5 vq5Var11 = this.k;
        int iHashCode11 = (iHashCode10 + (vq5Var11 == null ? 0 : vq5Var11.hashCode())) * 31;
        vq5 vq5Var12 = this.l;
        int iHashCode12 = (iHashCode11 + (vq5Var12 == null ? 0 : vq5Var12.hashCode())) * 31;
        vq5 vq5Var13 = this.m;
        return iHashCode12 + (vq5Var13 != null ? vq5Var13.hashCode() : 0);
    }

    public final String toString() {
        return "BorderRadiusStyle(uniform=" + this.a + ", topLeft=" + this.b + ", topRight=" + this.c + ", bottomLeft=" + this.d + ", bottomRight=" + this.e + ", topStart=" + this.f + ", topEnd=" + this.g + ", bottomStart=" + this.f3985h + ", bottomEnd=" + this.f3986i + ", startStart=" + this.j + ", startEnd=" + this.k + ", endStart=" + this.l + ", endEnd=" + this.m + ")";
    }
}
