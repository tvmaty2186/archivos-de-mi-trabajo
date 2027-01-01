package io.ktor.client.request;

import io.ktor.client.call.HttpClientCall;
import io.ktor.http.Headers;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import io.ktor.utils.io.InternalAPI;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/request/DefaultHttpRequest;", "Lio/ktor/client/request/HttpRequest;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class DefaultHttpRequest implements HttpRequest {
    public final HttpClientCall a;
    public final HttpMethod b;
    public final Url c;
    public final OutgoingContent d;
    public final HeadersImpl e;
    public final Attributes f;

    public DefaultHttpRequest(HttpClientCall httpClientCall, HttpRequestData httpRequestData) {
        httpRequestData.getClass();
        this.a = httpClientCall;
        this.b = httpRequestData.b;
        this.c = httpRequestData.a;
        this.d = httpRequestData.d;
        this.e = httpRequestData.c;
        this.f = httpRequestData.f;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getAttributes, reason: from getter */
    public final Attributes getC() {
        return this.f;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getContent, reason: from getter */
    public final OutgoingContent getD() {
        return this.d;
    }

    @Override // io.ktor.client.request.HttpRequest, defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getF3283h() {
        return this.a.getF3283h();
    }

    @Override // io.ktor.http.HttpMessage
    /* JADX INFO: renamed from: getHeaders */
    public final Headers getE() {
        return this.e;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getMethod, reason: from getter */
    public final HttpMethod getA() {
        return this.b;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getUrl, reason: from getter */
    public final Url getB() {
        return this.c;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: u0, reason: from getter */
    public final HttpClientCall getA() {
        return this.a;
    }
}
