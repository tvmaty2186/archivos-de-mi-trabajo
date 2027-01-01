package com.crazymaple.im.client;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0000¨\u0006\u0007"}, d2 = {"calculateServerTimeAtReceiptMs", "", "serverTimeMs", "networkWaitMs", "connectMs", "dnsMs", "roundTripNanos", "module_im_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class CmImApiClientKt {
    public static final long calculateServerTimeAtReceiptMs(long j, long j2, long j3, long j4, long j5) {
        if (j <= 0 || j5 < 0) {
            return 0L;
        }
        if (j2 < 0) {
            long j6 = j5 / 1000000;
            if (j3 < 0) {
                j3 = 0;
            }
            if (j4 < 0) {
                j4 = 0;
            }
            long j7 = j6 - (j3 + j4);
            j2 = j7 < 0 ? 0L : j7;
        }
        return (j2 / 2) + j;
    }
}
