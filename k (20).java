package androidx.datastore.preferences.protobuf;

import defpackage.bwa;
import defpackage.gj6;
import defpackage.ira;
import defpackage.p69;
import defpackage.zg0;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends l {
    public final byte[] d;
    public final int e;
    public int f;
    public final ira g;

    public k(ira iraVar, int i2) {
        if (i2 < 0) {
            zg0.p("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i2, 20);
        this.d = new byte[iMax];
        this.e = iMax;
        this.g = iraVar;
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void A(int i2, int i3) {
        K(20);
        G(i2, 0);
        H(i3);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void B(int i2) {
        K(5);
        H(i2);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void C(int i2, long j) {
        K(20);
        G(i2, 0);
        I(j);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void D(long j) {
        K(10);
        I(j);
    }

    public final void E(int i2) {
        int i3 = this.f;
        int i4 = i3 + 1;
        this.f = i4;
        byte[] bArr = this.d;
        bArr[i3] = (byte) (i2 & 255);
        int i5 = i3 + 2;
        this.f = i5;
        bArr[i4] = (byte) ((i2 >> 8) & 255);
        int i6 = i3 + 3;
        this.f = i6;
        bArr[i5] = (byte) ((i2 >> 16) & 255);
        this.f = i3 + 4;
        bArr[i6] = (byte) ((i2 >> 24) & 255);
    }

    public final void F(long j) {
        int i2 = this.f;
        int i3 = i2 + 1;
        this.f = i3;
        byte[] bArr = this.d;
        bArr[i2] = (byte) (j & 255);
        int i4 = i2 + 2;
        this.f = i4;
        bArr[i3] = (byte) ((j >> 8) & 255);
        int i5 = i2 + 3;
        this.f = i5;
        bArr[i4] = (byte) ((j >> 16) & 255);
        int i6 = i2 + 4;
        this.f = i6;
        bArr[i5] = (byte) (255 & (j >> 24));
        int i7 = i2 + 5;
        this.f = i7;
        bArr[i6] = (byte) (((int) (j >> 32)) & 255);
        int i8 = i2 + 6;
        this.f = i8;
        bArr[i7] = (byte) (((int) (j >> 40)) & 255);
        int i9 = i2 + 7;
        this.f = i9;
        bArr[i8] = (byte) (((int) (j >> 48)) & 255);
        this.f = i2 + 8;
        bArr[i9] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void G(int i2, int i3) {
        H((i2 << 3) | i3);
    }

    public final void H(int i2) {
        boolean z = l.c;
        byte[] bArr = this.d;
        if (z) {
            while (true) {
                int i3 = i2 & (-128);
                int i4 = this.f;
                if (i3 == 0) {
                    this.f = i4 + 1;
                    bwa.k(bArr, i4, (byte) i2);
                    return;
                } else {
                    this.f = i4 + 1;
                    bwa.k(bArr, i4, (byte) ((i2 | 128) & 255));
                    i2 >>>= 7;
                }
            }
        } else {
            while (true) {
                int i5 = i2 & (-128);
                int i6 = this.f;
                if (i5 == 0) {
                    this.f = i6 + 1;
                    bArr[i6] = (byte) i2;
                    return;
                } else {
                    this.f = i6 + 1;
                    bArr[i6] = (byte) ((i2 | 128) & 255);
                    i2 >>>= 7;
                }
            }
        }
    }

    public final void I(long j) {
        boolean z = l.c;
        byte[] bArr = this.d;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i2 = this.f;
                if (j2 == 0) {
                    this.f = i2 + 1;
                    bwa.k(bArr, i2, (byte) j);
                    return;
                } else {
                    this.f = i2 + 1;
                    bwa.k(bArr, i2, (byte) ((((int) j) | 128) & 255));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i3 = this.f;
                if (j3 == 0) {
                    this.f = i3 + 1;
                    bArr[i3] = (byte) j;
                    return;
                } else {
                    this.f = i3 + 1;
                    bArr[i3] = (byte) ((((int) j) | 128) & 255);
                    j >>>= 7;
                }
            }
        }
    }

    public final void J() {
        this.g.write(this.d, 0, this.f);
        this.f = 0;
    }

    public final void K(int i2) {
        if (this.e - this.f < i2) {
            J();
        }
    }

    public final void L(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.f;
        int i5 = this.e;
        int i6 = i5 - i4;
        byte[] bArr2 = this.d;
        if (i6 >= i3) {
            System.arraycopy(bArr, i2, bArr2, i4, i3);
            this.f += i3;
            return;
        }
        System.arraycopy(bArr, i2, bArr2, i4, i6);
        int i7 = i2 + i6;
        int i8 = i3 - i6;
        this.f = i5;
        J();
        if (i8 > i5) {
            this.g.write(bArr, i7, i8);
        } else {
            System.arraycopy(bArr, i7, bArr2, 0, i8);
            this.f = i8;
        }
    }

    @Override // defpackage.ov0
    public final void a(ByteBuffer byteBuffer) throws IOException {
        int iRemaining = byteBuffer.remaining();
        int i2 = this.f;
        int i3 = this.e;
        int i4 = i3 - i2;
        byte[] bArr = this.d;
        if (i4 >= iRemaining) {
            byteBuffer.get(bArr, i2, iRemaining);
            this.f += iRemaining;
            return;
        }
        byteBuffer.get(bArr, i2, i4);
        int i5 = iRemaining - i4;
        this.f = i3;
        J();
        while (i5 > i3) {
            byteBuffer.get(bArr, 0, i3);
            this.g.write(bArr, 0, i3);
            i5 -= i3;
        }
        byteBuffer.get(bArr, 0, i5);
        this.f = i5;
    }

    @Override // defpackage.ov0
    public final void b(byte[] bArr, int i2, int i3) throws IOException {
        L(bArr, i2, i3);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void k(byte b) {
        if (this.f == this.e) {
            J();
        }
        int i2 = this.f;
        this.f = i2 + 1;
        this.d[i2] = b;
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void l(int i2, boolean z) {
        K(11);
        G(i2, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i3 = this.f;
        this.f = i3 + 1;
        this.d[i3] = b;
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void m(int i2, byte[] bArr) throws IOException {
        B(i2);
        L(bArr, 0, i2);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void n(int i2, ByteString byteString) throws IOException {
        z(i2, 2);
        o(byteString);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void o(ByteString byteString) throws IOException {
        B(byteString.size());
        byteString.writeTo(this);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void p(int i2, int i3) {
        K(14);
        G(i2, 5);
        E(i3);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void q(int i2) {
        K(4);
        E(i2);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void r(int i2, long j) {
        K(18);
        G(i2, 1);
        F(j);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void s(long j) {
        K(8);
        F(j);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void t(int i2, int i3) {
        K(20);
        G(i2, 0);
        if (i3 >= 0) {
            H(i3);
        } else {
            I(i3);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void u(int i2) {
        if (i2 >= 0) {
            B(i2);
        } else {
            D(i2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void v(int i2, gj6 gj6Var, p69 p69Var) {
        z(i2, 2);
        B(((a) gj6Var).a(p69Var));
        p69Var.e(gj6Var, this.a);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void w(gj6 gj6Var) {
        B(((n) gj6Var).a(null));
        ((n) gj6Var).k(this);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void x(int i2, String str) throws IOException {
        z(i2, 2);
        y(str);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void y(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iH = l.h(length);
            int i2 = iH + length;
            int i3 = this.e;
            if (i2 > i3) {
                byte[] bArr = new byte[length];
                int iE = a0.a.E(0, length, str, bArr);
                B(iE);
                L(bArr, 0, iE);
                return;
            }
            if (i2 > i3 - this.f) {
                J();
            }
            int iH2 = l.h(str.length());
            int i4 = this.f;
            byte[] bArr2 = this.d;
            try {
                try {
                    if (iH2 == iH) {
                        int i5 = i4 + iH2;
                        this.f = i5;
                        int iE2 = a0.a.E(i5, i3 - i5, str, bArr2);
                        this.f = i4;
                        H((iE2 - i4) - iH2);
                        this.f = iE2;
                    } else {
                        int iD = a0.d(str);
                        H(iD);
                        this.f = a0.a.E(this.f, iD, str, bArr2);
                    }
                } catch (Utf8$UnpairedSurrogateException e) {
                    this.f = i4;
                    throw e;
                }
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new CodedOutputStream$OutOfSpaceException(e2);
            }
        } catch (Utf8$UnpairedSurrogateException e3) {
            j(str, e3);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void z(int i2, int i3) {
        B((i2 << 3) | i3);
    }
}
