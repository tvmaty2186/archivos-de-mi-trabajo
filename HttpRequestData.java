package io.ktor.client.request;

import defpackage.j2a;
import defpackage.xh5;
import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.engine.HttpClientEngineCapabilityKt;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/request/HttpRequestData;", "", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpRequestData {
    public final Url a;
    public final HttpMethod b;
    public final HeadersImpl c;
    public final OutgoingContent d;
    public final xh5 e;
    public final Attributes f;
    public final Set g;

    public HttpRequestData(Url url, HttpMethod httpMethod, HeadersImpl headersImpl, OutgoingContent outgoingContent, j2a j2aVar, Attributes attributes) {
        Set setKeySet;
        httpMethod.getClass();
        j2aVar.getClass();
        attributes.getClass();
        this.a = url;
        this.b = httpMethod;
        this.c = headersImpl;
        this.d = outgoingContent;
        this.e = j2aVar;
        this.f = attributes;
        Map map = (Map) attributes.e(HttpClientEngineCapabilityKt.a);
        this.g = (map == null || (setKeySet = map.keySet()) == null) ? EmptySet.INSTANCE : setKeySet;
    }

    public final Object a(HttpClientEngineCapability httpClientEngineCapability) {
        httpClientEngineCapability.getClass();
        Map map = (Map) this.f.e(HttpClientEngineCapabilityKt.a);
        if (map != null) {
            return map.get(httpClientEngineCapability);
        }
        return null;
    }

    public final String toString() {
        return "HttpRequestData(url=" + this.a + ", method=" + this.b + ')';
    }
}
