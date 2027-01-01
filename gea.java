package defpackage;

import com.facebook.g0;
import io.bidmachine.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class gea extends vc0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f2855i = Float.floatToIntBits(Float.NaN);

    public static void g(int i2, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i2) * 4.656612875245797E-10d));
        if (iFloatToIntBits == f2855i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // defpackage.vc0
    public final c30 b(c30 c30Var) throws AudioProcessor$UnhandledAudioFormatException {
        int i2 = c30Var.c;
        if (i2 == 21 || i2 == 1342177280 || i2 == 22 || i2 == 1610612736 || i2 == 4) {
            return i2 != 4 ? new c30(c30Var.a, c30Var.b, 4) : c30.e;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(c30Var);
    }

    @Override // defpackage.e30
    public final void queueInput(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferF;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        int i3 = this.b.c;
        if (i3 == 21) {
            byteBufferF = f((i2 / 3) * 4);
            while (iPosition < iLimit) {
                g(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferF);
                iPosition += 3;
            }
        } else if (i3 == 22) {
            byteBufferF = f(i2);
            while (iPosition < iLimit) {
                g((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferF);
                iPosition += 4;
            }
        } else if (i3 == 1342177280) {
            byteBufferF = f((i2 / 3) * 4);
            while (iPosition < iLimit) {
                g(((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferF);
                iPosition += 3;
            }
        } else {
            if (i3 != 1610612736) {
                g0.e();
                return;
            }
            byteBufferF = f(i2);
            while (iPosition < iLimit) {
                g((byteBuffer.get(iPosition + 3) & 255) | ((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferF);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferF.flip();
    }
}
