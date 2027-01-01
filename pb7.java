package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pb7 extends ob7 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient long[] f3871i;
    public transient int j;
    public transient int k;

    @Override // defpackage.ob7
    public final void a() {
        super.a();
        this.j = -2;
        this.k = -2;
    }

    @Override // defpackage.ob7
    public final int c() {
        int i2 = this.j;
        if (i2 == -2) {
            return -1;
        }
        return i2;
    }

    @Override // defpackage.ob7
    public final void g(int i2) {
        super.g(i2);
        this.j = -2;
        this.k = -2;
        long[] jArr = new long[i2];
        this.f3871i = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // defpackage.ob7
    public final void h(int i2, Object obj, int i3, int i4) {
        super.h(i2, obj, i3, i4);
        q(this.k, i2);
        q(i2, -2);
    }

    @Override // defpackage.ob7
    public final void i(int i2) {
        int i3 = this.c - 1;
        long j = this.f3871i[i2];
        q((int) (j >>> 32), (int) j);
        if (i2 < i3) {
            q((int) (this.f3871i[i3] >>> 32), i2);
            q(i2, (int) this.f3871i[i3]);
        }
        super.i(i2);
    }

    @Override // defpackage.ob7
    public final int j(int i2) {
        int i3 = (int) this.f3871i[i2];
        if (i3 == -2) {
            return -1;
        }
        return i3;
    }

    @Override // defpackage.ob7
    public final int k(int i2, int i3) {
        return i2 == this.c ? i3 : i2;
    }

    @Override // defpackage.ob7
    public final void o(int i2) {
        super.o(i2);
        long[] jArr = this.f3871i;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i2);
        this.f3871i = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, i2, -1L);
    }

    public final void q(int i2, int i3) {
        if (i2 == -2) {
            this.j = i3;
        } else {
            long[] jArr = this.f3871i;
            jArr[i2] = (jArr[i2] & (-4294967296L)) | (((long) i3) & 4294967295L);
        }
        if (i3 == -2) {
            this.k = i2;
        } else {
            long[] jArr2 = this.f3871i;
            jArr2[i3] = (4294967295L & jArr2[i3]) | (((long) i2) << 32);
        }
    }
}
