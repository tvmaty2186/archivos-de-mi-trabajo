package defpackage;

import android.graphics.Bitmap;
import coil.request.CachePolicy;
import coil.size.Precision;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ma2 {
    public final ns1 a;
    public final ns1 b;
    public final ns1 c;
    public final ns1 d;
    public final c67 e;
    public final Precision f;
    public final Bitmap.Config g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3627h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CachePolicy f3628i;
    public final CachePolicy j;
    public final CachePolicy k;

    public ma2() {
        pa2 pa2Var = ow2.a;
        yg4 yg4Var = b46.a.e;
        u82 u82Var = u82.b;
        Precision precision = Precision.AUTOMATIC;
        Bitmap.Config config = i.b;
        CachePolicy cachePolicy = CachePolicy.ENABLED;
        this.a = yg4Var;
        this.b = u82Var;
        this.c = u82Var;
        this.d = u82Var;
        this.e = c67.a;
        this.f = precision;
        this.g = config;
        this.f3627h = true;
        this.f3628i = cachePolicy;
        this.j = cachePolicy;
        this.k = cachePolicy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ma2)) {
            return false;
        }
        ma2 ma2Var = (ma2) obj;
        return Intrinsics.b(this.a, ma2Var.a) && Intrinsics.b(this.b, ma2Var.b) && Intrinsics.b(this.c, ma2Var.c) && Intrinsics.b(this.d, ma2Var.d) && Intrinsics.b(this.e, ma2Var.e) && this.f == ma2Var.f && this.g == ma2Var.g && this.f3627h == ma2Var.f3627h && this.f3628i == ma2Var.f3628i && this.j == ma2Var.j && this.k == ma2Var.k;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        this.e.getClass();
        return this.k.hashCode() + ((this.j.hashCode() + ((this.f3628i.hashCode() + qub.a(qub.a((this.g.hashCode() + ((this.f.hashCode() + ((c67.class.hashCode() + iHashCode) * 31)) * 31)) * 31, 31, this.f3627h), 923521, false)) * 31)) * 31);
    }
}
