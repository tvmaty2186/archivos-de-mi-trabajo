package io.bidmachine.media3.exoplayer.source;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.bxb;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ClippingMediaSource$IllegalClippingException extends IOException {
    public static final int REASON_INVALID_PERIOD_COUNT = 0;
    public static final int REASON_NOT_SEEKABLE_TO_START = 1;
    public static final int REASON_START_EXCEEDS_END = 2;
    public final int reason;

    public ClippingMediaSource$IllegalClippingException(int i2, long j, long j2) {
        super("Illegal clipping: " + getReasonDescription(i2, j, j2));
        this.reason = i2;
    }

    private static String getReasonDescription(int i2, long j, long j2) {
        if (i2 == 0) {
            return "invalid period count";
        }
        if (i2 == 1) {
            return "not seekable to start";
        }
        if (i2 != 2) {
            return "unknown";
        }
        bxb.m((j == C.TIME_UNSET || j2 == C.TIME_UNSET) ? false : true);
        return "start exceeds end. Start time: " + j + ", End time: " + j2;
    }

    public ClippingMediaSource$IllegalClippingException(int i2) {
        this(i2, C.TIME_UNSET, C.TIME_UNSET);
    }
}
