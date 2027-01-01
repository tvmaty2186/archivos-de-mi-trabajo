package io.ktor.client.plugins.cache;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestData;
import io.ktor.http.Headers;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/RequestForCache;", "Lio/ktor/client/request/HttpRequest;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class RequestForCache implements HttpRequest {
    public final HttpMethod a;
    public final Url b;
    public final Attributes c;
    public final OutgoingContent d;
    public final Headers e;

    public RequestForCache(HttpRequestData httpRequestData) {
        this.a = httpRequestData.b;
        this.b = httpRequestData.a;
        this.c = httpRequestData.f;
        this.d = httpRequestData.d;
        this.e = httpRequestData.c;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getAttributes, reason: from getter */
    public final Attributes getC() {
        return this.c;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getContent, reason: from getter */
    public final OutgoingContent getD() {
        return this.d;
    }

    @Override // io.ktor.client.request.HttpRequest, defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getF3283h() {
        getA();
        throw null;
    }

    @Override // io.ktor.http.HttpMessage
    /* JADX INFO: renamed from: getHeaders, reason: from getter */
    public final Headers getE() {
        return this.e;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getMethod, reason: from getter */
    public final HttpMethod getA() {
        return this.a;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getUrl, reason: from getter */
    public final Url getB() {
        return this.b;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: u0 */
    public final HttpClientCall getA() {
        throw new IllegalStateException("This request has no call");
    }
}
