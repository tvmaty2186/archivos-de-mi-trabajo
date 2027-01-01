package io.ktor.client.plugins.sse;

import defpackage.gr3;
import io.ktor.client.call.HttpClientCall;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/ClientSSESession;", "Lio/ktor/client/plugins/sse/SSESession;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClientSSESession implements SSESession {
    public final /* synthetic */ SSESession a;
    public final HttpClientCall b;

    public ClientSSESession(HttpClientCall httpClientCall, SSESession sSESession) {
        httpClientCall.getClass();
        sSESession.getClass();
        this.a = sSESession;
        this.b = httpClientCall;
    }

    @Override // io.ktor.client.plugins.sse.SSESession
    public final gr3 d() {
        return this.a.d();
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getB() {
        return this.a.getB();
    }
}
