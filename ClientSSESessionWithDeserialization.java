package io.ktor.client.plugins.sse;

import io.ktor.client.call.HttpClientCall;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/ClientSSESessionWithDeserialization;", "Lio/ktor/client/plugins/sse/SSESessionWithDeserialization;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClientSSESessionWithDeserialization implements SSESessionWithDeserialization {
    public final /* synthetic */ SSEKt$SSE$2$2$clientSSESession$1$1 a;
    public final HttpClientCall b;

    public ClientSSESessionWithDeserialization(HttpClientCall httpClientCall, SSEKt$SSE$2$2$clientSSESession$1$1 sSEKt$SSE$2$2$clientSSESession$1$1) {
        httpClientCall.getClass();
        this.a = sSEKt$SSE$2$2$clientSSESession$1$1;
        this.b = httpClientCall;
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getB() {
        return this.a.b;
    }
}
