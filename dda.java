package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class dda {
    public final /* synthetic */ int a;
    public long[] b;
    public Object[] c;
    public int d;
    public int e;

    public dda(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new long[10];
                this.c = new Object[10];
                break;
            default:
                this.b = new long[10];
                this.c = new Object[10];
                break;
        }
    }

    public final synchronized void a(long j, Object obj) {
        int i2 = this.a;
        synchronized (this) {
            switch (i2) {
                case 0:
                    int i3 = this.e;
                    if (i3 > 0) {
                        if (j <= this.b[((this.d + i3) - 1) % this.c.length]) {
                            b();
                        }
                    }
                    c();
                    int i4 = this.d;
                    int i5 = this.e;
                    Object[] objArr = this.c;
                    int length = (i4 + i5) % objArr.length;
                    this.b[length] = j;
                    objArr[length] = obj;
                    this.e = i5 + 1;
                    return;
                default:
                    int i6 = this.e;
                    if (i6 > 0) {
                        if (j <= this.b[((this.d + i6) - 1) % this.c.length]) {
                            b();
                        }
                    }
                    c();
                    int i7 = this.d;
                    int i8 = this.e;
                    Object[] objArr2 = this.c;
                    int length2 = (i7 + i8) % objArr2.length;
                    this.b[length2] = j;
                    objArr2[length2] = obj;
                    this.e = i8 + 1;
                    return;
            }
        }
    }

    public final synchronized void b() {
        int i2 = this.a;
        synchronized (this) {
            switch (i2) {
                case 0:
                    this.d = 0;
                    this.e = 0;
                    Arrays.fill(this.c, (Object) null);
                    return;
                default:
                    this.d = 0;
                    this.e = 0;
                    Arrays.fill(this.c, (Object) null);
                    return;
            }
        }
    }

    public final void c() {
        switch (this.a) {
            case 0:
                int length = this.c.length;
                if (this.e >= length) {
                    int i2 = length * 2;
                    long[] jArr = new long[i2];
                    Object[] objArr = new Object[i2];
                    int i3 = this.d;
                    int i4 = length - i3;
                    System.arraycopy(this.b, i3, jArr, 0, i4);
                    System.arraycopy(this.c, this.d, objArr, 0, i4);
                    int i5 = this.d;
                    if (i5 > 0) {
                        System.arraycopy(this.b, 0, jArr, i4, i5);
                        System.arraycopy(this.c, 0, objArr, i4, this.d);
                    }
                    this.b = jArr;
                    this.c = objArr;
                    this.d = 0;
                    break;
                }
                break;
            default:
                int length2 = this.c.length;
                if (this.e >= length2) {
                    int i6 = length2 * 2;
                    long[] jArr2 = new long[i6];
                    Object[] objArr2 = new Object[i6];
                    int i7 = this.d;
                    int i8 = length2 - i7;
                    System.arraycopy(this.b, i7, jArr2, 0, i8);
                    System.arraycopy(this.c, this.d, objArr2, 0, i8);
                    int i9 = this.d;
                    if (i9 > 0) {
                        System.arraycopy(this.b, 0, jArr2, i8, i9);
                        System.arraycopy(this.c, 0, objArr2, i8, this.d);
                    }
                    this.b = jArr2;
                    this.c = objArr2;
                    this.d = 0;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final Object d(long j, boolean z) {
        long j2 = Long.MAX_VALUE;
        Object objG = null;
        switch (this.a) {
            case 0:
                while (this.e > 0) {
                    long j3 = j - this.b[this.d];
                    if (j3 < 0 && (z || (-j3) >= j2)) {
                        break;
                    }
                    objG = g();
                    j2 = j3;
                }
                break;
            default:
                while (this.e > 0) {
                    long j4 = j - this.b[this.d];
                    if (j4 < 0 && (z || (-j4) >= j2)) {
                        break;
                    }
                    objG = g();
                    j2 = j4;
                }
                break;
        }
        return objG;
    }

    public synchronized Object e() {
        return this.e == 0 ? null : g();
    }

    public synchronized Object f(long j) {
        return d(j, true);
    }

    public final Object g() {
        switch (this.a) {
            case 0:
                bxb.m(this.e > 0);
                Object[] objArr = this.c;
                int i2 = this.d;
                Object obj = objArr[i2];
                objArr[i2] = null;
                this.d = (i2 + 1) % objArr.length;
                this.e--;
                return obj;
            default:
                jna.h(this.e > 0);
                Object[] objArr2 = this.c;
                int i3 = this.d;
                Object obj2 = objArr2[i3];
                objArr2[i3] = null;
                this.d = (i3 + 1) % objArr2.length;
                this.e--;
                return obj2;
        }
    }

    public synchronized int h() {
        return this.e;
    }
}
