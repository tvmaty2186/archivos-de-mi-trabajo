package defpackage;

import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ce6 {
    public static final ce6 B;
    public final ImmutableList A;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final byte[] f;
    public final Integer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f429i;
    public final Integer j;
    public final Boolean k;
    public final Integer l;
    public final Integer m;
    public final Integer n;
    public final Integer o;
    public final Integer p;
    public final Integer q;
    public final Integer r;
    public final CharSequence s;
    public final CharSequence t;
    public final CharSequence u;
    public final Integer v;
    public final Integer w;
    public final CharSequence x;
    public final CharSequence y;
    public final Integer z;

    static {
        zd6 zd6Var = new zd6();
        zd6Var.z = ImmutableList.of();
        B = new ce6(zd6Var);
        js1.p(0, 1, 2, 3, 4);
        js1.p(5, 6, 8, 9, 10);
        js1.p(11, 12, 13, 14, 15);
        js1.p(16, 17, 18, 19, 20);
        js1.p(21, 22, 23, 24, 25);
        js1.p(26, 27, 28, 29, 30);
        js1.p(31, 32, 33, 34, 1000);
    }

    public ce6(zd6 zd6Var) {
        Boolean boolValueOf = zd6Var.k;
        Integer numValueOf = zd6Var.j;
        Integer numValueOf2 = zd6Var.y;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        default:
                            i2 = 0;
                            break;
                        case 21:
                            i2 = 2;
                            break;
                        case 22:
                            i2 = 3;
                            break;
                        case 23:
                            i2 = 4;
                            break;
                        case 24:
                            i2 = 5;
                            break;
                        case 25:
                            i2 = 6;
                            break;
                    }
                    i4 = i2;
                }
                numValueOf = Integer.valueOf(i4);
            }
        } else if (numValueOf != null) {
            boolean z = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z);
            if (z && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i3 = 21;
                        break;
                    case 3:
                        i3 = 22;
                        break;
                    case 4:
                        i3 = 23;
                        break;
                    case 5:
                        i3 = 24;
                        break;
                    case 6:
                        i3 = 25;
                        break;
                    default:
                        i3 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i3);
            }
        }
        this.a = zd6Var.a;
        this.b = zd6Var.b;
        this.c = zd6Var.c;
        this.d = zd6Var.d;
        this.e = zd6Var.e;
        this.f = zd6Var.f;
        this.g = zd6Var.g;
        this.f428h = zd6Var.f4720h;
        this.f429i = zd6Var.f4721i;
        this.j = numValueOf;
        this.k = boolValueOf;
        Integer num = zd6Var.l;
        this.l = num;
        this.m = num;
        this.n = zd6Var.m;
        this.o = zd6Var.n;
        this.p = zd6Var.o;
        this.q = zd6Var.p;
        this.r = zd6Var.q;
        this.s = zd6Var.r;
        this.t = zd6Var.s;
        this.u = zd6Var.t;
        this.v = zd6Var.u;
        this.w = zd6Var.v;
        this.x = zd6Var.w;
        this.y = zd6Var.x;
        this.z = numValueOf2;
        this.A = zd6Var.z;
    }

    public final zd6 a() {
        zd6 zd6Var = new zd6();
        zd6Var.a = this.a;
        zd6Var.b = this.b;
        zd6Var.c = this.c;
        zd6Var.d = this.d;
        zd6Var.e = this.e;
        zd6Var.f = this.f;
        zd6Var.g = this.g;
        zd6Var.f4720h = this.f428h;
        zd6Var.f4721i = this.f429i;
        zd6Var.j = this.j;
        zd6Var.k = this.k;
        zd6Var.l = this.m;
        zd6Var.m = this.n;
        zd6Var.n = this.o;
        zd6Var.o = this.p;
        zd6Var.p = this.q;
        zd6Var.q = this.r;
        zd6Var.r = this.s;
        zd6Var.s = this.t;
        zd6Var.t = this.u;
        zd6Var.u = this.v;
        zd6Var.v = this.w;
        zd6Var.w = this.x;
        zd6Var.x = this.y;
        zd6Var.y = this.z;
        zd6Var.z = this.A;
        return zd6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ce6.class != obj.getClass()) {
            return false;
        }
        ce6 ce6Var = (ce6) obj;
        return Objects.equals(this.a, ce6Var.a) && Objects.equals(this.b, ce6Var.b) && Objects.equals(this.c, ce6Var.c) && Objects.equals(this.d, ce6Var.d) && Objects.equals(this.e, ce6Var.e) && Arrays.equals(this.f, ce6Var.f) && Objects.equals(this.g, ce6Var.g) && Objects.equals(this.f428h, ce6Var.f428h) && Objects.equals(this.f429i, ce6Var.f429i) && Objects.equals(this.j, ce6Var.j) && Objects.equals(this.k, ce6Var.k) && Objects.equals(this.m, ce6Var.m) && Objects.equals(this.n, ce6Var.n) && Objects.equals(this.o, ce6Var.o) && Objects.equals(this.p, ce6Var.p) && Objects.equals(this.q, ce6Var.q) && Objects.equals(this.r, ce6Var.r) && Objects.equals(this.s, ce6Var.s) && Objects.equals(this.t, ce6Var.t) && Objects.equals(this.u, ce6Var.u) && Objects.equals(this.v, ce6Var.v) && Objects.equals(this.w, ce6Var.w) && Objects.equals(this.x, ce6Var.x) && Objects.equals(this.y, ce6Var.y) && Objects.equals(this.z, ce6Var.z) && Objects.equals(this.A, ce6Var.A);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, null, null, this.e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f)), this.g, null, this.f428h, this.f429i, this.j, this.k, null, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, null, this.y, this.z, true, this.A);
    }
}
