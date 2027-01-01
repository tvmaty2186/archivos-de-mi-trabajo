package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class mha implements ku0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3640i;
    public final int j;
    public final boolean k;
    public final ImmutableList l;
    public final int m;
    public final ImmutableList n;
    public final int o;
    public final int p;
    public final int q;
    public final ImmutableList r;
    public final ImmutableList s;
    public final int t;
    public final int u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final ImmutableMap y;
    public final ImmutableSet z;

    static {
        new mha(new lha());
    }

    public mha(lha lhaVar) {
        this.a = lhaVar.a;
        this.b = lhaVar.b;
        this.c = lhaVar.c;
        this.d = lhaVar.d;
        this.e = lhaVar.e;
        this.f = lhaVar.f;
        this.g = lhaVar.g;
        this.f3639h = lhaVar.f3561h;
        this.f3640i = lhaVar.f3562i;
        this.j = lhaVar.j;
        this.k = lhaVar.k;
        this.l = lhaVar.l;
        this.m = lhaVar.m;
        this.n = lhaVar.n;
        this.o = lhaVar.o;
        this.p = lhaVar.p;
        this.q = lhaVar.q;
        this.r = lhaVar.r;
        this.s = lhaVar.s;
        this.t = lhaVar.t;
        this.u = lhaVar.u;
        this.v = lhaVar.v;
        this.w = lhaVar.w;
        this.x = lhaVar.x;
        this.y = ImmutableMap.copyOf((Map) lhaVar.y);
        this.z = ImmutableSet.copyOf((Collection) lhaVar.z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            mha mhaVar = (mha) obj;
            if (this.a == mhaVar.a && this.b == mhaVar.b && this.c == mhaVar.c && this.d == mhaVar.d && this.e == mhaVar.e && this.f == mhaVar.f && this.g == mhaVar.g && this.f3639h == mhaVar.f3639h && this.k == mhaVar.k && this.f3640i == mhaVar.f3640i && this.j == mhaVar.j && this.l.equals(mhaVar.l) && this.m == mhaVar.m && this.n.equals(mhaVar.n) && this.o == mhaVar.o && this.p == mhaVar.p && this.q == mhaVar.q && this.r.equals(mhaVar.r) && this.s.equals(mhaVar.s) && this.t == mhaVar.t && this.u == mhaVar.u && this.v == mhaVar.v && this.w == mhaVar.w && this.x == mhaVar.x && this.y.equals(mhaVar.y) && this.z.equals(mhaVar.z)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.z.hashCode() + ((this.y.hashCode() + ((((((((((((this.s.hashCode() + ((this.r.hashCode() + ((((((((this.n.hashCode() + ((((this.l.hashCode() + ((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.f3639h) * 31) + (this.k ? 1 : 0)) * 31) + this.f3640i) * 31) + this.j) * 31)) * 31) + this.m) * 31)) * 31) + this.o) * 31) + this.p) * 31) + this.q) * 31)) * 31)) * 31) + this.t) * 31) + this.u) * 31) + (this.v ? 1 : 0)) * 31) + (this.w ? 1 : 0)) * 31) + (this.x ? 1 : 0)) * 31)) * 31);
    }
}
