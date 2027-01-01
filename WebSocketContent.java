package io.ktor.client.plugins.websocket;

import io.ktor.client.request.ClientUpgradeContent;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpHeaders;
import io.ktor.util.Base64Kt;
import io.ktor.util.CryptoKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/websocket/WebSocketContent;", "Lio/ktor/client/request/ClientUpgradeContent;", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebSocketContent extends ClientUpgradeContent {
    public final HeadersImpl b;

    public WebSocketContent() {
        String strA = Base64Kt.a(CryptoKt.a());
        HeadersBuilder headersBuilder = new HeadersBuilder(true);
        HttpHeaders.a.getClass();
        headersBuilder.d(HttpHeaders.D, "websocket");
        headersBuilder.d(HttpHeaders.f, "Upgrade");
        headersBuilder.d(HttpHeaders.z, strA);
        headersBuilder.d(HttpHeaders.A, "13");
        this.b = headersBuilder.k();
    }

    @Override // io.ktor.http.content.OutgoingContent
    public final Headers c() {
        return this.b;
    }

    public final String toString() {
        return "WebSocketContent";
    }
}
