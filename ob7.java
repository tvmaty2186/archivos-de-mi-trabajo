package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ob7 {
    public transient Object[] a;
    public transient int[] b;
    public transient int c;
    public transient int d;
    public transient int[] e;
    public transient long[] f;
    public transient float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f3790h;

    public ob7(int i2, int i3) {
        g(i2);
    }

    public void a() {
        this.d++;
        Arrays.fill(this.a, 0, this.c, (Object) null);
        Arrays.fill(this.b, 0, this.c, 0);
        Arrays.fill(this.e, -1);
        Arrays.fill(this.f, -1L);
        this.c = 0;
    }

    public final void b(int i2) {
        if (i2 > this.f.length) {
            o(i2);
        }
        if (i2 >= this.f3790h) {
            p(Math.max(2, Integer.highestOneBit(i2 - 1) << 1));
        }
    }

    public int c() {
        return this.c == 0 ? -1 : 0;
    }

    public final int d(Object obj) {
        int iF = f(obj);
        if (iF == -1) {
            return 0;
        }
        return this.b[iF];
    }

    public final int e(int i2) {
        xz8.m(i2, this.c);
        return this.b[i2];
    }

    public final int f(Object obj) {
        int iW = l8c.w(obj);
        int[] iArr = this.e;
        int i2 = iArr[(iArr.length - 1) & iW];
        while (i2 != -1) {
            long j = this.f[i2];
            if (((int) (j >>> 32)) == iW && hya.y(obj, this.a[i2])) {
                return i2;
            }
            i2 = (int) j;
        }
        return -1;
    }

    public void g(int i2) {
        xz8.j(i2 >= 0, "Initial capacity must be non-negative");
        int iC = l8c.c(i2, 1.0d);
        int[] iArr = new int[iC];
        Arrays.fill(iArr, -1);
        this.e = iArr;
        this.g = 1.0f;
        this.a = new Object[i2];
        this.b = new int[i2];
        long[] jArr = new long[i2];
        Arrays.fill(jArr, -1L);
        this.f = jArr;
        this.f3790h = Math.max(1, (int) (iC * 1.0f));
    }

    public void h(int i2, Object obj, int i3, int i4) {
        this.f[i2] = (((long) i4) << 32) | 4294967295L;
        this.a[i2] = obj;
        this.b[i2] = i3;
    }

    public void i(int i2) {
        int i3 = this.c - 1;
        Object[] objArr = this.a;
        if (i2 >= i3) {
            objArr[i2] = null;
            this.b[i2] = 0;
            this.f[i2] = -1;
            return;
        }
        objArr[i2] = objArr[i3];
        int[] iArr = this.b;
        iArr[i2] = iArr[i3];
        objArr[i3] = null;
        iArr[i3] = 0;
        long[] jArr = this.f;
        long j = jArr[i3];
        jArr[i2] = j;
        jArr[i3] = -1;
        int[] iArr2 = this.e;
        int length = ((int) (j >>> 32)) & (iArr2.length - 1);
        int i4 = iArr2[length];
        if (i4 == i3) {
            iArr2[length] = i2;
            return;
        }
        while (true) {
            long[] jArr2 = this.f;
            long j2 = jArr2[i4];
            int i5 = (int) j2;
            if (i5 == i3) {
                jArr2[i4] = (((long) i2) & 4294967295L) | (j2 & (-4294967296L));
                return;
            }
            i4 = i5;
        }
    }

    public int j(int i2) {
        int i3 = i2 + 1;
        if (i3 < this.c) {
            return i3;
        }
        return -1;
    }

    public int k(int i2, int i3) {
        return i2 - 1;
    }

    public final int l(int i2, Object obj) {
        rv.n(i2, "count");
        long[] jArr = this.f;
        Object[] objArr = this.a;
        int[] iArr = this.b;
        int iW = l8c.w(obj);
        int[] iArr2 = this.e;
        int length = (iArr2.length - 1) & iW;
        int i3 = this.c;
        int i4 = iArr2[length];
        if (i4 == -1) {
            iArr2[length] = i3;
        } else {
            while (true) {
                long j = jArr[i4];
                if (((int) (j >>> 32)) == iW && hya.y(obj, objArr[i4])) {
                    int i5 = iArr[i4];
                    iArr[i4] = i2;
                    return i5;
                }
                int i6 = (int) j;
                if (i6 == -1) {
                    jArr[i4] = ((-4294967296L) & j) | (4294967295L & ((long) i3));
                    break;
                }
                i4 = i6;
            }
        }
        if (i3 == Integer.MAX_VALUE) {
            j2b.h("Cannot contain more than Integer.MAX_VALUE elements!");
            return 0;
        }
        int i7 = i3 + 1;
        int length2 = this.f.length;
        if (i7 > length2) {
            int iMax = Math.max(1, length2 >>> 1) + length2;
            int i8 = iMax >= 0 ? iMax : Integer.MAX_VALUE;
            if (i8 != length2) {
                o(i8);
            }
        }
        h(i3, obj, i2, iW);
        this.c = i7;
        if (i3 >= this.f3790h) {
            p(this.e.length * 2);
        }
        this.d++;
        return 0;
    }

    public final int m(Object obj, int i2) {
        int[] iArr = this.e;
        int length = (iArr.length - 1) & i2;
        int i3 = iArr[length];
        if (i3 == -1) {
            return 0;
        }
        int i4 = -1;
        while (true) {
            if (((int) (this.f[i3] >>> 32)) == i2 && hya.y(obj, this.a[i3])) {
                int i5 = this.b[i3];
                if (i4 == -1) {
                    this.e[length] = (int) this.f[i3];
                } else {
                    long[] jArr = this.f;
                    jArr[i4] = (jArr[i4] & (-4294967296L)) | (((long) ((int) jArr[i3])) & 4294967295L);
                }
                i(i3);
                this.c--;
                this.d++;
                return i5;
            }
            int i6 = (int) this.f[i3];
            if (i6 == -1) {
                return 0;
            }
            i4 = i3;
            i3 = i6;
        }
    }

    public final int n(int i2) {
        return m(this.a[i2], (int) (this.f[i2] >>> 32));
    }

    public void o(int i2) {
        this.a = Arrays.copyOf(this.a, i2);
        this.b = Arrays.copyOf(this.b, i2);
        long[] jArr = this.f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i2);
        if (i2 > length) {
            Arrays.fill(jArrCopyOf, length, i2, -1L);
        }
        this.f = jArrCopyOf;
    }

    public final void p(int i2) {
        if (this.e.length >= 1073741824) {
            this.f3790h = Integer.MAX_VALUE;
            return;
        }
        int i3 = ((int) (i2 * this.g)) + 1;
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        long[] jArr = this.f;
        int i4 = i2 - 1;
        for (int i5 = 0; i5 < this.c; i5++) {
            int i6 = (int) (jArr[i5] >>> 32);
            int i7 = i6 & i4;
            int i8 = iArr[i7];
            iArr[i7] = i5;
            jArr[i5] = (((long) i6) << 32) | (((long) i8) & 4294967295L);
        }
        this.f3790h = i3;
        this.e = iArr;
    }
}
