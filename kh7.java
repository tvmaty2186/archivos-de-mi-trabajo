package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import coil.request.CachePolicy;
import coil.size.Scale;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kh7 {
    public final Context a;
    public final Bitmap.Config b;
    public final jm9 c;
    public final Scale d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zh4 f3489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m7a f3490i;
    public final vk7 j;
    public final CachePolicy k;
    public final CachePolicy l;
    public final CachePolicy m;

    public kh7(Context context, Bitmap.Config config, jm9 jm9Var, Scale scale, boolean z, boolean z2, boolean z3, zh4 zh4Var, m7a m7aVar, vk7 vk7Var, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3) {
        this.a = context;
        this.b = config;
        this.c = jm9Var;
        this.d = scale;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.f3489h = zh4Var;
        this.f3490i = m7aVar;
        this.j = vk7Var;
        this.k = cachePolicy;
        this.l = cachePolicy2;
        this.m = cachePolicy3;
    }

    public static kh7 a(kh7 kh7Var) {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Context context = kh7Var.a;
        kh7Var.getClass();
        jm9 jm9Var = kh7Var.c;
        Scale scale = kh7Var.d;
        boolean z = kh7Var.e;
        boolean z2 = kh7Var.f;
        boolean z3 = kh7Var.g;
        kh7Var.getClass();
        zh4 zh4Var = kh7Var.f3489h;
        m7a m7aVar = kh7Var.f3490i;
        vk7 vk7Var = kh7Var.j;
        CachePolicy cachePolicy = kh7Var.k;
        CachePolicy cachePolicy2 = kh7Var.l;
        CachePolicy cachePolicy3 = kh7Var.m;
        kh7Var.getClass();
        return new kh7(context, config, jm9Var, scale, z, z2, z3, zh4Var, m7aVar, vk7Var, cachePolicy, cachePolicy2, cachePolicy3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kh7)) {
            return false;
        }
        kh7 kh7Var = (kh7) obj;
        return Intrinsics.b(this.a, kh7Var.a) && this.b == kh7Var.b && Intrinsics.b(this.c, kh7Var.c) && this.d == kh7Var.d && this.e == kh7Var.e && this.f == kh7Var.f && this.g == kh7Var.g && Intrinsics.b(this.f3489h, kh7Var.f3489h) && Intrinsics.b(this.f3490i, kh7Var.f3490i) && Intrinsics.b(this.j, kh7Var.j) && this.k == kh7Var.k && this.l == kh7Var.l && this.m == kh7Var.m;
    }

    public final int hashCode() {
        return this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + dv9.b(this.j.a, dv9.b(this.f3490i.a, (qub.a(qub.a(qub.a((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 961)) * 31)) * 31, 31, this.e), 31, this.f), 961, this.g) + Arrays.hashCode(this.f3489h.a)) * 31, 31), 31)) * 31)) * 31);
    }
}
