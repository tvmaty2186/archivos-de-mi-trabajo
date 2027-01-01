package defpackage;

import io.bidmachine.media3.common.DrmInitData;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class yj4 implements Comparable {
    public final String a;
    public final xj4 b;
    public final long c;
    public final int d;
    public final long e;
    public final DrmInitData f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f4638i;
    public final long j;
    public final boolean k;

    public yj4(String str, xj4 xj4Var, long j, int i2, long j2, DrmInitData drmInitData, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = xj4Var;
        this.c = j;
        this.d = i2;
        this.e = j2;
        this.f = drmInitData;
        this.g = str2;
        this.f4637h = str3;
        this.f4638i = j3;
        this.j = j4;
        this.k = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l = (Long) obj;
        long jLongValue = l.longValue();
        long j = this.e;
        if (j > jLongValue) {
            return 1;
        }
        return j < l.longValue() ? -1 : 0;
    }
}
