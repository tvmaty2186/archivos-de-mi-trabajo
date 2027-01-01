package defpackage;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bx1 implements ku0 {
    public static final bx1 r = new bx1("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
    public static final qh1 s = new qh1(22);
    public final CharSequence a;
    public final Layout.Alignment b;
    public final Layout.Alignment c;
    public final Bitmap d;
    public final float e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f388i;
    public final float j;
    public final float k;
    public final boolean l;
    public final int m;
    public final int n;
    public final float o;
    public final int p;
    public final float q;

    public bx1(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i2, int i3, float f2, int i4, int i5, float f3, float f4, float f5, boolean z, int i6, int i7, float f6) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            jna.d(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.a = charSequence.toString();
        } else {
            this.a = null;
        }
        this.b = alignment;
        this.c = alignment2;
        this.d = bitmap;
        this.e = f;
        this.f = i2;
        this.g = i3;
        this.f387h = f2;
        this.f388i = i4;
        this.j = f4;
        this.k = f5;
        this.l = z;
        this.m = i6;
        this.n = i5;
        this.o = f3;
        this.p = i7;
        this.q = f6;
    }

    public final zw1 a() {
        zw1 zw1Var = new zw1();
        zw1Var.a = this.a;
        zw1Var.b = this.d;
        zw1Var.c = this.b;
        zw1Var.d = this.c;
        zw1Var.e = this.e;
        zw1Var.f = this.f;
        zw1Var.g = this.g;
        zw1Var.f4779h = this.f387h;
        zw1Var.f4780i = this.f388i;
        zw1Var.j = this.n;
        zw1Var.k = this.o;
        zw1Var.l = this.j;
        zw1Var.m = this.k;
        zw1Var.n = this.l;
        zw1Var.o = this.m;
        zw1Var.p = this.p;
        zw1Var.q = this.q;
        return zw1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bx1.class == obj.getClass()) {
            bx1 bx1Var = (bx1) obj;
            if (TextUtils.equals(this.a, bx1Var.a) && this.b == bx1Var.b && this.c == bx1Var.c) {
                Bitmap bitmap = bx1Var.d;
                Bitmap bitmap2 = this.d;
                if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                    if (this.e == bx1Var.e && this.f == bx1Var.f && this.g == bx1Var.g && this.f387h == bx1Var.f387h && this.f388i == bx1Var.f388i && this.j == bx1Var.j && this.k == bx1Var.k && this.l == bx1Var.l && this.m == bx1Var.m && this.n == bx1Var.n && this.o == bx1Var.o && this.p == bx1Var.p && this.q == bx1Var.q) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, Float.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), Float.valueOf(this.f387h), Integer.valueOf(this.f388i), Float.valueOf(this.j), Float.valueOf(this.k), Boolean.valueOf(this.l), Integer.valueOf(this.m), Integer.valueOf(this.n), Float.valueOf(this.o), Integer.valueOf(this.p), Float.valueOf(this.q)});
    }
}
