package io.bidmachine.media3.exoplayer.video;

import android.view.Surface;
import androidx.annotation.Nullable;
import defpackage.yb6;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecDecoderException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class MediaCodecVideoDecoderException extends MediaCodecDecoderException {
    public final boolean isSurfaceValid;
    public final int surfaceIdentityHashCode;

    public MediaCodecVideoDecoderException(Throwable th, @Nullable yb6 yb6Var, @Nullable Surface surface) {
        super(th, yb6Var);
        this.surfaceIdentityHashCode = System.identityHashCode(surface);
        this.isSurfaceValid = surface == null || surface.isValid();
    }
}
