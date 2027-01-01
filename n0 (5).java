package com.tapjoy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n0 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ TJWebViewActivity.BridgeDelegate b;

    public n0(TJWebViewActivity.BridgeDelegate bridgeDelegate, boolean z) {
        this.b = bridgeDelegate;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TJWebViewActivity.this.c.setClickable(this.a);
    }
}
