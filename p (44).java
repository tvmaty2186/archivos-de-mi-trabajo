package com.google.protobuf;

import defpackage.ij6;
import defpackage.j2b;
import defpackage.zg0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class p extends CodedInputStream {
    public final InputStream a;
    public final byte[] b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1108h;

    public p(InputStream inputStream, int i2) {
        super();
        this.f1108h = Integer.MAX_VALUE;
        Internal.checkNotNull(inputStream, "input");
        this.a = inputStream;
        this.b = new byte[i2];
        this.c = 0;
        this.e = 0;
        this.g = 0;
    }

    public final byte[] a(int i2, boolean z) throws IOException {
        byte[] bArrB = b(i2);
        if (bArrB != null) {
            return z ? (byte[]) bArrB.clone() : bArrB;
        }
        int i3 = this.e;
        int i4 = this.c;
        int length = i4 - i3;
        this.g += i4;
        this.e = 0;
        this.c = 0;
        ArrayList arrayListC = c(i2 - length);
        byte[] bArr = new byte[i2];
        System.arraycopy(this.b, i3, bArr, 0, length);
        int size = arrayListC.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayListC.get(i5);
            i5++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] b(int i2) throws IOException {
        if (i2 == 0) {
            return Internal.EMPTY_BYTE_ARRAY;
        }
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i3 = this.g;
        int i4 = this.e;
        int i5 = i3 + i4 + i2;
        if (i5 - this.sizeLimit > 0) {
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }
        int i6 = this.f1108h;
        if (i5 > i6) {
            skipRawBytes((i6 - i3) - i4);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i7 = this.c - i4;
        int i8 = i2 - i7;
        InputStream inputStream = this.a;
        if (i8 >= 4096) {
            try {
                if (i8 > inputStream.available()) {
                    return null;
                }
            } catch (InvalidProtocolBufferException e) {
                e.setThrownFromInputStream();
                throw e;
            }
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.b, this.e, bArr, 0, i7);
        this.g += this.c;
        this.e = 0;
        this.c = 0;
        while (i7 < i2) {
            try {
                int i9 = inputStream.read(bArr, i7, i2 - i7);
                if (i9 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.g += i9;
                i7 += i9;
            } catch (InvalidProtocolBufferException e2) {
                e2.setThrownFromInputStream();
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList c(int i2) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i2 > 0) {
            int iMin = Math.min(i2, 4096);
            byte[] bArr = new byte[iMin];
            int i3 = 0;
            while (i3 < iMin) {
                int i4 = this.a.read(bArr, i3, iMin - i3);
                if (i4 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.g += i4;
                i3 += i4;
            }
            i2 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void checkLastTagWas(int i2) throws InvalidProtocolBufferException {
        if (this.f != i2) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    public final void d() {
        int i2 = this.c + this.d;
        this.c = i2;
        int i3 = this.g + i2;
        int i4 = this.f1108h;
        if (i3 <= i4) {
            this.d = 0;
            return;
        }
        int i5 = i3 - i4;
        this.d = i5;
        this.c = i2 - i5;
    }

    public final void e(int i2) throws InvalidProtocolBufferException {
        if (f(i2)) {
            return;
        }
        if (i2 <= (this.sizeLimit - this.g) - this.e) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.sizeLimitExceeded();
    }

    public final boolean f(int i2) throws IOException {
        InputStream inputStream = this.a;
        int i3 = this.e;
        int i4 = i3 + i2;
        int i5 = this.c;
        if (i4 <= i5) {
            j2b.h(ij6.k(i2, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i6 = this.sizeLimit;
        int i7 = this.g;
        if (i2 <= (i6 - i7) - i3 && i7 + i3 + i2 <= this.f1108h) {
            byte[] bArr = this.b;
            if (i3 > 0) {
                if (i5 > i3) {
                    System.arraycopy(bArr, i3, bArr, 0, i5 - i3);
                }
                this.g += i3;
                this.c -= i3;
                this.e = 0;
            }
            int i8 = this.c;
            try {
                int i9 = inputStream.read(bArr, i8, Math.min(bArr.length - i8, (this.sizeLimit - this.g) - i8));
                if (i9 == 0 || i9 < -1 || i9 > bArr.length) {
                    zg0.i(i9, inputStream.getClass());
                    return false;
                }
                if (i9 > 0) {
                    this.c += i9;
                    d();
                    if (this.c >= i2) {
                        return true;
                    }
                    return f(i2);
                }
            } catch (InvalidProtocolBufferException e) {
                e.setThrownFromInputStream();
                throw e;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int getBytesUntilLimit() {
        int i2 = this.f1108h;
        if (i2 == Integer.MAX_VALUE) {
            return -1;
        }
        return i2 - (this.g + this.e);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int getLastTag() {
        return this.f;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int getTotalBytesRead() {
        return this.g + this.e;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final boolean isAtEnd() {
        return this.e == this.c && !f(1);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void popLimit(int i2) {
        this.f1108h = i2;
        d();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int pushLimit(int i2) throws InvalidProtocolBufferException {
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i3 = this.g + this.e + i2;
        int i4 = this.f1108h;
        if (i3 > i4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f1108h = i3;
        d();
        return i4;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final boolean readBool() {
        return readRawVarint64() != 0;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final byte[] readByteArray() throws InvalidProtocolBufferException {
        int rawVarint32 = readRawVarint32();
        int i2 = this.c;
        int i3 = this.e;
        if (rawVarint32 > i2 - i3 || rawVarint32 <= 0) {
            if (rawVarint32 >= 0) {
                return a(rawVarint32, false);
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(this.b, i3, i3 + rawVarint32);
        this.e += rawVarint32;
        return bArrCopyOfRange;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final ByteBuffer readByteBuffer() throws InvalidProtocolBufferException {
        int rawVarint32 = readRawVarint32();
        int i2 = this.c;
        int i3 = this.e;
        if (rawVarint32 <= i2 - i3 && rawVarint32 > 0) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(Arrays.copyOfRange(this.b, i3, i3 + rawVarint32));
            this.e += rawVarint32;
            return byteBufferWrap;
        }
        if (rawVarint32 == 0) {
            return Internal.EMPTY_BYTE_BUFFER;
        }
        if (rawVarint32 >= 0) {
            return ByteBuffer.wrap(a(rawVarint32, true));
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final ByteString readBytes() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i2 = this.c;
        int i3 = this.e;
        int i4 = i2 - i3;
        byte[] bArr = this.b;
        if (rawVarint32 <= i4 && rawVarint32 > 0) {
            ByteString byteStringCopyFrom = ByteString.copyFrom(bArr, i3, rawVarint32);
            this.e += rawVarint32;
            return byteStringCopyFrom;
        }
        if (rawVarint32 == 0) {
            return ByteString.EMPTY;
        }
        if (rawVarint32 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        byte[] bArrB = b(rawVarint32);
        if (bArrB != null) {
            return ByteString.copyFrom(bArrB);
        }
        int i5 = this.e;
        int i6 = this.c;
        int length = i6 - i5;
        this.g += i6;
        this.e = 0;
        this.c = 0;
        ArrayList arrayListC = c(rawVarint32 - length);
        byte[] bArr2 = new byte[rawVarint32];
        System.arraycopy(bArr, i5, bArr2, 0, length);
        int size = arrayListC.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListC.get(i7);
            i7++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        return ByteString.wrap(bArr2);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final double readDouble() {
        return Double.longBitsToDouble(readRawLittleEndian64());
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readEnum() {
        return readRawVarint32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readFixed32() {
        return readRawLittleEndian32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readFixed64() {
        return readRawLittleEndian64();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final float readFloat() {
        return Float.intBitsToFloat(readRawLittleEndian32());
    }

    @Override // com.google.protobuf.CodedInputStream
    public final MessageLite readGroup(int i2, Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        checkRecursionLimit();
        this.recursionDepth++;
        MessageLite messageLite = (MessageLite) parser.parsePartialFrom(this, extensionRegistryLite);
        checkLastTagWas(WireFormat.makeTag(i2, 4));
        this.recursionDepth--;
        return messageLite;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readInt32() {
        return readRawVarint32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readInt64() {
        return readRawVarint64();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final MessageLite readMessage(Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int rawVarint32 = readRawVarint32();
        checkRecursionLimit();
        int iPushLimit = pushLimit(rawVarint32);
        this.recursionDepth++;
        MessageLite messageLite = (MessageLite) parser.parsePartialFrom(this, extensionRegistryLite);
        checkLastTagWas(0);
        this.recursionDepth--;
        if (getBytesUntilLimit() != 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        popLimit(iPushLimit);
        return messageLite;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final byte readRawByte() throws InvalidProtocolBufferException {
        if (this.e == this.c) {
            e(1);
        }
        int i2 = this.e;
        this.e = i2 + 1;
        return this.b[i2];
    }

    @Override // com.google.protobuf.CodedInputStream
    public final byte[] readRawBytes(int i2) {
        int i3 = this.e;
        if (i2 > this.c - i3 || i2 <= 0) {
            return a(i2, false);
        }
        int i4 = i2 + i3;
        this.e = i4;
        return Arrays.copyOfRange(this.b, i3, i4);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readRawLittleEndian32() throws InvalidProtocolBufferException {
        int i2 = this.e;
        if (this.c - i2 < 4) {
            e(4);
            i2 = this.e;
        }
        this.e = i2 + 4;
        byte[] bArr = this.b;
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readRawLittleEndian64() throws InvalidProtocolBufferException {
        int i2 = this.e;
        if (this.c - i2 < 8) {
            e(8);
            i2 = this.e;
        }
        this.e = i2 + 8;
        byte[] bArr = this.b;
        return ((((long) bArr[i2 + 1]) & 255) << 8) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readRawVarint32() {
        int i2;
        int i3 = this.e;
        int i4 = this.c;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.b;
            byte b = bArr[i3];
            if (b >= 0) {
                this.e = i5;
                return b;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b;
                if (i7 < 0) {
                    i2 = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << 14) ^ i7;
                    if (i9 >= 0) {
                        i2 = i9 ^ 16256;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << 21);
                        if (i11 < 0) {
                            i2 = (-2080896) ^ i11;
                        } else {
                            i8 = i3 + 5;
                            byte b2 = bArr[i10];
                            int i12 = (i11 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i10 = i3 + 6;
                                if (bArr[i8] < 0) {
                                    i8 = i3 + 7;
                                    if (bArr[i10] < 0) {
                                        i10 = i3 + 8;
                                        if (bArr[i8] < 0) {
                                            i8 = i3 + 9;
                                            if (bArr[i10] < 0) {
                                                int i13 = i3 + 10;
                                                if (bArr[i8] >= 0) {
                                                    i6 = i13;
                                                    i2 = i12;
                                                }
                                            }
                                        }
                                    }
                                }
                                i2 = i12;
                            }
                            i2 = i12;
                        }
                        i6 = i10;
                    }
                    i6 = i8;
                }
                this.e = i6;
                return i2;
            }
        }
        return (int) readRawVarint64SlowPath();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readRawVarint64() {
        long j;
        long j2;
        long j3;
        long j4;
        int i2 = this.e;
        int i3 = this.c;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.b;
            byte b = bArr[i2];
            if (b >= 0) {
                this.e = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    j = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        j = i8 ^ 16256;
                        i5 = i7;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            j4 = (-2080896) ^ i10;
                        } else {
                            long j5 = i10;
                            i5 = i2 + 5;
                            long j6 = j5 ^ (((long) bArr[i9]) << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i9 = i2 + 6;
                                long j7 = j6 ^ (((long) bArr[i5]) << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i5 = i2 + 7;
                                    j6 = j7 ^ (((long) bArr[i9]) << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i9 = i2 + 8;
                                        j7 = j6 ^ (((long) bArr[i5]) << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i5 = i2 + 9;
                                            long j8 = (j7 ^ (((long) bArr[i9]) << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i11 = i2 + 10;
                                                if (bArr[i5] >= 0) {
                                                    i5 = i11;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i5 = i9;
                        j = j4;
                    }
                }
                this.e = i5;
                return j;
            }
        }
        return readRawVarint64SlowPath();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readRawVarint64SlowPath() throws InvalidProtocolBufferException {
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            byte rawByte = readRawByte();
            j |= ((long) (rawByte & 127)) << i2;
            if ((rawByte & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readSFixed32() {
        return readRawLittleEndian32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readSFixed64() {
        return readRawLittleEndian64();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readSInt32() {
        return CodedInputStream.decodeZigZag32(readRawVarint32());
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readSInt64() {
        return CodedInputStream.decodeZigZag64(readRawVarint64());
    }

    @Override // com.google.protobuf.CodedInputStream
    public final String readString() throws InvalidProtocolBufferException {
        int rawVarint32 = readRawVarint32();
        byte[] bArr = this.b;
        if (rawVarint32 > 0) {
            int i2 = this.c;
            int i3 = this.e;
            if (rawVarint32 <= i2 - i3) {
                String str = new String(bArr, i3, rawVarint32, Internal.UTF_8);
                this.e += rawVarint32;
                return str;
            }
        }
        if (rawVarint32 == 0) {
            return "";
        }
        if (rawVarint32 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (rawVarint32 > this.c) {
            return new String(a(rawVarint32, false), Internal.UTF_8);
        }
        e(rawVarint32);
        String str2 = new String(bArr, this.e, rawVarint32, Internal.UTF_8);
        this.e += rawVarint32;
        return str2;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final String readStringRequireUtf8() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i2 = this.e;
        int i3 = this.c;
        int i4 = i3 - i2;
        byte[] bArrA = this.b;
        if (rawVarint32 <= i4 && rawVarint32 > 0) {
            this.e = i2 + rawVarint32;
        } else {
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            i2 = 0;
            if (rawVarint32 <= i3) {
                e(rawVarint32);
                this.e = rawVarint32;
            } else {
                bArrA = a(rawVarint32, false);
            }
        }
        return n2.a.h(i2, rawVarint32, bArrA);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readTag() throws InvalidProtocolBufferException {
        if (isAtEnd()) {
            this.f = 0;
            return 0;
        }
        int rawVarint32 = readRawVarint32();
        this.f = rawVarint32;
        if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
            return this.f;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readUInt32() {
        return readRawVarint32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readUInt64() {
        return readRawVarint64();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void readUnknownGroup(int i2, MessageLite.Builder builder) throws IOException {
        readGroup(i2, builder, ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void resetSizeCounter() {
        this.g = -this.e;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final boolean skipField(int i2) throws IOException {
        int tagWireType = WireFormat.getTagWireType(i2);
        int i3 = 0;
        if (tagWireType == 0) {
            if (this.c - this.e < 10) {
                while (i3 < 10) {
                    if (readRawByte() < 0) {
                        i3++;
                    }
                }
                throw InvalidProtocolBufferException.malformedVarint();
            }
            while (i3 < 10) {
                int i4 = this.e;
                this.e = i4 + 1;
                if (this.b[i4] < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
            return true;
        }
        if (tagWireType == 1) {
            skipRawBytes(8);
            return true;
        }
        if (tagWireType == 2) {
            skipRawBytes(readRawVarint32());
            return true;
        }
        if (tagWireType == 3) {
            skipMessage();
            checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(i2), 4));
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        skipRawBytes(4);
        return true;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void skipRawBytes(int i2) throws InvalidProtocolBufferException {
        int i3 = this.c;
        int i4 = this.e;
        if (i2 <= i3 - i4 && i2 >= 0) {
            this.e = i4 + i2;
            return;
        }
        InputStream inputStream = this.a;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i5 = this.g;
        int i6 = i5 + i4;
        int i7 = i6 + i2;
        int i8 = this.f1108h;
        if (i7 > i8) {
            skipRawBytes((i8 - i5) - i4);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.g = i6;
        int i9 = i3 - i4;
        this.c = 0;
        this.e = 0;
        while (i9 < i2) {
            long j = i2 - i9;
            try {
                try {
                    long jSkip = inputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i9 += (int) jSkip;
                    }
                } catch (InvalidProtocolBufferException e) {
                    e.setThrownFromInputStream();
                    throw e;
                }
            } catch (Throwable th) {
                this.g += i9;
                d();
                throw th;
            }
        }
        this.g += i9;
        d();
        if (i9 >= i2) {
            return;
        }
        int i10 = this.c;
        int i11 = i10 - this.e;
        this.e = i10;
        e(1);
        while (true) {
            int i12 = i2 - i11;
            int i13 = this.c;
            if (i12 <= i13) {
                this.e = i12;
                return;
            } else {
                i11 += i13;
                this.e = i13;
                e(1);
            }
        }
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void enableAliasing(boolean z) {
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void readGroup(int i2, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        checkRecursionLimit();
        this.recursionDepth++;
        builder.mergeFrom(this, extensionRegistryLite);
        checkLastTagWas(WireFormat.makeTag(i2, 4));
        this.recursionDepth--;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int rawVarint32 = readRawVarint32();
        checkRecursionLimit();
        int iPushLimit = pushLimit(rawVarint32);
        this.recursionDepth++;
        builder.mergeFrom(this, extensionRegistryLite);
        checkLastTagWas(0);
        this.recursionDepth--;
        if (getBytesUntilLimit() == 0) {
            popLimit(iPushLimit);
            return;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final boolean skipField(int i2, CodedOutputStream codedOutputStream) throws IOException {
        int tagWireType = WireFormat.getTagWireType(i2);
        if (tagWireType == 0) {
            long rawVarint64 = readRawVarint64();
            codedOutputStream.writeUInt32NoTag(i2);
            codedOutputStream.writeUInt64NoTag(rawVarint64);
            return true;
        }
        if (tagWireType == 1) {
            long rawLittleEndian64 = readRawLittleEndian64();
            codedOutputStream.writeUInt32NoTag(i2);
            codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
            return true;
        }
        if (tagWireType == 2) {
            ByteString bytes = readBytes();
            codedOutputStream.writeUInt32NoTag(i2);
            codedOutputStream.writeBytesNoTag(bytes);
            return true;
        }
        if (tagWireType == 3) {
            codedOutputStream.writeUInt32NoTag(i2);
            skipMessage(codedOutputStream);
            int iMakeTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(i2), 4);
            checkLastTagWas(iMakeTag);
            codedOutputStream.writeUInt32NoTag(iMakeTag);
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType == 5) {
            int rawLittleEndian32 = readRawLittleEndian32();
            codedOutputStream.writeUInt32NoTag(i2);
            codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
            return true;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }
}
