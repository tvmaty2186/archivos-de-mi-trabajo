package defpackage;

import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xka extends wc0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4570i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m;
    public int n;
    public long o;

    @Override // defpackage.wc0
    public final b30 b(b30 b30Var) throws AudioProcessor$UnhandledAudioFormatException {
        if (b30Var.c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(b30Var);
        }
        this.k = true;
        return (this.f4570i == 0 && this.j == 0) ? b30.e : b30Var;
    }

    @Override // defpackage.wc0
    public final void c() {
        if (this.k) {
            this.k = false;
            int i2 = this.j;
            int i3 = this.b.d;
            this.m = new byte[i2 * i3];
            this.l = this.f4570i * i3;
        }
        this.n = 0;
    }

    @Override // defpackage.wc0
    public final void d() {
        if (this.k) {
            int i2 = this.n;
            if (i2 > 0) {
                this.o += (long) (i2 / this.b.d);
            }
            this.n = 0;
        }
    }

    @Override // defpackage.wc0
    public final void e() {
        this.m = iya.f;
    }

    @Override // defpackage.wc0, defpackage.f30
    public final ByteBuffer getOutput() {
        int i2;
        if (super.isEnded() && (i2 = this.n) > 0) {
            f(i2).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.getOutput();
    }

    @Override // defpackage.wc0, defpackage.f30
    public final boolean isEnded() {
        return super.isEnded() && this.n == 0;
    }

    @Override // defpackage.f30
    public final void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        if (i2 == 0) {
            return;
        }
        int iMin = Math.min(i2, this.l);
        this.o += (long) (iMin / this.b.d);
        this.l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.l > 0) {
            return;
        }
        int i3 = i2 - iMin;
        int length = (this.n + i3) - this.m.length;
        ByteBuffer byteBufferF = f(length);
        int iH = iya.h(length, 0, this.n);
        byteBufferF.put(this.m, 0, iH);
        int iH2 = iya.h(length - iH, 0, i3);
        byteBuffer.limit(byteBuffer.position() + iH2);
        byteBufferF.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i4 = i3 - iH2;
        int i5 = this.n - iH;
        this.n = i5;
        byte[] bArr = this.m;
        System.arraycopy(bArr, iH, bArr, 0, i5);
        byteBuffer.get(this.m, this.n, i4);
        this.n += i4;
        byteBufferF.flip();
    }
}
