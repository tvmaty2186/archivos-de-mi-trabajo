package io.ktor.client.plugins.cache;

import defpackage.c81;
import defpackage.dg9;
import defpackage.ema;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qy3;
import defpackage.ti1;
import defpackage.wd0;
import defpackage.wq8;
import defpackage.xc0;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.cache.storage.CacheStorage;
import io.ktor.client.plugins.cache.storage.CachedResponseData;
import io.ktor.client.plugins.cache.storage.HttpCacheStorage;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.events.EventDefinition;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.date.GMTDate;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.util.pipeline.PipelinePhase;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.KtorDsl;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/cache/HttpCache;", "", "Config", "Companion", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpCache {
    public static final Companion e = new Companion(0);
    public static final AttributeKey f;
    public static final EventDefinition g;
    public final HttpCacheStorage a;
    public final HttpCacheStorage b;
    public final CacheStorage c;
    public final CacheStorage d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @KtorDsl
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/cache/HttpCache$Config;", "", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Config {
        public final CacheStorage a;
        public final CacheStorage b;
        public final HttpCacheStorage c;
        public final HttpCacheStorage d;

        public Config() {
            CacheStorage.a.getClass();
            xc0 xc0Var = CacheStorage.Companion.b;
            this.a = (CacheStorage) xc0Var.invoke();
            this.b = (CacheStorage) xc0Var.invoke();
            HttpCacheStorage.a.getClass();
            qy3 qy3Var = HttpCacheStorage.b;
            this.c = (HttpCacheStorage) qy3Var.invoke();
            this.d = (HttpCacheStorage) qy3Var.invoke();
        }
    }

    static {
        ema emaVarC;
        c81 c81VarA = wq8.a(HttpCache.class);
        try {
            emaVarC = wq8.c(HttpCache.class);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        f = new AttributeKey("HttpCache", new TypeInfo(c81VarA, emaVarC));
        g = new EventDefinition();
    }

    public HttpCache(HttpCacheStorage httpCacheStorage, HttpCacheStorage httpCacheStorage2, CacheStorage cacheStorage, CacheStorage cacheStorage2) {
        this.a = httpCacheStorage;
        this.b = httpCacheStorage2;
        this.c = cacheStorage;
        this.d = cacheStorage2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public static final Object a(HttpCache httpCache, HttpRequest httpRequest, HttpResponse httpResponse, ContinuationImpl continuationImpl) {
        HttpCache$findAndRefresh$1 httpCache$findAndRefresh$1;
        CacheStorage cacheStorage;
        HttpRequest httpRequest2;
        HttpResponse httpResponse2;
        CachedResponseData cachedResponseData;
        httpCache.getClass();
        if (continuationImpl instanceof HttpCache$findAndRefresh$1) {
            httpCache$findAndRefresh$1 = (HttpCache$findAndRefresh$1) continuationImpl;
            int i2 = httpCache$findAndRefresh$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCache$findAndRefresh$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpCache$findAndRefresh$1 = new HttpCache$findAndRefresh$1(httpCache, continuationImpl);
            }
        } else {
            httpCache$findAndRefresh$1 = new HttpCache$findAndRefresh$1(httpCache, continuationImpl);
        }
        HttpCache$findAndRefresh$1 httpCache$findAndRefresh$2 = httpCache$findAndRefresh$1;
        Object obj = httpCache$findAndRefresh$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpCache$findAndRefresh$2.label;
        if (i3 != 0) {
            if (i3 == 1) {
                cacheStorage = (CacheStorage) httpCache$findAndRefresh$2.L$2;
                httpResponse2 = (HttpResponse) httpCache$findAndRefresh$2.L$1;
                httpRequest2 = (HttpRequest) httpCache$findAndRefresh$2.L$0;
                b.b(obj);
            } else {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                cachedResponseData = (CachedResponseData) httpCache$findAndRefresh$2.L$2;
                httpResponse2 = (HttpResponse) httpCache$findAndRefresh$2.L$1;
                httpRequest2 = (HttpRequest) httpCache$findAndRefresh$2.L$0;
                b.b(obj);
            }
            return HttpCacheStorageKt.a(cachedResponseData, httpRequest2.getA().a, httpRequest2, httpResponse2.getB());
        }
        b.b(obj);
        Url c = httpResponse.getA().e().getC();
        List listA = HttpMessagePropertiesKt.a(httpResponse);
        CacheControl.a.getClass();
        CacheStorage cacheStorage2 = listA.contains(CacheControl.d) ? httpCache.d : httpCache.c;
        Map mapC = HttpCacheEntryKt.c(httpResponse);
        httpCache$findAndRefresh$2.L$0 = httpRequest;
        httpCache$findAndRefresh$2.L$1 = httpResponse;
        httpCache$findAndRefresh$2.L$2 = cacheStorage2;
        httpCache$findAndRefresh$2.label = 1;
        CacheStorage cacheStorage3 = cacheStorage2;
        Object objC = httpCache.c(cacheStorage3, mapC, c, httpRequest, httpCache$findAndRefresh$2);
        if (objC != coroutine_suspended) {
            obj = objC;
            cacheStorage = cacheStorage3;
            httpRequest2 = httpRequest;
            httpResponse2 = httpResponse;
        }
        return coroutine_suspended;
        CachedResponseData cachedResponseData2 = (CachedResponseData) obj;
        if (cachedResponseData2 == null) {
            return null;
        }
        Url c2 = httpRequest2.getC();
        Map map = cachedResponseData2.f3285h;
        GMTDate gMTDateB = HttpCacheEntryKt.b(httpResponse2, false);
        map.getClass();
        CachedResponseData cachedResponseData3 = new CachedResponseData(cachedResponseData2.a, cachedResponseData2.b, cachedResponseData2.c, cachedResponseData2.d, cachedResponseData2.e, gMTDateB, cachedResponseData2.g, map, cachedResponseData2.f3286i);
        httpCache$findAndRefresh$2.L$0 = httpRequest2;
        httpCache$findAndRefresh$2.L$1 = httpResponse2;
        httpCache$findAndRefresh$2.L$2 = cachedResponseData2;
        httpCache$findAndRefresh$2.label = 2;
        if (cacheStorage.c(c2, cachedResponseData3, httpCache$findAndRefresh$2) != coroutine_suspended) {
            cachedResponseData = cachedResponseData2;
            return HttpCacheStorageKt.a(cachedResponseData, httpRequest2.getA().a, httpRequest2, httpResponse2.getB());
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(HttpCache httpCache, HttpRequestBuilder httpRequestBuilder, OutgoingContent outgoingContent, ContinuationImpl continuationImpl) {
        HttpCache$findResponse$4 httpCache$findResponse$4;
        Function1 function1A;
        Url url;
        Set set;
        Map map;
        httpCache.getClass();
        if (continuationImpl instanceof HttpCache$findResponse$4) {
            httpCache$findResponse$4 = (HttpCache$findResponse$4) continuationImpl;
            int i2 = httpCache$findResponse$4.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCache$findResponse$4.label = i2 - Integer.MIN_VALUE;
            } else {
                httpCache$findResponse$4 = new HttpCache$findResponse$4(httpCache, continuationImpl);
            }
        } else {
            httpCache$findResponse$4 = new HttpCache$findResponse$4(httpCache, continuationImpl);
        }
        Object obj = httpCache$findResponse$4.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpCache$findResponse$4.label;
        if (i3 == 0) {
            b.b(obj);
            URLBuilder uRLBuilder = httpRequestBuilder.a;
            HeadersBuilder headersBuilder = httpRequestBuilder.c;
            uRLBuilder.getClass();
            URLBuilder uRLBuilder2 = new URLBuilder(0);
            URLUtilsKt.b(uRLBuilder2, uRLBuilder);
            Url urlB = uRLBuilder2.b();
            function1A = HttpCacheKt.a(outgoingContent, new HttpCache$findResponse$lookup$1(headersBuilder), new HttpCache$findResponse$lookup$2(headersBuilder));
            CacheStorage cacheStorage = httpCache.d;
            httpCache$findResponse$4.L$0 = urlB;
            httpCache$findResponse$4.L$1 = function1A;
            httpCache$findResponse$4.label = 1;
            Object objA = cacheStorage.a(urlB, httpCache$findResponse$4);
            if (objA != coroutine_suspended) {
                obj = objA;
                url = urlB;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            function1A = (Function1) httpCache$findResponse$4.L$1;
            url = (Url) httpCache$findResponse$4.L$0;
            b.b(obj);
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            set = (Set) httpCache$findResponse$4.L$1;
            function1A = (Function1) httpCache$findResponse$4.L$0;
            b.b(obj);
        }
        for (CachedResponseData cachedResponseData : dg9.e(set, (Iterable) obj)) {
            map = cachedResponseData.f3285h;
            if (map.isEmpty() && !map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (!Intrinsics.b(function1A.invoke(str), (String) entry.getValue())) {
                    }
                }
            }
            return cachedResponseData;
        }
        return null;
        Set set2 = (Set) obj;
        CacheStorage cacheStorage2 = httpCache.c;
        httpCache$findResponse$4.L$0 = function1A;
        httpCache$findResponse$4.L$1 = set2;
        httpCache$findResponse$4.label = 2;
        Object objA2 = cacheStorage2.a(url, httpCache$findResponse$4);
        if (objA2 != coroutine_suspended) {
            obj = objA2;
            set = set2;
            while (r8.hasNext()) {
                map = cachedResponseData.f3285h;
                if (map.isEmpty()) {
                }
                return cachedResponseData;
            }
            return null;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(CacheStorage cacheStorage, Map map, Url url, HttpRequest httpRequest, ContinuationImpl continuationImpl) {
        HttpCache$findResponse$1 httpCache$findResponse$1;
        Function1 function1;
        if (continuationImpl instanceof HttpCache$findResponse$1) {
            httpCache$findResponse$1 = (HttpCache$findResponse$1) continuationImpl;
            int i2 = httpCache$findResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCache$findResponse$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpCache$findResponse$1 = new HttpCache$findResponse$1(this, continuationImpl);
            }
        } else {
            httpCache$findResponse$1 = new HttpCache$findResponse$1(this, continuationImpl);
        }
        Object obj = httpCache$findResponse$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpCache$findResponse$1.label;
        Object obj2 = null;
        if (i3 == 0) {
            b.b(obj);
            if (map.isEmpty()) {
                wd0 wd0VarA = HttpCacheKt.a(httpRequest.getD(), new HttpCache$findResponse$requestHeaders$1(httpRequest.getD()), new HttpCache$findResponse$requestHeaders$2(httpRequest.getD()));
                httpCache$findResponse$1.L$0 = wd0VarA;
                httpCache$findResponse$1.label = 2;
                Object objA = cacheStorage.a(url, httpCache$findResponse$1);
                if (objA != coroutine_suspended) {
                    function1 = wd0VarA;
                    obj = objA;
                }
            } else {
                httpCache$findResponse$1.label = 1;
                Object objB = cacheStorage.b(url, map, httpCache$findResponse$1);
                if (objB != coroutine_suspended) {
                    return objB;
                }
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            b.b(obj);
            return obj;
        }
        if (i3 != 2) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function1 = (Function1) httpCache$findResponse$1.L$0;
        b.b(obj);
        loop0: for (Object obj3 : CollectionsKt.i0((Iterable) obj, new Comparator() { // from class: io.ktor.client.plugins.cache.HttpCache$findResponse$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj4, Object obj5) {
                return ti1.b(((CachedResponseData) obj5).d, ((CachedResponseData) obj4).d);
            }
        })) {
            Map map2 = ((CachedResponseData) obj3).f3285h;
            if (!map2.isEmpty()) {
                Iterator it = map2.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        String str = (String) entry.getKey();
                        if (!Intrinsics.b(function1.invoke(str), (String) entry.getValue())) {
                        }
                    }
                }
            }
            obj2 = obj3;
        }
        return (CachedResponseData) obj2;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/client/plugins/cache/HttpCache$Companion;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/cache/HttpCache$Config;", "Lio/ktor/client/plugins/cache/HttpCache;", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements HttpClientPlugin<Config, HttpCache> {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final Object a(Function1 function1) {
            Config config = new Config();
            function1.invoke(config);
            return new HttpCache(config.c, config.d, config.a, config.b);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final void b(Object obj, HttpClient httpClient) throws InvalidPhaseException {
            HttpCache httpCache = (HttpCache) obj;
            httpCache.getClass();
            httpClient.getClass();
            PipelinePhase pipelinePhase = new PipelinePhase("Cache");
            HttpSendPipeline httpSendPipeline = httpClient.g;
            HttpSendPipeline.g.getClass();
            httpSendPipeline.f(HttpSendPipeline.f3293i, pipelinePhase);
            httpSendPipeline.g(pipelinePhase, new HttpCache$Companion$install$1(httpCache, httpClient, null));
            PipelinePhase pipelinePhase2 = new PipelinePhase("Cache");
            HttpReceivePipeline httpReceivePipeline = httpClient.f3281h;
            HttpReceivePipeline.g.getClass();
            httpReceivePipeline.f(HttpReceivePipeline.f3296i, pipelinePhase2);
            httpReceivePipeline.g(pipelinePhase2, new HttpCache$Companion$install$2(httpCache, httpClient, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: getKey */
        public final AttributeKey getC() {
            return HttpCache.f;
        }

        private Companion() {
        }
    }
}
