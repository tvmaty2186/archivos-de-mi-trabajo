package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class zp7 implements tj6 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f4753h;

    public zp7(int i2, String str, String str2, int i3, int i4, int i5, int i6, byte[] bArr) {
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.f4753h = bArr;
    }

    public static zp7 b(gl7 gl7Var) {
        int iG = gl7Var.g();
        String strP = rk6.p(gl7Var.r(gl7Var.g(), StandardCharsets.US_ASCII));
        String strR = gl7Var.r(gl7Var.g(), StandardCharsets.UTF_8);
        int iG2 = gl7Var.g();
        int iG3 = gl7Var.g();
        int iG4 = gl7Var.g();
        int iG5 = gl7Var.g();
        int iG6 = gl7Var.g();
        byte[] bArr = new byte[iG6];
        gl7Var.e(bArr, 0, iG6);
        return new zp7(iG, strP, strR, iG2, iG3, iG4, iG5, bArr);
    }

    @Override // defpackage.tj6
    public final void a(zd6 zd6Var) {
        zd6Var.a(this.a, this.f4753h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zp7.class != obj.getClass()) {
            return false;
        }
        zp7 zp7Var = (zp7) obj;
        return this.a == zp7Var.a && this.b.equals(zp7Var.b) && this.c.equals(zp7Var.c) && this.d == zp7Var.d && this.e == zp7Var.e && this.f == zp7Var.f && this.g == zp7Var.g && Arrays.equals(this.f4753h, zp7Var.f4753h);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f4753h) + ((((((((y02.d(y02.d((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
