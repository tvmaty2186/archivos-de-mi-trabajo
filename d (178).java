package com.facebook.react.devsupport;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ CxxInspectorPackagerConnection.WebSocketDelegate b;

    public /* synthetic */ d(CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate, int i2) {
        this.a = i2;
        this.b = webSocketDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate = this.b;
        switch (i2) {
            case 0:
                webSocketDelegate.didClose();
                webSocketDelegate.close();
                break;
            default:
                webSocketDelegate.didOpen();
                break;
        }
    }
}
