package io.ktor.client.plugins.cache;

import defpackage.j2b;
import defpackage.m55;
import io.ktor.client.plugins.cache.storage.HttpCacheStorage;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HeaderValue;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.Url;
import java.util.List;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpCacheLegacyKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(HttpCache httpCache, HttpResponse httpResponse, ContinuationImpl continuationImpl) throws Throwable {
        HttpCacheLegacyKt$cacheResponse$1 httpCacheLegacyKt$cacheResponse$1;
        if (continuationImpl instanceof HttpCacheLegacyKt$cacheResponse$1) {
            httpCacheLegacyKt$cacheResponse$1 = (HttpCacheLegacyKt$cacheResponse$1) continuationImpl;
            int i2 = httpCacheLegacyKt$cacheResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCacheLegacyKt$cacheResponse$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpCacheLegacyKt$cacheResponse$1 = new HttpCacheLegacyKt$cacheResponse$1(continuationImpl);
            }
        } else {
            httpCacheLegacyKt$cacheResponse$1 = new HttpCacheLegacyKt$cacheResponse$1(continuationImpl);
        }
        Object objC = httpCacheLegacyKt$cacheResponse$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpCacheLegacyKt$cacheResponse$1.label;
        if (i3 == 0) {
            b.b(objC);
            HttpRequest httpRequestE = httpResponse.getA().e();
            List listA = HttpMessagePropertiesKt.a(httpResponse);
            List listA2 = HttpMessagePropertiesKt.a(httpRequestE);
            CacheControl.a.getClass();
            HttpCacheStorage httpCacheStorage = listA.contains(CacheControl.d) ? httpCache.b : httpCache.a;
            HeaderValue headerValue = CacheControl.b;
            if (listA.contains(headerValue) || listA2.contains(headerValue)) {
                return httpResponse;
            }
            Url c = httpRequestE.getC();
            httpCache.getClass();
            httpCacheLegacyKt$cacheResponse$1.label = 1;
            objC = HttpCacheStorageKt.c(httpCacheStorage, c, httpResponse, httpCacheLegacyKt$cacheResponse$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objC);
        }
        return ((HttpCacheEntry) objC).a();
    }
}
