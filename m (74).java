package com.explorestack.protobuf;

import defpackage.j2b;
import defpackage.zg0;
import defpackage.zva;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends n {
    public final byte[] c;
    public final int d;
    public int e;
    public final OutputStream f;

    public m(OutputStream outputStream, int i2) {
        if (i2 < 0) {
            zg0.p("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i2, 20);
        this.c = new byte[iMax];
        this.d = iMax;
        if (outputStream != null) {
            this.f = outputStream;
        } else {
            j2b.o("out");
            throw null;
        }
    }

    @Override // com.explorestack.protobuf.n
    public final void A(byte b) {
        if (this.e == this.d) {
            d0();
        }
        int i2 = this.e;
        this.e = i2 + 1;
        this.c[i2] = b;
    }

    @Override // com.explorestack.protobuf.n
    public final void B(int i2, boolean z) {
        e0(11);
        a0(i2, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i3 = this.e;
        this.e = i3 + 1;
        this.c[i3] = b;
    }

    @Override // com.explorestack.protobuf.n
    public final void C(int i2, byte[] bArr) throws IOException {
        V(i2);
        f0(bArr, 0, i2);
    }

    @Override // com.explorestack.protobuf.n
    public final void D(int i2, ByteString byteString) throws IOException {
        T(i2, 2);
        E(byteString);
    }

    @Override // com.explorestack.protobuf.n
    public final void E(ByteString byteString) throws IOException {
        V(byteString.size());
        byteString.writeTo(this);
    }

    @Override // com.explorestack.protobuf.n
    public final void G(int i2, int i3) {
        e0(14);
        a0(i2, 5);
        Y(i3);
    }

    @Override // com.explorestack.protobuf.n
    public final void H(int i2) {
        e0(4);
        Y(i2);
    }

    @Override // com.explorestack.protobuf.n
    public final void I(int i2, long j) {
        e0(18);
        a0(i2, 1);
        Z(j);
    }

    @Override // com.explorestack.protobuf.n
    public final void J(long j) {
        e0(8);
        Z(j);
    }

    @Override // com.explorestack.protobuf.n
    public final void L(int i2, int i3) {
        e0(20);
        a0(i2, 0);
        if (i3 >= 0) {
            b0(i3);
        } else {
            c0(i3);
        }
    }

    @Override // com.explorestack.protobuf.n
    public final void M(int i2) {
        if (i2 >= 0) {
            V(i2);
        } else {
            X(i2);
        }
    }

    @Override // com.explorestack.protobuf.n
    public final void N(int i2, MessageLite messageLite) throws IOException {
        T(i2, 2);
        O(messageLite);
    }

    @Override // com.explorestack.protobuf.n
    public final void O(MessageLite messageLite) throws IOException {
        V(messageLite.getSerializedSize());
        messageLite.writeTo(this);
    }

    @Override // com.explorestack.protobuf.n
    public final void P(int i2, MessageLite messageLite) throws IOException {
        T(1, 3);
        U(2, i2);
        N(3, messageLite);
        T(1, 4);
    }

    @Override // com.explorestack.protobuf.n
    public final void Q(int i2, ByteString byteString) throws IOException {
        T(1, 3);
        U(2, i2);
        D(3, byteString);
        T(1, 4);
    }

    @Override // com.explorestack.protobuf.n
    public final void R(int i2, String str) throws IOException {
        T(i2, 2);
        S(str);
    }

    @Override // com.explorestack.protobuf.n
    public final void S(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iV = n.v(length);
            int i2 = iV + length;
            int i3 = this.d;
            if (i2 > i3) {
                byte[] bArr = new byte[length];
                int iE0 = n5.a.e0(0, length, str, bArr);
                V(iE0);
                f0(bArr, 0, iE0);
                return;
            }
            if (i2 > i3 - this.e) {
                d0();
            }
            int iV2 = n.v(str.length());
            int i4 = this.e;
            byte[] bArr2 = this.c;
            try {
                try {
                    if (iV2 == iV) {
                        int i5 = i4 + iV2;
                        this.e = i5;
                        int iE1 = n5.a.e0(i5, i3 - i5, str, bArr2);
                        this.e = i4;
                        b0((iE1 - i4) - iV2);
                        this.e = iE1;
                    } else {
                        int iD = n5.d(str);
                        b0(iD);
                        this.e = n5.a.e0(this.e, iD, str, bArr2);
                    }
                } catch (Utf8$UnpairedSurrogateException e) {
                    this.e = i4;
                    throw e;
                }
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new CodedOutputStream$OutOfSpaceException(e2);
            }
        } catch (Utf8$UnpairedSurrogateException e3) {
            y(str, e3);
        }
    }

    @Override // com.explorestack.protobuf.n
    public final void T(int i2, int i3) {
        V((i2 << 3) | i3);
    }

    @Override // com.explorestack.protobuf.n
    public final void U(int i2, int i3) {
        e0(20);
        a0(i2, 0);
        b0(i3);
    }

    @Override // com.explorestack.protobuf.n
    public final void V(int i2) {
        e0(5);
        b0(i2);
    }

    @Override // com.explorestack.protobuf.n
    public final void W(int i2, long j) {
        e0(20);
        a0(i2, 0);
        c0(j);
    }

    @Override // com.explorestack.protobuf.n
    public final void X(long j) {
        e0(10);
        c0(j);
    }

    public final void Y(int i2) {
        int i3 = this.e;
        int i4 = i3 + 1;
        this.e = i4;
        byte[] bArr = this.c;
        bArr[i3] = (byte) (i2 & 255);
        int i5 = i3 + 2;
        this.e = i5;
        bArr[i4] = (byte) ((i2 >> 8) & 255);
        int i6 = i3 + 3;
        this.e = i6;
        bArr[i5] = (byte) ((i2 >> 16) & 255);
        this.e = i3 + 4;
        bArr[i6] = (byte) ((i2 >> 24) & 255);
    }

    public final void Z(long j) {
        int i2 = this.e;
        int i3 = i2 + 1;
        this.e = i3;
        byte[] bArr = this.c;
        bArr[i2] = (byte) (j & 255);
        int i4 = i2 + 2;
        this.e = i4;
        bArr[i3] = (byte) ((j >> 8) & 255);
        int i5 = i2 + 3;
        this.e = i5;
        bArr[i4] = (byte) ((j >> 16) & 255);
        int i6 = i2 + 4;
        this.e = i6;
        bArr[i5] = (byte) (255 & (j >> 24));
        int i7 = i2 + 5;
        this.e = i7;
        bArr[i6] = (byte) (((int) (j >> 32)) & 255);
        int i8 = i2 + 6;
        this.e = i8;
        bArr[i7] = (byte) (((int) (j >> 40)) & 255);
        int i9 = i2 + 7;
        this.e = i9;
        bArr[i8] = (byte) (((int) (j >> 48)) & 255);
        this.e = i2 + 8;
        bArr[i9] = (byte) (((int) (j >> 56)) & 255);
    }

    @Override // defpackage.nv0
    public final void a(ByteBuffer byteBuffer) throws IOException {
        int iRemaining = byteBuffer.remaining();
        int i2 = this.e;
        int i3 = this.d;
        int i4 = i3 - i2;
        byte[] bArr = this.c;
        if (i4 >= iRemaining) {
            byteBuffer.get(bArr, i2, iRemaining);
            this.e += iRemaining;
            return;
        }
        byteBuffer.get(bArr, i2, i4);
        int i5 = iRemaining - i4;
        this.e = i3;
        d0();
        while (i5 > i3) {
            byteBuffer.get(bArr, 0, i3);
            this.f.write(bArr, 0, i3);
            i5 -= i3;
        }
        byteBuffer.get(bArr, 0, i5);
        this.e = i5;
    }

    public final void a0(int i2, int i3) {
        b0((i2 << 3) | i3);
    }

    @Override // defpackage.nv0
    public final void b(byte[] bArr, int i2, int i3) throws IOException {
        f0(bArr, i2, i3);
    }

    public final void b0(int i2) {
        boolean z = n.b;
        byte[] bArr = this.c;
        if (z) {
            while (true) {
                int i3 = i2 & (-128);
                int i4 = this.e;
                if (i3 == 0) {
                    this.e = i4 + 1;
                    zva.l(bArr, i4, (byte) i2);
                    return;
                } else {
                    this.e = i4 + 1;
                    zva.l(bArr, i4, (byte) ((i2 & 127) | 128));
                    i2 >>>= 7;
                }
            }
        } else {
            while (true) {
                int i5 = i2 & (-128);
                int i6 = this.e;
                if (i5 == 0) {
                    this.e = i6 + 1;
                    bArr[i6] = (byte) i2;
                    return;
                } else {
                    this.e = i6 + 1;
                    bArr[i6] = (byte) ((i2 & 127) | 128);
                    i2 >>>= 7;
                }
            }
        }
    }

    public final void c0(long j) {
        boolean z = n.b;
        byte[] bArr = this.c;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i2 = this.e;
                if (j2 == 0) {
                    this.e = i2 + 1;
                    zva.l(bArr, i2, (byte) j);
                    return;
                } else {
                    this.e = i2 + 1;
                    zva.l(bArr, i2, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i3 = this.e;
                if (j3 == 0) {
                    this.e = i3 + 1;
                    bArr[i3] = (byte) j;
                    return;
                } else {
                    this.e = i3 + 1;
                    bArr[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                }
            }
        }
    }

    public final void d0() {
        this.f.write(this.c, 0, this.e);
        this.e = 0;
    }

    public final void e0(int i2) {
        if (this.d - this.e < i2) {
            d0();
        }
    }

    public final void f0(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.e;
        int i5 = this.d;
        int i6 = i5 - i4;
        byte[] bArr2 = this.c;
        if (i6 >= i3) {
            System.arraycopy(bArr, i2, bArr2, i4, i3);
            this.e += i3;
            return;
        }
        System.arraycopy(bArr, i2, bArr2, i4, i6);
        int i7 = i2 + i6;
        int i8 = i3 - i6;
        this.e = i5;
        d0();
        if (i8 > i5) {
            this.f.write(bArr, i7, i8);
        } else {
            System.arraycopy(bArr, i7, bArr2, 0, i8);
            this.e = i8;
        }
    }

    @Override // com.explorestack.protobuf.n
    public final int z() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }
}
