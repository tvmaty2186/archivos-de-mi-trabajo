package io.ktor.client.plugins.api;

import defpackage.u44;
import defpackage.ws1;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.plugins.HttpSend;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002*\u0012&\u0012$\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lio/ktor/client/plugins/api/Send;", "Lio/ktor/client/plugins/api/ClientHook;", "Lkotlin/Function3;", "Lio/ktor/client/plugins/api/Send$Sender;", "Lio/ktor/client/request/HttpRequestBuilder;", "Lkotlin/coroutines/Continuation;", "Lio/ktor/client/call/HttpClientCall;", "", "<init>", "()V", "Sender", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Send implements ClientHook<u44> {
    public static final Send a = new Send();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/api/Send$Sender;", "Lws1;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Sender implements ws1 {
        public final io.ktor.client.plugins.Sender a;
        public final CoroutineContext b;

        public Sender(io.ktor.client.plugins.Sender sender, CoroutineContext coroutineContext) {
            sender.getClass();
            coroutineContext.getClass();
            this.a = sender;
            this.b = coroutineContext;
        }

        @Override // defpackage.ws1
        /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
        public final CoroutineContext getE() {
            return this.b;
        }
    }

    private Send() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.client.plugins.api.ClientHook
    public final void a(HttpClient httpClient, SuspendLambda suspendLambda) {
        httpClient.getClass();
        HttpSend httpSend = (HttpSend) HttpClientPluginKt.a(httpClient, HttpSend.b);
        httpSend.a.add(new Send$install$1((u44) suspendLambda, httpClient, null));
    }
}
