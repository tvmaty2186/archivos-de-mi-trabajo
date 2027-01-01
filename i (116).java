package com.explorestack.protobuf;

import defpackage.il7;
import defpackage.wva;
import defpackage.zva;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends j {
    public final ByteBuffer c;
    public final long d;
    public long e;
    public long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f852i;
    public int j = Integer.MAX_VALUE;

    public i(ByteBuffer byteBuffer, boolean z) {
        this.c = byteBuffer;
        long jK = zva.c.k(zva.g, byteBuffer);
        this.d = jK;
        this.e = ((long) byteBuffer.limit()) + jK;
        long jPosition = jK + ((long) byteBuffer.position());
        this.f = jPosition;
        this.g = jPosition;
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
            long j = this.e;
            long j2 = this.f;
            if (iX <= ((int) (j - j2))) {
                byte[] bArr = new byte[iX];
                long j3 = iX;
                zva.c.c(j2, bArr, 0L, j3);
                String str = new String(bArr, w3.a);
                this.f += j3;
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
            long j = this.e;
            long j2 = this.f;
            if (iX <= ((int) (j - j2))) {
                String strC = n5.c(this.c, (int) (j2 - this.d), iX);
                this.f += (long) iX;
                return strC;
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
            this.f852i = 0;
            return 0;
        }
        int iX = x();
        this.f852i = iX;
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
            if (((int) (this.e - this.f)) >= 10) {
                while (i4 < 10) {
                    long j = this.f;
                    this.f = j + 1;
                    if (zva.c.e(j) < 0) {
                        i4++;
                    }
                }
                throw InvalidProtocolBufferException.malformedVarint();
            }
            while (i4 < 10) {
                long j2 = this.f;
                if (j2 == this.e) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f = j2 + 1;
                if (zva.c.e(j2) < 0) {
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
        long j = this.f;
        if (this.e - j < 4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f = 4 + j;
        wva wvaVar = zva.c;
        return ((wvaVar.e(j + 3) & 255) << 24) | (wvaVar.e(j) & 255) | ((wvaVar.e(1 + j) & 255) << 8) | ((wvaVar.e(2 + j) & 255) << 16);
    }

    public final long K() throws InvalidProtocolBufferException {
        long j = this.f;
        if (this.e - j < 8) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f = 8 + j;
        wva wvaVar = zva.c;
        return ((((long) wvaVar.e(j + 7)) & 255) << 56) | (((long) wvaVar.e(j)) & 255) | ((((long) wvaVar.e(1 + j)) & 255) << 8) | ((((long) wvaVar.e(2 + j)) & 255) << 16) | ((((long) wvaVar.e(3 + j)) & 255) << 24) | ((((long) wvaVar.e(4 + j)) & 255) << 32) | ((((long) wvaVar.e(5 + j)) & 255) << 40) | ((((long) wvaVar.e(6 + j)) & 255) << 48);
    }

    public final long L() {
        long j;
        long j2;
        long j3;
        int i2;
        long j4 = this.f;
        if (this.e != j4) {
            long j5 = 1 + j4;
            wva wvaVar = zva.c;
            byte bE = wvaVar.e(j4);
            if (bE >= 0) {
                this.f = j5;
                return bE;
            }
            if (this.e - j5 >= 9) {
                long j6 = 2 + j4;
                int iE = (wvaVar.e(j5) << 7) ^ bE;
                if (iE >= 0) {
                    long j7 = 3 + j4;
                    int iE2 = iE ^ (wvaVar.e(j6) << 14);
                    if (iE2 < 0) {
                        j6 = j4 + 4;
                        int iE3 = iE2 ^ (wvaVar.e(j7) << 21);
                        if (iE3 < 0) {
                            i2 = (-2080896) ^ iE3;
                        } else {
                            j7 = 5 + j4;
                            long jE = ((long) iE3) ^ (((long) wvaVar.e(j6)) << 28);
                            if (jE >= 0) {
                                j3 = 266354560;
                            } else {
                                long j8 = 6 + j4;
                                long jE2 = jE ^ (((long) wvaVar.e(j7)) << 35);
                                if (jE2 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    j7 = 7 + j4;
                                    jE = jE2 ^ (((long) wvaVar.e(j8)) << 42);
                                    if (jE >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        j8 = 8 + j4;
                                        jE2 = jE ^ (((long) wvaVar.e(j7)) << 49);
                                        if (jE2 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            long j9 = j4 + 9;
                                            long jE3 = (jE2 ^ (((long) wvaVar.e(j8)) << 56)) ^ 71499008037633920L;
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
                                j6 = j8;
                            }
                            j = j3 ^ jE;
                        }
                        this.f = j6;
                        return j;
                    }
                    j = iE2 ^ 16256;
                    j6 = j7;
                    this.f = j6;
                    return j;
                }
                i2 = iE ^ (-128);
                j = i2;
                this.f = j6;
                return j;
            }
        }
        return M();
    }

    public final long M() throws InvalidProtocolBufferException {
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            long j2 = this.f;
            if (j2 == this.e) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f = 1 + j2;
            byte bE = zva.c.e(j2);
            j |= ((long) (bE & 127)) << i2;
            if ((bE & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final void N() {
        long j = this.e + ((long) this.f851h);
        this.e = j;
        int i2 = (int) (j - this.g);
        int i3 = this.j;
        if (i2 <= i3) {
            this.f851h = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f851h = i4;
        this.e = j - ((long) i4);
    }

    public final void O(int i2) throws InvalidProtocolBufferException {
        if (i2 >= 0) {
            long j = this.e;
            long j2 = this.f;
            if (i2 <= ((int) (j - j2))) {
                this.f = j2 + ((long) i2);
                return;
            }
        }
        if (i2 >= 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    @Override // com.explorestack.protobuf.j
    public final void a(int i2) throws InvalidProtocolBufferException {
        if (this.f852i != i2) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // com.explorestack.protobuf.j
    public final int d() {
        int i2 = this.j;
        if (i2 == Integer.MAX_VALUE) {
            return -1;
        }
        return i2 - e();
    }

    @Override // com.explorestack.protobuf.j
    public final int e() {
        return (int) (this.f - this.g);
    }

    @Override // com.explorestack.protobuf.j
    public final boolean f() {
        return this.f == this.e;
    }

    @Override // com.explorestack.protobuf.j
    public final void j(int i2) {
        this.j = i2;
        N();
    }

    @Override // com.explorestack.protobuf.j
    public final int k(int i2) throws InvalidProtocolBufferException {
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int iE = e() + i2;
        int i3 = this.j;
        if (iE > i3) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.j = iE;
        N();
        return i3;
    }

    @Override // com.explorestack.protobuf.j
    public final boolean l() {
        return L() != 0;
    }

    @Override // com.explorestack.protobuf.j
    public final ByteString m() throws InvalidProtocolBufferException {
        int iX = x();
        if (iX > 0) {
            long j = this.e;
            long j2 = this.f;
            if (iX <= ((int) (j - j2))) {
                byte[] bArr = new byte[iX];
                long j3 = iX;
                zva.c.c(j2, bArr, 0L, j3);
                this.f += j3;
                return ByteString.wrap(bArr);
            }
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

    /* JADX WARN: Code duplicated, block: B:36:0x0099 A[PHI: r6
      0x0099: PHI (r6v7 long) = (r6v6 long), (r6v8 long), (r6v10 long) binds: [B:25:0x006d, B:29:0x0080, B:33:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
    
        if (r4.e(r8) < 0) goto L34;
     */
    @Override // com.explorestack.protobuf.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int x() {
        /*
            r12 = this;
            long r0 = r12.f
            long r2 = r12.e
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto La
            goto L93
        La:
            r2 = 1
            long r2 = r2 + r0
            wva r4 = defpackage.zva.c
            byte r5 = r4.e(r0)
            if (r5 < 0) goto L18
            r12.f = r2
            return r5
        L18:
            long r6 = r12.e
            long r6 = r6 - r2
            r8 = 9
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 >= 0) goto L23
            goto L93
        L23:
            r6 = 2
            long r6 = r6 + r0
            byte r2 = r4.e(r2)
            int r2 = r2 << 7
            r2 = r2 ^ r5
            if (r2 >= 0) goto L33
            r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
            goto La0
        L33:
            r10 = 3
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            int r3 = r3 << 14
            r2 = r2 ^ r3
            if (r2 < 0) goto L43
            r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
        L41:
            r6 = r10
            goto La0
        L43:
            r5 = 4
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            int r3 = r3 << 21
            r2 = r2 ^ r3
            if (r2 >= 0) goto L55
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto La0
        L55:
            r10 = 5
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            int r5 = r3 << 28
            r2 = r2 ^ r5
            r5 = 266354560(0xfe03f80, float:2.2112565E-29)
            r2 = r2 ^ r5
            if (r3 >= 0) goto L9e
            r5 = 6
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            if (r3 >= 0) goto L99
            r10 = 7
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            if (r3 >= 0) goto L9e
            r5 = 8
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            if (r3 >= 0) goto L99
            long r8 = r8 + r0
            byte r3 = r4.e(r6)
            if (r3 >= 0) goto L9b
            r5 = 10
            long r6 = r0 + r5
            byte r0 = r4.e(r8)
            if (r0 >= 0) goto L99
        L93:
            long r0 = r12.M()
            int r12 = (int) r0
            return r12
        L99:
            r0 = r2
            goto La0
        L9b:
            r0 = r2
            r6 = r8
            goto La0
        L9e:
            r0 = r2
            goto L41
        La0:
            r12.f = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.i.x():int");
    }

    @Override // com.explorestack.protobuf.j
    public final int z() {
        return J();
    }
}
