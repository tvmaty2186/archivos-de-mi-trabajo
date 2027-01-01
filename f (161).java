package com.explorestack.protobuf;

import defpackage.il7;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends j {
    public final byte[] c;
    public int d;
    public int e;
    public int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f844i = Integer.MAX_VALUE;

    public f(byte[] bArr, int i2, int i3, boolean z) {
        this.c = bArr;
        this.d = i3 + i2;
        this.f = i2;
        this.g = i2;
    }

    @Override // com.explorestack.protobuf.j
    public final long A() {
        return K();
    }

    @Override // com.explorestack.protobuf.j
    public final int B() {
        return j.b(x());
    }

    @Override // com.explorestack.protobuf.j
    public final long C() {
        return j.c(L());
    }

    @Override // com.explorestack.protobuf.j
    public final String D() throws InvalidProtocolBufferException {
        int iX = x();
        if (iX > 0) {
            int i2 = this.d;
            int i3 = this.f;
            if (iX <= i2 - i3) {
                String str = new String(this.c, i3, iX, w3.a);
                this.f += iX;
                return str;
            }
        }
        if (iX == 0) {
            return "";
        }
        if (iX < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // com.explorestack.protobuf.j
    public final String E() throws InvalidProtocolBufferException {
        int iX = x();
        if (iX > 0) {
            int i2 = this.d;
            int i3 = this.f;
            if (iX <= i2 - i3) {
                String strX = n5.a.X(i3, iX, this.c);
                this.f += iX;
                return strX;
            }
        }
        if (iX == 0) {
            return "";
        }
        if (iX <= 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // com.explorestack.protobuf.j
    public final int F() throws InvalidProtocolBufferException {
        if (f()) {
            this.f843h = 0;
            return 0;
        }
        int iX = x();
        this.f843h = iX;
        if ((iX >>> 3) != 0) {
            return iX;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    @Override // com.explorestack.protobuf.j
    public final int G() {
        return x();
    }

    @Override // com.explorestack.protobuf.j
    public final long H() {
        return L();
    }

    @Override // com.explorestack.protobuf.j
    public final boolean I(int i2) throws InvalidProtocolBufferException {
        int iF;
        int i3 = i2 & 7;
        int i4 = 0;
        if (i3 == 0) {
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
        if (i3 == 1) {
            O(8);
            return true;
        }
        if (i3 == 2) {
            O(x());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            O(4);
            return true;
        }
        do {
            iF = F();
            if (iF == 0) {
                break;
            }
        } while (I(iF));
        a(((i2 >>> 3) << 3) | 4);
        return true;
    }

    public final int J() throws InvalidProtocolBufferException {
        int i2 = this.f;
        if (this.d - i2 < 4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f = i2 + 4;
        byte[] bArr = this.c;
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public final long K() throws InvalidProtocolBufferException {
        int i2 = this.f;
        if (this.d - i2 < 8) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f = i2 + 8;
        byte[] bArr = this.c;
        return ((((long) bArr[i2 + 1]) & 255) << 8) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    public final long L() {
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
        return M();
    }

    public final long M() throws InvalidProtocolBufferException {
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

    public final void N() {
        int i2 = this.d + this.e;
        this.d = i2;
        int i3 = i2 - this.g;
        int i4 = this.f844i;
        if (i3 <= i4) {
            this.e = 0;
            return;
        }
        int i5 = i3 - i4;
        this.e = i5;
        this.d = i2 - i5;
    }

    public final void O(int i2) throws InvalidProtocolBufferException {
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

    @Override // com.explorestack.protobuf.j
    public final void a(int i2) {
        if (this.f843h != i2) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // com.explorestack.protobuf.j
    public final int d() {
        int i2 = this.f844i;
        if (i2 == Integer.MAX_VALUE) {
            return -1;
        }
        return i2 - e();
    }

    @Override // com.explorestack.protobuf.j
    public final int e() {
        return this.f - this.g;
    }

    @Override // com.explorestack.protobuf.j
    public final boolean f() {
        return this.f == this.d;
    }

    @Override // com.explorestack.protobuf.j
    public final void j(int i2) {
        this.f844i = i2;
        N();
    }

    @Override // com.explorestack.protobuf.j
    public final int k(int i2) {
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int iE = e() + i2;
        if (iE < 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        int i3 = this.f844i;
        if (iE > i3) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f844i = iE;
        N();
        return i3;
    }

    @Override // com.explorestack.protobuf.j
    public final boolean l() {
        return L() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    @Override // com.explorestack.protobuf.j
    public final ByteString m() throws InvalidProtocolBufferException {
        byte[] bArrCopyOfRange;
        int iX = x();
        byte[] bArr = this.c;
        if (iX > 0) {
            int i2 = this.d;
            int i3 = this.f;
            if (iX <= i2 - i3) {
                ByteString byteStringCopyFrom = ByteString.copyFrom(bArr, i3, iX);
                this.f += iX;
                return byteStringCopyFrom;
            }
        }
        if (iX == 0) {
            return ByteString.EMPTY;
        }
        if (iX > 0) {
            int i4 = this.d;
            int i5 = this.f;
            if (iX <= i4 - i5) {
                int i6 = iX + i5;
                this.f = i6;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i5, i6);
            } else {
                if (iX <= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                if (iX == 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                bArrCopyOfRange = w3.c;
            }
        } else {
            if (iX <= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (iX == 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            bArrCopyOfRange = w3.c;
        }
        return ByteString.wrap(bArrCopyOfRange);
    }

    @Override // com.explorestack.protobuf.j
    public final double n() {
        return Double.longBitsToDouble(K());
    }

    @Override // com.explorestack.protobuf.j
    public final int o() {
        return x();
    }

    @Override // com.explorestack.protobuf.j
    public final int p() {
        return J();
    }

    @Override // com.explorestack.protobuf.j
    public final long q() {
        return K();
    }

    @Override // com.explorestack.protobuf.j
    public final float r() {
        return Float.intBitsToFloat(J());
    }

    @Override // com.explorestack.protobuf.j
    public final void s(int i2, MessageLite.Builder builder, a2 a2Var) throws IOException {
        int i3 = this.a;
        if (i3 >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        this.a = i3 + 1;
        builder.mergeFrom(this, a2Var);
        a((i2 << 3) | 4);
        this.a--;
    }

    @Override // com.explorestack.protobuf.j
    public final int t() {
        return x();
    }

    @Override // com.explorestack.protobuf.j
    public final long u() {
        return L();
    }

    @Override // com.explorestack.protobuf.j
    public final MessageLite v(il7 il7Var, a2 a2Var) throws InvalidProtocolBufferException {
        int iX = x();
        if (this.a >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iK = k(iX);
        this.a++;
        MessageLite messageLite = (MessageLite) il7Var.parsePartialFrom(this, a2Var);
        a(0);
        this.a--;
        j(iK);
        return messageLite;
    }

    @Override // com.explorestack.protobuf.j
    public final void w(MessageLite.Builder builder, a2 a2Var) throws IOException {
        int iX = x();
        if (this.a >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iK = k(iX);
        this.a++;
        builder.mergeFrom(this, a2Var);
        a(0);
        this.a--;
        j(iK);
    }

    @Override // com.explorestack.protobuf.j
    public final int x() {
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
        return (int) M();
    }

    @Override // com.explorestack.protobuf.j
    public final int z() {
        return J();
    }
}
