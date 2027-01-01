package com.google.protobuf;

import defpackage.cc1;
import defpackage.j2b;
import defpackage.o69;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends cc1 {
    public final OutputStream e;

    public v(OutputStream outputStream, int i2) {
        super(i2);
        if (outputStream != null) {
            this.e = outputStream;
        } else {
            j2b.o("out");
            throw null;
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void flush() throws IOException {
        if (this.c > 0) {
            g();
        }
    }

    public final void g() throws IOException {
        this.e.write(this.a, 0, this.c);
        this.c = 0;
    }

    public final void h(int i2) throws IOException {
        if (this.b - this.c < i2) {
            g();
        }
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(ByteBuffer byteBuffer) throws IOException {
        int iRemaining = byteBuffer.remaining();
        int i2 = this.c;
        int i3 = this.b;
        int i4 = i3 - i2;
        byte[] bArr = this.a;
        if (i4 >= iRemaining) {
            byteBuffer.get(bArr, i2, iRemaining);
            this.c += iRemaining;
            this.d += iRemaining;
            return;
        }
        int i5 = i3 - i2;
        byteBuffer.get(bArr, i2, i5);
        int i6 = iRemaining - i5;
        this.c = i3;
        this.d += i5;
        g();
        while (i6 > i3) {
            byteBuffer.get(bArr, 0, i3);
            this.e.write(bArr, 0, i3);
            i6 -= i3;
            this.d += i3;
        }
        byteBuffer.get(bArr, 0, i6);
        this.c = i6;
        this.d += i6;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBool(int i2, boolean z) throws IOException {
        h(11);
        d(i2, 0);
        a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArray(int i2, byte[] bArr, int i3, int i4) throws IOException {
        writeTag(i2, 2);
        writeByteArrayNoTag(bArr, i3, i4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArrayNoTag(byte[] bArr, int i2, int i3) throws IOException {
        writeUInt32NoTag(i3);
        write(bArr, i2, i3);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteBuffer(int i2, ByteBuffer byteBuffer) throws IOException {
        writeTag(i2, 2);
        writeUInt32NoTag(byteBuffer.capacity());
        writeRawBytes(byteBuffer);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBytes(int i2, ByteString byteString) throws IOException {
        writeTag(i2, 2);
        writeBytesNoTag(byteString);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBytesNoTag(ByteString byteString) throws IOException {
        writeUInt32NoTag(byteString.size());
        byteString.writeTo(this);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed32(int i2, int i3) throws IOException {
        h(14);
        d(i2, 5);
        b(i3);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed32NoTag(int i2) throws IOException {
        h(4);
        b(i2);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed64(int i2, long j) throws IOException {
        h(18);
        d(i2, 1);
        c(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed64NoTag(long j) throws IOException {
        h(8);
        c(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeInt32(int i2, int i3) throws IOException {
        h(20);
        d(i2, 0);
        if (i3 >= 0) {
            e(i3);
        } else {
            f(i3);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeInt32NoTag(int i2) throws IOException {
        if (i2 >= 0) {
            writeUInt32NoTag(i2);
        } else {
            writeUInt64NoTag(i2);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessage(int i2, MessageLite messageLite) throws IOException {
        writeTag(i2, 2);
        writeMessageNoTag(messageLite);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageNoTag(MessageLite messageLite, o69 o69Var) throws IOException {
        writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(o69Var));
        o69Var.e(messageLite, this.wrapper);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageSetExtension(int i2, MessageLite messageLite) throws IOException {
        writeTag(1, 3);
        writeUInt32(2, i2);
        writeMessage(3, messageLite);
        writeTag(1, 4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.hasArray()) {
            write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            return;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        write(byteBufferDuplicate);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeRawMessageSetExtension(int i2, ByteString byteString) throws IOException {
        writeTag(1, 3);
        writeUInt32(2, i2);
        writeBytes(3, byteString);
        writeTag(1, 4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeString(int i2, String str) throws IOException {
        writeTag(i2, 2);
        writeStringNoTag(str);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeStringNoTag(String str) throws IOException {
        int iF;
        try {
            int length = str.length() * 3;
            int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(length);
            int i2 = iComputeUInt32SizeNoTag + length;
            int i3 = this.b;
            if (i2 > i3) {
                byte[] bArr = new byte[length];
                int iD = n2.d(str, bArr, 0, length);
                writeUInt32NoTag(iD);
                write(bArr, 0, iD);
                return;
            }
            if (i2 > i3 - this.c) {
                g();
            }
            int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
            int i4 = this.c;
            byte[] bArr2 = this.a;
            try {
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int i5 = i4 + iComputeUInt32SizeNoTag2;
                    this.c = i5;
                    int iD2 = n2.d(str, bArr2, i5, i3 - i5);
                    this.c = i4;
                    iF = (iD2 - i4) - iComputeUInt32SizeNoTag2;
                    e(iF);
                    this.c = iD2;
                } else {
                    iF = n2.f(str);
                    e(iF);
                    this.c = n2.d(str, bArr2, this.c, iF);
                }
                this.d += iF;
            } catch (Utf8$UnpairedSurrogateException e) {
                this.d -= this.c - i4;
                this.c = i4;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new CodedOutputStream.OutOfSpaceException(e2);
            }
        } catch (Utf8$UnpairedSurrogateException e3) {
            inefficientWriteStringNoTag(str, e3);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeTag(int i2, int i3) throws IOException {
        writeUInt32NoTag(WireFormat.makeTag(i2, i3));
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt32(int i2, int i3) throws IOException {
        h(20);
        d(i2, 0);
        e(i3);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt32NoTag(int i2) throws IOException {
        h(5);
        e(i2);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt64(int i2, long j) throws IOException {
        h(20);
        d(i2, 0);
        f(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt64NoTag(long j) throws IOException {
        h(10);
        f(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArray(int i2, byte[] bArr) throws IOException {
        writeByteArray(i2, bArr, 0, bArr.length);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessage(int i2, MessageLite messageLite, o69 o69Var) throws IOException {
        writeTag(i2, 2);
        writeMessageNoTag(messageLite, o69Var);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageNoTag(MessageLite messageLite) throws IOException {
        writeUInt32NoTag(messageLite.getSerializedSize());
        messageLite.writeTo(this);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.c;
        int i5 = this.b;
        int i6 = i5 - i4;
        byte[] bArr2 = this.a;
        if (i6 >= i3) {
            System.arraycopy(bArr, i2, bArr2, i4, i3);
            this.c += i3;
            this.d += i3;
            return;
        }
        int i7 = i5 - i4;
        System.arraycopy(bArr, i2, bArr2, i4, i7);
        int i8 = i2 + i7;
        int i9 = i3 - i7;
        this.c = i5;
        this.d += i7;
        g();
        if (i9 <= i5) {
            System.arraycopy(bArr, i8, bArr2, 0, i9);
            this.c = i9;
        } else {
            this.e.write(bArr, i8, i9);
        }
        this.d += i9;
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(byte b) throws IOException {
        if (this.c == this.b) {
            g();
        }
        a(b);
    }
}
