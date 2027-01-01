package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import coil.request.CachePolicy;
import coil.size.Precision;
import coil.size.Scale;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vt4 {
    public final Context a;
    public final Object b;
    public final r7a c;
    public final Bitmap.Config d;
    public final Precision e;
    public final List f;
    public final c67 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zh4 f4416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m7a f4417i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final CachePolicy n;
    public final CachePolicy o;
    public final CachePolicy p;
    public final ns1 q;
    public final ns1 r;
    public final ns1 s;
    public final ns1 t;
    public final qr5 u;
    public final rm9 v;
    public final Scale w;
    public final vk7 x;
    public final pc2 y;
    public final ma2 z;

    public vt4(Context context, Object obj, r7a r7aVar, Bitmap.Config config, Precision precision, List list, c67 c67Var, zh4 zh4Var, m7a m7aVar, boolean z, boolean z2, boolean z3, boolean z4, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, ns1 ns1Var, ns1 ns1Var2, ns1 ns1Var3, ns1 ns1Var4, qr5 qr5Var, rm9 rm9Var, Scale scale, vk7 vk7Var, pc2 pc2Var, ma2 ma2Var) {
        this.a = context;
        this.b = obj;
        this.c = r7aVar;
        this.d = config;
        this.e = precision;
        this.f = list;
        this.g = c67Var;
        this.f4416h = zh4Var;
        this.f4417i = m7aVar;
        this.j = z;
        this.k = z2;
        this.l = z3;
        this.m = z4;
        this.n = cachePolicy;
        this.o = cachePolicy2;
        this.p = cachePolicy3;
        this.q = ns1Var;
        this.r = ns1Var2;
        this.s = ns1Var3;
        this.t = ns1Var4;
        this.u = qr5Var;
        this.v = rm9Var;
        this.w = scale;
        this.x = vk7Var;
        this.y = pc2Var;
        this.z = ma2Var;
    }

    public static tt4 a(vt4 vt4Var) {
        Context context = vt4Var.a;
        vt4Var.getClass();
        return new tt4(vt4Var, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vt4)) {
            return false;
        }
        vt4 vt4Var = (vt4) obj;
        return Intrinsics.b(this.a, vt4Var.a) && this.b.equals(vt4Var.b) && Intrinsics.b(this.c, vt4Var.c) && this.d == vt4Var.d && this.e == vt4Var.e && Intrinsics.b(this.f, vt4Var.f) && Intrinsics.b(this.g, vt4Var.g) && Intrinsics.b(this.f4416h, vt4Var.f4416h) && Intrinsics.b(this.f4417i, vt4Var.f4417i) && this.j == vt4Var.j && this.k == vt4Var.k && this.l == vt4Var.l && this.m == vt4Var.m && this.n == vt4Var.n && this.o == vt4Var.o && this.p == vt4Var.p && Intrinsics.b(this.q, vt4Var.q) && Intrinsics.b(this.r, vt4Var.r) && Intrinsics.b(this.s, vt4Var.s) && Intrinsics.b(this.t, vt4Var.t) && Intrinsics.b(this.u, vt4Var.u) && this.v.equals(vt4Var.v) && this.w == vt4Var.w && Intrinsics.b(this.x, vt4Var.x) && this.y.equals(vt4Var.y) && Intrinsics.b(this.z, vt4Var.z);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        r7a r7aVar = this.c;
        int iA = dv9.a((this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + (r7aVar != null ? r7aVar.hashCode() : 0)) * 923521)) * 961)) * 29791, 31, this.f);
        this.g.getClass();
        return this.z.hashCode() + ((this.y.hashCode() + dv9.b(this.x.a, (this.w.hashCode() + ((this.v.hashCode() + ((this.u.hashCode() + ((this.t.hashCode() + ((this.s.hashCode() + ((this.r.hashCode() + ((this.q.hashCode() + ((this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + qub.a(qub.a(qub.a(qub.a(dv9.b(this.f4417i.a, (((c67.class.hashCode() + iA) * 31) + Arrays.hashCode(this.f4416h.a)) * 31, 31), 31, this.j), 31, this.k), 31, this.l), 31, this.m)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, -1807454463)) * 31);
    }
}
