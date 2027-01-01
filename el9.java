package defpackage;

import com.cms.ad.sdk.api.Const;
import com.facebook.g0;
import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class el9 extends wc0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f2693i = 150000;
    public final long j = Const.REPORT_TIME_INTERVAL;
    public final short k = 1024;
    public int l;
    public boolean m;
    public byte[] n;
    public byte[] o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public long t;

    public el9() {
        byte[] bArr = iya.f;
        this.n = bArr;
        this.o = bArr;
    }

    @Override // defpackage.wc0
    public final b30 b(b30 b30Var) throws AudioProcessor$UnhandledAudioFormatException {
        if (b30Var.c == 2) {
            return this.m ? b30Var : b30.e;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(b30Var);
    }

    @Override // defpackage.wc0
    public final void c() {
        if (this.m) {
            b30 b30Var = this.b;
            int i2 = b30Var.d;
            this.l = i2;
            int i3 = b30Var.a;
            int i4 = ((int) ((this.f2693i * ((long) i3)) / 1000000)) * i2;
            if (this.n.length != i4) {
                this.n = new byte[i4];
            }
            int i5 = ((int) ((this.j * ((long) i3)) / 1000000)) * i2;
            this.r = i5;
            if (this.o.length != i5) {
                this.o = new byte[i5];
            }
        }
        this.p = 0;
        this.t = 0L;
        this.q = 0;
        this.s = false;
    }

    @Override // defpackage.wc0
    public final void d() {
        int i2 = this.q;
        if (i2 > 0) {
            h(this.n, i2);
        }
        if (this.s) {
            return;
        }
        this.t += (long) (this.r / this.l);
    }

    @Override // defpackage.wc0
    public final void e() {
        this.m = false;
        this.r = 0;
        byte[] bArr = iya.f;
        this.n = bArr;
        this.o = bArr;
    }

    public final int g(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.k) {
                int i2 = this.l;
                return (iPosition / i2) * i2;
            }
        }
        return byteBuffer.limit();
    }

    public final void h(byte[] bArr, int i2) {
        f(i2).put(bArr, 0, i2).flip();
        if (i2 > 0) {
            this.s = true;
        }
    }

    public final void i(ByteBuffer byteBuffer, byte[] bArr, int i2) {
        int iMin = Math.min(byteBuffer.remaining(), this.r);
        int i3 = this.r - iMin;
        System.arraycopy(bArr, i2 - i3, this.o, 0, i3);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.o, i3, iMin);
    }

    @Override // defpackage.wc0, defpackage.f30
    public final boolean isActive() {
        return this.m;
    }

    @Override // defpackage.f30
    public final void queueInput(ByteBuffer byteBuffer) {
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.g.hasRemaining()) {
            int i2 = this.p;
            if (i2 == 0) {
                int iLimit = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.n.length));
                int iLimit2 = byteBuffer.limit() - 2;
                while (true) {
                    if (iLimit2 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    } else {
                        if (Math.abs((int) byteBuffer.getShort(iLimit2)) > this.k) {
                            int i3 = this.l;
                            iPosition = jl5.a(iLimit2, i3, i3, i3);
                            break;
                        }
                        iLimit2 -= 2;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.p = 1;
                } else {
                    byteBuffer.limit(iPosition);
                    int iRemaining = byteBuffer.remaining();
                    f(iRemaining).put(byteBuffer).flip();
                    if (iRemaining > 0) {
                        this.s = true;
                    }
                }
                byteBuffer.limit(iLimit);
            } else if (i2 == 1) {
                int iLimit3 = byteBuffer.limit();
                int iG = g(byteBuffer);
                int iPosition2 = iG - byteBuffer.position();
                byte[] bArr = this.n;
                int length = bArr.length;
                int i4 = this.q;
                int i5 = length - i4;
                if (iG >= iLimit3 || iPosition2 >= i5) {
                    int iMin = Math.min(iPosition2, i5);
                    byteBuffer.limit(byteBuffer.position() + iMin);
                    byteBuffer.get(this.n, this.q, iMin);
                    int i6 = this.q + iMin;
                    this.q = i6;
                    byte[] bArr2 = this.n;
                    if (i6 == bArr2.length) {
                        if (this.s) {
                            h(bArr2, this.r);
                            this.t += (long) ((this.q - (this.r * 2)) / this.l);
                        } else {
                            this.t += (long) ((i6 - this.r) / this.l);
                        }
                        i(byteBuffer, this.n, this.q);
                        this.q = 0;
                        this.p = 2;
                    }
                    byteBuffer.limit(iLimit3);
                } else {
                    h(bArr, i4);
                    this.q = 0;
                    this.p = 0;
                }
            } else {
                if (i2 != 2) {
                    g0.e();
                    return;
                }
                int iLimit4 = byteBuffer.limit();
                int iG2 = g(byteBuffer);
                byteBuffer.limit(iG2);
                this.t += (long) (byteBuffer.remaining() / this.l);
                i(byteBuffer, this.o, this.r);
                if (iG2 < iLimit4) {
                    h(this.o, this.r);
                    this.p = 0;
                    byteBuffer.limit(iLimit4);
                }
            }
        }
    }
}
