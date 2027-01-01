package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class at0 implements gq9, rg8 {
    public aa9 a;
    public aa9 b;
    public long c;

    @Override // defpackage.rg8
    public final void I(at0 at0Var, long j) {
        aa9 aa9VarB;
        if (at0Var == this) {
            zg0.p("source == this");
            return;
        }
        d12.k(at0Var.c, j);
        while (j > 0) {
            aa9 aa9Var = at0Var.a;
            aa9Var.getClass();
            int i2 = 0;
            if (j < aa9Var.b()) {
                aa9 aa9Var2 = this.b;
                if (aa9Var2 != null && aa9Var2.e) {
                    long j2 = ((long) aa9Var2.c) + j;
                    uq8 uq8Var = aa9Var2.d;
                    if (j2 - ((long) (uq8Var != null ? uq8Var.a() : false ? 0 : aa9Var2.b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        aa9 aa9Var3 = at0Var.a;
                        aa9Var3.getClass();
                        aa9Var3.g(aa9Var2, (int) j);
                        at0Var.c -= j;
                        this.c += j;
                        return;
                    }
                }
                aa9 aa9Var4 = at0Var.a;
                aa9Var4.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > aa9Var4.c - aa9Var4.b) {
                    zg0.p("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    aa9VarB = aa9Var4.f();
                } else {
                    aa9VarB = ka9.b();
                    byte[] bArr = aa9Var4.a;
                    byte[] bArr2 = aa9VarB.a;
                    int i4 = aa9Var4.b;
                    lz.e(0, i4, i4 + i3, bArr, bArr2);
                }
                aa9VarB.c = aa9VarB.b + i3;
                aa9Var4.b += i3;
                aa9 aa9Var5 = aa9Var4.g;
                if (aa9Var5 != null) {
                    aa9Var5.e(aa9VarB);
                } else {
                    aa9VarB.f = aa9Var4;
                    aa9Var4.g = aa9VarB;
                }
                at0Var.a = aa9VarB;
            }
            aa9 aa9Var6 = at0Var.a;
            aa9Var6.getClass();
            long jB = aa9Var6.b();
            aa9 aa9VarD = aa9Var6.d();
            at0Var.a = aa9VarD;
            if (aa9VarD == null) {
                at0Var.b = null;
            }
            if (this.a == null) {
                this.a = aa9Var6;
                this.b = aa9Var6;
            } else {
                aa9 aa9Var7 = this.b;
                aa9Var7.getClass();
                aa9Var7.e(aa9Var6);
                aa9 aa9Var8 = aa9Var6.g;
                if (aa9Var8 == null) {
                    j2b.h("cannot compact");
                    return;
                }
                if (aa9Var8.e) {
                    int i5 = aa9Var6.c - aa9Var6.b;
                    int i6 = 8192 - aa9Var8.c;
                    aa9Var8.getClass();
                    uq8 uq8Var2 = aa9Var8.d;
                    if (!(uq8Var2 != null ? uq8Var2.a() : false)) {
                        aa9 aa9Var9 = aa9Var6.g;
                        aa9Var9.getClass();
                        i2 = aa9Var9.b;
                    }
                    if (i5 <= i6 + i2) {
                        aa9 aa9Var10 = aa9Var6.g;
                        aa9Var10.getClass();
                        aa9Var6.g(aa9Var10, i5);
                        if (aa9Var6.d() != null) {
                            j2b.h("Check failed.");
                            return;
                        } else {
                            ka9.a(aa9Var6);
                            aa9Var6 = aa9Var10;
                        }
                    }
                }
                this.b = aa9Var6;
                if (aa9Var6.g == null) {
                    this.a = aa9Var6;
                }
            }
            at0Var.c -= jB;
            this.c += jB;
            j -= jB;
        }
    }

    @Override // defpackage.gq9
    public final int P(int i2, int i3, byte[] bArr) {
        bArr.getClass();
        d12.g(bArr.length, i2, i3);
        aa9 aa9Var = this.a;
        if (aa9Var == null) {
            return -1;
        }
        int iMin = Math.min(i3 - i2, aa9Var.b());
        int i4 = (i2 + iMin) - i2;
        byte[] bArr2 = aa9Var.a;
        int i5 = aa9Var.b;
        lz.e(i2, i5, i5 + i4, bArr2, bArr);
        aa9Var.b += i4;
        this.c -= (long) iMin;
        if (d12.H(aa9Var)) {
            d();
        }
        return iMin;
    }

    public final void a(rg8 rg8Var, long j) throws EOFException {
        rg8Var.getClass();
        if (j < 0) {
            gha.i(ij6.l(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = this.c;
        if (j2 >= j) {
            rg8Var.I(this, j);
        } else {
            rg8Var.I(this, j2);
            throw new EOFException(jl5.g(this.c, " bytes were written.", ij6.r(j, "Buffer exhausted before writing ", " bytes. Only ")));
        }
    }

    public final void d() {
        aa9 aa9Var = this.a;
        aa9Var.getClass();
        aa9 aa9Var2 = aa9Var.f;
        this.a = aa9Var2;
        if (aa9Var2 == null) {
            this.b = null;
        } else {
            aa9Var2.g = null;
        }
        aa9Var.f = null;
        ka9.a(aa9Var);
    }

    @Override // defpackage.gq9
    public final boolean exhausted() {
        return this.c == 0;
    }

    public final /* synthetic */ void h() {
        aa9 aa9Var = this.b;
        aa9Var.getClass();
        aa9 aa9Var2 = aa9Var.g;
        this.b = aa9Var2;
        if (aa9Var2 == null) {
            this.a = null;
        } else {
            aa9Var2.f = null;
        }
        aa9Var.g = null;
        ka9.a(aa9Var);
    }

    public final void i(long j) throws EOFException {
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.c + ", required: " + j + ')');
    }

    public final long k(sg8 sg8Var) {
        sg8Var.getClass();
        long j = 0;
        while (true) {
            long jQ = sg8Var.q(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jQ == -1) {
                return j;
            }
            j += jQ;
        }
    }

    public final long m(rg8 rg8Var) {
        rg8Var.getClass();
        long j = this.c;
        if (j > 0) {
            rg8Var.I(this, j);
        }
        return j;
    }

    public final /* synthetic */ aa9 n(int i2) {
        if (i2 < 1 || i2 > 8192) {
            gha.i(ij6.k(i2, "unexpected capacity (", "), should be in range [1, 8192]"));
            return null;
        }
        aa9 aa9Var = this.b;
        if (aa9Var == null) {
            aa9 aa9VarB = ka9.b();
            this.a = aa9VarB;
            this.b = aa9VarB;
            return aa9VarB;
        }
        if (aa9Var.c + i2 <= 8192 && aa9Var.e) {
            return aa9Var;
        }
        aa9 aa9VarB2 = ka9.b();
        aa9Var.e(aa9VarB2);
        this.b = aa9VarB2;
        return aa9VarB2;
    }

    public final void p(byte b) {
        aa9 aa9VarN = n(1);
        byte[] bArr = aa9VarN.a;
        int i2 = aa9VarN.c;
        aa9VarN.c = i2 + 1;
        bArr[i2] = b;
        this.c++;
    }

    @Override // defpackage.gq9
    public final nn8 peek() {
        return new nn8(new tn7(this));
    }

    @Override // defpackage.sg8
    public final long q(at0 at0Var, long j) {
        if (j < 0) {
            gha.i(ij6.l(j, "byteCount (", ") < 0"));
            return 0L;
        }
        long j2 = this.c;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        at0Var.I(this, j);
        return j;
    }

    public final void r(short s) {
        aa9 aa9VarN = n(2);
        byte[] bArr = aa9VarN.a;
        int i2 = aa9VarN.c;
        bArr[i2] = (byte) ((s >>> 8) & 255);
        bArr[i2 + 1] = (byte) (s & 255);
        aa9VarN.c = i2 + 2;
        this.c += 2;
    }

    @Override // defpackage.gq9
    public final byte readByte() throws EOFException {
        aa9 aa9Var = this.a;
        if (aa9Var == null) {
            i(1L);
            throw null;
        }
        int iB = aa9Var.b();
        if (iB == 0) {
            d();
            return readByte();
        }
        byte[] bArr = aa9Var.a;
        int i2 = aa9Var.b;
        aa9Var.b = i2 + 1;
        byte b = bArr[i2];
        this.c--;
        if (iB == 1) {
            d();
        }
        return b;
    }

    public final int readInt() throws EOFException {
        aa9 aa9Var = this.a;
        if (aa9Var == null) {
            i(4L);
            throw null;
        }
        int iB = aa9Var.b();
        if (iB < 4) {
            require(4L);
            if (iB == 0) {
                d();
                return readInt();
            }
            return (readShort() & 65535) | (readShort() << 16);
        }
        byte[] bArr = aa9Var.a;
        int i2 = aa9Var.b;
        int i3 = (bArr[i2 + 3] & 255) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 2] & 255) << 8);
        aa9Var.b = i2 + 4;
        this.c -= 4;
        if (iB == 4) {
            d();
        }
        return i3;
    }

    public final long readLong() throws EOFException {
        aa9 aa9Var = this.a;
        if (aa9Var == null) {
            i(8L);
            throw null;
        }
        int iB = aa9Var.b();
        if (iB < 8) {
            require(8L);
            if (iB != 0) {
                return (((long) readInt()) << 32) | (((long) readInt()) & 4294967295L);
            }
            d();
            return readLong();
        }
        byte[] bArr = aa9Var.a;
        int i2 = aa9Var.b;
        long j = ((((long) bArr[i2]) & 255) << 56) | ((((long) bArr[i2 + 1]) & 255) << 48) | ((((long) bArr[i2 + 2]) & 255) << 40) | ((((long) bArr[i2 + 3]) & 255) << 32) | ((((long) bArr[i2 + 4]) & 255) << 24) | ((((long) bArr[i2 + 5]) & 255) << 16) | ((((long) bArr[i2 + 6]) & 255) << 8) | (((long) bArr[i2 + 7]) & 255);
        aa9Var.b = i2 + 8;
        this.c -= 8;
        if (iB == 8) {
            d();
        }
        return j;
    }

    public final short readShort() throws EOFException {
        aa9 aa9Var = this.a;
        if (aa9Var == null) {
            i(2L);
            throw null;
        }
        int iB = aa9Var.b();
        if (iB < 2) {
            require(2L);
            if (iB == 0) {
                d();
                return readShort();
            }
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = aa9Var.a;
        int i2 = aa9Var.b;
        short s = (short) ((bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8));
        aa9Var.b = i2 + 2;
        this.c -= 2;
        if (iB == 2) {
            d();
        }
        return s;
    }

    @Override // defpackage.gq9
    public final boolean request(long j) {
        if (j >= 0) {
            return this.c >= j;
        }
        gha.i(ij6.l(j, "byteCount: ", " < 0"));
        return false;
    }

    @Override // defpackage.gq9
    public final void require(long j) throws EOFException {
        if (j < 0) {
            gha.i(y02.i(j, "byteCount: "));
            return;
        }
        if (this.c >= j) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.c + ", required: " + j + ')');
    }

    public final void skip(long j) {
        if (j < 0) {
            gha.i(ij6.l(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            aa9 aa9Var = this.a;
            if (aa9Var == null) {
                throw new EOFException(ij6.l(j, "Buffer exhausted before skipping ", " bytes."));
            }
            int iMin = (int) Math.min(j2, aa9Var.c - aa9Var.b);
            long j3 = iMin;
            this.c -= j3;
            j2 -= j3;
            int i2 = aa9Var.b + iMin;
            aa9Var.b = i2;
            if (i2 == aa9Var.c) {
                d();
            }
        }
    }

    public final String toString() {
        long j = this.c;
        if (j == 0) {
            return "Buffer(size=0)";
        }
        int iMin = (int) Math.min(64L, j);
        StringBuilder sb = new StringBuilder((iMin * 2) + (this.c > 64 ? 1 : 0));
        int i2 = 0;
        for (aa9 aa9Var = this.a; aa9Var != null; aa9Var = aa9Var.f) {
            int i3 = 0;
            while (i2 < iMin && i3 < aa9Var.b()) {
                int i4 = i3 + 1;
                byte bC = aa9Var.c(i3);
                i2++;
                char[] cArr = d12.d;
                sb.append(cArr[(bC >> 4) & 15]);
                sb.append(cArr[bC & 15]);
                i3 = i4;
            }
        }
        if (this.c > 64) {
            sb.append((char) 8230);
        }
        return "Buffer(size=" + this.c + " hex=" + ((Object) sb) + ')';
    }

    public final void write(byte[] bArr, int i2, int i3) {
        bArr.getClass();
        d12.g(bArr.length, i2, i3);
        int i4 = i2;
        while (i4 < i3) {
            aa9 aa9VarN = n(1);
            int iMin = Math.min(i3 - i4, aa9VarN.a()) + i4;
            lz.e(aa9VarN.c, i4, iMin, bArr, aa9VarN.a);
            aa9VarN.c = (iMin - i4) + aa9VarN.c;
            i4 = iMin;
        }
        this.c += (long) (i3 - i2);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.gq9
    public final at0 getBuffer() {
        return this;
    }
}
