package defpackage;

import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class q41 extends wc0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f3933i;
    public int[] j;

    @Override // defpackage.wc0
    public final b30 b(b30 b30Var) throws AudioProcessor$UnhandledAudioFormatException {
        int[] iArr = this.f3933i;
        if (iArr == null) {
            return b30.e;
        }
        int i2 = b30Var.c;
        int i3 = b30Var.b;
        if (i2 != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(b30Var);
        }
        boolean z = i3 != iArr.length;
        int i4 = 0;
        while (i4 < iArr.length) {
            int i5 = iArr[i4];
            if (i5 >= i3) {
                throw new AudioProcessor$UnhandledAudioFormatException(b30Var);
            }
            z |= i5 != i4;
            i4++;
        }
        return z ? new b30(b30Var.a, iArr.length, 2) : b30.e;
    }

    @Override // defpackage.wc0
    public final void c() {
        this.j = this.f3933i;
    }

    @Override // defpackage.wc0
    public final void e() {
        this.j = null;
        this.f3933i = null;
    }

    @Override // defpackage.f30
    public final void queueInput(ByteBuffer byteBuffer) {
        int[] iArr = this.j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferF = f(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i2 : iArr) {
                byteBufferF.putShort(byteBuffer.getShort((i2 * 2) + iPosition));
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferF.flip();
    }
}
