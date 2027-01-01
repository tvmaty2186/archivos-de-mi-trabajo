package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class nha {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImmutableList f3722i;
    public final ImmutableList j;
    public final ImmutableList k;
    public final int l;
    public final int m;
    public final ImmutableList n;
    public final jha o;
    public final ImmutableList p;
    public final boolean q;
    public final int r;
    public final ImmutableMap s;
    public final ImmutableSet t;

    static {
        new nha(new kha());
        jya.J(1);
        jya.J(2);
        jya.J(3);
        jya.J(4);
        js1.p(5, 6, 7, 8, 9);
        js1.p(10, 11, 12, 13, 14);
        js1.p(15, 16, 17, 18, 19);
        js1.p(20, 21, 22, 23, 24);
        js1.p(25, 26, 27, 28, 29);
        js1.p(30, 31, 32, 33, 34);
    }

    public nha(kha khaVar) {
        this.a = khaVar.a;
        this.b = khaVar.b;
        this.c = khaVar.c;
        this.d = khaVar.d;
        this.e = khaVar.e;
        this.f = khaVar.f;
        this.g = khaVar.g;
        this.f3721h = khaVar.f3494h;
        this.f3722i = khaVar.f3495i;
        this.j = khaVar.j;
        this.k = khaVar.k;
        this.l = khaVar.l;
        this.m = khaVar.m;
        this.n = khaVar.n;
        this.o = khaVar.o;
        this.p = khaVar.p;
        this.q = khaVar.q;
        this.r = khaVar.r;
        this.s = ImmutableMap.copyOf((Map) khaVar.s);
        this.t = ImmutableSet.copyOf((Collection) khaVar.t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        nha nhaVar = (nha) obj;
        return this.a == nhaVar.a && this.b == nhaVar.b && this.c == nhaVar.c && this.d == nhaVar.d && this.f3721h == nhaVar.f3721h && this.e == nhaVar.e && this.f == nhaVar.f && this.g == nhaVar.g && this.f3722i.equals(nhaVar.f3722i) && this.j.equals(nhaVar.j) && this.k.equals(nhaVar.k) && this.l == nhaVar.l && this.m == nhaVar.m && this.n.equals(nhaVar.n) && this.o.equals(nhaVar.o) && this.p.equals(nhaVar.p) && this.q == nhaVar.q && this.r == nhaVar.r && this.s.equals(nhaVar.s) && this.t.equals(nhaVar.t);
    }

    public int hashCode() {
        int iHashCode = (this.n.hashCode() + ((((((this.k.hashCode() + ((this.j.hashCode() + ((this.f3722i.hashCode() + ((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 28629151) + (this.f3721h ? 1 : 0)) * 31) + this.e) * 31) + this.f) * 31) + (this.g ? 1 : 0)) * 31)) * 31)) * 961)) * 961) + this.l) * 31) + this.m) * 31)) * 31;
        this.o.getClass();
        return this.t.hashCode() + ((this.s.hashCode() + ((((((this.p.hashCode() + ((iHashCode + 29791) * 31)) * 961) + (this.q ? 1 : 0)) * 31) + this.r) * 28629151)) * 31);
    }
}
