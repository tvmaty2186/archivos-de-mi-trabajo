package com.bytedance.sdk.openadsdk.api;

import com.bytedance.sdk.openadsdk.common.ul;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface PAGLoadListener<Ad> extends ul {
    void onAdLoaded(Ad ad);

    @Override // com.bytedance.sdk.openadsdk.common.ul
    void onError(int i2, String str);
}
