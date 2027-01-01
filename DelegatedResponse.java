package io.ktor.client.call;

import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/call/DelegatedResponse;", "Lio/ktor/client/statement/HttpResponse;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DelegatedResponse extends HttpResponse {
    public final DelegatedCall a;
    public final HttpResponse b;
    public final Function1 c;
    public final Headers d;
    public final CoroutineContext e;

    public DelegatedResponse(DelegatedCall delegatedCall, HttpResponse httpResponse, Function1 function1, Headers headers) {
        this.a = delegatedCall;
        this.b = httpResponse;
        this.c = function1;
        this.d = headers;
        this.e = httpResponse.getE();
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: a */
    public final ByteReadChannel getG() {
        return (ByteReadChannel) this.c.invoke(this.b);
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: b */
    public final GMTDate getC() {
        return this.b.getC();
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: e */
    public final GMTDate getD() {
        return this.b.getD();
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: f */
    public final HttpStatusCode getA() {
        return this.b.getA();
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: g */
    public final HttpProtocolVersion getB() {
        return this.b.getB();
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getE() {
        return this.e;
    }

    @Override // io.ktor.http.HttpMessage
    /* JADX INFO: renamed from: getHeaders, reason: from getter */
    public final Headers getD() {
        return this.d;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: u0 */
    public final HttpClientCall getA() {
        return this.a;
    }
}
