package androidx.datastore.preferences.protobuf;

import defpackage.bwa;
import defpackage.gj6;
import defpackage.m53;
import defpackage.p69;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends l {
    public final byte[] d;
    public final int e;
    public int f;

    public j(byte[] bArr, int i2) {
        if (((bArr.length - i2) | i2) < 0) {
            m53.j("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), 0, Integer.valueOf(i2)});
            throw null;
        }
        this.d = bArr;
        this.f = 0;
        this.e = i2;
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void A(int i2, int i3) throws CodedOutputStream$OutOfSpaceException {
        z(i2, 0);
        B(i3);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void B(int i2) throws CodedOutputStream$OutOfSpaceException {
        while (true) {
            int i3 = i2 & (-128);
            int i4 = this.f;
            byte[] bArr = this.d;
            if (i3 == 0) {
                this.f = i4 + 1;
                bArr[i4] = (byte) i2;
                return;
            } else {
                try {
                    this.f = i4 + 1;
                    bArr[i4] = (byte) ((i2 | 128) & 255);
                    i2 >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                }
            }
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void C(int i2, long j) throws CodedOutputStream$OutOfSpaceException {
        z(i2, 0);
        D(j);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void D(long j) throws CodedOutputStream$OutOfSpaceException {
        boolean z = l.c;
        byte[] bArr = this.d;
        if (!z || E() < 10) {
            while (true) {
                long j2 = j & (-128);
                int i2 = this.f;
                if (j2 == 0) {
                    this.f = i2 + 1;
                    bArr[i2] = (byte) j;
                    return;
                } else {
                    try {
                        this.f = i2 + 1;
                        bArr[i2] = (byte) ((((int) j) | 128) & 255);
                        j >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                    }
                }
                throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
        while (true) {
            long j3 = j & (-128);
            int i3 = this.f;
            if (j3 == 0) {
                this.f = i3 + 1;
                bwa.k(bArr, i3, (byte) j);
                return;
            } else {
                this.f = i3 + 1;
                bwa.k(bArr, i3, (byte) ((((int) j) | 128) & 255));
                j >>>= 7;
            }
        }
    }

    public final int E() {
        return this.e - this.f;
    }

    public final void F(byte[] bArr, int i2, int i3) throws CodedOutputStream$OutOfSpaceException {
        try {
            System.arraycopy(bArr, i2, this.d, this.f, i3);
            this.f += i3;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i3)), e);
        }
    }

    @Override // defpackage.ov0
    public final void a(ByteBuffer byteBuffer) throws CodedOutputStream$OutOfSpaceException {
        int iRemaining = byteBuffer.remaining();
        try {
            byteBuffer.get(this.d, this.f, iRemaining);
            this.f += iRemaining;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(iRemaining)), e);
        }
    }

    @Override // defpackage.ov0
    public final void b(byte[] bArr, int i2, int i3) throws CodedOutputStream$OutOfSpaceException {
        F(bArr, i2, i3);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void k(byte b) throws CodedOutputStream$OutOfSpaceException {
        try {
            byte[] bArr = this.d;
            int i2 = this.f;
            this.f = i2 + 1;
            bArr[i2] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void l(int i2, boolean z) throws CodedOutputStream$OutOfSpaceException {
        z(i2, 0);
        k(z ? (byte) 1 : (byte) 0);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void m(int i2, byte[] bArr) throws CodedOutputStream$OutOfSpaceException {
        B(i2);
        F(bArr, 0, i2);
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
    public final void p(int i2, int i3) throws CodedOutputStream$OutOfSpaceException {
        z(i2, 5);
        q(i3);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void q(int i2) throws CodedOutputStream$OutOfSpaceException {
        try {
            byte[] bArr = this.d;
            int i3 = this.f;
            int i4 = i3 + 1;
            this.f = i4;
            bArr[i3] = (byte) (i2 & 255);
            int i5 = i3 + 2;
            this.f = i5;
            bArr[i4] = (byte) ((i2 >> 8) & 255);
            int i6 = i3 + 3;
            this.f = i6;
            bArr[i5] = (byte) ((i2 >> 16) & 255);
            this.f = i3 + 4;
            bArr[i6] = (byte) ((i2 >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void r(int i2, long j) throws CodedOutputStream$OutOfSpaceException {
        z(i2, 1);
        s(j);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void s(long j) throws CodedOutputStream$OutOfSpaceException {
        try {
            byte[] bArr = this.d;
            int i2 = this.f;
            int i3 = i2 + 1;
            this.f = i3;
            bArr[i2] = (byte) (((int) j) & 255);
            int i4 = i2 + 2;
            this.f = i4;
            bArr[i3] = (byte) (((int) (j >> 8)) & 255);
            int i5 = i2 + 3;
            this.f = i5;
            bArr[i4] = (byte) (((int) (j >> 16)) & 255);
            int i6 = i2 + 4;
            this.f = i6;
            bArr[i5] = (byte) (((int) (j >> 24)) & 255);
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
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void t(int i2, int i3) throws CodedOutputStream$OutOfSpaceException {
        z(i2, 0);
        u(i3);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void u(int i2) throws CodedOutputStream$OutOfSpaceException {
        if (i2 >= 0) {
            B(i2);
        } else {
            D(i2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void v(int i2, gj6 gj6Var, p69 p69Var) throws CodedOutputStream$OutOfSpaceException {
        z(i2, 2);
        B(((a) gj6Var).a(p69Var));
        p69Var.e(gj6Var, this.a);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void w(gj6 gj6Var) throws CodedOutputStream$OutOfSpaceException {
        B(((n) gj6Var).a(null));
        ((n) gj6Var).k(this);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void x(int i2, String str) throws CodedOutputStream$OutOfSpaceException {
        z(i2, 2);
        y(str);
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void y(String str) throws CodedOutputStream$OutOfSpaceException {
        int i2 = this.f;
        try {
            int iH = l.h(str.length() * 3);
            int iH2 = l.h(str.length());
            byte[] bArr = this.d;
            if (iH2 != iH) {
                B(a0.d(str));
                this.f = a0.a.E(this.f, E(), str, bArr);
                return;
            }
            int i3 = i2 + iH2;
            this.f = i3;
            int iE = a0.a.E(i3, E(), str, bArr);
            this.f = i2;
            B((iE - i2) - iH2);
            this.f = iE;
        } catch (Utf8$UnpairedSurrogateException e) {
            this.f = i2;
            j(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new CodedOutputStream$OutOfSpaceException(e2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l
    public final void z(int i2, int i3) throws CodedOutputStream$OutOfSpaceException {
        B((i2 << 3) | i3);
    }
}
