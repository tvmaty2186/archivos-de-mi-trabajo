package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class be6 implements ku0 {
    public static final be6 G = new be6(new ae6());
    public static final ed6 H = new ed6(3);
    public final Integer A;
    public final Integer B;
    public final CharSequence C;
    public final CharSequence D;
    public final CharSequence E;
    public final Bundle F;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final CharSequence f;
    public final CharSequence g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ju1 f335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ju1 f336i;
    public final byte[] j;
    public final Integer k;
    public final Uri l;
    public final Integer m;
    public final Integer n;
    public final Integer o;
    public final Boolean p;
    public final Integer q;
    public final Integer r;
    public final Integer s;
    public final Integer t;
    public final Integer u;
    public final Integer v;
    public final Integer w;
    public final CharSequence x;
    public final CharSequence y;
    public final CharSequence z;

    public be6(ae6 ae6Var) {
        this.a = ae6Var.a;
        this.b = ae6Var.b;
        this.c = ae6Var.c;
        this.d = ae6Var.d;
        this.e = ae6Var.e;
        this.f = ae6Var.f;
        this.g = ae6Var.g;
        this.f335h = ae6Var.f56h;
        this.f336i = ae6Var.f57i;
        this.j = ae6Var.j;
        this.k = ae6Var.k;
        this.l = ae6Var.l;
        this.m = ae6Var.m;
        this.n = ae6Var.n;
        this.o = ae6Var.o;
        this.p = ae6Var.p;
        Integer num = ae6Var.q;
        this.q = num;
        this.r = num;
        this.s = ae6Var.r;
        this.t = ae6Var.s;
        this.u = ae6Var.t;
        this.v = ae6Var.u;
        this.w = ae6Var.v;
        this.x = ae6Var.w;
        this.y = ae6Var.x;
        this.z = ae6Var.y;
        this.A = ae6Var.z;
        this.B = ae6Var.A;
        this.C = ae6Var.B;
        this.D = ae6Var.C;
        this.E = ae6Var.D;
        this.F = ae6Var.E;
    }

    public final ae6 a() {
        ae6 ae6Var = new ae6();
        ae6Var.a = this.a;
        ae6Var.b = this.b;
        ae6Var.c = this.c;
        ae6Var.d = this.d;
        ae6Var.e = this.e;
        ae6Var.f = this.f;
        ae6Var.g = this.g;
        ae6Var.f56h = this.f335h;
        ae6Var.f57i = this.f336i;
        ae6Var.j = this.j;
        ae6Var.k = this.k;
        ae6Var.l = this.l;
        ae6Var.m = this.m;
        ae6Var.n = this.n;
        ae6Var.o = this.o;
        ae6Var.p = this.p;
        ae6Var.q = this.r;
        ae6Var.r = this.s;
        ae6Var.s = this.t;
        ae6Var.t = this.u;
        ae6Var.u = this.v;
        ae6Var.v = this.w;
        ae6Var.w = this.x;
        ae6Var.x = this.y;
        ae6Var.y = this.z;
        ae6Var.z = this.A;
        ae6Var.A = this.B;
        ae6Var.B = this.C;
        ae6Var.C = this.D;
        ae6Var.D = this.E;
        ae6Var.E = this.F;
        return ae6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && be6.class == obj.getClass()) {
            be6 be6Var = (be6) obj;
            if (iya.a(this.a, be6Var.a) && iya.a(this.b, be6Var.b) && iya.a(this.c, be6Var.c) && iya.a(this.d, be6Var.d) && iya.a(this.e, be6Var.e) && iya.a(this.f, be6Var.f) && iya.a(this.g, be6Var.g) && iya.a(this.f335h, be6Var.f335h) && iya.a(this.f336i, be6Var.f336i) && Arrays.equals(this.j, be6Var.j) && iya.a(this.k, be6Var.k) && iya.a(this.l, be6Var.l) && iya.a(this.m, be6Var.m) && iya.a(this.n, be6Var.n) && iya.a(this.o, be6Var.o) && iya.a(this.p, be6Var.p) && iya.a(this.r, be6Var.r) && iya.a(this.s, be6Var.s) && iya.a(this.t, be6Var.t) && iya.a(this.u, be6Var.u) && iya.a(this.v, be6Var.v) && iya.a(this.w, be6Var.w) && iya.a(this.x, be6Var.x) && iya.a(this.y, be6Var.y) && iya.a(this.z, be6Var.z) && iya.a(this.A, be6Var.A) && iya.a(this.B, be6Var.B) && iya.a(this.C, be6Var.C) && iya.a(this.D, be6Var.D) && iya.a(this.E, be6Var.E)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f335h, this.f336i, Integer.valueOf(Arrays.hashCode(this.j)), this.k, this.l, this.m, this.n, this.o, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E});
    }
}
