package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface sb6 {
    void A(int i2, boolean z);

    void C(int i2, vw1 vw1Var, long j);

    void D(rc6 rc6Var, Handler handler);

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

    void release();

    void setVideoScalingMode(int i2);
}
