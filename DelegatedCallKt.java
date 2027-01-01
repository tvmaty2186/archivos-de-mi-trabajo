package io.ktor.client.call;

import io.ktor.client.HttpClient;
import io.ktor.http.Headers;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DelegatedCallKt {
    public static DelegatedCall a(HttpClientCall httpClientCall, Function1 function1) {
        Headers d = httpClientCall.f().getD();
        httpClientCall.getClass();
        d.getClass();
        HttpClient httpClient = httpClientCall.a;
        httpClient.getClass();
        DelegatedCall delegatedCall = new DelegatedCall(httpClient);
        delegatedCall.b = new DelegatedRequest(delegatedCall, httpClientCall.e());
        delegatedCall.c = new DelegatedResponse(delegatedCall, httpClientCall.f(), function1, d);
        return delegatedCall;
    }
}
