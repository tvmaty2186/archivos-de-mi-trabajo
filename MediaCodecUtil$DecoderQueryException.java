package io.bidmachine.media3.exoplayer.mediacodec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class MediaCodecUtil$DecoderQueryException extends Exception {
    private MediaCodecUtil$DecoderQueryException(Throwable th) {
        super("Failed to query underlying media codecs", th);
    }
}
