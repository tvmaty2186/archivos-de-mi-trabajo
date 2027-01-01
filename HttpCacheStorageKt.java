package io.ktor.client.plugins.cache.storage;

import defpackage.gq9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.r34;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedHttpCall;
import io.ktor.client.plugins.cache.HttpCacheEntry;
import io.ktor.client.plugins.cache.HttpCacheEntryKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpCacheStorageKt {
    public static final HttpResponse a(final CachedResponseData cachedResponseData, HttpClient httpClient, HttpRequest httpRequest, final CoroutineContext coroutineContext) {
        cachedResponseData.getClass();
        httpClient.getClass();
        coroutineContext.getClass();
        return new SavedHttpCall(httpClient, httpRequest, new HttpResponse(cachedResponseData, coroutineContext) { // from class: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$createResponse$response$1
            public final HttpStatusCode a;
            public final HttpProtocolVersion b;
            public final GMTDate c;
            public final GMTDate d;
            public final Headers e;
            public final CoroutineContext f;

            {
                this.a = cachedResponseData.b;
                this.b = cachedResponseData.e;
                this.c = cachedResponseData.c;
                this.d = cachedResponseData.d;
                this.e = cachedResponseData.g;
                this.f = coroutineContext;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: a */
            public final ByteReadChannel getG() {
                throw new IllegalStateException("This is a fake response");
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: b, reason: from getter */
            public final GMTDate getC() {
                return this.c;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: e, reason: from getter */
            public final GMTDate getD() {
                return this.d;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: f, reason: from getter */
            public final HttpStatusCode getA() {
                return this.a;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: g, reason: from getter */
            public final HttpProtocolVersion getB() {
                return this.b;
            }

            @Override // defpackage.ws1
            /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
            public final CoroutineContext getF() {
                return this.f;
            }

            @Override // io.ktor.http.HttpMessage
            /* JADX INFO: renamed from: getHeaders, reason: from getter */
            public final Headers getE() {
                return this.e;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: u0 */
            public final HttpClientCall getA() {
                throw new IllegalStateException("This is a fake response");
            }
        }, cachedResponseData.f3286i).f();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object b(CacheStorage cacheStorage, HttpResponse httpResponse, Map map, ContinuationImpl continuationImpl) throws Throwable {
        HttpCacheStorageKt$store$3 httpCacheStorageKt$store$3;
        CacheStorage cacheStorage2;
        HttpResponse httpResponse2;
        Url url;
        Map map2;
        boolean z;
        if (continuationImpl instanceof HttpCacheStorageKt$store$3) {
            httpCacheStorageKt$store$3 = (HttpCacheStorageKt$store$3) continuationImpl;
            int i2 = httpCacheStorageKt$store$3.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCacheStorageKt$store$3.label = i2 - Integer.MIN_VALUE;
            } else {
                httpCacheStorageKt$store$3 = new HttpCacheStorageKt$store$3(continuationImpl);
            }
        } else {
            httpCacheStorageKt$store$3 = new HttpCacheStorageKt$store$3(continuationImpl);
        }
        Object obj = httpCacheStorageKt$store$3.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpCacheStorageKt$store$3.label;
        if (i3 == 0) {
            b.b(obj);
            Url c = httpResponse.getA().e().getC();
            ByteReadChannel g = httpResponse.getG();
            cacheStorage2 = cacheStorage;
            httpCacheStorageKt$store$3.L$0 = cacheStorage2;
            httpResponse2 = httpResponse;
            httpCacheStorageKt$store$3.L$1 = httpResponse2;
            httpCacheStorageKt$store$3.L$2 = map;
            httpCacheStorageKt$store$3.L$3 = c;
            httpCacheStorageKt$store$3.Z$0 = false;
            httpCacheStorageKt$store$3.label = 1;
            Object objP = ByteReadChannelOperationsKt.p(g, httpCacheStorageKt$store$3);
            if (objP != coroutine_suspended) {
                url = c;
                obj = objP;
                map2 = map;
                z = false;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            CachedResponseData cachedResponseData = (CachedResponseData) httpCacheStorageKt$store$3.L$0;
            b.b(obj);
            return cachedResponseData;
        }
        z = httpCacheStorageKt$store$3.Z$0;
        url = (Url) httpCacheStorageKt$store$3.L$3;
        Map map3 = (Map) httpCacheStorageKt$store$3.L$2;
        httpResponse2 = (HttpResponse) httpCacheStorageKt$store$3.L$1;
        CacheStorage cacheStorage3 = (CacheStorage) httpCacheStorageKt$store$3.L$0;
        b.b(obj);
        map2 = map3;
        cacheStorage2 = cacheStorage3;
        gq9 gq9Var = (gq9) obj;
        gq9Var.getClass();
        CachedResponseData cachedResponseData2 = new CachedResponseData(httpResponse2.getA().e().getC(), httpResponse2.getA(), httpResponse2.getC(), httpResponse2.getD(), httpResponse2.getB(), HttpCacheEntryKt.b(httpResponse2, z), httpResponse2.getE(), map2, r34.A(gq9Var));
        httpCacheStorageKt$store$3.L$0 = cachedResponseData2;
        httpCacheStorageKt$store$3.L$1 = null;
        httpCacheStorageKt$store$3.L$2 = null;
        httpCacheStorageKt$store$3.L$3 = null;
        httpCacheStorageKt$store$3.label = 2;
        return cacheStorage2.c(url, cachedResponseData2, httpCacheStorageKt$store$3) == coroutine_suspended ? coroutine_suspended : cachedResponseData2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(HttpCacheStorage httpCacheStorage, Url url, HttpResponse httpResponse, ContinuationImpl continuationImpl) throws Throwable {
        HttpCacheStorageKt$store$1 httpCacheStorageKt$store$1;
        if (continuationImpl instanceof HttpCacheStorageKt$store$1) {
            httpCacheStorageKt$store$1 = (HttpCacheStorageKt$store$1) continuationImpl;
            int i2 = httpCacheStorageKt$store$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCacheStorageKt$store$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpCacheStorageKt$store$1 = new HttpCacheStorageKt$store$1(continuationImpl);
            }
        } else {
            httpCacheStorageKt$store$1 = new HttpCacheStorageKt$store$1(continuationImpl);
        }
        Object objA = httpCacheStorageKt$store$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpCacheStorageKt$store$1.label;
        if (i3 == 0) {
            b.b(objA);
            httpCacheStorageKt$store$1.L$0 = httpCacheStorage;
            httpCacheStorageKt$store$1.L$1 = url;
            httpCacheStorageKt$store$1.label = 1;
            objA = HttpCacheEntryKt.a(httpResponse, httpCacheStorageKt$store$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            url = (Url) httpCacheStorageKt$store$1.L$1;
            httpCacheStorage = (HttpCacheStorage) httpCacheStorageKt$store$1.L$0;
            b.b(objA);
        }
        HttpCacheEntry httpCacheEntry = (HttpCacheEntry) objA;
        httpCacheStorage.c(url, httpCacheEntry);
        return httpCacheEntry;
    }
}
