package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;
import defpackage.iya;
import defpackage.xb6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class MediaCodecDecoderException extends DecoderException {

    @Nullable
    public final xb6 codecInfo;

    @Nullable
    public final String diagnosticInfo;

    public MediaCodecDecoderException(Throwable th, @Nullable xb6 xb6Var) {
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(xb6Var == null ? null : xb6Var.a);
        super(sb.toString(), th);
        this.codecInfo = xb6Var;
        this.diagnosticInfo = iya.a >= 21 ? getDiagnosticInfoV21(th) : null;
    }

    @Nullable
    private static String getDiagnosticInfoV21(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}
