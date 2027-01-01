package com.squareup.wire;

import com.facebook.g0;
import defpackage.dv9;
import defpackage.ho3;
import defpackage.j2b;
import defpackage.l57;
import defpackage.lt0;
import defpackage.zg0;
import java.io.IOException;
import java.net.ProtocolException;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ProtoReader {
    private static final int FIELD_ENCODING_MASK = 7;
    private static final int RECURSION_LIMIT = 65;
    private static final int STATE_END_GROUP = 4;
    private static final int STATE_FIXED32 = 5;
    private static final int STATE_FIXED64 = 1;
    private static final int STATE_LENGTH_DELIMITED = 2;
    private static final int STATE_PACKED_TAG = 7;
    private static final int STATE_START_GROUP = 3;
    private static final int STATE_TAG = 6;
    private static final int STATE_VARINT = 0;
    static final int TAG_FIELD_ENCODING_BITS = 3;
    private FieldEncoding nextFieldEncoding;
    private int recursionDepth;
    private final lt0 source;
    private long pos = 0;
    private long limit = Long.MAX_VALUE;
    private int state = 2;
    private int tag = -1;
    private long pushedLimit = -1;

    public ProtoReader(lt0 lt0Var) {
        this.source = lt0Var;
    }

    private void afterPackableScalar(int i2) throws IOException {
        if (this.state == i2) {
            this.state = 6;
            return;
        }
        long j = this.pos;
        long j2 = this.limit;
        if (j > j2) {
            l57.m(this.limit, this.pos, " but was ", "Expected to end at ");
        } else {
            if (j != j2) {
                this.state = 7;
                return;
            }
            this.limit = this.pushedLimit;
            this.pushedLimit = -1L;
            this.state = 6;
        }
    }

    private long beforeLengthDelimitedScalar() throws IOException {
        if (this.state != 2) {
            throw new ProtocolException("Expected LENGTH_DELIMITED but was " + this.state);
        }
        long j = this.limit - this.pos;
        this.source.require(j);
        this.state = 6;
        this.pos = this.limit;
        this.limit = this.pushedLimit;
        this.pushedLimit = -1L;
        return j;
    }

    private int internalReadVarint32() throws IOException {
        this.source.require(1L);
        this.pos++;
        byte b = this.source.readByte();
        if (b >= 0) {
            return b;
        }
        int i2 = b & 127;
        this.source.require(1L);
        this.pos++;
        byte b2 = this.source.readByte();
        if (b2 >= 0) {
            return (b2 << 7) | i2;
        }
        int i3 = i2 | ((b2 & 127) << 7);
        this.source.require(1L);
        this.pos++;
        byte b3 = this.source.readByte();
        if (b3 >= 0) {
            return (b3 << 14) | i3;
        }
        int i4 = i3 | ((b3 & 127) << 14);
        this.source.require(1L);
        this.pos++;
        byte b4 = this.source.readByte();
        if (b4 >= 0) {
            return (b4 << 21) | i4;
        }
        int i5 = i4 | ((b4 & 127) << 21);
        this.source.require(1L);
        this.pos++;
        byte b5 = this.source.readByte();
        int i6 = i5 | (b5 << 28);
        if (b5 < 0) {
            for (int i7 = 0; i7 < 5; i7++) {
                this.source.require(1L);
                this.pos++;
                if (this.source.readByte() < 0) {
                }
            }
            l57.v("Malformed VARINT");
            return 0;
        }
        return i6;
    }

    private void skipGroup(int i2) throws IOException {
        while (this.pos < this.limit && !this.source.exhausted()) {
            int iInternalReadVarint32 = internalReadVarint32();
            if (iInternalReadVarint32 == 0) {
                l57.v("Unexpected tag 0");
                return;
            }
            int i3 = iInternalReadVarint32 >> 3;
            int i4 = iInternalReadVarint32 & 7;
            if (i4 == 0) {
                this.state = 0;
                readVarint64();
            } else if (i4 == 1) {
                this.state = 1;
                readFixed64();
            } else if (i4 == 2) {
                long jInternalReadVarint32 = internalReadVarint32();
                this.pos += jInternalReadVarint32;
                this.source.skip(jInternalReadVarint32);
            } else if (i4 == 3) {
                skipGroup(i3);
            } else if (i4 == 4) {
                if (i3 == i2) {
                    return;
                }
                l57.v("Unexpected end group");
                return;
            } else {
                if (i4 != 5) {
                    throw new ProtocolException(dv9.h("Unexpected field encoding: ", i4));
                }
                this.state = 5;
                readFixed32();
            }
        }
        zg0.g();
    }

    public long beginMessage() throws IOException {
        if (this.state != 2) {
            j2b.h("Unexpected call to beginMessage()");
            return 0L;
        }
        int i2 = this.recursionDepth + 1;
        this.recursionDepth = i2;
        if (i2 > 65) {
            ho3.h("Wire recursion limit exceeded");
            return 0L;
        }
        long j = this.pushedLimit;
        this.pushedLimit = -1L;
        this.state = 6;
        return j;
    }

    public void endMessage(long j) throws IOException {
        if (this.state != 6) {
            j2b.h("Unexpected call to endMessage()");
            return;
        }
        int i2 = this.recursionDepth - 1;
        this.recursionDepth = i2;
        if (i2 < 0 || this.pushedLimit != -1) {
            j2b.h("No corresponding call to beginMessage()");
        } else if (this.pos == this.limit || i2 == 0) {
            this.limit = j;
        } else {
            l57.m(this.limit, this.pos, " but was ", "Expected to end at ");
        }
    }

    public int nextTag() throws IOException {
        int i2 = this.state;
        if (i2 == 7) {
            this.state = 2;
            return this.tag;
        }
        if (i2 != 6) {
            j2b.h("Unexpected call to nextTag()");
            return 0;
        }
        while (this.pos < this.limit && !this.source.exhausted()) {
            int iInternalReadVarint32 = internalReadVarint32();
            if (iInternalReadVarint32 == 0) {
                l57.v("Unexpected tag 0");
                return 0;
            }
            int i3 = iInternalReadVarint32 >> 3;
            this.tag = i3;
            int i4 = iInternalReadVarint32 & 7;
            if (i4 == 0) {
                this.nextFieldEncoding = FieldEncoding.VARINT;
                this.state = 0;
                return i3;
            }
            if (i4 == 1) {
                this.nextFieldEncoding = FieldEncoding.FIXED64;
                this.state = 1;
                return i3;
            }
            if (i4 == 2) {
                this.nextFieldEncoding = FieldEncoding.LENGTH_DELIMITED;
                this.state = 2;
                int iInternalReadVarint33 = internalReadVarint32();
                if (iInternalReadVarint33 < 0) {
                    throw new ProtocolException(dv9.h("Negative length: ", iInternalReadVarint33));
                }
                if (this.pushedLimit != -1) {
                    g0.e();
                    return 0;
                }
                long j = this.limit;
                this.pushedLimit = j;
                long j2 = this.pos + ((long) iInternalReadVarint33);
                this.limit = j2;
                if (j2 <= j) {
                    return this.tag;
                }
                zg0.g();
                return 0;
            }
            if (i4 != 3) {
                if (i4 == 4) {
                    l57.v("Unexpected end group");
                    return 0;
                }
                if (i4 != 5) {
                    throw new ProtocolException(dv9.h("Unexpected field encoding: ", i4));
                }
                this.nextFieldEncoding = FieldEncoding.FIXED32;
                this.state = 5;
                return i3;
            }
            skipGroup(i3);
        }
        return -1;
    }

    public FieldEncoding peekFieldEncoding() {
        return this.nextFieldEncoding;
    }

    public ByteString readBytes() throws IOException {
        long jBeforeLengthDelimitedScalar = beforeLengthDelimitedScalar();
        this.source.require(jBeforeLengthDelimitedScalar);
        return this.source.readByteString(jBeforeLengthDelimitedScalar);
    }

    public int readFixed32() throws IOException {
        int i2 = this.state;
        if (i2 != 5 && i2 != 2) {
            throw new ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.state);
        }
        this.source.require(4L);
        this.pos += 4;
        int intLe = this.source.readIntLe();
        afterPackableScalar(5);
        return intLe;
    }

    public long readFixed64() throws IOException {
        int i2 = this.state;
        if (i2 != 1 && i2 != 2) {
            throw new ProtocolException("Expected FIXED64 or LENGTH_DELIMITED but was " + this.state);
        }
        this.source.require(8L);
        this.pos += 8;
        long longLe = this.source.readLongLe();
        afterPackableScalar(1);
        return longLe;
    }

    public String readString() throws IOException {
        long jBeforeLengthDelimitedScalar = beforeLengthDelimitedScalar();
        this.source.require(jBeforeLengthDelimitedScalar);
        return this.source.readUtf8(jBeforeLengthDelimitedScalar);
    }

    public int readVarint32() throws IOException {
        int i2 = this.state;
        if (i2 == 0 || i2 == 2) {
            int iInternalReadVarint32 = internalReadVarint32();
            afterPackableScalar(0);
            return iInternalReadVarint32;
        }
        throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.state);
    }

    public long readVarint64() throws IOException {
        int i2 = this.state;
        if (i2 != 0 && i2 != 2) {
            throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.state);
        }
        long j = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            this.source.require(1L);
            this.pos++;
            byte b = this.source.readByte();
            j |= ((long) (b & 127)) << i3;
            if ((b & 128) == 0) {
                afterPackableScalar(0);
                return j;
            }
        }
        l57.v("WireInput encountered a malformed varint");
        return 0L;
    }

    public void skip() throws IOException {
        int i2 = this.state;
        if (i2 == 0) {
            readVarint64();
            return;
        }
        if (i2 == 1) {
            readFixed64();
            return;
        }
        if (i2 == 2) {
            this.source.skip(beforeLengthDelimitedScalar());
        } else if (i2 == 5) {
            readFixed32();
        } else {
            j2b.h("Unexpected call to skip()");
        }
    }
}
