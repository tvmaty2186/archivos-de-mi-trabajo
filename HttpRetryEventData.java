package io.ktor.client.plugins;

import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/HttpRetryEventData;", "", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpRetryEventData {
    public final HttpRequestBuilder a;
    public final int b;
    public final HttpResponse c;

    public HttpRetryEventData(HttpRequestBuilder httpRequestBuilder, int i2, HttpResponse httpResponse, Throwable th) {
        httpRequestBuilder.getClass();
        this.a = httpRequestBuilder;
        this.b = i2;
        this.c = httpResponse;
    }
}
