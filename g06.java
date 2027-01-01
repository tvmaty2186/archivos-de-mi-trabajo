package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class g06 {
    public final /* synthetic */ int a;
    public int b;
    public long[] c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g06(byte b, int i2) {
        this(32);
        this.a = i2;
        switch (i2) {
            case 1:
                this.c = new long[32];
                break;
            default:
                break;
        }
    }

    public final void a(long j) {
        switch (this.a) {
            case 0:
                int i2 = this.b;
                long[] jArr = this.c;
                if (i2 == jArr.length) {
                    this.c = Arrays.copyOf(jArr, i2 * 2);
                }
                long[] jArr2 = this.c;
                int i3 = this.b;
                this.b = i3 + 1;
                jArr2[i3] = j;
                break;
            default:
                int i4 = this.b;
                long[] jArr3 = this.c;
                if (i4 == jArr3.length) {
                    this.c = Arrays.copyOf(jArr3, i4 * 2);
                }
                long[] jArr4 = this.c;
                int i5 = this.b;
                this.b = i5 + 1;
                jArr4[i5] = j;
                break;
        }
    }

    public void b(long[] jArr) {
        int length = this.b + jArr.length;
        long[] jArr2 = this.c;
        if (length > jArr2.length) {
            this.c = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, this.c, this.b, jArr.length);
        this.b = length;
    }

    public final long c(int i2) {
        switch (this.a) {
            case 0:
                if (i2 >= 0 && i2 < this.b) {
                    return this.c[i2];
                }
                l57.l(this.b, js1.m(i2, "Invalid index ", ", size is "));
                return 0L;
            default:
                if (i2 >= 0 && i2 < this.b) {
                    return this.c[i2];
                }
                l57.l(this.b, js1.m(i2, "Invalid index ", ", size is "));
                return 0L;
        }
    }

    public g06(int i2) {
        this.a = 0;
        this.c = new long[i2];
    }
}
