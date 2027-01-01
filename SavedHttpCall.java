package io.ktor.client.call;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.utils.io.ByteChannelCtorKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/call/SavedHttpCall;", "Lio/ktor/client/call/HttpClientCall;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SavedHttpCall extends HttpClientCall {
    public final byte[] f;
    public final boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SavedHttpCall(HttpClient httpClient, HttpRequest httpRequest, HttpResponse httpResponse, byte[] bArr) {
        super(httpClient);
        httpClient.getClass();
        bArr.getClass();
        this.f = bArr;
        this.b = new SavedHttpRequest(this, httpRequest);
        this.c = new SavedHttpResponse(this, bArr, httpResponse);
        UtilsKt.a(HttpMessagePropertiesKt.b(httpResponse), bArr.length, httpRequest.getB());
        this.g = true;
    }

    @Override // io.ktor.client.call.HttpClientCall
    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getG() {
        return this.g;
    }

    @Override // io.ktor.client.call.HttpClientCall
    public final Object g() {
        return ByteChannelCtorKt.a(this.f);
    }
}
