package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import defpackage.b4b;
import defpackage.d4b;
import defpackage.f4b;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements f4b {
    public static final /* synthetic */ int b = 0;
    public final b4b a;

    public VideoDecoderGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        b4b b4bVar = new b4b(this);
        this.a = b4bVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(b4bVar);
        setRenderMode(0);
    }

    public void setOutputBuffer(d4b d4bVar) {
        b4b b4bVar = this.a;
        if (b4bVar.f.getAndSet(d4bVar) == null) {
            b4bVar.a.requestRender();
        } else {
            j2b.c();
        }
    }

    @Deprecated
    public f4b getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }
}
