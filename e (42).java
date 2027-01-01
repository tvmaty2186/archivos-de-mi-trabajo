package androidx.datastore.preferences.protobuf;

import defpackage.h45;
import defpackage.yb1;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends yb1 {
    public final byte[] c;
    public int d;
    public int e;
    public int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f215i = Integer.MAX_VALUE;

    public e(byte[] bArr, int i2, int i3, boolean z) {
        this.c = bArr;
        this.d = i3 + i2;
        this.f = i2;
        this.g = i2;
    }

    @Override // defpackage.yb1
    public final boolean A(int i2) throws InvalidProtocolBufferException {
        int i3 = i2 & 7;
        int i4 = 0;
        if (i3 != 0) {
            if (i3 == 1) {
                I(8);
                return true;
            }
            if (i3 == 2) {
                I(E());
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
            I(4);
            return true;
        }
        int i5 = this.d - this.f;
        byte[] bArr = this.c;
        if (i5 >= 10) {
            while (i4 < 10) {
                int i6 = this.f;
                this.f = i6 + 1;
                if (bArr[i6] < 0) {
                    i4++;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }
        while (i4 < 10) {
            int i7 = this.f;
            if (i7 == this.d) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f = i7 + 1;
            if (bArr[i7] < 0) {
                i4++;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
        return true;
    }

    public final int C() throws InvalidProtocolBufferException {
        int i2 = this.f;
        if (this.d - i2 < 4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f = i2 + 4;
        byte[] bArr = this.c;
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public final long D() throws InvalidProtocolBufferException {
        int i2 = this.f;
        if (this.d - i2 < 8) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f = i2 + 8;
        byte[] bArr = this.c;
        return ((((long) bArr[i2 + 1]) & 255) << 8) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    public final int E() {
        int i2;
        int i3 = this.f;
        int i4 = this.d;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.c;
            byte b = bArr[i3];
            if (b >= 0) {
                this.f = i5;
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
                this.f = i6;
                return i2;
            }
        }
        return (int) G();
    }

    public final long F() {
        long j;
        long j2;
        long j3;
        long j4;
        int i2 = this.f;
        int i3 = this.d;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.c;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f = i4;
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
                this.f = i5;
                return j;
            }
        }
        return G();
    }

    public final long G() throws InvalidProtocolBufferException {
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            int i3 = this.f;
            if (i3 == this.d) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f = i3 + 1;
            byte b = this.c[i3];
            j |= ((long) (b & 127)) << i2;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final void H() {
        int i2 = this.d + this.e;
        this.d = i2;
        int i3 = i2 - this.g;
        int i4 = this.f215i;
        if (i3 <= i4) {
            this.e = 0;
            return;
        }
        int i5 = i3 - i4;
        this.e = i5;
        this.d = i2 - i5;
    }

    public final void I(int i2) throws InvalidProtocolBufferException {
        if (i2 >= 0) {
            int i3 = this.d;
            int i4 = this.f;
            if (i2 <= i3 - i4) {
                this.f = i4 + i2;
                return;
            }
        }
        if (i2 >= 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    @Override // defpackage.yb1
    public final void a(int i2) throws InvalidProtocolBufferException {
        if (this.f214h != i2) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // defpackage.yb1
    public final int d() {
        return this.f - this.g;
    }

    @Override // defpackage.yb1
    public final boolean e() {
        return this.f == this.d;
    }

    @Override // defpackage.yb1
    public final void g(int i2) {
        this.f215i = i2;
        H();
    }

    @Override // defpackage.yb1
    public final int h(int i2) throws InvalidProtocolBufferException {
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int iD = d() + i2;
        if (iD < 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        int i3 = this.f215i;
        if (iD > i3) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f215i = iD;
        H();
        return i3;
    }

    @Override // defpackage.yb1
    public final boolean i() {
        return F() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    @Override // defpackage.yb1
    public final ByteString j() throws InvalidProtocolBufferException {
        byte[] bArrCopyOfRange;
        int iE = E();
        byte[] bArr = this.c;
        if (iE > 0) {
            int i2 = this.d;
            int i3 = this.f;
            if (iE <= i2 - i3) {
                ByteString byteStringCopyFrom = ByteString.copyFrom(bArr, i3, iE);
                this.f += iE;
                return byteStringCopyFrom;
            }
        }
        if (iE == 0) {
            return ByteString.EMPTY;
        }
        if (iE > 0) {
            int i4 = this.d;
            int i5 = this.f;
            if (iE <= i4 - i5) {
                int i6 = iE + i5;
                this.f = i6;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i5, i6);
            } else {
                if (iE <= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                if (iE == 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                bArrCopyOfRange = h45.b;
            }
        } else {
            if (iE <= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (iE == 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            bArrCopyOfRange = h45.b;
        }
        return ByteString.wrap(bArrCopyOfRange);
    }

    @Override // defpackage.yb1
    public final double k() {
        return Double.longBitsToDouble(D());
    }

    @Override // defpackage.yb1
    public final int l() {
        return E();
    }

    @Override // defpackage.yb1
    public final int m() {
        return C();
    }

    @Override // defpackage.yb1
    public final long n() {
        return D();
    }

    @Override // defpackage.yb1
    public final float o() {
        return Float.intBitsToFloat(C());
    }

    @Override // defpackage.yb1
    public final int p() {
        return E();
    }

    @Override // defpackage.yb1
    public final long q() {
        return F();
    }

    @Override // defpackage.yb1
    public final int r() {
        return C();
    }

    @Override // defpackage.yb1
    public final long s() {
        return D();
    }

    @Override // defpackage.yb1
    public final int t() {
        return yb1.b(E());
    }

    @Override // defpackage.yb1
    public final long u() {
        return yb1.c(F());
    }

    @Override // defpackage.yb1
    public final String v() throws InvalidProtocolBufferException {
        int iE = E();
        if (iE > 0) {
            int i2 = this.d;
            int i3 = this.f;
            if (iE <= i2 - i3) {
                String str = new String(this.c, i3, iE, h45.a);
                this.f += iE;
                return str;
            }
        }
        if (iE == 0) {
            return "";
        }
        if (iE < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // defpackage.yb1
    public final String w() throws InvalidProtocolBufferException {
        int iE = E();
        if (iE > 0) {
            int i2 = this.d;
            int i3 = this.f;
            if (iE <= i2 - i3) {
                String strT = a0.a.t(i3, iE, this.c);
                this.f += iE;
                return strT;
            }
        }
        if (iE == 0) {
            return "";
        }
        if (iE <= 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // defpackage.yb1
    public final int x() throws InvalidProtocolBufferException {
        if (e()) {
            this.f214h = 0;
            return 0;
        }
        int iE = E();
        this.f214h = iE;
        if ((iE >>> 3) != 0) {
            return iE;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    @Override // defpackage.yb1
    public final int y() {
        return E();
    }

    @Override // defpackage.yb1
    public final long z() {
        return F();
    }
}
