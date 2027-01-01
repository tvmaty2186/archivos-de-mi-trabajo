package com.explorestack.protobuf;

import defpackage.il7;
import defpackage.wva;
import defpackage.zva;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends j {
    public List c;
    public Iterator d;
    public ByteBuffer e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f848i;
    public int j;
    public long k;
    public long l;
    public long m;

    @Override // com.explorestack.protobuf.j
    public final long A() {
        return N();
    }

    @Override // com.explorestack.protobuf.j
    public final int B() {
        return j.b(x());
    }

    @Override // com.explorestack.protobuf.j
    public final long C() {
        return j.c(O());
    }

    @Override // com.explorestack.protobuf.j
    public final String D() throws InvalidProtocolBufferException {
        int iX = x();
        if (iX > 0) {
            long j = iX;
            long j2 = this.m;
            long j3 = this.k;
            if (j <= j2 - j3) {
                byte[] bArr = new byte[iX];
                zva.c.c(j3, bArr, 0L, j);
                String str = new String(bArr, w3.a);
                this.k += j;
                return str;
            }
        }
        if (iX > 0 && iX <= Q()) {
            byte[] bArr2 = new byte[iX];
            L(iX, bArr2);
            return new String(bArr2, w3.a);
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
            long j = iX;
            long j2 = this.m;
            long j3 = this.k;
            if (j <= j2 - j3) {
                String strC = n5.c(this.e, (int) (j3 - this.l), iX);
                this.k += j;
                return strC;
            }
        }
        if (iX >= 0 && iX <= Q()) {
            byte[] bArr = new byte[iX];
            L(iX, bArr);
            return n5.a.X(0, iX, bArr);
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
            this.f848i = 0;
            return 0;
        }
        int iX = x();
        this.f848i = iX;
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
        return O();
    }

    @Override // com.explorestack.protobuf.j
    public final boolean I(int i2) throws InvalidProtocolBufferException {
        int iF;
        int i3 = i2 & 7;
        if (i3 == 0) {
            for (int i4 = 0; i4 < 10; i4++) {
                if (K() >= 0) {
                    return true;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }
        if (i3 == 1) {
            R(8);
            return true;
        }
        if (i3 == 2) {
            R(x());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            R(4);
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

    public final long J() {
        return this.m - this.k;
    }

    public final byte K() throws InvalidProtocolBufferException {
        if (J() == 0) {
            if (!this.d.hasNext()) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            S();
        }
        long j = this.k;
        this.k = 1 + j;
        return zva.c.e(j);
    }

    public final void L(int i2, byte[] bArr) throws InvalidProtocolBufferException {
        if (i2 < 0 || i2 > Q()) {
            if (i2 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i2 != 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            return;
        }
        int i3 = i2;
        while (i3 > 0) {
            if (J() == 0) {
                if (!this.d.hasNext()) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                S();
            }
            int iMin = Math.min(i3, (int) J());
            long j = iMin;
            zva.c.c(this.k, bArr, i2 - i3, j);
            i3 -= iMin;
            this.k += j;
        }
    }

    public final int M() {
        if (J() < 4) {
            return ((K() & 255) << 24) | (K() & 255) | ((K() & 255) << 8) | ((K() & 255) << 16);
        }
        long j = this.k;
        this.k = 4 + j;
        wva wvaVar = zva.c;
        return ((wvaVar.e(j + 3) & 255) << 24) | (wvaVar.e(j) & 255) | ((wvaVar.e(1 + j) & 255) << 8) | ((wvaVar.e(2 + j) & 255) << 16);
    }

    public final long N() throws InvalidProtocolBufferException {
        char c;
        long jK;
        byte bK;
        if (J() >= 8) {
            long j = this.k;
            this.k = 8 + j;
            wva wvaVar = zva.c;
            c = '8';
            jK = (((long) wvaVar.e(j)) & 255) | ((((long) wvaVar.e(j + 1)) & 255) << 8) | ((((long) wvaVar.e(j + 2)) & 255) << 16) | ((((long) wvaVar.e(3 + j)) & 255) << 24) | ((((long) wvaVar.e(4 + j)) & 255) << 32) | ((((long) wvaVar.e(5 + j)) & 255) << 40) | ((((long) wvaVar.e(6 + j)) & 255) << 48);
            bK = wvaVar.e(j + 7);
        } else {
            c = '8';
            jK = (((long) K()) & 255) | ((((long) K()) & 255) << 8) | ((((long) K()) & 255) << 16) | ((((long) K()) & 255) << 24) | ((((long) K()) & 255) << 32) | ((((long) K()) & 255) << 40) | ((((long) K()) & 255) << 48);
            bK = K();
        }
        return jK | ((((long) bK) & 255) << c);
    }

    public final long O() {
        long j;
        long j2;
        long j3;
        long j4 = this.k;
        if (this.m != j4) {
            long j5 = j4 + 1;
            wva wvaVar = zva.c;
            byte bE = wvaVar.e(j4);
            if (bE >= 0) {
                this.k++;
                return bE;
            }
            if (this.m - this.k >= 10) {
                long j6 = 2 + j4;
                int iE = (wvaVar.e(j5) << 7) ^ bE;
                if (iE < 0) {
                    j = iE ^ (-128);
                } else {
                    long j7 = 3 + j4;
                    int iE2 = (wvaVar.e(j6) << 14) ^ iE;
                    if (iE2 >= 0) {
                        j = iE2 ^ 16256;
                    } else {
                        long j8 = 4 + j4;
                        int iE3 = iE2 ^ (wvaVar.e(j7) << 21);
                        if (iE3 < 0) {
                            j = (-2080896) ^ iE3;
                            j6 = j8;
                        } else {
                            long j9 = 5 + j4;
                            long jE = (((long) wvaVar.e(j8)) << 28) ^ ((long) iE3);
                            if (jE >= 0) {
                                j3 = 266354560;
                            } else {
                                j7 = 6 + j4;
                                long jE2 = jE ^ (((long) wvaVar.e(j9)) << 35);
                                if (jE2 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    j9 = 7 + j4;
                                    jE = jE2 ^ (((long) wvaVar.e(j7)) << 42);
                                    if (jE >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        j7 = 8 + j4;
                                        jE2 = jE ^ (((long) wvaVar.e(j9)) << 49);
                                        if (jE2 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            j9 = 9 + j4;
                                            long jE3 = (jE2 ^ (((long) wvaVar.e(j7)) << 56)) ^ 71499008037633920L;
                                            if (jE3 < 0) {
                                                long j10 = j4 + 10;
                                                if (wvaVar.e(j9) >= 0) {
                                                    j6 = j10;
                                                    j = jE3;
                                                }
                                            } else {
                                                j = jE3;
                                                j6 = j9;
                                            }
                                        }
                                    }
                                }
                                j = j2 ^ jE2;
                            }
                            j = j3 ^ jE;
                            j6 = j9;
                        }
                    }
                    j6 = j7;
                }
                this.k = j6;
                return j;
            }
        }
        return P();
    }

    public final long P() throws InvalidProtocolBufferException {
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            byte bK = K();
            j |= ((long) (bK & 127)) << i2;
            if ((bK & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final int Q() {
        return (int) ((((long) (this.f - this.j)) - this.k) + this.l);
    }

    public final void R(int i2) throws InvalidProtocolBufferException {
        if (i2 < 0 || i2 > (((long) (this.f - this.j)) - this.k) + this.l) {
            if (i2 >= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        while (i2 > 0) {
            if (J() == 0) {
                if (!this.d.hasNext()) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                S();
            }
            int iMin = Math.min(i2, (int) J());
            i2 -= iMin;
            this.k += (long) iMin;
        }
    }

    public final void S() {
        ByteBuffer byteBuffer = (ByteBuffer) this.d.next();
        this.e = byteBuffer;
        this.j += (int) (this.k - this.l);
        long jPosition = byteBuffer.position();
        this.k = jPosition;
        this.l = jPosition;
        this.m = this.e.limit();
        long jK = zva.c.k(zva.g, this.e);
        this.k += jK;
        this.l += jK;
        this.m += jK;
    }

    @Override // com.explorestack.protobuf.j
    public final void a(int i2) throws InvalidProtocolBufferException {
        if (this.f848i != i2) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // com.explorestack.protobuf.j
    public final int d() {
        int i2 = this.f847h;
        if (i2 == Integer.MAX_VALUE) {
            return -1;
        }
        return i2 - e();
    }

    @Override // com.explorestack.protobuf.j
    public final int e() {
        return (int) ((((long) this.j) + this.k) - this.l);
    }

    @Override // com.explorestack.protobuf.j
    public final boolean f() {
        return (((long) this.j) + this.k) - this.l == ((long) this.f);
    }

    @Override // com.explorestack.protobuf.j
    public final void j(int i2) {
        this.f847h = i2;
        int i3 = this.f + this.g;
        this.f = i3;
        if (i3 <= i2) {
            this.g = 0;
            return;
        }
        int i4 = i3 - i2;
        this.g = i4;
        this.f = i3 - i4;
    }

    @Override // com.explorestack.protobuf.j
    public final int k(int i2) throws InvalidProtocolBufferException {
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int iE = e() + i2;
        int i3 = this.f847h;
        if (iE > i3) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f847h = iE;
        int i4 = this.f + this.g;
        this.f = i4;
        if (i4 <= iE) {
            this.g = 0;
            return i3;
        }
        int i5 = i4 - iE;
        this.g = i5;
        this.f = i4 - i5;
        return i3;
    }

    @Override // com.explorestack.protobuf.j
    public final boolean l() {
        return O() != 0;
    }

    @Override // com.explorestack.protobuf.j
    public final ByteString m() throws InvalidProtocolBufferException {
        int iX = x();
        if (iX > 0) {
            long j = iX;
            long j2 = this.m;
            long j3 = this.k;
            if (j <= j2 - j3) {
                byte[] bArr = new byte[iX];
                zva.c.c(j3, bArr, 0L, j);
                this.k += j;
                return ByteString.wrap(bArr);
            }
        }
        if (iX > 0 && iX <= Q()) {
            byte[] bArr2 = new byte[iX];
            L(iX, bArr2);
            return ByteString.wrap(bArr2);
        }
        if (iX == 0) {
            return ByteString.EMPTY;
        }
        if (iX < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // com.explorestack.protobuf.j
    public final double n() {
        return Double.longBitsToDouble(N());
    }

    @Override // com.explorestack.protobuf.j
    public final int o() {
        return x();
    }

    @Override // com.explorestack.protobuf.j
    public final int p() {
        return M();
    }

    @Override // com.explorestack.protobuf.j
    public final long q() {
        return N();
    }

    @Override // com.explorestack.protobuf.j
    public final float r() {
        return Float.intBitsToFloat(M());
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
        return O();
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
        long j = this.k;
        if (this.m != j) {
            long j2 = j + 1;
            wva wvaVar = zva.c;
            byte bE = wvaVar.e(j);
            if (bE >= 0) {
                this.k++;
                return bE;
            }
            if (this.m - this.k >= 10) {
                long j3 = 2 + j;
                int iE = (wvaVar.e(j2) << 7) ^ bE;
                if (iE < 0) {
                    i2 = iE ^ (-128);
                } else {
                    long j4 = 3 + j;
                    int iE2 = (wvaVar.e(j3) << 14) ^ iE;
                    if (iE2 >= 0) {
                        i2 = iE2 ^ 16256;
                    } else {
                        long j5 = 4 + j;
                        int iE3 = iE2 ^ (wvaVar.e(j4) << 21);
                        if (iE3 < 0) {
                            i2 = (-2080896) ^ iE3;
                        } else {
                            j4 = 5 + j;
                            byte bE2 = wvaVar.e(j5);
                            int i3 = (iE3 ^ (bE2 << 28)) ^ 266354560;
                            if (bE2 < 0) {
                                j5 = 6 + j;
                                if (wvaVar.e(j4) < 0) {
                                    j4 = 7 + j;
                                    if (wvaVar.e(j5) < 0) {
                                        j5 = 8 + j;
                                        if (wvaVar.e(j4) < 0) {
                                            j4 = 9 + j;
                                            if (wvaVar.e(j5) < 0) {
                                                long j6 = j + 10;
                                                if (wvaVar.e(j4) >= 0) {
                                                    i2 = i3;
                                                    j3 = j6;
                                                }
                                            }
                                        }
                                    }
                                }
                                i2 = i3;
                            }
                            i2 = i3;
                        }
                        j3 = j5;
                    }
                    j3 = j4;
                }
                this.k = j3;
                return i2;
            }
        }
        return (int) P();
    }

    @Override // com.explorestack.protobuf.j
    public final int z() {
        return M();
    }
}
