package defpackage;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pc0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public pc0() {
        int iHighestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.c = iHighestOneBit - 1;
        this.d = new int[iHighestOneBit];
    }

    public void a(int i2) {
        int[] iArr = (int[]) this.d;
        int i3 = this.b;
        iArr[i3] = i2;
        int i4 = this.c & (i3 + 1);
        this.b = i4;
        int i5 = this.a;
        if (i4 == i5) {
            int length = iArr.length;
            int i6 = length - i5;
            int i7 = length << 1;
            if (i7 < 0) {
                my5.h("Max array capacity exceeded");
                return;
            }
            int[] iArr2 = new int[i7];
            lz.f(0, i5, length, iArr, iArr2);
            lz.f(i6, 0, this.a, (int[]) this.d, iArr2);
            this.d = iArr2;
            this.a = 0;
            this.b = length;
            this.c = i7 - 1;
        }
    }

    public void b(kn1 kn1Var) {
        Object[] objArr = (Object[]) this.d;
        int i2 = this.b;
        objArr[i2] = kn1Var;
        int i3 = this.c & (i2 + 1);
        this.b = i3;
        int i4 = this.a;
        if (i3 == i4) {
            int length = objArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            if (i6 < 0) {
                my5.h("Max array capacity exceeded");
                return;
            }
            Object[] objArr2 = new Object[i6];
            lz.g(objArr, 0, objArr2, i4, length);
            lz.g((Object[]) this.d, i5, objArr2, 0, this.a);
            this.d = objArr2;
            this.a = 0;
            this.b = length;
            this.c = i6 - 1;
        }
    }

    public qc0 c() {
        return ((qc0[]) this.d)[this.a];
    }

    public int d(int i2) {
        return ((zg7) this.d).k[this.b + i2];
    }

    public Object e(int i2) {
        return ((zg7) this.d).m[this.c + i2];
    }

    public byte[][] f(int i2, int i3) {
        int i4 = this.b * i3;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i4, this.c * i2);
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = (i4 - i5) - 1;
            byte[] bArr2 = ((qc0[]) this.d)[i5 / i3].a;
            int length = bArr2.length * i2;
            byte[] bArr3 = new byte[length];
            for (int i7 = 0; i7 < length; i7++) {
                bArr3[i7] = bArr2[i7 / i2];
            }
            bArr[i6] = bArr3;
        }
        return bArr;
    }

    public long g() {
        int i2 = this.b;
        if (i2 == 0) {
            gha.e();
            return 0L;
        }
        long[] jArr = (long[]) this.d;
        int i3 = this.a;
        long j = jArr[i3];
        this.a = this.c & (i3 + 1);
        this.b = i2 - 1;
        return j;
    }
}
