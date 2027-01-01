package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class z72 implements ei3 {
    public final r12 b;
    public final long c;
    public long d;
    public int f;
    public int g;
    public byte[] e = new byte[65536];
    public final byte[] a = new byte[4096];

    static {
        cg3.a("goog.exo.extractor");
    }

    public z72(r12 r12Var, long j, long j2) {
        this.b = r12Var;
        this.d = j;
        this.c = j2;
    }

    @Override // defpackage.ei3
    public final int a(int i2, int i3, byte[] bArr) throws EOFException, InterruptedIOException {
        z72 z72Var;
        int iMin;
        d(i3);
        int i4 = this.g;
        int i5 = this.f;
        int i6 = i4 - i5;
        if (i6 == 0) {
            z72Var = this;
            iMin = z72Var.e(this.e, i5, i3, 0, true);
            if (iMin == -1) {
                return -1;
            }
            z72Var.g += iMin;
        } else {
            z72Var = this;
            iMin = Math.min(i3, i6);
        }
        System.arraycopy(z72Var.e, z72Var.f, bArr, i2, iMin);
        z72Var.f += iMin;
        return iMin;
    }

    @Override // defpackage.ei3
    public final void advancePeekPosition(int i2) {
        c(i2, false);
    }

    public final boolean c(int i2, boolean z) {
        d(i2);
        int iE = this.g - this.f;
        while (iE < i2) {
            z72 z72Var = this;
            int i3 = i2;
            boolean z2 = z;
            iE = z72Var.e(this.e, this.f, i3, iE, z2);
            if (iE == -1) {
                return false;
            }
            z72Var.g = z72Var.f + iE;
            this = z72Var;
            i2 = i3;
            z = z2;
        }
        this.f += i2;
        return true;
    }

    public final void d(int i2) {
        int i3 = this.f + i2;
        byte[] bArr = this.e;
        if (i3 > bArr.length) {
            this.e = Arrays.copyOf(this.e, iya.h(bArr.length * 2, 65536 + i3, i3 + 524288));
        }
    }

    public final int e(byte[] bArr, int i2, int i3, int i4, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i5 = this.b.read(bArr, i2 + i4, i3 - i4);
        if (i5 != -1) {
            return i4 + i5;
        }
        if (i4 == 0 && z) {
            return -1;
        }
        zg0.g();
        return 0;
    }

    public final void f(int i2) {
        int i3 = this.g - i2;
        this.g = i3;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i3 < bArr.length - 524288 ? new byte[65536 + i3] : bArr;
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        this.e = bArr2;
    }

    @Override // defpackage.ei3
    public final long getLength() {
        return this.c;
    }

    @Override // defpackage.ei3
    public final long getPeekPosition() {
        return this.d + ((long) this.f);
    }

    @Override // defpackage.ei3
    public final long getPosition() {
        return this.d;
    }

    @Override // defpackage.ei3
    public final boolean peekFully(byte[] bArr, int i2, int i3, boolean z) {
        if (!c(i3, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i3, bArr, i2, i3);
        return true;
    }

    @Override // defpackage.r12
    public final int read(byte[] bArr, int i2, int i3) throws EOFException, InterruptedIOException {
        z72 z72Var;
        int i4 = this.g;
        int iE = 0;
        if (i4 != 0) {
            int iMin = Math.min(i4, i3);
            System.arraycopy(this.e, 0, bArr, i2, iMin);
            f(iMin);
            iE = iMin;
        }
        if (iE == 0) {
            z72Var = this;
            iE = z72Var.e(bArr, i2, i3, 0, true);
        } else {
            z72Var = this;
        }
        if (iE != -1) {
            z72Var.d += (long) iE;
        }
        return iE;
    }

    @Override // defpackage.ei3
    public final boolean readFully(byte[] bArr, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i4 = this.g;
        if (i4 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i4, i3);
            System.arraycopy(this.e, 0, bArr, i2, iMin);
            f(iMin);
        }
        int iE = iMin;
        while (iE < i3 && iE != -1) {
            iE = e(bArr, i2, i3, iE, z);
        }
        if (iE != -1) {
            this.d += (long) iE;
        }
        return iE != -1;
    }

    @Override // defpackage.ei3
    public final void resetPeekPosition() {
        this.f = 0;
    }

    @Override // defpackage.ei3
    public final int skip(int i2) throws EOFException, InterruptedIOException {
        z72 z72Var;
        int iMin = Math.min(this.g, i2);
        f(iMin);
        if (iMin == 0) {
            byte[] bArr = this.a;
            z72Var = this;
            iMin = z72Var.e(bArr, 0, Math.min(i2, bArr.length), 0, true);
        } else {
            z72Var = this;
        }
        if (iMin != -1) {
            z72Var.d += (long) iMin;
        }
        return iMin;
    }

    @Override // defpackage.ei3
    public final void skipFully(int i2) {
        int iMin = Math.min(this.g, i2);
        f(iMin);
        int iE = iMin;
        while (iE < i2 && iE != -1) {
            byte[] bArr = this.a;
            iE = e(bArr, -iE, Math.min(i2, bArr.length + iE), iE, false);
        }
        if (iE != -1) {
            this.d += (long) iE;
        }
    }

    @Override // defpackage.ei3
    public final void peekFully(byte[] bArr, int i2, int i3) {
        peekFully(bArr, i2, i3, false);
    }

    @Override // defpackage.ei3
    public final void readFully(byte[] bArr, int i2, int i3) throws EOFException, InterruptedIOException {
        readFully(bArr, i2, i3, false);
    }
}
