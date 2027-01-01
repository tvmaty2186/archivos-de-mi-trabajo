package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface rb6 {
    void b(Bundle bundle);

    void c(int i2, long j);

    int d(MediaCodec.BufferInfo bufferInfo);

    void e(int i2, int i3, long j, int i4);

    MediaFormat f();

    void flush();

    ByteBuffer g(int i2);

    void h(Surface surface);

    int l();

    ByteBuffer m(int i2);

    void n(int i2);

    default boolean o(iy4 iy4Var) {
        return false;
    }

    void p();

    void q(int i2, vw1 vw1Var, long j, int i3);

    void r(rc6 rc6Var, Handler handler);

    void release();

    void setVideoScalingMode(int i2);
}
