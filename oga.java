package defpackage;

import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class oga {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long[] f3810i;
    public final long[] j;
    public final int k;
    public final qga[] l;

    public oga(int i2, int i3, long j, long j2, long j3, long j4, b bVar, int i4, qga[] qgaVarArr, int i5, long[] jArr, long[] jArr2) {
        this.a = i2;
        this.b = i3;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = bVar;
        this.f3809h = i4;
        this.l = qgaVarArr;
        this.k = i5;
        this.f3810i = jArr;
        this.j = jArr2;
    }

    public final oga a(b bVar) {
        return new oga(this.a, this.b, this.c, this.d, this.e, this.f, bVar, this.f3809h, this.l, this.k, this.f3810i, this.j);
    }
}
