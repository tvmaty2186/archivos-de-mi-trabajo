package io.bidmachine.media3.exoplayer.video;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import defpackage.a4b;
import defpackage.c4b;
import defpackage.e4b;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements e4b {
    public static final /* synthetic */ int b = 0;
    public final a4b a;

    public VideoDecoderGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a4b a4bVar = new a4b(this);
        this.a = a4bVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(a4bVar);
        setRenderMode(0);
    }

    public void setOutputBuffer(c4b c4bVar) {
        a4b a4bVar = this.a;
        if (a4bVar.f.getAndSet(c4bVar) == null) {
            a4bVar.a.requestRender();
        } else {
            j2b.c();
        }
    }

    @Deprecated
    public e4b getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }
}
