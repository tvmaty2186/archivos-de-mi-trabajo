package io.ktor.client.request;

import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/request/HttpResponseData;", "", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpResponseData {
    public final HttpStatusCode a;
    public final GMTDate b;
    public final Headers c;
    public final HttpProtocolVersion d;
    public final Object e;
    public final CoroutineContext f;
    public final GMTDate g;

    public HttpResponseData(HttpStatusCode httpStatusCode, GMTDate gMTDate, Headers headers, HttpProtocolVersion httpProtocolVersion, Object obj, CoroutineContext coroutineContext) {
        httpStatusCode.getClass();
        gMTDate.getClass();
        headers.getClass();
        httpProtocolVersion.getClass();
        obj.getClass();
        coroutineContext.getClass();
        this.a = httpStatusCode;
        this.b = gMTDate;
        this.c = headers;
        this.d = httpProtocolVersion;
        this.e = obj;
        this.f = coroutineContext;
        this.g = DateJvmKt.b(null);
    }

    public final String toString() {
        return "HttpResponseData=(statusCode=" + this.a + ')';
    }
}
