package defpackage;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.WireFormat;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class cc1 extends CodedOutputStream {
    public final byte[] a;
    public final int b;
    public int c;
    public int d;

    public cc1(int i2) {
        super();
        if (i2 < 0) {
            zg0.p("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i2, 20)];
        this.a = bArr;
        this.b = bArr.length;
    }

    public final void a(byte b) {
        int i2 = this.c;
        this.c = i2 + 1;
        this.a[i2] = b;
        this.d++;
    }

    public final void b(int i2) {
        int i3 = this.c;
        int i4 = i3 + 1;
        this.c = i4;
        byte[] bArr = this.a;
        bArr[i3] = (byte) (i2 & 255);
        int i5 = i3 + 2;
        this.c = i5;
        bArr[i4] = (byte) ((i2 >> 8) & 255);
        int i6 = i3 + 3;
        this.c = i6;
        bArr[i5] = (byte) ((i2 >> 16) & 255);
        this.c = i3 + 4;
        bArr[i6] = (byte) ((i2 >> 24) & 255);
        this.d += 4;
    }

    public final void c(long j) {
        int i2 = this.c;
        int i3 = i2 + 1;
        this.c = i3;
        byte[] bArr = this.a;
        bArr[i2] = (byte) (j & 255);
        int i4 = i2 + 2;
        this.c = i4;
        bArr[i3] = (byte) ((j >> 8) & 255);
        int i5 = i2 + 3;
        this.c = i5;
        bArr[i4] = (byte) ((j >> 16) & 255);
        int i6 = i2 + 4;
        this.c = i6;
        bArr[i5] = (byte) (255 & (j >> 24));
        int i7 = i2 + 5;
        this.c = i7;
        bArr[i6] = (byte) (((int) (j >> 32)) & 255);
        int i8 = i2 + 6;
        this.c = i8;
        bArr[i7] = (byte) (((int) (j >> 40)) & 255);
        int i9 = i2 + 7;
        this.c = i9;
        bArr[i8] = (byte) (((int) (j >> 48)) & 255);
        this.c = i2 + 8;
        bArr[i9] = (byte) (((int) (j >> 56)) & 255);
        this.d += 8;
    }

    public final void d(int i2, int i3) {
        e(WireFormat.makeTag(i2, i3));
    }

    public final void e(int i2) {
        boolean z = CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS;
        byte[] bArr = this.a;
        if (!z) {
            while ((i2 & (-128)) != 0) {
                int i3 = this.c;
                this.c = i3 + 1;
                bArr[i3] = (byte) ((i2 & 127) | 128);
                this.d++;
                i2 >>>= 7;
            }
            int i4 = this.c;
            this.c = i4 + 1;
            bArr[i4] = (byte) i2;
            this.d++;
            return;
        }
        long j = this.c;
        while ((i2 & (-128)) != 0) {
            int i5 = this.c;
            this.c = i5 + 1;
            awa.l(bArr, i5, (byte) ((i2 & 127) | 128));
            i2 >>>= 7;
        }
        int i6 = this.c;
        this.c = i6 + 1;
        awa.l(bArr, i6, (byte) i2);
        this.d += (int) (((long) this.c) - j);
    }

    public final void f(long j) {
        boolean z = CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS;
        byte[] bArr = this.a;
        if (!z) {
            while ((j & (-128)) != 0) {
                int i2 = this.c;
                this.c = i2 + 1;
                bArr[i2] = (byte) ((((int) j) & 127) | 128);
                this.d++;
                j >>>= 7;
            }
            int i3 = this.c;
            this.c = i3 + 1;
            bArr[i3] = (byte) j;
            this.d++;
            return;
        }
        long j2 = this.c;
        while ((j & (-128)) != 0) {
            int i4 = this.c;
            this.c = i4 + 1;
            awa.l(bArr, i4, (byte) ((((int) j) & 127) | 128));
            j >>>= 7;
        }
        int i5 = this.c;
        this.c = i5 + 1;
        awa.l(bArr, i5, (byte) j);
        this.d += (int) (((long) this.c) - j2);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final int getTotalBytesWritten() {
        return this.d;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final int spaceLeft() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public void writeLazy(byte[] bArr, int i2, int i3) {
        write(bArr, i2, i3);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public void writeLazy(ByteBuffer byteBuffer) {
        write(byteBuffer);
    }
}
