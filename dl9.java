package defpackage;

import com.facebook.g0;
import io.bidmachine.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class dl9 extends vc0 {
    public int n;
    public boolean o;
    public int p;
    public long q;
    public byte[] s;
    public byte[] v;
    public int r = 0;
    public int t = 0;
    public int u = 0;
    public final long l = 100000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2627i = 0.2f;
    public final long m = 2000000;
    public final int k = 10;
    public final short j = 1024;

    public dl9() {
        byte[] bArr = jya.c;
        this.s = bArr;
        this.v = bArr;
    }

    @Override // defpackage.vc0
    public final c30 b(c30 c30Var) throws AudioProcessor$UnhandledAudioFormatException {
        if (c30Var.c == 2) {
            return c30Var.a == -1 ? c30.e : c30Var;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(c30Var);
    }

    @Override // defpackage.vc0
    public final void c() {
        if (isActive()) {
            c30 c30Var = this.b;
            int i2 = c30Var.b * 2;
            this.n = i2;
            int i3 = ((((int) ((this.l * ((long) c30Var.a)) / 1000000)) / 2) / i2) * i2 * 2;
            if (this.s.length != i3) {
                this.s = new byte[i3];
                this.v = new byte[i3];
            }
        }
        this.p = 0;
        this.q = 0L;
        this.r = 0;
        this.t = 0;
        this.u = 0;
    }

    @Override // defpackage.vc0
    public final void d() {
        if (this.u > 0) {
            h(true);
            this.r = 0;
        }
    }

    @Override // defpackage.vc0
    public final void e() {
        this.o = false;
        byte[] bArr = jya.c;
        this.s = bArr;
        this.v = bArr;
    }

    public final int g(int i2) {
        int length = ((((int) ((this.m * ((long) this.b.a)) / 1000000)) - this.r) * this.n) - (this.s.length / 2);
        bxb.m(length >= 0);
        int iMin = (int) Math.min((i2 * this.f2627i) + 0.5f, length);
        int i3 = this.n;
        return (iMin / i3) * i3;
    }

    public final void h(boolean z) {
        int length;
        int iG;
        int i2 = this.u;
        byte[] bArr = this.s;
        if (i2 == bArr.length || z) {
            if (this.r == 0) {
                if (z) {
                    i(i2, 3);
                    length = i2;
                } else {
                    bxb.m(i2 >= bArr.length / 2);
                    length = this.s.length / 2;
                    i(length, 0);
                }
                iG = length;
            } else if (z) {
                int length2 = i2 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iG2 = g(length2) + (this.s.length / 2);
                i(iG2, 2);
                iG = iG2;
                length = length3;
            } else {
                length = i2 - (bArr.length / 2);
                iG = g(length);
                i(iG, 1);
            }
            bxb.l("bytesConsumed is not aligned to frame size: %s" + length, length % this.n == 0);
            bxb.m(i2 >= iG);
            this.u -= length;
            int i3 = this.t + length;
            this.t = i3;
            this.t = i3 % this.s.length;
            int i4 = this.r;
            int i5 = this.n;
            this.r = (iG / i5) + i4;
            this.q += (long) ((length - iG) / i5);
        }
    }

    public final void i(int i2, int i3) {
        if (i2 == 0) {
            return;
        }
        bxb.h(this.u >= i2);
        int i4 = this.t;
        if (i3 == 2) {
            int i5 = this.u;
            int i6 = i4 + i5;
            byte[] bArr = this.s;
            if (i6 <= bArr.length) {
                System.arraycopy(bArr, i6 - i2, this.v, 0, i2);
            } else {
                int length = i5 - (bArr.length - i4);
                byte[] bArr2 = this.v;
                if (length >= i2) {
                    System.arraycopy(bArr, length - i2, bArr2, 0, i2);
                } else {
                    int i7 = i2 - length;
                    System.arraycopy(bArr, bArr.length - i7, bArr2, 0, i7);
                    System.arraycopy(this.s, 0, this.v, i7, length);
                }
            }
        } else {
            int i8 = i4 + i2;
            byte[] bArr3 = this.s;
            int length2 = bArr3.length;
            byte[] bArr4 = this.v;
            if (i8 <= length2) {
                System.arraycopy(bArr3, i4, bArr4, 0, i2);
            } else {
                int length3 = bArr3.length - i4;
                System.arraycopy(bArr3, i4, bArr4, 0, length3);
                System.arraycopy(this.s, 0, this.v, length3, i2 - length3);
            }
        }
        bxb.g("sizeToOutput is not aligned to frame size: " + i2, i2 % this.n == 0);
        bxb.m(this.t < this.s.length);
        byte[] bArr5 = this.v;
        bxb.g("byteOutput size is not aligned to frame size " + i2, i2 % this.n == 0);
        if (i3 != 3) {
            for (int i9 = 0; i9 < i2; i9 += 2) {
                int i10 = i9 + 1;
                int i11 = (bArr5[i10] << 8) | (bArr5[i9] & 255);
                int i12 = this.k;
                if (i3 == 0) {
                    i12 = ((((i9 * 1000) / (i2 - 1)) * (i12 - 100)) / 1000) + 100;
                } else if (i3 == 2) {
                    i12 += (((i9 * 1000) * (100 - i12)) / (i2 - 1)) / 1000;
                }
                int i13 = (i11 * i12) / 100;
                if (i13 >= 32767) {
                    bArr5[i9] = -1;
                    bArr5[i10] = 127;
                } else if (i13 <= -32768) {
                    bArr5[i9] = 0;
                    bArr5[i10] = -128;
                } else {
                    bArr5[i9] = (byte) (i13 & 255);
                    bArr5[i10] = (byte) (i13 >> 8);
                }
            }
        }
        f(i2).put(bArr5, 0, i2).flip();
    }

    @Override // defpackage.vc0, defpackage.e30
    public final boolean isActive() {
        return super.isActive() && this.o;
    }

    @Override // defpackage.e30
    public final void queueInput(ByteBuffer byteBuffer) {
        int iLimit;
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.g.hasRemaining()) {
            int i2 = this.p;
            short s = this.j;
            if (i2 == 0) {
                int iLimit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit2, byteBuffer.position() + this.s.length));
                int iLimit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit3 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iLimit3) << 8) | (byteBuffer.get(iLimit3 - 1) & 255)) > s) {
                        int i3 = this.n;
                        iPosition = jl5.a(iLimit3, i3, i3, i3);
                        break;
                    }
                    iLimit3 -= 2;
                }
                if (iPosition == byteBuffer.position()) {
                    this.p = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    f(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit2);
            } else {
                if (i2 != 1) {
                    g0.e();
                    return;
                }
                bxb.m(this.t < this.s.length);
                int iLimit4 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iPosition2) << 8) | (byteBuffer.get(iPosition2 - 1) & 255)) > s) {
                        int i4 = this.n;
                        iLimit = (iPosition2 / i4) * i4;
                        break;
                    }
                    iPosition2 += 2;
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int length = this.t;
                int i5 = this.u;
                int length2 = length + i5;
                byte[] bArr = this.s;
                if (length2 < bArr.length) {
                    length = bArr.length;
                } else {
                    length2 = i5 - (bArr.length - length);
                }
                int i6 = length - length2;
                boolean z = iLimit < iLimit4;
                int iMin = Math.min(iPosition3, i6);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.s, length2, iMin);
                int i7 = this.u + iMin;
                this.u = i7;
                bxb.m(i7 <= this.s.length);
                boolean z2 = z && iPosition3 < i6;
                h(z2);
                if (z2) {
                    this.p = 0;
                    this.r = 0;
                }
                byteBuffer.limit(iLimit4);
            }
        }
    }
}
