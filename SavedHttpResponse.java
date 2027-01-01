package io.ktor.client.call;

import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteChannelCtorKt;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/call/SavedHttpResponse;", "Lio/ktor/client/statement/HttpResponse;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SavedHttpResponse extends HttpResponse {
    public final SavedHttpCall a;
    public final byte[] b;
    public final HttpStatusCode c;
    public final HttpProtocolVersion d;
    public final GMTDate e;
    public final GMTDate f;
    public final Headers g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CoroutineContext f3283h;

    public SavedHttpResponse(SavedHttpCall savedHttpCall, byte[] bArr, HttpResponse httpResponse) {
        bArr.getClass();
        this.a = savedHttpCall;
        this.b = bArr;
        this.c = httpResponse.getC();
        this.d = httpResponse.getD();
        this.e = httpResponse.getE();
        this.f = httpResponse.getF();
        this.g = httpResponse.getE();
        this.f3283h = httpResponse.getF3283h();
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: a */
    public final ByteReadChannel getG() {
        return ByteChannelCtorKt.a(this.b);
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: b, reason: from getter */
    public final GMTDate getE() {
        return this.e;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: e, reason: from getter */
    public final GMTDate getF() {
        return this.f;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: f, reason: from getter */
    public final HttpStatusCode getC() {
        return this.c;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: g, reason: from getter */
    public final HttpProtocolVersion getD() {
        return this.d;
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getF3283h() {
        return this.f3283h;
    }

    @Override // io.ktor.http.HttpMessage
    /* JADX INFO: renamed from: getHeaders, reason: from getter */
    public final Headers getE() {
        return this.g;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: u0 */
    public final HttpClientCall getA() {
        return this.a;
    }
}
