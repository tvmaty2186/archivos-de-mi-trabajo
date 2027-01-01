package io.ktor.client.call;

import io.ktor.client.request.HttpRequest;
import io.ktor.http.Headers;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/call/DelegatedRequest;", "Lio/ktor/client/request/HttpRequest;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DelegatedRequest implements HttpRequest {
    public final /* synthetic */ HttpRequest a;
    public final DelegatedCall b;

    public DelegatedRequest(DelegatedCall delegatedCall, HttpRequest httpRequest) {
        this.a = httpRequest;
        this.b = delegatedCall;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getAttributes */
    public final Attributes getF() {
        return this.a.getF();
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getContent */
    public final OutgoingContent getD() {
        return this.a.getD();
    }

    @Override // io.ktor.client.request.HttpRequest, defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getB() {
        return this.a.getB();
    }

    @Override // io.ktor.http.HttpMessage
    /* JADX INFO: renamed from: getHeaders */
    public final Headers getD() {
        return this.a.getD();
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getMethod */
    public final HttpMethod getB() {
        return this.a.getB();
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getUrl */
    public final Url getC() {
        return this.a.getC();
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: u0 */
    public final HttpClientCall getA() {
        return this.b;
    }
}
