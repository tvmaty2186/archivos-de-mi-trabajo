package defpackage;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class uj4 {
    public final String a;
    public final Uri b;
    public final Uri c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f4295h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4296i;
    public final long j;
    public final long k;
    public final ImmutableList l;
    public final ImmutableList m;
    public final ImmutableList n;

    public uj4(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, ArrayList arrayList, boolean z, long j5, long j6, ArrayList arrayList2, ArrayList arrayList3, ImmutableList immutableList) {
        bxb.h((uri == null || uri2 == null) && !(uri == null && uri2 == null));
        this.a = str;
        this.b = uri;
        this.c = uri2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.f4295h = arrayList;
        this.f4296i = z;
        this.j = j5;
        this.k = j6;
        this.l = ImmutableList.copyOf((Collection) arrayList2);
        this.m = ImmutableList.copyOf((Collection) arrayList3);
        this.n = ImmutableList.copyOf((Collection) immutableList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uj4)) {
            return false;
        }
        uj4 uj4Var = (uj4) obj;
        return this.d == uj4Var.d && this.e == uj4Var.e && this.f == uj4Var.f && this.g == uj4Var.g && this.f4296i == uj4Var.f4296i && this.j == uj4Var.j && this.k == uj4Var.k && Objects.equals(this.a, uj4Var.a) && Objects.equals(this.b, uj4Var.b) && Objects.equals(this.c, uj4Var.c) && Objects.equals(this.f4295h, uj4Var.f4295h) && Objects.equals(this.l, uj4Var.l) && Objects.equals(this.m, uj4Var.m) && Objects.equals(this.n, uj4Var.n);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), this.f4295h, Boolean.valueOf(this.f4296i), Long.valueOf(this.j), Long.valueOf(this.k), this.l, this.m, this.n);
    }
}
