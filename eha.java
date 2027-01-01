package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class eha {
    public final oga a;
    public final int b;
    public final long[] c;
    public final int[] d;
    public final int e;
    public final long[] f;
    public final int[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f2684h;

    public eha(oga ogaVar, long[] jArr, int[] iArr, int i2, long[] jArr2, int[] iArr2, long j) {
        bxb.h(iArr.length == jArr2.length);
        bxb.h(jArr.length == jArr2.length);
        bxb.h(iArr2.length == jArr2.length);
        this.a = ogaVar;
        this.c = jArr;
        this.d = iArr;
        this.e = i2;
        this.f = jArr2;
        this.g = iArr2;
        this.f2684h = j;
        this.b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j) {
        long[] jArr = this.f;
        for (int iA = jya.a(jArr, j, true); iA < jArr.length; iA++) {
            if ((this.g[iA] & 1) != 0) {
                return iA;
            }
        }
        return -1;
    }
}
