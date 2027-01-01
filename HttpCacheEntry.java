package io.ktor.client.plugins.cache;

import io.ktor.client.call.SavedHttpCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.util.date.GMTDate;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/HttpCacheEntry;", "", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpCacheEntry {
    public final Map a;
    public final HttpResponse b;
    public final byte[] c;

    public HttpCacheEntry(GMTDate gMTDate, Map map, HttpResponse httpResponse, byte[] bArr) {
        gMTDate.getClass();
        this.a = map;
        this.b = httpResponse;
        this.c = bArr;
        Headers.Companion companion = Headers.a;
        HeadersBuilder headersBuilder = new HeadersBuilder(true);
        headersBuilder.e(httpResponse.getF3294h());
        headersBuilder.k();
    }

    public final HttpResponse a() {
        HttpResponse httpResponse = this.b;
        return new SavedHttpCall(httpResponse.getA().a, httpResponse.getA().e(), httpResponse, this.c).f();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof HttpCacheEntry)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return this.a.equals(((HttpCacheEntry) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
