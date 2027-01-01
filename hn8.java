package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class hn8 implements kt0 {
    public final im9 a;
    public final bt0 b;
    public boolean c;

    public hn8(im9 im9Var) {
        im9Var.getClass();
        this.a = im9Var;
        this.b = new bt0();
    }

    @Override // defpackage.kt0
    public final kt0 J(ByteString byteString) {
        byteString.getClass();
        if (this.c) {
            j2b.h("closed");
            return null;
        }
        this.b.h0(byteString);
        emitCompleteSegments();
        return this;
    }

    @Override // defpackage.kt0
    public final bt0 buffer() {
        return this.b;
    }

    @Override // defpackage.im9, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws Throwable {
        im9 im9Var = this.a;
        if (this.c) {
            return;
        }
        bt0 bt0Var = this.b;
        long j = bt0Var.b;
        if (j > 0) {
            im9Var.write(bt0Var, j);
        }
        th = null;
        try {
            im9Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.kt0
    public final kt0 emit() {
        if (this.c) {
            j2b.h("closed");
            return null;
        }
        bt0 bt0Var = this.b;
        long j = bt0Var.b;
        if (j > 0) {
            this.a.write(bt0Var, j);
        }
        return this;
    }

    @Override // defpackage.kt0
    public final kt0 emitCompleteSegments() {
        if (this.c) {
            j2b.h("closed");
            return null;
        }
        bt0 bt0Var = this.b;
        long jN = bt0Var.n();
        if (jN > 0) {
            this.a.write(bt0Var, jN);
        }
        return this;
    }

    @Override // defpackage.kt0, defpackage.im9, java.io.Flushable
    public final void flush() {
        if (this.c) {
            j2b.h("closed");
            return;
        }
        bt0 bt0Var = this.b;
        long j = bt0Var.b;
        im9 im9Var = this.a;
        if (j > 0) {
            im9Var.write(bt0Var, j);
        }
        im9Var.flush();
    }

    @Override // defpackage.kt0
    public final bt0 getBuffer() {
        return this.b;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    @Override // defpackage.kt0
    public final long j(fq9 fq9Var) {
        long j = 0;
        while (true) {
            long j2 = ((z00) fq9Var).read(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j2 == -1) {
                return j;
            }
            j += j2;
            emitCompleteSegments();
        }
    }

    @Override // defpackage.kt0
    public final OutputStream outputStream() {
        return new zs0(this, 1);
    }

    @Override // defpackage.im9
    public final pda timeout() {
        return this.a.timeout();
    }

    public final String toString() {
        return "buffer(" + this.a + ')';
    }

    @Override // defpackage.kt0
    public final kt0 write(byte[] bArr) {
        bArr.getClass();
        if (this.c) {
            j2b.h("closed");
            return null;
        }
        this.b.write(bArr, 0, bArr.length);
        emitCompleteSegments();
        return this;
    }

    @Override // defpackage.kt0
    public final kt0 writeByte(int i2) {
        if (this.c) {
            j2b.h("closed");
            return null;
        }
        this.b.m0(i2);
        emitCompleteSegments();
        return this;
    }

    @Override // defpackage.kt0
    public final kt0 writeDecimalLong(long j) {
        if (this.c) {
            j2b.h("closed");
            return null;
        }
        this.b.n0(j);
        emitCompleteSegments();
        return this;
    }

    @Override // defpackage.kt0
    public final kt0 writeHexadecimalUnsignedLong(long j) {
        if (this.c) {
            j2b.h("closed");
            return null;
        }
        this.b.u0(j);
        emitCompleteSegments();
        return this;
    }

    @Override // defpackage.kt0
    public final kt0 writeInt(int i2) {
        if (this.c) {
            j2b.h("closed");
            return null;
        }
        this.b.v0(i2);
        emitCompleteSegments();
        return this;
    }

    @Override // defpackage.kt0
    public final kt0 writeIntLe(int i2) {
        if (this.c) {
            j2b.h("closed");
            return null;
        }
        this.b.v0(rv.h0(i2));
        emitCompleteSegments();
        return this;
    }

    @Override // defpackage.kt0
    public final kt0 writeLongLe(long j) {
        if (this.c) {
            j2b.h("closed");
            return null;
        }
        this.b.z0(rv.i0(j));
        emitCompleteSegments();
        return this;
    }

    @Override // defpackage.kt0
    public final kt0 writeShort(int i2) {
        if (this.c) {
            j2b.h("closed");
            return null;
        }
        this.b.A0(i2);
        emitCompleteSegments();
        return this;
    }

    @Override // defpackage.kt0
    public final kt0 writeUtf8(String str) {
        str.getClass();
        if (this.c) {
            j2b.h("closed");
            return null;
        }
        this.b.C0(str);
        emitCompleteSegments();
        return this;
    }

    @Override // defpackage.kt0
    public final kt0 x0(int i2, int i3, byte[] bArr) {
        bArr.getClass();
        if (this.c) {
            j2b.h("closed");
            return null;
        }
        this.b.write(bArr, i2, i3);
        emitCompleteSegments();
        return this;
    }

    @Override // defpackage.im9
    public final void write(bt0 bt0Var, long j) {
        bt0Var.getClass();
        if (!this.c) {
            this.b.write(bt0Var, j);
            emitCompleteSegments();
        } else {
            j2b.h("closed");
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (!this.c) {
            int iWrite = this.b.write(byteBuffer);
            emitCompleteSegments();
            return iWrite;
        }
        j2b.h("closed");
        return 0;
    }
}
