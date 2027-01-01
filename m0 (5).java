package com.tapjoy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m0 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ TJWebViewActivity.BridgeDelegate b;

    public m0(TJWebViewActivity.BridgeDelegate bridgeDelegate, boolean z) {
        this.b = bridgeDelegate;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.a;
        TJWebViewActivity.BridgeDelegate bridgeDelegate = this.b;
        if (z) {
            TJWebViewActivity.this.c.setVisibility(0);
        } else {
            TJWebViewActivity.this.c.setVisibility(4);
        }
    }
}
