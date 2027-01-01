package io.ktor.client.statement;

import defpackage.j2b;
import defpackage.m55;
import defpackage.mj1;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.yh5;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedCallKt;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.util.AttributeKey;
import io.ktor.utils.io.ByteReadChannelKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/statement/HttpStatement;", "", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpStatement {
    public final HttpRequestBuilder a;
    public final HttpClient b;

    public HttpStatement(HttpRequestBuilder httpRequestBuilder, HttpClient httpClient) {
        httpClient.getClass();
        this.a = httpRequestBuilder;
        this.b = httpClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(HttpResponse httpResponse, ContinuationImpl continuationImpl) {
        HttpStatement$cleanup$1 httpStatement$cleanup$1;
        if (continuationImpl instanceof HttpStatement$cleanup$1) {
            httpStatement$cleanup$1 = (HttpStatement$cleanup$1) continuationImpl;
            int i2 = httpStatement$cleanup$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpStatement$cleanup$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpStatement$cleanup$1 = new HttpStatement$cleanup$1(this, continuationImpl);
            }
        } else {
            httpStatement$cleanup$1 = new HttpStatement$cleanup$1(this, continuationImpl);
        }
        Object obj = httpStatement$cleanup$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpStatement$cleanup$1.label;
        if (i3 == 0) {
            b.b(obj);
            CoroutineContext.Element element = httpResponse.getB().get(xj6.f4567h);
            element.getClass();
            xh5 xh5Var = (mj1) element;
            ((yh5) xh5Var).x0();
            try {
                ByteReadChannelKt.a(httpResponse.getG());
            } catch (Throwable unused) {
            }
            httpStatement$cleanup$1.L$0 = xh5Var;
            httpStatement$cleanup$1.label = 1;
            if (((d) xh5Var).m0(httpStatement$cleanup$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) {
        HttpStatement$fetchResponse$1 httpStatement$fetchResponse$1;
        HttpClientCall httpClientCall;
        HttpResponse httpResponseF;
        HttpResponse httpResponseF2;
        if (continuationImpl instanceof HttpStatement$fetchResponse$1) {
            httpStatement$fetchResponse$1 = (HttpStatement$fetchResponse$1) continuationImpl;
            int i2 = httpStatement$fetchResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpStatement$fetchResponse$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpStatement$fetchResponse$1 = new HttpStatement$fetchResponse$1(this, continuationImpl);
            }
        } else {
            httpStatement$fetchResponse$1 = new HttpStatement$fetchResponse$1(this, continuationImpl);
        }
        Object objA = httpStatement$fetchResponse$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpStatement$fetchResponse$1.label;
        try {
            if (i3 == 0) {
                b.b(objA);
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestBuilder httpRequestBuilder2 = this.a;
                httpRequestBuilder.e = httpRequestBuilder2.e;
                httpRequestBuilder.e(httpRequestBuilder2);
                HttpClient httpClient = this.b;
                httpStatement$fetchResponse$1.label = 1;
                objA = httpClient.a(httpRequestBuilder, httpStatement$fetchResponse$1);
                if (objA == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                b.b(objA);
            } else {
                if (i3 != 2) {
                    if (i3 != 3) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    HttpResponse httpResponse = (HttpResponse) httpStatement$fetchResponse$1.L$0;
                    b.b(objA);
                    return httpResponse;
                }
                httpClientCall = (HttpClientCall) httpStatement$fetchResponse$1.L$0;
                b.b(objA);
            }
            httpResponseF = ((HttpClientCall) objA).f();
            httpResponseF2 = httpClientCall.f();
            httpStatement$fetchResponse$1.L$0 = httpResponseF;
            httpStatement$fetchResponse$1.label = 3;
            if (a(httpResponseF2, httpStatement$fetchResponse$1) != coroutine_suspended) {
                return coroutine_suspended;
            }
            return httpResponseF;
            httpClientCall = (HttpClientCall) objA;
            httpStatement$fetchResponse$1.L$0 = httpClientCall;
            httpStatement$fetchResponse$1.label = 2;
            objA = SavedCallKt.a(httpClientCall, httpStatement$fetchResponse$1);
            if (objA != coroutine_suspended) {
                httpResponseF = ((HttpClientCall) objA).f();
                httpResponseF2 = httpClientCall.f();
                httpStatement$fetchResponse$1.L$0 = httpResponseF;
                httpStatement$fetchResponse$1.label = 3;
                if (a(httpResponseF2, httpStatement$fetchResponse$1) != coroutine_suspended) {
                    return httpResponseF;
                }
            }
            return coroutine_suspended;
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.a(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) throws Throwable {
        HttpStatement$fetchStreamingResponse$1 httpStatement$fetchStreamingResponse$1;
        if (continuationImpl instanceof HttpStatement$fetchStreamingResponse$1) {
            httpStatement$fetchStreamingResponse$1 = (HttpStatement$fetchStreamingResponse$1) continuationImpl;
            int i2 = httpStatement$fetchStreamingResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpStatement$fetchStreamingResponse$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpStatement$fetchStreamingResponse$1 = new HttpStatement$fetchStreamingResponse$1(this, continuationImpl);
            }
        } else {
            httpStatement$fetchStreamingResponse$1 = new HttpStatement$fetchStreamingResponse$1(this, continuationImpl);
        }
        Object objA = httpStatement$fetchStreamingResponse$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpStatement$fetchStreamingResponse$1.label;
        try {
            if (i3 == 0) {
                b.b(objA);
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestBuilder httpRequestBuilder2 = this.a;
                httpRequestBuilder.e = httpRequestBuilder2.e;
                httpRequestBuilder.e(httpRequestBuilder2);
                AttributeKey attributeKey = DoubleReceivePluginKt.a;
                httpRequestBuilder.f.a(DoubleReceivePluginKt.a, Unit.a);
                HttpClient httpClient = this.b;
                httpStatement$fetchStreamingResponse$1.label = 1;
                objA = httpClient.a(httpRequestBuilder, httpStatement$fetchStreamingResponse$1);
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
            return ((HttpClientCall) objA).f();
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.a(e);
        }
    }

    public final String toString() {
        return "HttpStatement[" + this.a.a + ']';
    }
}
