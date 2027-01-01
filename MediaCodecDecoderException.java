package io.bidmachine.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import defpackage.jya;
import defpackage.yb6;
import io.bidmachine.media3.decoder.DecoderException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class MediaCodecDecoderException extends DecoderException {

    @Nullable
    public final yb6 codecInfo;

    @Nullable
    public final String diagnosticInfo;
    public final int errorCode;

    public MediaCodecDecoderException(Throwable th, @Nullable yb6 yb6Var) {
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(yb6Var == null ? null : yb6Var.a);
        super(sb.toString(), th);
        this.codecInfo = yb6Var;
        String diagnosticInfo = th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null;
        this.diagnosticInfo = diagnosticInfo;
        this.errorCode = jya.a >= 23 ? getErrorCodeV23(th) : jya.x(diagnosticInfo);
    }

    private static int getErrorCodeV23(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getErrorCode();
        }
        return 0;
    }
}
