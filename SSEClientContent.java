package io.ktor.client.plugins.sse;

import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.ContentType;
import io.ktor.http.HeaderValueWithParametersKt;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.InternalAPI;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/SSEClientContent;", "Lio/ktor/http/content/OutgoingContent$ContentWrapper;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SSEClientContent extends OutgoingContent.ContentWrapper {
    public final long b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final CoroutineContext f;
    public final HttpRequestBuilder g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HeadersImpl f3289h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSEClientContent(long j, boolean z, boolean z2, int i2, CoroutineContext coroutineContext, HttpRequestBuilder httpRequestBuilder, OutgoingContent outgoingContent) {
        super(outgoingContent);
        coroutineContext.getClass();
        httpRequestBuilder.getClass();
        outgoingContent.getClass();
        this.b = j;
        this.c = z;
        this.d = z2;
        this.e = i2;
        this.f = coroutineContext;
        this.g = httpRequestBuilder;
        HeadersBuilder headersBuilder = new HeadersBuilder(true);
        headersBuilder.e(outgoingContent.c());
        HttpHeaders.a.getClass();
        String str = HttpHeaders.b;
        ContentType.Text.a.getClass();
        ContentType contentType = ContentType.Text.c;
        Set set = HeaderValueWithParametersKt.a;
        str.getClass();
        contentType.getClass();
        headersBuilder.d(str, contentType.toString());
        headersBuilder.d(HttpHeaders.e, "no-store");
        this.f3289h = headersBuilder.k();
    }

    @Override // io.ktor.http.content.OutgoingContent.ContentWrapper, io.ktor.http.content.OutgoingContent
    public final Headers c() {
        return this.f3289h;
    }

    public final String toString() {
        return "SSEClientContent";
    }
}
