package com.bytedance.sdk.openadsdk.api.open;

import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class PAGAppOpenRequest extends PAGRequest {
    private int ycx;

    public int getTimeout() {
        return this.ycx;
    }

    public void setTimeout(int i2) {
        this.ycx = i2;
    }
}
