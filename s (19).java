package com.tapjoy;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ TJAdUnitJSBridge b;

    public s(TJAdUnitJSBridge tJAdUnitJSBridge, String str) {
        this.b = tJAdUnitJSBridge;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TJAdUnitJSBridge tJAdUnitJSBridge = this.b;
        TJSplitWebView tJSplitWebView = tJAdUnitJSBridge.c;
        String str = this.a;
        if (tJSplitWebView == null) {
            if (str != null) {
                tJAdUnitJSBridge.invokeJSCallback(str, Boolean.FALSE);
                return;
            }
            return;
        }
        if (str != null) {
            tJAdUnitJSBridge.invokeJSCallback(str, Boolean.TRUE);
        }
        TJAdUnitJSBridge tJAdUnitJSBridge2 = this.b;
        String str2 = tJAdUnitJSBridge2.splitWebViewCallbackID;
        if (str2 != null) {
            tJAdUnitJSBridge2.invokeJSCallback(str2, Boolean.TRUE);
            this.b.splitWebViewCallbackID = null;
        }
        ((ViewGroup) this.b.c.getParent()).removeView(this.b.c);
        this.b.c = null;
    }
}
