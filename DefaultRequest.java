package io.ktor.client.plugins;

import defpackage.c81;
import defpackage.ema;
import defpackage.wq8;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.URLBuilder;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.KtorDsl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/DefaultRequest;", "", "Plugin", "DefaultRequestBuilder", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultRequest {
    public static final Plugin b = new Plugin(0);
    public static final AttributeKey c;
    public final Function1 a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @KtorDsl
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/DefaultRequest$DefaultRequestBuilder;", "Lio/ktor/http/HttpMessageBuilder;", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultRequestBuilder implements HttpMessageBuilder {
        public final HeadersBuilder a = new HeadersBuilder(true);
        public final URLBuilder b = new URLBuilder(0);
        public final Attributes c = AttributesJvmKt.a();

        @Override // io.ktor.http.HttpMessageBuilder
        /* JADX INFO: renamed from: getHeaders, reason: from getter */
        public final HeadersBuilder getA() {
            return this.a;
        }
    }

    static {
        ema emaVarC;
        c81 c81VarA = wq8.a(DefaultRequest.class);
        try {
            emaVarC = wq8.c(DefaultRequest.class);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        c = new AttributeKey("DefaultRequest", new TypeInfo(c81VarA, emaVarC));
    }

    public DefaultRequest(Function1 function1) {
        this.a = function1;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/client/plugins/DefaultRequest$Plugin;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/DefaultRequest$DefaultRequestBuilder;", "Lio/ktor/client/plugins/DefaultRequest;", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Plugin implements HttpClientPlugin<DefaultRequestBuilder, DefaultRequest> {
        public /* synthetic */ Plugin(int i2) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final Object a(Function1 function1) {
            return new DefaultRequest(function1);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final void b(Object obj, HttpClient httpClient) {
            DefaultRequest defaultRequest = (DefaultRequest) obj;
            defaultRequest.getClass();
            httpClient.getClass();
            HttpRequestPipeline httpRequestPipeline = httpClient.e;
            HttpRequestPipeline.g.getClass();
            httpRequestPipeline.g(HttpRequestPipeline.f3290h, new DefaultRequest$Plugin$install$1(defaultRequest, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: getKey */
        public final AttributeKey getC() {
            return DefaultRequest.c;
        }

        private Plugin() {
        }
    }
}
