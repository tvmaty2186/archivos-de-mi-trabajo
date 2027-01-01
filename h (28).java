package androidx.datastore.preferences.protobuf;

import defpackage.bwa;
import defpackage.h45;
import defpackage.yb1;
import defpackage.yva;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends yb1 {
    public final ByteBuffer c;
    public final long d;
    public long e;
    public long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f221i;
    public int j = Integer.MAX_VALUE;

    public h(ByteBuffer byteBuffer) {
        this.c = byteBuffer;
        long jK = bwa.c.k(bwa.g, byteBuffer);
        this.d = jK;
        this.e = ((long) byteBuffer.limit()) + jK;
        long jPosition = jK + ((long) byteBuffer.position());
        this.f = jPosition;
        this.g = jPosition;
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
        if (((int) (this.e - this.f)) >= 10) {
            while (i4 < 10) {
                long j = this.f;
                this.f = j + 1;
                if (bwa.c.e(j) < 0) {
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
            if (bwa.c.e(j2) < 0) {
                i4++;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
        return true;
    }

    public final int C() throws InvalidProtocolBufferException {
        long j = this.f;
        if (this.e - j < 4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f = 4 + j;
        yva yvaVar = bwa.c;
        return ((yvaVar.e(j + 3) & 255) << 24) | (yvaVar.e(j) & 255) | ((yvaVar.e(1 + j) & 255) << 8) | ((yvaVar.e(2 + j) & 255) << 16);
    }

    public final long D() throws InvalidProtocolBufferException {
        long j = this.f;
        if (this.e - j < 8) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f = 8 + j;
        yva yvaVar = bwa.c;
        return ((((long) yvaVar.e(j + 7)) & 255) << 56) | (((long) yvaVar.e(j)) & 255) | ((((long) yvaVar.e(1 + j)) & 255) << 8) | ((((long) yvaVar.e(2 + j)) & 255) << 16) | ((((long) yvaVar.e(3 + j)) & 255) << 24) | ((((long) yvaVar.e(4 + j)) & 255) << 32) | ((((long) yvaVar.e(5 + j)) & 255) << 40) | ((((long) yvaVar.e(6 + j)) & 255) << 48);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0099 A[PHI: r6
      0x0099: PHI (r6v7 long) = (r6v6 long), (r6v8 long), (r6v10 long) binds: [B:25:0x006d, B:29:0x0080, B:33:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
    
        if (r4.e(r8) < 0) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int E() {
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
            yva r4 = defpackage.bwa.c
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
            long r0 = r12.G()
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.h.E():int");
    }

    public final long F() {
        long j;
        long j2;
        long j3;
        int i2;
        long j4 = this.f;
        if (this.e != j4) {
            long j5 = 1 + j4;
            yva yvaVar = bwa.c;
            byte bE = yvaVar.e(j4);
            if (bE >= 0) {
                this.f = j5;
                return bE;
            }
            if (this.e - j5 >= 9) {
                long j6 = 2 + j4;
                int iE = (yvaVar.e(j5) << 7) ^ bE;
                if (iE >= 0) {
                    long j7 = 3 + j4;
                    int iE2 = iE ^ (yvaVar.e(j6) << 14);
                    if (iE2 < 0) {
                        j6 = j4 + 4;
                        int iE3 = iE2 ^ (yvaVar.e(j7) << 21);
                        if (iE3 < 0) {
                            i2 = (-2080896) ^ iE3;
                        } else {
                            j7 = 5 + j4;
                            long jE = ((long) iE3) ^ (((long) yvaVar.e(j6)) << 28);
                            if (jE >= 0) {
                                j3 = 266354560;
                            } else {
                                long j8 = 6 + j4;
                                long jE2 = jE ^ (((long) yvaVar.e(j7)) << 35);
                                if (jE2 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    j7 = 7 + j4;
                                    jE = jE2 ^ (((long) yvaVar.e(j8)) << 42);
                                    if (jE >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        j8 = 8 + j4;
                                        jE2 = jE ^ (((long) yvaVar.e(j7)) << 49);
                                        if (jE2 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            long j9 = j4 + 9;
                                            long jE3 = (jE2 ^ (((long) yvaVar.e(j8)) << 56)) ^ 71499008037633920L;
                                            if (jE3 < 0) {
                                                long j10 = j4 + 10;
                                                if (yvaVar.e(j9) >= 0) {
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
        return G();
    }

    public final long G() throws InvalidProtocolBufferException {
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            long j2 = this.f;
            if (j2 == this.e) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f = 1 + j2;
            byte bE = bwa.c.e(j2);
            j |= ((long) (bE & 127)) << i2;
            if ((bE & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final void H() {
        long j = this.e + ((long) this.f220h);
        this.e = j;
        int i2 = (int) (j - this.g);
        int i3 = this.j;
        if (i2 <= i3) {
            this.f220h = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f220h = i4;
        this.e = j - ((long) i4);
    }

    public final void I(int i2) throws InvalidProtocolBufferException {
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

    @Override // defpackage.yb1
    public final void a(int i2) throws InvalidProtocolBufferException {
        if (this.f221i != i2) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // defpackage.yb1
    public final int d() {
        return (int) (this.f - this.g);
    }

    @Override // defpackage.yb1
    public final boolean e() {
        return this.f == this.e;
    }

    @Override // defpackage.yb1
    public final void g(int i2) {
        this.j = i2;
        H();
    }

    @Override // defpackage.yb1
    public final int h(int i2) throws InvalidProtocolBufferException {
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int iD = d() + i2;
        int i3 = this.j;
        if (iD > i3) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.j = iD;
        H();
        return i3;
    }

    @Override // defpackage.yb1
    public final boolean i() {
        return F() != 0;
    }

    @Override // defpackage.yb1
    public final ByteString j() throws InvalidProtocolBufferException {
        int iE = E();
        if (iE > 0) {
            long j = this.e;
            long j2 = this.f;
            if (iE <= ((int) (j - j2))) {
                byte[] bArr = new byte[iE];
                long j3 = iE;
                bwa.c.c(j2, bArr, 0L, j3);
                this.f += j3;
                return ByteString.wrap(bArr);
            }
        }
        if (iE == 0) {
            return ByteString.EMPTY;
        }
        if (iE < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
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
            long j = this.e;
            long j2 = this.f;
            if (iE <= ((int) (j - j2))) {
                byte[] bArr = new byte[iE];
                long j3 = iE;
                bwa.c.c(j2, bArr, 0L, j3);
                String str = new String(bArr, h45.a);
                this.f += j3;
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
            long j = this.e;
            long j2 = this.f;
            if (iE <= ((int) (j - j2))) {
                String strC = a0.c(this.c, (int) (j2 - this.d), iE);
                this.f += (long) iE;
                return strC;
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
            this.f221i = 0;
            return 0;
        }
        int iE = E();
        this.f221i = iE;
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
