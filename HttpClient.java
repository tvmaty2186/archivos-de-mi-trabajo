package io.ktor.client;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import androidx.core.app.NotificationCompat;
import defpackage.b73;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.m55;
import defpackage.nd4;
import defpackage.u44;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.yh5;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.plugins.BodyProgressKt;
import io.ktor.client.plugins.DefaultResponseValidationKt;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.plugins.HttpCallValidatorKt;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.plugins.HttpPlainTextKt;
import io.ktor.client.plugins.HttpRedirectKt;
import io.ktor.client.plugins.HttpRequestLifecycleKt;
import io.ktor.client.plugins.HttpSend;
import io.ktor.client.plugins.a;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.client.utils.ClientEventsKt;
import io.ktor.client.utils.HttpResponseReceiveFail;
import io.ktor.events.EventDefinition;
import io.ktor.events.Events;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import java.io.Closeable;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/HttpClient;", "Lws1;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpClient implements ws1, Closeable {
    public static final /* synthetic */ AtomicIntegerFieldUpdater l = AtomicIntegerFieldUpdater.newUpdater(HttpClient.class, "closed");
    public final HttpClientEngine a;
    public final boolean b;
    public final yh5 c;

    @NotNull
    private volatile /* synthetic */ int closed;
    public final CoroutineContext d;
    public final HttpRequestPipeline e;
    public final HttpResponsePipeline f;
    public final HttpSendPipeline g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HttpReceivePipeline f3281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Attributes f3282i;
    public final Events j;
    public final HttpClientConfig k;

    /* JADX INFO: renamed from: io.ktor.client.HttpClient$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.HttpClient$2", f = "HttpClient.kt", i = {0, 0}, l = {1370, 1372}, m = "invokeSuspend", n = {"$this$intercept", NotificationCompat.CATEGORY_CALL}, s = {"L$0", "L$1"})
    final class AnonymousClass2 extends SuspendLambda implements u44 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.u44
        public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = HttpClient.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = pipelineContext;
            anonymousClass2.L$1 = obj;
            return anonymousClass2.invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0064, code lost:
        
            if (r4.g(r1, r9) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L23
                if (r1 == r4) goto L19
                if (r1 != r3) goto L13
                kotlin.b.b(r10)
                goto L67
            L13:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r9)
                return r2
            L19:
                java.lang.Object r1 = r9.L$1
                java.lang.Object r4 = r9.L$0
                io.ktor.util.pipeline.PipelineContext r4 = (io.ktor.util.pipeline.PipelineContext) r4
                kotlin.b.b(r10)
                goto L4d
            L23:
                kotlin.b.b(r10)
                java.lang.Object r10 = r9.L$0
                io.ktor.util.pipeline.PipelineContext r10 = (io.ktor.util.pipeline.PipelineContext) r10
                java.lang.Object r1 = r9.L$1
                boolean r5 = r1 instanceof io.ktor.client.call.HttpClientCall
                if (r5 == 0) goto L6a
                io.ktor.client.HttpClient r5 = io.ktor.client.HttpClient.this
                io.ktor.client.statement.HttpReceivePipeline r5 = r5.f3281h
                kotlin.Unit r6 = kotlin.Unit.a
                r7 = r1
                io.ktor.client.call.HttpClientCall r7 = (io.ktor.client.call.HttpClientCall) r7
                io.ktor.client.statement.HttpResponse r7 = r7.f()
                r9.L$0 = r10
                r9.L$1 = r1
                r9.label = r4
                java.lang.Object r4 = r5.a(r6, r7, r9)
                if (r4 != r0) goto L4a
                goto L66
            L4a:
                r8 = r4
                r4 = r10
                r10 = r8
            L4d:
                io.ktor.client.statement.HttpResponse r10 = (io.ktor.client.statement.HttpResponse) r10
                r5 = r1
                io.ktor.client.call.HttpClientCall r5 = (io.ktor.client.call.HttpClientCall) r5
                r5.getClass()
                r10.getClass()
                r5.c = r10
                r9.L$0 = r2
                r9.L$1 = r2
                r9.label = r3
                java.lang.Object r9 = r4.g(r1, r9)
                if (r9 != r0) goto L67
            L66:
                return r0
            L67:
                kotlin.Unit r9 = kotlin.Unit.a
                return r9
            L6a:
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                java.lang.String r10 = "Error: HttpClientCall expected, but found "
                r9.<init>(r10)
                r9.append(r1)
                java.lang.Class r10 = r1.getClass()
                c81 r10 = defpackage.wq8.a(r10)
                r0 = 40
                r9.append(r0)
                r9.append(r10)
                java.lang.String r10 = ")."
                r9.append(r10)
                java.lang.String r9 = r9.toString()
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r9 = r9.toString()
                r10.<init>(r9)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.HttpClient.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.HttpClient$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.HttpClient$4", f = "HttpClient.kt", i = {0}, l = {1404}, m = "invokeSuspend", n = {"$this$intercept"}, s = {"L$0"})
    final class AnonymousClass4 extends SuspendLambda implements u44 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.u44
        public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = HttpClient.this.new AnonymousClass4(continuation);
            anonymousClass4.L$0 = pipelineContext;
            return anonymousClass4.invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            PipelineContext pipelineContext;
            Throwable th;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                PipelineContext pipelineContext2 = (PipelineContext) this.L$0;
                try {
                    this.L$0 = pipelineContext2;
                    this.label = 1;
                    Object objF = pipelineContext2.f(this);
                    if (objF == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pipelineContext = pipelineContext2;
                    obj = objF;
                } catch (Throwable th2) {
                    pipelineContext = pipelineContext2;
                    th = th2;
                    Events events = HttpClient.this.j;
                    EventDefinition eventDefinition = ClientEventsKt.d;
                    ((HttpClientCall) pipelineContext.a).f();
                    events.a(eventDefinition, new HttpResponseReceiveFail());
                    throw th;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                pipelineContext = (PipelineContext) this.L$0;
                try {
                    b.b(obj);
                } catch (Throwable th3) {
                    th = th3;
                    Events events2 = HttpClient.this.j;
                    EventDefinition eventDefinition2 = ClientEventsKt.d;
                    ((HttpClientCall) pipelineContext.a).f();
                    events2.a(eventDefinition2, new HttpResponseReceiveFail());
                    throw th;
                }
            }
            return Unit.a;
        }
    }

    public HttpClient(HttpClientEngine httpClientEngine, HttpClientConfig httpClientConfig) {
        httpClientEngine.getClass();
        this.a = httpClientEngine;
        this.closed = 0;
        yh5 yh5Var = new yh5((xh5) httpClientEngine.getG().get(xj6.f4567h));
        this.c = yh5Var;
        this.d = httpClientEngine.getG().plus(yh5Var);
        this.e = new HttpRequestPipeline(0);
        this.f = new HttpResponsePipeline(0);
        HttpSendPipeline httpSendPipeline = new HttpSendPipeline(0);
        this.g = httpSendPipeline;
        this.f3281h = new HttpReceivePipeline(0);
        this.f3282i = AttributesJvmKt.a();
        this.j = new Events();
        HttpClientConfig httpClientConfig2 = new HttpClientConfig();
        this.k = httpClientConfig2;
        if (this.b) {
            yh5Var.r(new nd4(this, 5));
        }
        httpClientEngine.M(this);
        HttpSendPipeline.g.getClass();
        httpSendPipeline.g(HttpSendPipeline.l, new AnonymousClass2(null));
        int i2 = 24;
        httpClientConfig2.a(HttpRequestLifecycleKt.b, new b73(i2));
        httpClientConfig2.a(BodyProgressKt.c, new b73(i2));
        httpClientConfig2.a(DoubleReceivePluginKt.d, new b73(i2));
        if (httpClientConfig.f) {
            httpClientConfig2.c.put("DefaultTransformers", new b73(22));
        }
        httpClientConfig2.a(HttpSend.b, new b73(i2));
        ClientPlugin clientPlugin = HttpCallValidatorKt.b;
        httpClientConfig2.a(clientPlugin, new b73(i2));
        if (httpClientConfig.e) {
            httpClientConfig2.a(HttpRedirectKt.d, new b73(i2));
        }
        httpClientConfig2.e = httpClientConfig.e;
        httpClientConfig2.f = httpClientConfig.f;
        httpClientConfig2.a.putAll(httpClientConfig.a);
        httpClientConfig2.b.putAll(httpClientConfig.b);
        httpClientConfig2.c.putAll(httpClientConfig.c);
        if (httpClientConfig.f) {
            httpClientConfig2.a(HttpPlainTextKt.b, new b73(i2));
        }
        AttributeKey attributeKey = DefaultResponseValidationKt.a;
        httpClientConfig2.a(clientPlugin, new a(httpClientConfig2));
        Iterator it = httpClientConfig2.a.values().iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(this);
        }
        Iterator it2 = httpClientConfig2.c.values().iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(this);
        }
        HttpResponsePipeline httpResponsePipeline = this.f;
        HttpResponsePipeline.g.getClass();
        httpResponsePipeline.g(HttpResponsePipeline.f3297h, new AnonymousClass4(null));
        this.b = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(HttpRequestBuilder httpRequestBuilder, ContinuationImpl continuationImpl) {
        HttpClient$execute$1 httpClient$execute$1;
        if (continuationImpl instanceof HttpClient$execute$1) {
            httpClient$execute$1 = (HttpClient$execute$1) continuationImpl;
            int i2 = httpClient$execute$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpClient$execute$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpClient$execute$1 = new HttpClient$execute$1(this, continuationImpl);
            }
        } else {
            httpClient$execute$1 = new HttpClient$execute$1(this, continuationImpl);
        }
        Object objA = httpClient$execute$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpClient$execute$1.label;
        if (i3 == 0) {
            b.b(objA);
            this.j.a(ClientEventsKt.a, httpRequestBuilder);
            Object obj = httpRequestBuilder.d;
            httpClient$execute$1.label = 1;
            objA = this.e.a(httpRequestBuilder, obj, httpClient$execute$1);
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
        objA.getClass();
        return (HttpClientCall) objA;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Exception {
        boolean zIsTerminated;
        if (l.compareAndSet(this, 0, 1)) {
            Attributes attributes = (Attributes) this.f3282i.f(HttpClientPluginKt.a);
            for (AttributeKey attributeKey : attributes.b()) {
                attributeKey.getClass();
                Object objF = attributes.f(attributeKey);
                if (objF instanceof AutoCloseable) {
                    AutoCloseable autoCloseable = (AutoCloseable) objF;
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else if (autoCloseable instanceof ExecutorService) {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else if (autoCloseable instanceof TypedArray) {
                        ((TypedArray) autoCloseable).recycle();
                    } else if (autoCloseable instanceof MediaMetadataRetriever) {
                        ((MediaMetadataRetriever) autoCloseable).release();
                    } else {
                        if (!(autoCloseable instanceof MediaDrm)) {
                            gx8.c();
                            return;
                        }
                        ((MediaDrm) autoCloseable).release();
                    }
                }
            }
            this.c.x0();
            if (this.b) {
                this.a.close();
            }
        }
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getG() {
        return this.d;
    }

    public final String toString() {
        return "HttpClient[" + this.a + ']';
    }
}
