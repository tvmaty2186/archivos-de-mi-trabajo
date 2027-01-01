package io.ktor.client.engine;

import defpackage.dx2;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.nc2;
import defpackage.ss1;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.yh5;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestData;
import java.io.Closeable;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u000b\u0010\r\u001a\u00020\f8BX\u0082\u0004¨\u0006\u000e"}, d2 = {"Lio/ktor/client/engine/HttpClientEngine;", "Lws1;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "Lio/ktor/client/request/HttpRequestData;", "requestData", "Lio/ktor/client/request/HttpResponseData;", "executeWithinCallContext", "(Lio/ktor/client/request/HttpRequestData;)Lio/ktor/client/request/HttpResponseData;", "", "checkExtensions", "(Lio/ktor/client/request/HttpRequestData;)V", "", "closed", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface HttpClientEngine extends ws1, Closeable {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static final Object a(HttpClientEngine httpClientEngine, HttpRequestData httpRequestData, ContinuationImpl continuationImpl) {
            HttpClientEngine$executeWithinCallContext$1 httpClientEngine$executeWithinCallContext$1;
            if (continuationImpl instanceof HttpClientEngine$executeWithinCallContext$1) {
                httpClientEngine$executeWithinCallContext$1 = (HttpClientEngine$executeWithinCallContext$1) continuationImpl;
                int i2 = httpClientEngine$executeWithinCallContext$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    httpClientEngine$executeWithinCallContext$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    httpClientEngine$executeWithinCallContext$1 = new HttpClientEngine$executeWithinCallContext$1(continuationImpl);
                }
            } else {
                httpClientEngine$executeWithinCallContext$1 = new HttpClientEngine$executeWithinCallContext$1(continuationImpl);
            }
            Object objPlus = httpClientEngine$executeWithinCallContext$1.result;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i3 = httpClientEngine$executeWithinCallContext$1.label;
            if (i3 == 0) {
                b.b(objPlus);
                xh5 xh5Var = httpRequestData.e;
                httpClientEngine$executeWithinCallContext$1.L$0 = httpClientEngine;
                httpClientEngine$executeWithinCallContext$1.L$1 = httpRequestData;
                httpClientEngine$executeWithinCallContext$1.label = 1;
                ss1 ss1Var = HttpClientEngineKt.a;
                final yh5 yh5Var = new yh5(xh5Var);
                objPlus = httpClientEngine.getC().plus(yh5Var).plus(HttpClientEngineKt.a);
                xh5 xh5Var2 = (xh5) httpClientEngine$executeWithinCallContext$1.getContext().get(xj6.f4567h);
                if (xh5Var2 != null) {
                    final dx2 dx2VarY = xh5Var2.Y(true, true, new Function1<Throwable, Unit>() { // from class: io.ktor.client.engine.UtilsKt$attachToUserJob$cleanupHandler$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Throwable th = (Throwable) obj;
                            if (th != null) {
                                yh5Var.E(new CancellationException(th.getMessage()));
                            }
                            return Unit.a;
                        }
                    });
                    yh5Var.r(new Function1<Throwable, Unit>() { // from class: io.ktor.client.engine.UtilsKt$attachToUserJob$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            dx2VarY.dispose();
                            return Unit.a;
                        }
                    });
                }
                if (objPlus != coroutine_suspended) {
                }
            }
            if (i3 != 1) {
                if (i3 == 2) {
                    b.b(objPlus);
                    return objPlus;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpRequestData = (HttpRequestData) httpClientEngine$executeWithinCallContext$1.L$1;
            httpClientEngine = (HttpClientEngine) httpClientEngine$executeWithinCallContext$1.L$0;
            b.b(objPlus);
            CoroutineContext coroutineContext = (CoroutineContext) objPlus;
            nc2 nc2VarG = ki1.g(httpClientEngine, coroutineContext.plus(new KtorCallContextElement(coroutineContext)), null, new HttpClientEngine$executeWithinCallContext$2(httpClientEngine, httpRequestData, null), 2);
            httpClientEngine$executeWithinCallContext$1.L$0 = null;
            httpClientEngine$executeWithinCallContext$1.L$1 = null;
            httpClientEngine$executeWithinCallContext$1.label = 2;
            Object objM = nc2VarG.m(httpClientEngine$executeWithinCallContext$1);
            return objM == coroutine_suspended ? coroutine_suspended : objM;
        }
    }

    Object B(HttpRequestData httpRequestData, ContinuationImpl continuationImpl);

    /* JADX INFO: renamed from: F */
    Set getE();

    void M(HttpClient httpClient);
}
