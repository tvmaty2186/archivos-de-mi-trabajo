package io.ktor.client.plugins;

import defpackage.abc;
import defpackage.c81;
import defpackage.ema;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o52;
import defpackage.u44;
import defpackage.wq8;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.KtorDsl;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/client/plugins/HttpSend;", "", "Config", "Plugin", "InterceptedSender", "DefaultSender", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpSend {
    public static final Plugin b = new Plugin(0);
    public static final AttributeKey c;
    public final ArrayList a = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @KtorDsl
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/HttpSend$Config;", "", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Config {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/HttpSend$DefaultSender;", "Lio/ktor/client/plugins/Sender;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultSender implements Sender {
        public final HttpClient a;
        public int b;
        public HttpClientCall c;

        public DefaultSender(HttpClient httpClient) {
            httpClient.getClass();
            this.a = httpClient;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // io.ktor.client.plugins.Sender
        public final Object a(HttpRequestBuilder httpRequestBuilder, ContinuationImpl continuationImpl) {
            HttpSend$DefaultSender$execute$1 httpSend$DefaultSender$execute$1;
            if (continuationImpl instanceof HttpSend$DefaultSender$execute$1) {
                httpSend$DefaultSender$execute$1 = (HttpSend$DefaultSender$execute$1) continuationImpl;
                int i2 = httpSend$DefaultSender$execute$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    httpSend$DefaultSender$execute$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    httpSend$DefaultSender$execute$1 = new HttpSend$DefaultSender$execute$1(this, continuationImpl);
                }
            } else {
                httpSend$DefaultSender$execute$1 = new HttpSend$DefaultSender$execute$1(this, continuationImpl);
            }
            Object objA = httpSend$DefaultSender$execute$1.result;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i3 = httpSend$DefaultSender$execute$1.label;
            if (i3 == 0) {
                b.b(objA);
                HttpClientCall httpClientCall = this.c;
                if (httpClientCall != null) {
                    abc.m(httpClientCall, null);
                }
                int i4 = this.b;
                if (i4 >= 20) {
                    throw new SendCountExceedException("Max send count 20 exceeded. Consider increasing the property maxSendCount if more is required.");
                }
                this.b = i4 + 1;
                HttpSendPipeline httpSendPipeline = this.a.g;
                Object obj = httpRequestBuilder.d;
                httpSend$DefaultSender$execute$1.label = 1;
                objA = httpSendPipeline.a(httpRequestBuilder, obj, httpSend$DefaultSender$execute$1);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(objA);
            }
            HttpClientCall httpClientCall2 = objA instanceof HttpClientCall ? (HttpClientCall) objA : null;
            if (httpClientCall2 != null) {
                this.c = httpClientCall2;
                return httpClientCall2;
            }
            o52.g(objA, "Failed to execute send pipeline. Expected [HttpClientCall], but received ");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/HttpSend$InterceptedSender;", "Lio/ktor/client/plugins/Sender;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InterceptedSender implements Sender {
        public final u44 a;
        public final Sender b;

        public InterceptedSender(u44 u44Var, Sender sender) {
            u44Var.getClass();
            this.a = u44Var;
            this.b = sender;
        }

        @Override // io.ktor.client.plugins.Sender
        public final Object a(HttpRequestBuilder httpRequestBuilder, ContinuationImpl continuationImpl) {
            return this.a.invoke(this.b, httpRequestBuilder, continuationImpl);
        }
    }

    static {
        ema emaVarC;
        c81 c81VarA = wq8.a(HttpSend.class);
        try {
            emaVarC = wq8.c(HttpSend.class);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        c = new AttributeKey("HttpSend", new TypeInfo(c81VarA, emaVarC));
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/client/plugins/HttpSend$Plugin;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/HttpSend$Config;", "Lio/ktor/client/plugins/HttpSend;", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Plugin implements HttpClientPlugin<Config, HttpSend> {
        public /* synthetic */ Plugin(int i2) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final Object a(Function1 function1) {
            function1.invoke(new Config());
            return new HttpSend();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final void b(Object obj, HttpClient httpClient) {
            HttpSend httpSend = (HttpSend) obj;
            httpSend.getClass();
            httpClient.getClass();
            HttpRequestPipeline httpRequestPipeline = httpClient.e;
            HttpRequestPipeline.g.getClass();
            httpRequestPipeline.g(HttpRequestPipeline.l, new HttpSend$Plugin$install$1(httpSend, httpClient, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: getKey */
        public final AttributeKey getC() {
            return HttpSend.c;
        }

        private Plugin() {
        }
    }
}
