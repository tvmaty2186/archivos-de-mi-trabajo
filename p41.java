package defpackage;

import io.bidmachine.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class p41 extends vc0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f3854i;
    public int[] j;

    @Override // defpackage.vc0
    public final c30 b(c30 c30Var) throws AudioProcessor$UnhandledAudioFormatException {
        int i2 = c30Var.c;
        int[] iArr = this.f3854i;
        if (iArr == null) {
            return c30.e;
        }
        int i3 = c30Var.b;
        if (i2 != 2 && i2 != 4) {
            throw new AudioProcessor$UnhandledAudioFormatException(c30Var);
        }
        boolean z = i3 != iArr.length;
        int i4 = 0;
        while (i4 < iArr.length) {
            int i5 = iArr[i4];
            if (i5 >= i3) {
                throw new AudioProcessor$UnhandledAudioFormatException("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", c30Var);
            }
            z |= i5 != i4;
            i4++;
        }
        return z ? new c30(c30Var.a, iArr.length, i2) : c30.e;
    }

    @Override // defpackage.vc0
    public final void c() {
        this.j = this.f3854i;
    }

    @Override // defpackage.vc0
    public final void e() {
        this.j = null;
        this.f3854i = null;
    }

    @Override // defpackage.e30
    public final void queueInput(ByteBuffer byteBuffer) {
        int[] iArr = this.j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferF = f(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i2 : iArr) {
                int iT = (jya.t(this.b.c) * i2) + iPosition;
                int i3 = this.b.c;
                if (i3 == 2) {
                    byteBufferF.putShort(byteBuffer.getShort(iT));
                } else {
                    if (i3 != 4) {
                        cp.h(this.b.c, "Unexpected encoding: ");
                        return;
                    }
                    byteBufferF.putFloat(byteBuffer.getFloat(iT));
                }
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferF.flip();
    }
}
