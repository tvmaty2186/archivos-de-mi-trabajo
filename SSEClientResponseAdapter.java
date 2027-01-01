package io.ktor.client.request;

import io.ktor.utils.io.InternalAPI;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/request/SSEClientResponseAdapter;", "Lio/ktor/client/request/ResponseAdapter;", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SSEClientResponseAdapter implements ResponseAdapter {
    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0074, code lost:
    
        if (r2.equals(io.ktor.http.HttpStatusCode.f) != false) goto L22;
     */
    @Override // io.ktor.client.request.ResponseAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.ktor.client.plugins.sse.DefaultClientSSESession a(io.ktor.client.request.HttpRequestData r1, io.ktor.http.HttpStatusCode r2, io.ktor.http.HeadersImpl r3, io.ktor.utils.io.ByteReadChannel r4, io.ktor.http.content.OutgoingContent r5, kotlin.coroutines.CoroutineContext r6) throws io.ktor.http.BadContentTypeFormatException {
        /*
            r0 = this;
            r1.getClass()
            r4.getClass()
            r5.getClass()
            r6.getClass()
            io.ktor.http.HttpHeaders r0 = io.ktor.http.HttpHeaders.a
            r0.getClass()
            java.lang.String r0 = io.ktor.http.HttpHeaders.k
            java.lang.String r0 = r3.get(r0)
            r3 = 0
            if (r0 == 0) goto L24
            io.ktor.http.ContentType$Companion r6 = io.ktor.http.ContentType.f
            r6.getClass()
            io.ktor.http.ContentType r0 = io.ktor.http.ContentType.Companion.a(r0)
            goto L25
        L24:
            r0 = r3
        L25:
            io.ktor.util.AttributeKey r6 = io.ktor.client.request.HttpRequestKt.a
            io.ktor.http.content.OutgoingContent r6 = r1.d
            boolean r6 = r6 instanceof io.ktor.client.plugins.sse.SSEClientContent
            if (r6 == 0) goto L7e
            io.ktor.util.Attributes r1 = r1.f
            io.ktor.util.AttributeKey r6 = io.ktor.client.plugins.sse.SSEKt.d
            java.lang.Object r1 = r1.e(r6)
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.Intrinsics.b(r1, r6)
            if (r1 != 0) goto L7e
            io.ktor.http.HttpStatusCode$Companion r1 = io.ktor.http.HttpStatusCode.c
            r1.getClass()
            io.ktor.http.HttpStatusCode r1 = io.ktor.http.HttpStatusCode.e
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L6e
            if (r0 == 0) goto L60
            java.util.List r1 = r0.b
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L55
            goto L61
        L55:
            io.ktor.http.ContentType r1 = new io.ktor.http.ContentType
            java.lang.String r6 = r0.d
            java.lang.String r0 = r0.e
            r1.<init>(r6, r0)
            r0 = r1
            goto L61
        L60:
            r0 = r3
        L61:
            io.ktor.http.ContentType$Text r1 = io.ktor.http.ContentType.Text.a
            r1.getClass()
            io.ktor.http.ContentType r1 = io.ktor.http.ContentType.Text.c
            boolean r0 = kotlin.jvm.internal.Intrinsics.b(r0, r1)
            if (r0 != 0) goto L76
        L6e:
            io.ktor.http.HttpStatusCode r0 = io.ktor.http.HttpStatusCode.f
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L7e
        L76:
            io.ktor.client.plugins.sse.SSEClientContent r5 = (io.ktor.client.plugins.sse.SSEClientContent) r5
            io.ktor.client.plugins.sse.DefaultClientSSESession r0 = new io.ktor.client.plugins.sse.DefaultClientSSESession
            r0.<init>(r5, r4)
            return r0
        L7e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.request.SSEClientResponseAdapter.a(io.ktor.client.request.HttpRequestData, io.ktor.http.HttpStatusCode, io.ktor.http.HeadersImpl, io.ktor.utils.io.ByteReadChannel, io.ktor.http.content.OutgoingContent, kotlin.coroutines.CoroutineContext):io.ktor.client.plugins.sse.DefaultClientSSESession");
    }
}
