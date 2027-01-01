package io.opencensus.trace.export;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public enum SampledSpanStore$LatencyBucketBoundaries {
    ZERO_MICROSx10(0, 10000),
    MICROSx10_MICROSx100(10000, 100000),
    MICROSx100_MILLIx1(100000, 1000000),
    MILLIx1_MILLIx10(1000000, 10000000),
    MILLIx10_MILLIx100(10000000, 100000000),
    MILLIx100_SECONDx1(100000000, C.NANOS_PER_SECOND),
    SECONDx1_SECONDx10(C.NANOS_PER_SECOND, 10000000000L),
    SECONDx10_SECONDx100(10000000000L, 100000000000L),
    SECONDx100_MAX(100000000000L, Long.MAX_VALUE);

    private final long latencyLowerNs;
    private final long latencyUpperNs;

    SampledSpanStore$LatencyBucketBoundaries(long j, long j2) {
        this.latencyLowerNs = j;
        this.latencyUpperNs = j2;
    }

    public long getLatencyLowerNs() {
        return this.latencyLowerNs;
    }

    public long getLatencyUpperNs() {
        return this.latencyUpperNs;
    }
}
