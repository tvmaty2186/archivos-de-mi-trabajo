package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class e4a implements rb6 {
    public final MediaCodec a;
    public final x26 b;

    public e4a(MediaCodec mediaCodec, x26 x26Var) {
        this.a = mediaCodec;
        this.b = x26Var;
        if (jya.a < 35 || x26Var == null) {
            return;
        }
        x26Var.a(mediaCodec);
    }

    @Override // defpackage.rb6
    public final void b(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // defpackage.rb6
    public final void c(int i2, long j) {
        this.a.releaseOutputBuffer(i2, j);
    }

    @Override // defpackage.rb6
    public final int d(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // defpackage.rb6
    public final void e(int i2, int i3, long j, int i4) {
        this.a.queueInputBuffer(i2, 0, i3, j, i4);
    }

    @Override // defpackage.rb6
    public final MediaFormat f() {
        return this.a.getOutputFormat();
    }

    @Override // defpackage.rb6
    public final void flush() {
        this.a.flush();
    }

    @Override // defpackage.rb6
    public final ByteBuffer g(int i2) {
        return this.a.getInputBuffer(i2);
    }

    @Override // defpackage.rb6
    public final void h(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // defpackage.rb6
    public final int l() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // defpackage.rb6
    public final ByteBuffer m(int i2) {
        return this.a.getOutputBuffer(i2);
    }

    @Override // defpackage.rb6
    public final void n(int i2) {
        this.a.releaseOutputBuffer(i2, false);
    }

    @Override // defpackage.rb6
    public final void p() {
        this.a.detachOutputSurface();
    }

    @Override // defpackage.rb6
    public final void q(int i2, vw1 vw1Var, long j, int i3) {
        this.a.queueSecureInputBuffer(i2, 0, vw1Var.f4426i, j, i3);
    }

    @Override // defpackage.rb6
    public final void r(rc6 rc6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new b10(this, rc6Var, 1), handler);
    }

    @Override // defpackage.rb6
    public final void release() {
        x26 x26Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i2 = jya.a;
            if (i2 >= 30 && i2 < 33) {
                mediaCodec.stop();
            }
        } finally {
            if (jya.a >= 35 && x26Var != null) {
                x26Var.c(mediaCodec);
            }
            mediaCodec.release();
        }
    }

    @Override // defpackage.rb6
    public final void setVideoScalingMode(int i2) {
        this.a.setVideoScalingMode(i2);
    }
}
