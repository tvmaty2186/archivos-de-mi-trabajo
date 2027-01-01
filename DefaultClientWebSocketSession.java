package io.ktor.client.plugins.websocket;

import defpackage.fb9;
import defpackage.m41;
import io.ktor.client.call.HttpClientCall;
import io.ktor.websocket.DefaultWebSocketSession;
import io.ktor.websocket.Frame;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/websocket/DefaultClientWebSocketSession;", "Lio/ktor/client/plugins/websocket/ClientWebSocketSession;", "Lio/ktor/websocket/DefaultWebSocketSession;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultClientWebSocketSession implements ClientWebSocketSession, DefaultWebSocketSession {
    public final /* synthetic */ DefaultWebSocketSession a;

    public DefaultClientWebSocketSession(HttpClientCall httpClientCall, DefaultWebSocketSession defaultWebSocketSession) {
        httpClientCall.getClass();
        this.a = defaultWebSocketSession;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final Object c(Continuation continuation) {
        return this.a.c(continuation);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final m41 d() {
        return this.a.d();
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getG() {
        return this.a.getG();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final void h0(long j) {
        this.a.h0(j);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final fb9 n() {
        return this.a.n();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final Object n0(Frame.Close close, Continuation continuation) {
        return this.a.n0(close, continuation);
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: s */
    public final long getA() {
        return this.a.getA();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public final void v0(List list) {
        list.getClass();
        this.a.v0(list);
    }
}
