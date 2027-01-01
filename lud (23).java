package com.bytedance.sdk.openadsdk.dy.zb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
class lud implements sya {
    private static volatile lud ycx;

    private lud() {
    }

    public static lud ycx() {
        if (ycx == null) {
            synchronized (lud.class) {
                try {
                    if (ycx == null) {
                        ycx = new lud();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    @Override // com.bytedance.sdk.openadsdk.dy.zb.sya
    public void ycx(com.bytedance.sdk.openadsdk.dy.zb zbVar, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.dy.zb.sya
    public void ycx(com.bytedance.sdk.openadsdk.dy.zb zbVar) {
    }
}
