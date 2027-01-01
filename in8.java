package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class in8 implements lt0 {
    public final fq9 a;
    public final bt0 b;
    public boolean c;

    public in8(fq9 fq9Var) {
        fq9Var.getClass();
        this.a = fq9Var;
        this.b = new bt0();
    }

    @Override // defpackage.lt0
    public final void W(bt0 bt0Var, long j) throws EOFException {
        bt0 bt0Var2 = this.b;
        bt0Var.getClass();
        try {
            require(j);
            bt0Var2.W(bt0Var, j);
        } catch (EOFException e) {
            bt0Var.j(bt0Var2);
            throw e;
        }
    }

    public final long a(ByteString byteString) {
        byteString.getClass();
        long jMax = 0;
        if (this.c) {
            j2b.h("closed");
            return 0L;
        }
        while (true) {
            bt0 bt0Var = this.b;
            long jS = bt0Var.s(jMax, byteString);
            if (jS != -1) {
                return jS;
            }
            long j = bt0Var.b;
            if (this.a.read(bt0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.close();
        this.b.k();
    }

    @Override // defpackage.lt0
    public final boolean exhausted() {
        if (this.c) {
            j2b.h("closed");
            return false;
        }
        bt0 bt0Var = this.b;
        return bt0Var.exhausted() && this.a.read(bt0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // defpackage.lt0, defpackage.kt0
    public final bt0 getBuffer() {
        return this.b;
    }

    public final long indexOf(byte b, long j, long j2) {
        if (this.c) {
            j2b.h("closed");
            return 0L;
        }
        if (0 > j2) {
            gha.i(y02.i(j2, "fromIndex=0 toIndex="));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            bt0 bt0Var = this.b;
            byte b2 = b;
            long j3 = j2;
            long jIndexOf = bt0Var.indexOf(b2, jMax, j3);
            if (jIndexOf != -1) {
                return jIndexOf;
            }
            long j4 = bt0Var.b;
            if (j4 >= j3 || this.a.read(bt0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // defpackage.lt0
    public final InputStream inputStream() {
        return new ys0(this, 1);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    @Override // defpackage.lt0
    public final int j0(jh7 jh7Var) throws EOFException {
        bt0 bt0Var;
        jh7Var.getClass();
        if (this.c) {
            j2b.h("closed");
            return 0;
        }
        do {
            bt0Var = this.b;
            int iD = b.d(bt0Var, jh7Var, true);
            if (iD != -2) {
                if (iD == -1) {
                    break;
                }
                bt0Var.skip(jh7Var.a[iD].size());
                return iD;
            }
        } while (this.a.read(bt0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return -1;
    }

    @Override // defpackage.lt0
    public final in8 peek() {
        return new in8(new sn7(this));
    }

    @Override // defpackage.lt0
    public final long q0(im9 im9Var) {
        bt0 bt0Var;
        long j = 0;
        while (true) {
            fq9 fq9Var = this.a;
            bt0Var = this.b;
            if (fq9Var.read(bt0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            long jN = bt0Var.n();
            if (jN > 0) {
                j += jN;
                im9Var.write(bt0Var, jN);
            }
        }
        long j2 = bt0Var.b;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        im9Var.write(bt0Var, j2);
        return j3;
    }

    @Override // defpackage.fq9
    public final long read(bt0 bt0Var, long j) {
        bt0Var.getClass();
        if (j < 0) {
            gha.i(y02.i(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.c) {
            j2b.h("closed");
            return 0L;
        }
        bt0 bt0Var2 = this.b;
        if (bt0Var2.b == 0 && this.a.read(bt0Var2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return bt0Var2.read(bt0Var, Math.min(j, bt0Var2.b));
    }

    @Override // defpackage.lt0
    public final byte readByte() throws EOFException {
        require(1L);
        return this.b.readByte();
    }

    @Override // defpackage.lt0
    public final byte[] readByteArray() {
        fq9 fq9Var = this.a;
        bt0 bt0Var = this.b;
        bt0Var.j(fq9Var);
        return bt0Var.readByteArray(bt0Var.b);
    }

    @Override // defpackage.lt0
    public final ByteString readByteString() {
        fq9 fq9Var = this.a;
        bt0 bt0Var = this.b;
        bt0Var.j(fq9Var);
        return bt0Var.readByteString(bt0Var.b);
    }

    @Override // defpackage.lt0
    public final void readFully(byte[] bArr) throws EOFException {
        bt0 bt0Var = this.b;
        bArr.getClass();
        try {
            require(bArr.length);
            bt0Var.readFully(bArr);
        } catch (EOFException e) {
            int i2 = 0;
            while (true) {
                long j = bt0Var.b;
                if (j <= 0) {
                    throw e;
                }
                int i3 = bt0Var.read(bArr, i2, (int) j);
                if (i3 == -1) {
                    l2c.o();
                    return;
                }
                i2 += i3;
            }
        }
    }

    @Override // defpackage.lt0
    public final long readHexadecimalUnsignedLong() throws EOFException {
        bt0 bt0Var;
        require(1L);
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            boolean zRequest = request(i3);
            bt0Var = this.b;
            if (!zRequest) {
                break;
            }
            byte bR = bt0Var.r(i2);
            if ((bR < 48 || bR > 57) && ((bR < 97 || bR > 102) && (bR < 65 || bR > 70))) {
                if (i2 != 0) {
                    break;
                }
                String string = Integer.toString(bR, CharsKt.checkRadix(CharsKt.checkRadix(16)));
                string.getClass();
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i2 = i3;
        }
        return bt0Var.readHexadecimalUnsignedLong();
    }

    @Override // defpackage.lt0
    public final int readInt() throws EOFException {
        require(4L);
        return this.b.readInt();
    }

    @Override // defpackage.lt0
    public final int readIntLe() throws EOFException {
        require(4L);
        return this.b.readIntLe();
    }

    @Override // defpackage.lt0
    public final long readLong() throws EOFException {
        require(8L);
        return this.b.readLong();
    }

    @Override // defpackage.lt0
    public final long readLongLe() throws EOFException {
        require(8L);
        return this.b.readLongLe();
    }

    @Override // defpackage.lt0
    public final short readShort() throws EOFException {
        require(2L);
        return this.b.readShort();
    }

    public final short readShortLe() throws EOFException {
        require(2L);
        return this.b.readShortLe();
    }

    @Override // defpackage.lt0
    public final String readString(Charset charset) {
        charset.getClass();
        fq9 fq9Var = this.a;
        bt0 bt0Var = this.b;
        bt0Var.j(fq9Var);
        return bt0Var.readString(bt0Var.b, charset);
    }

    @Override // defpackage.lt0
    public final String readUtf8(long j) throws EOFException {
        require(j);
        return this.b.readString(j, Charsets.UTF_8);
    }

    @Override // defpackage.lt0
    public final String readUtf8LineStrict(long j) throws EOFException {
        if (j < 0) {
            gha.i(y02.i(j, "limit < 0: "));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jIndexOf = indexOf((byte) 10, 0L, j2);
        bt0 bt0Var = this.b;
        if (jIndexOf != -1) {
            return b.c(bt0Var, jIndexOf);
        }
        if (j2 < Long.MAX_VALUE && request(j2) && bt0Var.r(j2 - 1) == 13 && request(j2 + 1) && bt0Var.r(j2) == 10) {
            return b.c(bt0Var, j2);
        }
        bt0 bt0Var2 = new bt0();
        bt0Var.p(0L, bt0Var2, Math.min(32L, bt0Var.b));
        zg0.m(Math.min(bt0Var.b, j), bt0Var2.readByteString(bt0Var2.b).hex());
        return null;
    }

    @Override // defpackage.lt0
    public final boolean request(long j) {
        bt0 bt0Var;
        if (j < 0) {
            gha.i(y02.i(j, "byteCount < 0: "));
            return false;
        }
        if (this.c) {
            j2b.h("closed");
            return false;
        }
        do {
            bt0Var = this.b;
            if (bt0Var.b >= j) {
                return true;
            }
        } while (this.a.read(bt0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return false;
    }

    @Override // defpackage.lt0
    public final void require(long j) throws EOFException {
        if (request(j)) {
            return;
        }
        zg0.g();
    }

    @Override // defpackage.lt0
    public final void skip(long j) throws EOFException {
        if (this.c) {
            j2b.h("closed");
            return;
        }
        while (j > 0) {
            bt0 bt0Var = this.b;
            if (bt0Var.b == 0 && this.a.read(bt0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                zg0.g();
                return;
            } else {
                long jMin = Math.min(j, bt0Var.b);
                bt0Var.skip(jMin);
                j -= jMin;
            }
        }
    }

    @Override // defpackage.fq9, defpackage.im9
    public final pda timeout() {
        return this.a.timeout();
    }

    public final String toString() {
        return "buffer(" + this.a + ')';
    }

    @Override // defpackage.lt0
    public final ByteString readByteString(long j) throws EOFException {
        require(j);
        return this.b.readByteString(j);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        bt0 bt0Var = this.b;
        if (bt0Var.b == 0 && this.a.read(bt0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return bt0Var.read(byteBuffer);
    }

    @Override // defpackage.lt0
    public final int read(byte[] bArr) {
        long length = bArr.length;
        rv.m(bArr.length, 0L, length);
        bt0 bt0Var = this.b;
        if (bt0Var.b == 0 && this.a.read(bt0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return bt0Var.read(bArr, 0, (int) Math.min(length, bt0Var.b));
    }

    @Override // defpackage.lt0
    public final String readUtf8LineStrict() {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }
}
