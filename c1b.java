package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c1b extends b1b {
    public final String a;
    public final List b;
    public final int c;
    public final ss0 d;
    public final float e;
    public final ss0 f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f397h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f398i;
    public final int j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;

    public c1b(String str, List list, int i2, ss0 ss0Var, float f, ss0 ss0Var2, float f2, float f3, int i3, int i4, float f4, float f5, float f6, float f7) {
        this.a = str;
        this.b = list;
        this.c = i2;
        this.d = ss0Var;
        this.e = f;
        this.f = ss0Var2;
        this.g = f2;
        this.f397h = f3;
        this.f398i = i3;
        this.j = i4;
        this.k = f4;
        this.l = f5;
        this.m = f6;
        this.n = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !wq8.a(c1b.class).equals(wq8.a(obj.getClass()))) {
            return false;
        }
        c1b c1bVar = (c1b) obj;
        return this.a.equals(c1bVar.a) && Intrinsics.b(this.d, c1bVar.d) && this.e == c1bVar.e && Intrinsics.b(this.f, c1bVar.f) && this.g == c1bVar.g && this.f397h == c1bVar.f397h && this.f398i == c1bVar.f398i && this.j == c1bVar.j && this.k == c1bVar.k && this.l == c1bVar.l && this.m == c1bVar.m && this.n == c1bVar.n && this.c == c1bVar.c && Intrinsics.b(this.b, c1bVar.b);
    }

    public final int hashCode() {
        int iA = dv9.a(this.a.hashCode() * 31, 31, this.b);
        ss0 ss0Var = this.d;
        int iA2 = js1.a(this.e, (iA + (ss0Var != null ? ss0Var.hashCode() : 0)) * 31, 31);
        ss0 ss0Var2 = this.f;
        return Integer.hashCode(this.c) + js1.a(this.n, js1.a(this.m, js1.a(this.l, js1.a(this.k, ij6.d(this.j, ij6.d(this.f398i, js1.a(this.f397h, js1.a(this.g, (iA2 + (ss0Var2 != null ? ss0Var2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
