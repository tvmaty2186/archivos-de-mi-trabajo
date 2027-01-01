package io.ktor.client.plugins.sse;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"io/ktor/client/plugins/sse/SSEKt$SSE$2$2$clientSSESession$1$1", "Lio/ktor/client/plugins/sse/SSESessionWithDeserialization;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SSEKt$SSE$2$2$clientSSESession$1$1 implements SSESessionWithDeserialization {
    public final Function2 a;
    public final CoroutineContext b;

    public SSEKt$SSE$2$2$clientSSESession$1$1(Object obj, Function2 function2) {
        SSESession sSESession = (SSESession) obj;
        sSESession.d();
        this.a = function2;
        this.b = sSESession.getB();
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getB() {
        return this.b;
    }
}
