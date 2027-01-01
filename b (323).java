package com.facebook.react.devsupport;

import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements CxxInspectorPackagerConnection.IWebSocket {
    public final /* synthetic */ RealWebSocket a;

    public b(RealWebSocket realWebSocket) {
        this.a = realWebSocket;
    }

    @Override // com.facebook.react.devsupport.CxxInspectorPackagerConnection.IWebSocket, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close(1000, "End of session");
    }

    @Override // com.facebook.react.devsupport.CxxInspectorPackagerConnection.IWebSocket
    public final void send(String str) {
        str.getClass();
        this.a.send(str);
    }
}
