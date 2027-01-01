package androidx.datastore.preferences.protobuf;

import defpackage.bwa;
import defpackage.h45;
import defpackage.yb1;
import defpackage.yva;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends yb1 {
    public final List c;
    public final Iterator d;
    public ByteBuffer e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f217i;
    public long k;
    public long l;
    public long m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f216h = Integer.MAX_VALUE;
    public int j = 0;

    public f(List list, int i2) {
        this.f = i2;
        this.c = list;
        this.d = list.iterator();
        if (i2 != 0) {
            M();
            return;
        }
        this.e = h45.c;
        this.k = 0L;
        this.l = 0L;
        this.m = 0L;
    }

    @Override // defpackage.yb1
    public final boolean A(int i2) throws InvalidProtocolBufferException {
        int i3 = i2 & 7;
        if (i3 == 0) {
            for (int i4 = 0; i4 < 10; i4++) {
                if (D() >= 0) {
                    return true;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }
        if (i3 == 1) {
            L(8);
            return true;
        }
        if (i3 == 2) {
            L(H());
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
        L(4);
        return true;
    }

    public final long C() {
        return this.m - this.k;
    }

    public final byte D() throws InvalidProtocolBufferException {
        if (C() == 0) {
            if (!this.d.hasNext()) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            M();
        }
        long j = this.k;
        this.k = 1 + j;
        return bwa.c.e(j);
    }

    public final void E(int i2, byte[] bArr) throws InvalidProtocolBufferException {
        if (i2 < 0 || i2 > K()) {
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
            if (C() == 0) {
                if (!this.d.hasNext()) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                M();
            }
            int iMin = Math.min(i3, (int) C());
            long j = iMin;
            bwa.c.c(this.k, bArr, i2 - i3, j);
            i3 -= iMin;
            this.k += j;
        }
    }

    public final int F() {
        if (C() < 4) {
            return ((D() & 255) << 24) | (D() & 255) | ((D() & 255) << 8) | ((D() & 255) << 16);
        }
        long j = this.k;
        this.k = 4 + j;
        yva yvaVar = bwa.c;
        return ((yvaVar.e(j + 3) & 255) << 24) | (yvaVar.e(j) & 255) | ((yvaVar.e(1 + j) & 255) << 8) | ((yvaVar.e(2 + j) & 255) << 16);
    }

    public final long G() throws InvalidProtocolBufferException {
        char c;
        long jD;
        byte bD;
        if (C() >= 8) {
            long j = this.k;
            this.k = 8 + j;
            yva yvaVar = bwa.c;
            c = '8';
            jD = (((long) yvaVar.e(j)) & 255) | ((((long) yvaVar.e(j + 1)) & 255) << 8) | ((((long) yvaVar.e(j + 2)) & 255) << 16) | ((((long) yvaVar.e(3 + j)) & 255) << 24) | ((((long) yvaVar.e(4 + j)) & 255) << 32) | ((((long) yvaVar.e(5 + j)) & 255) << 40) | ((((long) yvaVar.e(6 + j)) & 255) << 48);
            bD = yvaVar.e(j + 7);
        } else {
            c = '8';
            jD = (((long) D()) & 255) | ((((long) D()) & 255) << 8) | ((((long) D()) & 255) << 16) | ((((long) D()) & 255) << 24) | ((((long) D()) & 255) << 32) | ((((long) D()) & 255) << 40) | ((((long) D()) & 255) << 48);
            bD = D();
        }
        return jD | ((((long) bD) & 255) << c);
    }

    public final int H() {
        int i2;
        long j = this.k;
        if (this.m != j) {
            long j2 = j + 1;
            yva yvaVar = bwa.c;
            byte bE = yvaVar.e(j);
            if (bE >= 0) {
                this.k++;
                return bE;
            }
            if (this.m - this.k >= 10) {
                long j3 = 2 + j;
                int iE = (yvaVar.e(j2) << 7) ^ bE;
                if (iE < 0) {
                    i2 = iE ^ (-128);
                } else {
                    long j4 = 3 + j;
                    int iE2 = (yvaVar.e(j3) << 14) ^ iE;
                    if (iE2 >= 0) {
                        i2 = iE2 ^ 16256;
                    } else {
                        long j5 = 4 + j;
                        int iE3 = iE2 ^ (yvaVar.e(j4) << 21);
                        if (iE3 < 0) {
                            i2 = (-2080896) ^ iE3;
                        } else {
                            j4 = 5 + j;
                            byte bE2 = yvaVar.e(j5);
                            int i3 = (iE3 ^ (bE2 << 28)) ^ 266354560;
                            if (bE2 < 0) {
                                j5 = 6 + j;
                                if (yvaVar.e(j4) < 0) {
                                    j4 = 7 + j;
                                    if (yvaVar.e(j5) < 0) {
                                        j5 = 8 + j;
                                        if (yvaVar.e(j4) < 0) {
                                            j4 = 9 + j;
                                            if (yvaVar.e(j5) < 0) {
                                                long j6 = j + 10;
                                                if (yvaVar.e(j4) >= 0) {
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
        return (int) J();
    }

    public final long I() {
        long j;
        long j2;
        long j3;
        long j4 = this.k;
        if (this.m != j4) {
            long j5 = j4 + 1;
            yva yvaVar = bwa.c;
            byte bE = yvaVar.e(j4);
            if (bE >= 0) {
                this.k++;
                return bE;
            }
            if (this.m - this.k >= 10) {
                long j6 = 2 + j4;
                int iE = (yvaVar.e(j5) << 7) ^ bE;
                if (iE < 0) {
                    j = iE ^ (-128);
                } else {
                    long j7 = 3 + j4;
                    int iE2 = (yvaVar.e(j6) << 14) ^ iE;
                    if (iE2 >= 0) {
                        j = iE2 ^ 16256;
                    } else {
                        long j8 = 4 + j4;
                        int iE3 = iE2 ^ (yvaVar.e(j7) << 21);
                        if (iE3 < 0) {
                            j = (-2080896) ^ iE3;
                            j6 = j8;
                        } else {
                            long j9 = 5 + j4;
                            long jE = (((long) yvaVar.e(j8)) << 28) ^ ((long) iE3);
                            if (jE >= 0) {
                                j3 = 266354560;
                            } else {
                                j7 = 6 + j4;
                                long jE2 = jE ^ (((long) yvaVar.e(j9)) << 35);
                                if (jE2 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    j9 = 7 + j4;
                                    jE = jE2 ^ (((long) yvaVar.e(j7)) << 42);
                                    if (jE >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        j7 = 8 + j4;
                                        jE2 = jE ^ (((long) yvaVar.e(j9)) << 49);
                                        if (jE2 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            j9 = 9 + j4;
                                            long jE3 = (jE2 ^ (((long) yvaVar.e(j7)) << 56)) ^ 71499008037633920L;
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
        return J();
    }

    public final long J() throws InvalidProtocolBufferException {
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            byte bD = D();
            j |= ((long) (bD & 127)) << i2;
            if ((bD & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final int K() {
        return (int) ((((long) (this.f - this.j)) - this.k) + this.l);
    }

    public final void L(int i2) throws InvalidProtocolBufferException {
        if (i2 < 0 || i2 > (((long) (this.f - this.j)) - this.k) + this.l) {
            if (i2 >= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        while (i2 > 0) {
            if (C() == 0) {
                if (!this.d.hasNext()) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                M();
            }
            int iMin = Math.min(i2, (int) C());
            i2 -= iMin;
            this.k += (long) iMin;
        }
    }

    public final void M() {
        ByteBuffer byteBuffer = (ByteBuffer) this.d.next();
        this.e = byteBuffer;
        this.j += (int) (this.k - this.l);
        long jPosition = byteBuffer.position();
        this.k = jPosition;
        this.l = jPosition;
        this.m = this.e.limit();
        long jK = bwa.c.k(bwa.g, this.e);
        this.k += jK;
        this.l += jK;
        this.m += jK;
    }

    @Override // defpackage.yb1
    public final void a(int i2) throws InvalidProtocolBufferException {
        if (this.f217i != i2) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // defpackage.yb1
    public final int d() {
        return (int) ((((long) this.j) + this.k) - this.l);
    }

    @Override // defpackage.yb1
    public final boolean e() {
        return (((long) this.j) + this.k) - this.l == ((long) this.f);
    }

    @Override // defpackage.yb1
    public final void g(int i2) {
        this.f216h = i2;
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

    @Override // defpackage.yb1
    public final int h(int i2) throws InvalidProtocolBufferException {
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int iD = d() + i2;
        int i3 = this.f216h;
        if (iD > i3) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f216h = iD;
        int i4 = this.f + this.g;
        this.f = i4;
        if (i4 <= iD) {
            this.g = 0;
            return i3;
        }
        int i5 = i4 - iD;
        this.g = i5;
        this.f = i4 - i5;
        return i3;
    }

    @Override // defpackage.yb1
    public final boolean i() {
        return I() != 0;
    }

    @Override // defpackage.yb1
    public final ByteString j() throws InvalidProtocolBufferException {
        int iH = H();
        if (iH > 0) {
            long j = iH;
            long j2 = this.m;
            long j3 = this.k;
            if (j <= j2 - j3) {
                byte[] bArr = new byte[iH];
                bwa.c.c(j3, bArr, 0L, j);
                this.k += j;
                return ByteString.wrap(bArr);
            }
        }
        if (iH > 0 && iH <= K()) {
            byte[] bArr2 = new byte[iH];
            E(iH, bArr2);
            return ByteString.wrap(bArr2);
        }
        if (iH == 0) {
            return ByteString.EMPTY;
        }
        if (iH < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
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
        if (iH > 0) {
            long j = iH;
            long j2 = this.m;
            long j3 = this.k;
            if (j <= j2 - j3) {
                byte[] bArr = new byte[iH];
                bwa.c.c(j3, bArr, 0L, j);
                String str = new String(bArr, h45.a);
                this.k += j;
                return str;
            }
        }
        if (iH > 0 && iH <= K()) {
            byte[] bArr2 = new byte[iH];
            E(iH, bArr2);
            return new String(bArr2, h45.a);
        }
        if (iH == 0) {
            return "";
        }
        if (iH < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // defpackage.yb1
    public final String w() throws InvalidProtocolBufferException {
        int iH = H();
        if (iH > 0) {
            long j = iH;
            long j2 = this.m;
            long j3 = this.k;
            if (j <= j2 - j3) {
                String strC = a0.c(this.e, (int) (j3 - this.l), iH);
                this.k += j;
                return strC;
            }
        }
        if (iH >= 0 && iH <= K()) {
            byte[] bArr = new byte[iH];
            E(iH, bArr);
            return a0.a.t(0, iH, bArr);
        }
        if (iH == 0) {
            return "";
        }
        if (iH <= 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // defpackage.yb1
    public final int x() throws InvalidProtocolBufferException {
        if (e()) {
            this.f217i = 0;
            return 0;
        }
        int iH = H();
        this.f217i = iH;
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
