package com.cms.ad.sdk.net;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"calculateBackoffDelay", "", "retryCount", "", "cms-ad-sdk_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NetManagerKt {
    public static final long calculateBackoffDelay(int i2) {
        return ((long) Math.pow(2.0d, i2)) * 1000;
    }
}
