package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class nn8 implements gq9 {
    public final tn7 a;
    public boolean b;
    public final at0 c = new at0();

    public nn8(tn7 tn7Var) {
        this.a = tn7Var;
    }

    @Override // defpackage.gq9
    public final int P(int i2, int i3, byte[] bArr) {
        bArr.getClass();
        d12.g(bArr.length, i2, i3);
        at0 at0Var = this.c;
        if (at0Var.c == 0 && this.a.q(at0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return at0Var.P(i2, ((int) Math.min(i3 - i2, at0Var.c)) + i2, bArr);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.e = true;
        at0 at0Var = this.c;
        at0Var.skip(at0Var.c);
    }

    @Override // defpackage.gq9
    public final boolean exhausted() {
        if (this.b) {
            j2b.h("Source is closed.");
            return false;
        }
        at0 at0Var = this.c;
        return at0Var.exhausted() && this.a.q(at0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // defpackage.gq9
    public final at0 getBuffer() {
        return this.c;
    }

    @Override // defpackage.gq9
    public final nn8 peek() {
        if (!this.b) {
            return new nn8(new tn7(this));
        }
        j2b.h("Source is closed.");
        return null;
    }

    @Override // defpackage.sg8
    public final long q(at0 at0Var, long j) {
        if (this.b) {
            j2b.h("Source is closed.");
            return 0L;
        }
        if (j < 0) {
            gha.i(y02.i(j, "byteCount: "));
            return 0L;
        }
        at0 at0Var2 = this.c;
        if (at0Var2.c == 0 && this.a.q(at0Var2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return at0Var2.q(at0Var, Math.min(j, at0Var2.c));
    }

    @Override // defpackage.gq9
    public final byte readByte() throws EOFException {
        require(1L);
        return this.c.readByte();
    }

    @Override // defpackage.gq9
    public final boolean request(long j) {
        at0 at0Var;
        if (this.b) {
            j2b.h("Source is closed.");
            return false;
        }
        if (j < 0) {
            gha.i(y02.i(j, "byteCount: "));
            return false;
        }
        do {
            at0Var = this.c;
            if (at0Var.c >= j) {
                return true;
            }
        } while (this.a.q(at0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return false;
    }

    @Override // defpackage.gq9
    public final void require(long j) throws EOFException {
        if (!request(j)) {
            throw new EOFException(ij6.l(j, "Source doesn't contain required number of bytes (", ")."));
        }
    }

    public final String toString() {
        return "buffered(" + this.a + ')';
    }
}
