package com.explorestack.protobuf;

import defpackage.a23;
import defpackage.iv0;
import defpackage.m53;
import defpackage.nv0;
import defpackage.zva;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
final class NioByteString extends ByteString.LeafByteString {
    private final ByteBuffer buffer;

    public NioByteString(ByteBuffer byteBuffer) {
        w3.a(byteBuffer, "buffer");
        this.buffer = byteBuffer.slice().order(ByteOrder.nativeOrder());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    private Object writeReplace() {
        return ByteString.copyFrom(this.buffer.slice());
    }

    @Override // com.explorestack.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return this.buffer.asReadOnlyBuffer();
    }

    @Override // com.explorestack.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        return Collections.singletonList(asReadOnlyByteBuffer());
    }

    public final ByteBuffer b(int i2, int i3) {
        if (i2 < this.buffer.position() || i3 > this.buffer.limit() || i2 > i3) {
            m53.j("Invalid indices [%d, %d]", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)});
            return null;
        }
        ByteBuffer byteBufferSlice = this.buffer.slice();
        byteBufferSlice.position(i2 - this.buffer.position());
        byteBufferSlice.limit(i3 - this.buffer.position());
        return byteBufferSlice;
    }

    @Override // com.explorestack.protobuf.ByteString
    public byte byteAt(int i2) {
        try {
            return this.buffer.get(i2);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            a23.h(e2.getMessage());
            return (byte) 0;
        }
    }

    @Override // com.explorestack.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer) {
        byteBuffer.put(this.buffer.slice());
    }

    @Override // com.explorestack.protobuf.ByteString
    public void copyToInternal(byte[] bArr, int i2, int i3, int i4) {
        ByteBuffer byteBufferSlice = this.buffer.slice();
        byteBufferSlice.position(i2);
        byteBufferSlice.get(bArr, i3, i4);
    }

    @Override // com.explorestack.protobuf.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (size() != byteString.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof NioByteString) {
            return this.buffer.equals(((NioByteString) obj).buffer);
        }
        return obj instanceof RopeByteString ? obj.equals(this) : this.buffer.equals(byteString.asReadOnlyByteBuffer());
    }

    @Override // com.explorestack.protobuf.ByteString.LeafByteString
    public boolean equalsRange(ByteString byteString, int i2, int i3) {
        return substring(0, i3).equals(byteString.substring(i2, i3 + i2));
    }

    @Override // com.explorestack.protobuf.ByteString
    public byte internalByteAt(int i2) {
        return byteAt(i2);
    }

    @Override // com.explorestack.protobuf.ByteString
    public boolean isValidUtf8() {
        ByteBuffer byteBuffer = this.buffer;
        return n5.a.q0(0, byteBuffer.position(), byteBuffer.remaining(), byteBuffer) == 0;
    }

    @Override // com.explorestack.protobuf.ByteString
    public j newCodedInput() {
        return j.i(this.buffer, true);
    }

    @Override // com.explorestack.protobuf.ByteString
    public InputStream newInput() {
        return new n4(this);
    }

    @Override // com.explorestack.protobuf.ByteString
    public int partialHash(int i2, int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            i2 = (i2 * 31) + this.buffer.get(i5);
        }
        return i2;
    }

    @Override // com.explorestack.protobuf.ByteString
    public int partialIsValidUtf8(int i2, int i3, int i4) {
        ByteBuffer byteBuffer = this.buffer;
        return n5.a.q0(i2, i3, i4 + i3, byteBuffer);
    }

    @Override // com.explorestack.protobuf.ByteString
    public int size() {
        return this.buffer.remaining();
    }

    @Override // com.explorestack.protobuf.ByteString
    public ByteString substring(int i2, int i3) {
        try {
            return new NioByteString(b(i2, i3));
        } catch (ArrayIndexOutOfBoundsException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            a23.h(e2.getMessage());
            return null;
        }
    }

    @Override // com.explorestack.protobuf.ByteString
    public String toStringInternal(Charset charset) {
        byte[] byteArray;
        int length;
        int iPosition;
        if (this.buffer.hasArray()) {
            byteArray = this.buffer.array();
            iPosition = this.buffer.position() + this.buffer.arrayOffset();
            length = this.buffer.remaining();
        } else {
            byteArray = toByteArray();
            length = byteArray.length;
            iPosition = 0;
        }
        return new String(byteArray, iPosition, length, charset);
    }

    @Override // com.explorestack.protobuf.ByteString
    public void writeTo(nv0 nv0Var) throws IOException {
        nv0Var.a(this.buffer.slice());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006b A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0080 A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0095 A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009b A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[Catch: all -> 0x0047, LOOP:0: B:33:0x00a3->B:35:0x00a9, LOOP_END, TRY_LEAVE, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
    @Override // com.explorestack.protobuf.ByteString
    public void writeToInternal(OutputStream outputStream, int i2, int i3) throws IOException {
        int iMax;
        ThreadLocal threadLocal;
        SoftReference softReference;
        int length;
        WritableByteChannel writableByteChannel;
        if (this.buffer.hasArray()) {
            outputStream.write(this.buffer.array(), this.buffer.position() + this.buffer.arrayOffset() + i2, i3);
            return;
        }
        ByteBuffer byteBufferB = b(i2, i3 + i2);
        ThreadLocal threadLocal2 = iv0.a;
        int iPosition = byteBufferB.position();
        try {
            if (byteBufferB.hasArray()) {
                outputStream.write(byteBufferB.array(), byteBufferB.arrayOffset() + byteBufferB.position(), byteBufferB.remaining());
            } else {
                long j = iv0.c;
                byte[] bArr = null;
                if (j < 0 || !iv0.b.isInstance(outputStream)) {
                    iMax = Math.max(byteBufferB.remaining(), 1024);
                    threadLocal = iv0.a;
                    softReference = (SoftReference) threadLocal.get();
                    if (softReference == null) {
                        bArr = (byte[]) softReference.get();
                    }
                    if (bArr != null || ((length = bArr.length) < iMax && length < iMax * 0.5f)) {
                        bArr = new byte[iMax];
                        if (iMax <= 16384) {
                            threadLocal.set(new SoftReference(bArr));
                        }
                    }
                    while (byteBufferB.hasRemaining()) {
                        int iMin = Math.min(byteBufferB.remaining(), bArr.length);
                        byteBufferB.get(bArr, 0, iMin);
                        outputStream.write(bArr, 0, iMin);
                    }
                } else {
                    try {
                        writableByteChannel = (WritableByteChannel) zva.c.l(j, outputStream);
                    } catch (ClassCastException unused) {
                        writableByteChannel = null;
                    }
                    if (writableByteChannel != null) {
                        writableByteChannel.write(byteBufferB);
                    } else {
                        iMax = Math.max(byteBufferB.remaining(), 1024);
                        threadLocal = iv0.a;
                        softReference = (SoftReference) threadLocal.get();
                        if (softReference == null) {
                            bArr = (byte[]) softReference.get();
                        }
                        if (bArr != null) {
                            bArr = new byte[iMax];
                            if (iMax <= 16384) {
                                threadLocal.set(new SoftReference(bArr));
                            }
                        } else {
                            bArr = new byte[iMax];
                            if (iMax <= 16384) {
                                threadLocal.set(new SoftReference(bArr));
                            }
                        }
                        while (byteBufferB.hasRemaining()) {
                            int iMin2 = Math.min(byteBufferB.remaining(), bArr.length);
                            byteBufferB.get(bArr, 0, iMin2);
                            outputStream.write(bArr, 0, iMin2);
                        }
                    }
                }
            }
        } finally {
            byteBufferB.position(iPosition);
        }
    }

    @Override // com.explorestack.protobuf.ByteString
    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(toByteArray());
    }
}
