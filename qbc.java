package defpackage;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class qbc {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f3950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f3951i;
    public final Long j;
    public final Boolean k;

    public qbc(String str, String str2, long j, long j2, long j3, long j4, long j5, Long l, Long l2, Long l3, Boolean bool) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkArgument(j >= 0);
        Preconditions.checkArgument(j2 >= 0);
        Preconditions.checkArgument(j3 >= 0);
        Preconditions.checkArgument(j5 >= 0);
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.f3950h = l;
        this.f3951i = l2;
        this.j = l3;
        this.k = bool;
    }

    public final qbc a(long j) {
        return new qbc(this.a, this.b, this.c, this.d, this.e, j, this.g, this.f3950h, this.f3951i, this.j, this.k);
    }

    public final qbc b(Boolean bool, Long l, Long l2) {
        return new qbc(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f3950h, l, l2, (bool == null || bool.booleanValue()) ? bool : null);
    }

    public qbc(String str, String str2, long j) {
        this(str, str2, 0L, 0L, 0L, j, 0L, null, null, null, null);
    }
}
