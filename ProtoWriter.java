package com.squareup.wire;

import defpackage.kt0;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ProtoWriter {
    private final kt0 sink;

    public ProtoWriter(kt0 kt0Var) {
        this.sink = kt0Var;
    }

    public static int decodeZigZag32(int i2) {
        return (-(i2 & 1)) ^ (i2 >>> 1);
    }

    public static long decodeZigZag64(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static int encodeZigZag32(int i2) {
        return (i2 >> 31) ^ (i2 << 1);
    }

    public static long encodeZigZag64(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int int32Size(int i2) {
        if (i2 >= 0) {
            return varint32Size(i2);
        }
        return 10;
    }

    private static int makeTag(int i2, FieldEncoding fieldEncoding) {
        return (i2 << 3) | fieldEncoding.value;
    }

    public static int tagSize(int i2) {
        return varint32Size(makeTag(i2, FieldEncoding.VARINT));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    public static int utf8Length(String str) {
        int i2;
        int length = str.length();
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < 128) {
                i4++;
            } else if (cCharAt < 2048) {
                i4 += 2;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                i4 += 3;
            } else if (cCharAt > 56319 || (i2 = i3 + 1) >= length || str.charAt(i2) < 56320 || str.charAt(i2) > 57343) {
                i4++;
            } else {
                i4 += 4;
                i3 = i2;
            }
            i3++;
        }
        return i4;
    }

    public static int varint32Size(int i2) {
        if ((i2 & (-128)) == 0) {
            return 1;
        }
        if ((i2 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i2) == 0) {
            return 3;
        }
        return (i2 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int varint64Size(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public void writeBytes(ByteString byteString) throws IOException {
        this.sink.J(byteString);
    }

    public void writeFixed32(int i2) throws IOException {
        this.sink.writeIntLe(i2);
    }

    public void writeFixed64(long j) throws IOException {
        this.sink.writeLongLe(j);
    }

    public void writeSignedVarint32(int i2) throws IOException {
        if (i2 >= 0) {
            writeVarint32(i2);
        } else {
            writeVarint64(i2);
        }
    }

    public void writeString(String str) throws IOException {
        this.sink.writeUtf8(str);
    }

    public void writeTag(int i2, FieldEncoding fieldEncoding) throws IOException {
        writeVarint32(makeTag(i2, fieldEncoding));
    }

    public void writeVarint32(int i2) throws IOException {
        while (true) {
            int i3 = i2 & (-128);
            kt0 kt0Var = this.sink;
            if (i3 == 0) {
                kt0Var.writeByte(i2);
                return;
            } else {
                kt0Var.writeByte((i2 & 127) | 128);
                i2 >>>= 7;
            }
        }
    }

    public void writeVarint64(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            kt0 kt0Var = this.sink;
            if (j2 == 0) {
                kt0Var.writeByte((int) j);
                return;
            } else {
                kt0Var.writeByte((((int) j) & 127) | 128);
                j >>>= 7;
            }
        }
    }
}
