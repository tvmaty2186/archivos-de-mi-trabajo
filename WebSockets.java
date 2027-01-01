package io.ktor.client.plugins.websocket;

import defpackage.c81;
import defpackage.ema;
import defpackage.wq8;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.KtorDsl;
import io.ktor.websocket.WebSocketExtensionsConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lio/ktor/client/plugins/websocket/WebSockets;", "", "<init>", "()V", "Config", "Plugin", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebSockets {
    public static final Plugin c = new Plugin(0);
    public static final AttributeKey d;
    public final long a;
    public final WebSocketExtensionsConfig b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @KtorDsl
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/websocket/WebSockets$Config;", "", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Config {
        public final WebSocketExtensionsConfig a = new WebSocketExtensionsConfig();
        public final long b = 2147483647L;
    }

    static {
        ema emaVarC;
        c81 c81VarA = wq8.a(WebSockets.class);
        try {
            emaVarC = wq8.c(WebSockets.class);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        d = new AttributeKey("Websocket", new TypeInfo(c81VarA, emaVarC));
    }

    public WebSockets() {
        this(2147483647L, new WebSocketExtensionsConfig());
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/client/plugins/websocket/WebSockets$Plugin;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/websocket/WebSockets$Config;", "Lio/ktor/client/plugins/websocket/WebSockets;", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Plugin implements HttpClientPlugin<Config, WebSockets> {
        public /* synthetic */ Plugin(int i2) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final Object a(Function1 function1) {
            Config config = new Config();
            function1.invoke(config);
            return new WebSockets(config.b, config.a);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final void b(Object obj, HttpClient httpClient) {
            WebSockets webSockets = (WebSockets) obj;
            webSockets.getClass();
            httpClient.getClass();
            boolean zContains = httpClient.a.getE().contains(WebSocketExtensionsCapability.a);
            HttpRequestPipeline httpRequestPipeline = httpClient.e;
            HttpRequestPipeline.g.getClass();
            httpRequestPipeline.g(HttpRequestPipeline.k, new WebSockets$Plugin$install$1(zContains, webSockets, null));
            HttpResponsePipeline httpResponsePipeline = httpClient.f;
            HttpResponsePipeline.g.getClass();
            httpResponsePipeline.g(HttpResponsePipeline.j, new WebSockets$Plugin$install$2(webSockets, zContains, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: getKey */
        public final AttributeKey getC() {
            return WebSockets.d;
        }

        private Plugin() {
        }
    }

    public WebSockets(long j, WebSocketExtensionsConfig webSocketExtensionsConfig) {
        webSocketExtensionsConfig.getClass();
        this.a = j;
        this.b = webSocketExtensionsConfig;
    }
}
