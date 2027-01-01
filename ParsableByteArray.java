package com.mbridge.msdk.playercommon.exoplayer2.util;

import com.applovin.shadow.okio.Utf8;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.y02;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ParsableByteArray {
    public byte[] data;
    private int limit;
    private int position;

    public ParsableByteArray(int i2) {
        this.data = new byte[i2];
        this.limit = i2;
    }

    public int bytesLeft() {
        return this.limit - this.position;
    }

    public int capacity() {
        byte[] bArr = this.data;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public int getPosition() {
        return this.position;
    }

    public int limit() {
        return this.limit;
    }

    public char peekChar() {
        byte[] bArr = this.data;
        int i2 = this.position;
        return (char) ((bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8));
    }

    public int peekUnsignedByte() {
        return this.data[this.position] & 255;
    }

    public void readBytes(byte[] bArr, int i2, int i3) {
        System.arraycopy(this.data, this.position, bArr, i2, i3);
        this.position += i3;
    }

    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public int readInt() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2] & 255) << 24);
        int i4 = i2 + 3;
        int i5 = i3 | ((bArr[i2 + 2] & 255) << 8);
        this.position = i2 + 4;
        return (bArr[i4] & 255) | i5;
    }

    public int readInt24() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 2;
        int i4 = ((bArr[i2 + 1] & 255) << 8) | (((bArr[i2] & 255) << 24) >> 8);
        this.position = i2 + 3;
        return (bArr[i3] & 255) | i4;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    public String readLine() {
        int i2;
        if (bytesLeft() == 0) {
            return null;
        }
        int i3 = this.position;
        while (i3 < this.limit && !Util.isLinebreak(this.data[i3])) {
            i3++;
        }
        int i4 = this.position;
        if (i3 - i4 >= 3) {
            byte[] bArr = this.data;
            if (bArr[i4] == -17 && bArr[i4 + 1] == -69 && bArr[i4 + 2] == -65) {
                this.position = i4 + 3;
            }
        }
        byte[] bArr2 = this.data;
        int i5 = this.position;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(bArr2, i5, i3 - i5);
        this.position = i3;
        int i6 = this.limit;
        if (i3 != i6) {
            byte[] bArr3 = this.data;
            if (bArr3[i3] == 13) {
                int i7 = i3 + 1;
                this.position = i7;
                if (i7 != i6) {
                    i2 = this.position;
                    if (bArr3[i2] == 10) {
                        this.position = i2 + 1;
                    }
                }
            } else {
                i2 = this.position;
                if (bArr3[i2] == 10) {
                    this.position = i2 + 1;
                }
            }
        }
        return strFromUtf8Bytes;
    }

    public int readLittleEndianInt() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = ((bArr[i2 + 1] & 255) << 8) | (bArr[i2] & 255);
        int i4 = i2 + 3;
        int i5 = i3 | ((bArr[i2 + 2] & 255) << 16);
        this.position = i2 + 4;
        return ((bArr[i4] & 255) << 24) | i5;
    }

    public int readLittleEndianInt24() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 2;
        int i4 = ((bArr[i2 + 1] & 255) << 8) | (bArr[i2] & 255);
        this.position = i2 + 3;
        return ((bArr[i3] & 255) << 16) | i4;
    }

    public long readLittleEndianLong() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 7;
        long j = (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
        this.position = i2 + 8;
        return ((((long) bArr[i3]) & 255) << 56) | j;
    }

    public short readLittleEndianShort() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        this.position = i2 + 2;
        return (short) (((bArr[i3] & 255) << 8) | i4);
    }

    public long readLittleEndianUnsignedInt() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 3;
        long j = (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16);
        this.position = i2 + 4;
        return ((((long) bArr[i3]) & 255) << 24) | j;
    }

    public int readLittleEndianUnsignedInt24() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 2;
        int i4 = ((bArr[i2 + 1] & 255) << 8) | (bArr[i2] & 255);
        this.position = i2 + 3;
        return ((bArr[i3] & 255) << 16) | i4;
    }

    public int readLittleEndianUnsignedIntToInt() {
        int littleEndianInt = readLittleEndianInt();
        if (littleEndianInt >= 0) {
            return littleEndianInt;
        }
        j2b.h(dv9.h("Top bit not zero: ", littleEndianInt));
        return 0;
    }

    public int readLittleEndianUnsignedShort() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        this.position = i2 + 2;
        return ((bArr[i3] & 255) << 8) | i4;
    }

    public long readLong() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 7;
        long j = ((((long) bArr[i2]) & 255) << 56) | ((((long) bArr[i2 + 1]) & 255) << 48) | ((((long) bArr[i2 + 2]) & 255) << 40) | ((((long) bArr[i2 + 3]) & 255) << 32) | ((((long) bArr[i2 + 4]) & 255) << 24) | ((((long) bArr[i2 + 5]) & 255) << 16) | ((((long) bArr[i2 + 6]) & 255) << 8);
        this.position = i2 + 8;
        return (((long) bArr[i3]) & 255) | j;
    }

    public String readNullTerminatedString() {
        if (bytesLeft() == 0) {
            return null;
        }
        int i2 = this.position;
        while (i2 < this.limit && this.data[i2] != 0) {
            i2++;
        }
        byte[] bArr = this.data;
        int i3 = this.position;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(bArr, i3, i2 - i3);
        this.position = i2;
        if (i2 < this.limit) {
            this.position = i2 + 1;
        }
        return strFromUtf8Bytes;
    }

    public short readShort() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        int i4 = (bArr[i2] & 255) << 8;
        this.position = i2 + 2;
        return (short) ((bArr[i3] & 255) | i4);
    }

    public String readString(int i2, Charset charset) {
        String str = new String(this.data, this.position, i2, charset);
        this.position += i2;
        return str;
    }

    public int readSynchSafeInt() {
        return readUnsignedByte() | (readUnsignedByte() << 21) | (readUnsignedByte() << 14) | (readUnsignedByte() << 7);
    }

    public int readUnsignedByte() {
        byte[] bArr = this.data;
        int i2 = this.position;
        this.position = i2 + 1;
        return bArr[i2] & 255;
    }

    public int readUnsignedFixedPoint1616() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = (bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8);
        this.position = i2 + 4;
        return i3;
    }

    public long readUnsignedInt() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 3;
        long j = ((((long) bArr[i2]) & 255) << 24) | ((((long) bArr[i2 + 1]) & 255) << 16) | ((((long) bArr[i2 + 2]) & 255) << 8);
        this.position = i2 + 4;
        return (((long) bArr[i3]) & 255) | j;
    }

    public int readUnsignedInt24() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 2;
        int i4 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16);
        this.position = i2 + 3;
        return (bArr[i3] & 255) | i4;
    }

    public int readUnsignedIntToInt() {
        int i2 = readInt();
        if (i2 >= 0) {
            return i2;
        }
        j2b.h(dv9.h("Top bit not zero: ", i2));
        return 0;
    }

    public long readUnsignedLongToLong() {
        long j = readLong();
        if (j >= 0) {
            return j;
        }
        j2b.h(y02.i(j, "Top bit not zero: "));
        return 0L;
    }

    public int readUnsignedShort() {
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        int i4 = (bArr[i2] & 255) << 8;
        this.position = i2 + 2;
        return (bArr[i3] & 255) | i4;
    }

    public long readUtf8EncodedLong() {
        int i2;
        int i3;
        long j = this.data[this.position];
        int i4 = 7;
        while (true) {
            if (i4 >= 0) {
                int i5 = 1 << i4;
                if ((((long) i5) & j) == 0) {
                    if (i4 < 6) {
                        j &= (long) (i5 - 1);
                        i3 = 7 - i4;
                        break;
                    }
                    if (i4 == 7) {
                        i3 = 1;
                        break;
                    }
                } else {
                    i4--;
                }
            }
            i3 = 0;
            break;
        }
        if (i3 == 0) {
            throw new NumberFormatException(y02.i(j, "Invalid UTF-8 sequence first byte: "));
        }
        for (i2 = 1; i2 < i3; i2++) {
            byte b = this.data[this.position + i2];
            if ((b & 192) != 128) {
                throw new NumberFormatException(y02.i(j, "Invalid UTF-8 sequence continuation byte: "));
            }
            j = (j << 6) | ((long) (b & Utf8.REPLACEMENT_BYTE));
        }
        this.position += i3;
        return j;
    }

    public void reset(int i2) {
        reset(capacity() < i2 ? new byte[i2] : this.data, i2);
    }

    public void setLimit(int i2) {
        Assertions.checkArgument(i2 >= 0 && i2 <= this.data.length);
        this.limit = i2;
    }

    public void setPosition(int i2) {
        Assertions.checkArgument(i2 >= 0 && i2 <= this.limit);
        this.position = i2;
    }

    public void skipBytes(int i2) {
        setPosition(this.position + i2);
    }

    public ParsableByteArray() {
    }

    public ParsableByteArray(byte[] bArr) {
        this.data = bArr;
        this.limit = bArr.length;
    }

    public void readBytes(ParsableBitArray parsableBitArray, int i2) {
        readBytes(parsableBitArray.data, 0, i2);
        parsableBitArray.setPosition(0);
    }

    public ParsableByteArray(byte[] bArr, int i2) {
        this.data = bArr;
        this.limit = i2;
    }

    public void readBytes(ByteBuffer byteBuffer, int i2) {
        byteBuffer.put(this.data, this.position, i2);
        this.position += i2;
    }

    public String readString(int i2) {
        return readString(i2, Charset.forName(C.UTF8_NAME));
    }

    public void reset(byte[] bArr, int i2) {
        this.data = bArr;
        this.limit = i2;
        this.position = 0;
    }

    public void reset() {
        this.position = 0;
        this.limit = 0;
    }

    public String readNullTerminatedString(int i2) {
        if (i2 == 0) {
            return "";
        }
        int i3 = this.position;
        int i4 = (i3 + i2) - 1;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(this.data, i3, (i4 >= this.limit || this.data[i4] != 0) ? i2 : i2 - 1);
        this.position += i2;
        return strFromUtf8Bytes;
    }
}
