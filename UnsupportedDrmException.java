package io.bidmachine.media3.exoplayer.drm;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class UnsupportedDrmException extends Exception {
    public static final int REASON_INSTANTIATION_ERROR = 2;
    public static final int REASON_UNSUPPORTED_SCHEME = 1;
    public final int reason;

    public UnsupportedDrmException(int i2) {
        this.reason = i2;
    }

    public UnsupportedDrmException(int i2, Exception exc) {
        super(exc);
        this.reason = i2;
    }
}
