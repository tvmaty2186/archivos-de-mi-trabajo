package com.facebook.react.devsupport;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ CxxInspectorPackagerConnection.WebSocketDelegate b;
    public final /* synthetic */ Serializable c;

    public /* synthetic */ c(String str, CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate) {
        this.b = webSocketDelegate;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Serializable serializable = this.c;
        CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate = this.b;
        switch (i2) {
            case 0:
                String message = ((Throwable) serializable).getMessage();
                if (message == null) {
                    message = "<Unknown error>";
                }
                webSocketDelegate.didFailWithError(null, message);
                webSocketDelegate.close();
                break;
            default:
                webSocketDelegate.didReceiveMessage((String) serializable);
                break;
        }
    }

    public /* synthetic */ c(Throwable th, CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate) {
        this.c = th;
        this.b = webSocketDelegate;
    }
}
