package com.explorestack.protobuf;

import defpackage.gk;
import defpackage.m53;
import defpackage.zva;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends n {
    public final byte[] c;
    public final int d;
    public int e;

    public l(byte[] bArr, int i2) {
        if (((bArr.length - i2) | i2) < 0) {
            m53.j("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), 0, Integer.valueOf(i2)});
            throw null;
        }
        this.c = bArr;
        this.e = 0;
        this.d = i2;
    }

    @Override // com.explorestack.protobuf.n
    public final void A(byte b) throws CodedOutputStream$OutOfSpaceException {
        try {
            byte[] bArr = this.c;
            int i2 = this.e;
            this.e = i2 + 1;
            bArr[i2] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e);
        }
    }

    @Override // com.explorestack.protobuf.n
    public final void B(int i2, boolean z) throws CodedOutputStream$OutOfSpaceException {
        T(i2, 0);
        A(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.explorestack.protobuf.n
    public final void C(int i2, byte[] bArr) throws CodedOutputStream$OutOfSpaceException {
        V(i2);
        Y(bArr, 0, i2);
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
    public final void G(int i2, int i3) throws CodedOutputStream$OutOfSpaceException {
        T(i2, 5);
        H(i3);
    }

    @Override // com.explorestack.protobuf.n
    public final void H(int i2) throws CodedOutputStream$OutOfSpaceException {
        try {
            byte[] bArr = this.c;
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            bArr[i3] = (byte) (i2 & 255);
            int i5 = i3 + 2;
            this.e = i5;
            bArr[i4] = (byte) ((i2 >> 8) & 255);
            int i6 = i3 + 3;
            this.e = i6;
            bArr[i5] = (byte) ((i2 >> 16) & 255);
            this.e = i3 + 4;
            bArr[i6] = (byte) ((i2 >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e);
        }
    }

    @Override // com.explorestack.protobuf.n
    public final void I(int i2, long j) throws CodedOutputStream$OutOfSpaceException {
        T(i2, 1);
        J(j);
    }

    @Override // com.explorestack.protobuf.n
    public final void J(long j) throws CodedOutputStream$OutOfSpaceException {
        try {
            byte[] bArr = this.c;
            int i2 = this.e;
            int i3 = i2 + 1;
            this.e = i3;
            bArr[i2] = (byte) (((int) j) & 255);
            int i4 = i2 + 2;
            this.e = i4;
            bArr[i3] = (byte) (((int) (j >> 8)) & 255);
            int i5 = i2 + 3;
            this.e = i5;
            bArr[i4] = (byte) (((int) (j >> 16)) & 255);
            int i6 = i2 + 4;
            this.e = i6;
            bArr[i5] = (byte) (((int) (j >> 24)) & 255);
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
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e);
        }
    }

    @Override // com.explorestack.protobuf.n
    public final void L(int i2, int i3) throws CodedOutputStream$OutOfSpaceException {
        T(i2, 0);
        M(i3);
    }

    @Override // com.explorestack.protobuf.n
    public final void M(int i2) throws CodedOutputStream$OutOfSpaceException {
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
    public final void R(int i2, String str) throws CodedOutputStream$OutOfSpaceException {
        T(i2, 2);
        S(str);
    }

    @Override // com.explorestack.protobuf.n
    public final void S(String str) throws CodedOutputStream$OutOfSpaceException {
        int i2 = this.e;
        try {
            int iV = n.v(str.length() * 3);
            int iV2 = n.v(str.length());
            byte[] bArr = this.c;
            if (iV2 != iV) {
                V(n5.d(str));
                this.e = n5.a.e0(this.e, z(), str, bArr);
                return;
            }
            int i3 = i2 + iV2;
            this.e = i3;
            int iE0 = n5.a.e0(i3, z(), str, bArr);
            this.e = i2;
            V((iE0 - i2) - iV2);
            this.e = iE0;
        } catch (Utf8$UnpairedSurrogateException e) {
            this.e = i2;
            y(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new CodedOutputStream$OutOfSpaceException(e2);
        }
    }

    @Override // com.explorestack.protobuf.n
    public final void T(int i2, int i3) throws CodedOutputStream$OutOfSpaceException {
        V((i2 << 3) | i3);
    }

    @Override // com.explorestack.protobuf.n
    public final void U(int i2, int i3) throws CodedOutputStream$OutOfSpaceException {
        T(i2, 0);
        V(i3);
    }

    @Override // com.explorestack.protobuf.n
    public final void V(int i2) throws CodedOutputStream$OutOfSpaceException {
        boolean z = n.b;
        byte[] bArr = this.c;
        if (!z || gk.a() || z() < 5) {
            while (true) {
                int i3 = i2 & (-128);
                int i4 = this.e;
                if (i3 == 0) {
                    this.e = i4 + 1;
                    bArr[i4] = (byte) i2;
                    return;
                } else {
                    try {
                        this.e = i4 + 1;
                        bArr[i4] = (byte) ((i2 & 127) | 128);
                        i2 >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e);
                    }
                }
                throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e);
            }
        }
        int i5 = i2 & (-128);
        int i6 = this.e;
        if (i5 == 0) {
            this.e = i6 + 1;
            zva.l(bArr, i6, (byte) i2);
            return;
        }
        this.e = i6 + 1;
        zva.l(bArr, i6, (byte) (i2 | 128));
        int i7 = i2 >>> 7;
        int i8 = i7 & (-128);
        int i9 = this.e;
        if (i8 == 0) {
            this.e = i9 + 1;
            zva.l(bArr, i9, (byte) i7);
            return;
        }
        this.e = i9 + 1;
        zva.l(bArr, i9, (byte) (i7 | 128));
        int i10 = i2 >>> 14;
        int i11 = i10 & (-128);
        int i12 = this.e;
        if (i11 == 0) {
            this.e = i12 + 1;
            zva.l(bArr, i12, (byte) i10);
            return;
        }
        this.e = i12 + 1;
        zva.l(bArr, i12, (byte) (i10 | 128));
        int i13 = i2 >>> 21;
        int i14 = i13 & (-128);
        int i15 = this.e;
        if (i14 == 0) {
            this.e = i15 + 1;
            zva.l(bArr, i15, (byte) i13);
            return;
        }
        this.e = i15 + 1;
        zva.l(bArr, i15, (byte) (i13 | 128));
        int i16 = this.e;
        this.e = i16 + 1;
        zva.l(bArr, i16, (byte) (i2 >>> 28));
    }

    @Override // com.explorestack.protobuf.n
    public final void W(int i2, long j) throws CodedOutputStream$OutOfSpaceException {
        T(i2, 0);
        X(j);
    }

    @Override // com.explorestack.protobuf.n
    public final void X(long j) throws CodedOutputStream$OutOfSpaceException {
        boolean z = n.b;
        byte[] bArr = this.c;
        if (!z || z() < 10) {
            while (true) {
                long j2 = j & (-128);
                int i2 = this.e;
                if (j2 == 0) {
                    this.e = i2 + 1;
                    bArr[i2] = (byte) j;
                    return;
                } else {
                    try {
                        this.e = i2 + 1;
                        bArr[i2] = (byte) ((((int) j) & 127) | 128);
                        j >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e);
                    }
                }
                throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e);
            }
        }
        while (true) {
            long j3 = j & (-128);
            int i3 = this.e;
            if (j3 == 0) {
                this.e = i3 + 1;
                zva.l(bArr, i3, (byte) j);
                return;
            } else {
                this.e = i3 + 1;
                zva.l(bArr, i3, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
        }
    }

    public final void Y(byte[] bArr, int i2, int i3) throws CodedOutputStream$OutOfSpaceException {
        try {
            System.arraycopy(bArr, i2, this.c, this.e, i3);
            this.e += i3;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), Integer.valueOf(i3)), e);
        }
    }

    @Override // defpackage.nv0
    public final void a(ByteBuffer byteBuffer) throws CodedOutputStream$OutOfSpaceException {
        int iRemaining = byteBuffer.remaining();
        try {
            byteBuffer.get(this.c, this.e, iRemaining);
            this.e += iRemaining;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), Integer.valueOf(iRemaining)), e);
        }
    }

    @Override // defpackage.nv0
    public final void b(byte[] bArr, int i2, int i3) throws CodedOutputStream$OutOfSpaceException {
        Y(bArr, i2, i3);
    }

    @Override // com.explorestack.protobuf.n
    public final int z() {
        return this.d - this.e;
    }
}
