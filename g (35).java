package androidx.datastore.preferences.protobuf;

import defpackage.h45;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.yb1;
import defpackage.zg0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends yb1 {
    public final InputStream c;
    public final byte[] d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f218h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f219i;
    public int j = Integer.MAX_VALUE;

    public g(InputStream inputStream) {
        Charset charset = h45.a;
        this.c = inputStream;
        this.d = new byte[4096];
        this.e = 0;
        this.g = 0;
        this.f219i = 0;
    }

    @Override // defpackage.yb1
    public final boolean A(int i2) throws InvalidProtocolBufferException {
        int i3 = i2 & 7;
        int i4 = 0;
        if (i3 != 0) {
            if (i3 == 1) {
                M(8);
                return true;
            }
            if (i3 == 2) {
                M(H());
                return true;
            }
            if (i3 == 3) {
                B();
                a(((i2 >>> 3) << 3) | 4);
                return true;
            }
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            M(4);
            return true;
        }
        int i5 = this.e - this.g;
        byte[] bArr = this.d;
        if (i5 >= 10) {
            while (i4 < 10) {
                int i6 = this.g;
                this.g = i6 + 1;
                if (bArr[i6] < 0) {
                    i4++;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }
        while (i4 < 10) {
            if (this.g == this.e) {
                L(1);
            }
            int i7 = this.g;
            this.g = i7 + 1;
            if (bArr[i7] < 0) {
                i4++;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
        return true;
    }

    public final byte[] C(int i2) throws IOException {
        byte[] bArrD = D(i2);
        if (bArrD != null) {
            return bArrD;
        }
        int i3 = this.g;
        int i4 = this.e;
        int length = i4 - i3;
        this.f219i += i4;
        this.g = 0;
        this.e = 0;
        ArrayList arrayListE = E(i2 - length);
        byte[] bArr = new byte[i2];
        System.arraycopy(this.d, i3, bArr, 0, length);
        int size = arrayListE.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayListE.get(i5);
            i5++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] D(int i2) throws IOException {
        if (i2 == 0) {
            return h45.b;
        }
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i3 = this.f219i;
        int i4 = this.g;
        int i5 = i3 + i4 + i2;
        if (i5 - Integer.MAX_VALUE > 0) {
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }
        int i6 = this.j;
        if (i5 > i6) {
            M((i6 - i3) - i4);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i7 = this.e - i4;
        int i8 = i2 - i7;
        InputStream inputStream = this.c;
        if (i8 >= 4096) {
            try {
                if (i8 > inputStream.available()) {
                    return null;
                }
            } catch (InvalidProtocolBufferException e) {
                e.setThrownFromInputStream();
                throw e;
            }
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.d, this.g, bArr, 0, i7);
        this.f219i += this.e;
        this.g = 0;
        this.e = 0;
        while (i7 < i2) {
            try {
                int i9 = inputStream.read(bArr, i7, i2 - i7);
                if (i9 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f219i += i9;
                i7 += i9;
            } catch (InvalidProtocolBufferException e2) {
                e2.setThrownFromInputStream();
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList E(int i2) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i2 > 0) {
            int iMin = Math.min(i2, 4096);
            byte[] bArr = new byte[iMin];
            int i3 = 0;
            while (i3 < iMin) {
                int i4 = this.c.read(bArr, i3, iMin - i3);
                if (i4 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f219i += i4;
                i3 += i4;
            }
            i2 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int F() throws InvalidProtocolBufferException {
        int i2 = this.g;
        if (this.e - i2 < 4) {
            L(4);
            i2 = this.g;
        }
        this.g = i2 + 4;
        byte[] bArr = this.d;
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public final long G() throws InvalidProtocolBufferException {
        int i2 = this.g;
        if (this.e - i2 < 8) {
            L(8);
            i2 = this.g;
        }
        this.g = i2 + 8;
        byte[] bArr = this.d;
        return ((((long) bArr[i2 + 1]) & 255) << 8) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    public final int H() {
        int i2;
        int i3 = this.g;
        int i4 = this.e;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.d;
            byte b = bArr[i3];
            if (b >= 0) {
                this.g = i5;
                return b;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b;
                if (i7 < 0) {
                    i2 = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << 14) ^ i7;
                    if (i9 >= 0) {
                        i2 = i9 ^ 16256;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << 21);
                        if (i11 < 0) {
                            i2 = (-2080896) ^ i11;
                        } else {
                            i8 = i3 + 5;
                            byte b2 = bArr[i10];
                            int i12 = (i11 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i10 = i3 + 6;
                                if (bArr[i8] < 0) {
                                    i8 = i3 + 7;
                                    if (bArr[i10] < 0) {
                                        i10 = i3 + 8;
                                        if (bArr[i8] < 0) {
                                            i8 = i3 + 9;
                                            if (bArr[i10] < 0) {
                                                int i13 = i3 + 10;
                                                if (bArr[i8] >= 0) {
                                                    i6 = i13;
                                                    i2 = i12;
                                                }
                                            }
                                        }
                                    }
                                }
                                i2 = i12;
                            }
                            i2 = i12;
                        }
                        i6 = i10;
                    }
                    i6 = i8;
                }
                this.g = i6;
                return i2;
            }
        }
        return (int) J();
    }

    public final long I() {
        long j;
        long j2;
        long j3;
        long j4;
        int i2 = this.g;
        int i3 = this.e;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.d;
            byte b = bArr[i2];
            if (b >= 0) {
                this.g = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    j = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        j = i8 ^ 16256;
                        i5 = i7;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            j4 = (-2080896) ^ i10;
                        } else {
                            long j5 = i10;
                            i5 = i2 + 5;
                            long j6 = j5 ^ (((long) bArr[i9]) << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i9 = i2 + 6;
                                long j7 = j6 ^ (((long) bArr[i5]) << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i5 = i2 + 7;
                                    j6 = j7 ^ (((long) bArr[i9]) << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i9 = i2 + 8;
                                        j7 = j6 ^ (((long) bArr[i5]) << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i5 = i2 + 9;
                                            long j8 = (j7 ^ (((long) bArr[i9]) << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i11 = i2 + 10;
                                                if (bArr[i5] >= 0) {
                                                    i5 = i11;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i5 = i9;
                        j = j4;
                    }
                }
                this.g = i5;
                return j;
            }
        }
        return J();
    }

    public final long J() throws InvalidProtocolBufferException {
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            if (this.g == this.e) {
                L(1);
            }
            int i3 = this.g;
            this.g = i3 + 1;
            byte b = this.d[i3];
            j |= ((long) (b & 127)) << i2;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final void K() {
        int i2 = this.e + this.f;
        this.e = i2;
        int i3 = this.f219i + i2;
        int i4 = this.j;
        if (i3 <= i4) {
            this.f = 0;
            return;
        }
        int i5 = i3 - i4;
        this.f = i5;
        this.e = i2 - i5;
    }

    public final void L(int i2) throws InvalidProtocolBufferException {
        if (N(i2)) {
            return;
        }
        if (i2 <= (Integer.MAX_VALUE - this.f219i) - this.g) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.sizeLimitExceeded();
    }

    public final void M(int i2) throws InvalidProtocolBufferException {
        int i3 = this.e;
        int i4 = this.g;
        if (i2 <= i3 - i4 && i2 >= 0) {
            this.g = i4 + i2;
            return;
        }
        InputStream inputStream = this.c;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i5 = this.f219i;
        int i6 = i5 + i4;
        int i7 = i6 + i2;
        int i8 = this.j;
        if (i7 > i8) {
            M((i8 - i5) - i4);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f219i = i6;
        int i9 = i3 - i4;
        this.e = 0;
        this.g = 0;
        while (i9 < i2) {
            long j = i2 - i9;
            try {
                try {
                    long jSkip = inputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i9 += (int) jSkip;
                    }
                } catch (InvalidProtocolBufferException e) {
                    e.setThrownFromInputStream();
                    throw e;
                }
            } catch (Throwable th) {
                this.f219i += i9;
                K();
                throw th;
            }
        }
        this.f219i += i9;
        K();
        if (i9 >= i2) {
            return;
        }
        int i10 = this.e;
        int i11 = i10 - this.g;
        this.g = i10;
        L(1);
        while (true) {
            int i12 = i2 - i11;
            int i13 = this.e;
            if (i12 <= i13) {
                this.g = i12;
                return;
            } else {
                i11 += i13;
                this.g = i13;
                L(1);
            }
        }
    }

    public final boolean N(int i2) throws IOException {
        InputStream inputStream = this.c;
        int i3 = this.g;
        int i4 = i3 + i2;
        int i5 = this.e;
        if (i4 <= i5) {
            j2b.h(ij6.k(i2, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i6 = this.f219i;
        if (i2 <= (Integer.MAX_VALUE - i6) - i3 && i6 + i3 + i2 <= this.j) {
            byte[] bArr = this.d;
            if (i3 > 0) {
                if (i5 > i3) {
                    System.arraycopy(bArr, i3, bArr, 0, i5 - i3);
                }
                this.f219i += i3;
                this.e -= i3;
                this.g = 0;
            }
            int i7 = this.e;
            try {
                int i8 = inputStream.read(bArr, i7, Math.min(bArr.length - i7, (Integer.MAX_VALUE - this.f219i) - i7));
                if (i8 == 0 || i8 < -1 || i8 > bArr.length) {
                    zg0.i(i8, inputStream.getClass());
                    return false;
                }
                if (i8 > 0) {
                    this.e += i8;
                    K();
                    if (this.e >= i2) {
                        return true;
                    }
                    return N(i2);
                }
            } catch (InvalidProtocolBufferException e) {
                e.setThrownFromInputStream();
                throw e;
            }
        }
        return false;
    }

    @Override // defpackage.yb1
    public final void a(int i2) throws InvalidProtocolBufferException {
        if (this.f218h != i2) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // defpackage.yb1
    public final int d() {
        return this.f219i + this.g;
    }

    @Override // defpackage.yb1
    public final boolean e() {
        return this.g == this.e && !N(1);
    }

    @Override // defpackage.yb1
    public final void g(int i2) {
        this.j = i2;
        K();
    }

    @Override // defpackage.yb1
    public final int h(int i2) throws InvalidProtocolBufferException {
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i3 = this.f219i + this.g + i2;
        if (i3 < 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        int i4 = this.j;
        if (i3 > i4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.j = i3;
        K();
        return i4;
    }

    @Override // defpackage.yb1
    public final boolean i() {
        return I() != 0;
    }

    @Override // defpackage.yb1
    public final ByteString j() throws IOException {
        int iH = H();
        int i2 = this.e;
        int i3 = this.g;
        int i4 = i2 - i3;
        byte[] bArr = this.d;
        if (iH <= i4 && iH > 0) {
            ByteString byteStringCopyFrom = ByteString.copyFrom(bArr, i3, iH);
            this.g += iH;
            return byteStringCopyFrom;
        }
        if (iH == 0) {
            return ByteString.EMPTY;
        }
        if (iH < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        byte[] bArrD = D(iH);
        if (bArrD != null) {
            return ByteString.copyFrom(bArrD);
        }
        int i5 = this.g;
        int i6 = this.e;
        int length = i6 - i5;
        this.f219i += i6;
        this.g = 0;
        this.e = 0;
        ArrayList arrayListE = E(iH - length);
        byte[] bArr2 = new byte[iH];
        System.arraycopy(bArr, i5, bArr2, 0, length);
        int size = arrayListE.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListE.get(i7);
            i7++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        return ByteString.wrap(bArr2);
    }

    @Override // defpackage.yb1
    public final double k() {
        return Double.longBitsToDouble(G());
    }

    @Override // defpackage.yb1
    public final int l() {
        return H();
    }

    @Override // defpackage.yb1
    public final int m() {
        return F();
    }

    @Override // defpackage.yb1
    public final long n() {
        return G();
    }

    @Override // defpackage.yb1
    public final float o() {
        return Float.intBitsToFloat(F());
    }

    @Override // defpackage.yb1
    public final int p() {
        return H();
    }

    @Override // defpackage.yb1
    public final long q() {
        return I();
    }

    @Override // defpackage.yb1
    public final int r() {
        return F();
    }

    @Override // defpackage.yb1
    public final long s() {
        return G();
    }

    @Override // defpackage.yb1
    public final int t() {
        return yb1.b(H());
    }

    @Override // defpackage.yb1
    public final long u() {
        return yb1.c(I());
    }

    @Override // defpackage.yb1
    public final String v() throws InvalidProtocolBufferException {
        int iH = H();
        byte[] bArr = this.d;
        if (iH > 0) {
            int i2 = this.e;
            int i3 = this.g;
            if (iH <= i2 - i3) {
                String str = new String(bArr, i3, iH, h45.a);
                this.g += iH;
                return str;
            }
        }
        if (iH == 0) {
            return "";
        }
        if (iH < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (iH > this.e) {
            return new String(C(iH), h45.a);
        }
        L(iH);
        String str2 = new String(bArr, this.g, iH, h45.a);
        this.g += iH;
        return str2;
    }

    @Override // defpackage.yb1
    public final String w() throws IOException {
        int iH = H();
        int i2 = this.g;
        int i3 = this.e;
        int i4 = i3 - i2;
        byte[] bArrC = this.d;
        if (iH <= i4 && iH > 0) {
            this.g = i2 + iH;
        } else {
            if (iH == 0) {
                return "";
            }
            if (iH < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            i2 = 0;
            if (iH <= i3) {
                L(iH);
                this.g = iH;
            } else {
                bArrC = C(iH);
            }
        }
        return a0.a.t(i2, iH, bArrC);
    }

    @Override // defpackage.yb1
    public final int x() throws InvalidProtocolBufferException {
        if (e()) {
            this.f218h = 0;
            return 0;
        }
        int iH = H();
        this.f218h = iH;
        if ((iH >>> 3) != 0) {
            return iH;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    @Override // defpackage.yb1
    public final int y() {
        return H();
    }

    @Override // defpackage.yb1
    public final long z() {
        return I();
    }
}
