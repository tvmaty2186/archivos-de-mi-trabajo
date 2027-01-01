package io.ktor.client.statement;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpResponseData;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.InternalAPI;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/statement/DefaultHttpResponse;", "Lio/ktor/client/statement/HttpResponse;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultHttpResponse extends HttpResponse {
    public final HttpClientCall a;
    public final CoroutineContext b;
    public final HttpStatusCode c;
    public final HttpProtocolVersion d;
    public final GMTDate e;
    public final GMTDate f;
    public final ByteReadChannel g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Headers f3294h;

    public DefaultHttpResponse(HttpClientCall httpClientCall, HttpResponseData httpResponseData) {
        httpResponseData.getClass();
        this.a = httpClientCall;
        this.b = httpResponseData.f;
        this.c = httpResponseData.a;
        this.d = httpResponseData.d;
        this.e = httpResponseData.b;
        this.f = httpResponseData.g;
        Object obj = httpResponseData.e;
        ByteReadChannel byteReadChannel = obj instanceof ByteReadChannel ? (ByteReadChannel) obj : null;
        if (byteReadChannel == null) {
            ByteReadChannel.a.getClass();
            byteReadChannel = ByteReadChannel.Companion.b;
        }
        this.g = byteReadChannel;
        this.f3294h = httpResponseData.c;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ByteReadChannel getG() {
        return this.g;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: b, reason: from getter */
    public final GMTDate getC() {
        return this.e;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: e, reason: from getter */
    public final GMTDate getD() {
        return this.f;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: f, reason: from getter */
    public final HttpStatusCode getA() {
        return this.c;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: g, reason: from getter */
    public final HttpProtocolVersion getB() {
        return this.d;
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getB() {
        return this.b;
    }

    @Override // io.ktor.http.HttpMessage
    /* JADX INFO: renamed from: getHeaders, reason: from getter */
    public final Headers getD() {
        return this.f3294h;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: u0, reason: from getter */
    public final HttpClientCall getA() {
        return this.a;
    }
}
