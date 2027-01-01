package io.ktor.client.plugins.cache.storage;

import defpackage.j2b;
import defpackage.m55;
import io.ktor.http.Url;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/storage/CachingCacheStorage;", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CachingCacheStorage implements CacheStorage {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object a(Url url, ContinuationImpl continuationImpl) {
        CachingCacheStorage$findAll$1 cachingCacheStorage$findAll$1;
        if (continuationImpl instanceof CachingCacheStorage$findAll$1) {
            cachingCacheStorage$findAll$1 = (CachingCacheStorage$findAll$1) continuationImpl;
            int i2 = cachingCacheStorage$findAll$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cachingCacheStorage$findAll$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cachingCacheStorage$findAll$1 = new CachingCacheStorage$findAll$1(this, continuationImpl);
            }
        } else {
            cachingCacheStorage$findAll$1 = new CachingCacheStorage$findAll$1(this, continuationImpl);
        }
        Object obj = cachingCacheStorage$findAll$1.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = cachingCacheStorage$findAll$1.label;
        if (i3 == 0) {
            b.b(obj);
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Url url2 = (Url) cachingCacheStorage$findAll$1.L$2;
        Map map = (Map) cachingCacheStorage$findAll$1.L$1;
        Url url3 = (Url) cachingCacheStorage$findAll$1.L$0;
        b.b(obj);
        map.put(url2, obj);
        kotlin.collections.b.e(url3, null);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object b(Url url, Map map, Continuation continuation) {
        CachingCacheStorage$find$1 cachingCacheStorage$find$1;
        if (continuation instanceof CachingCacheStorage$find$1) {
            cachingCacheStorage$find$1 = (CachingCacheStorage$find$1) continuation;
            int i2 = cachingCacheStorage$find$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cachingCacheStorage$find$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cachingCacheStorage$find$1 = new CachingCacheStorage$find$1(this, continuation);
            }
        } else {
            cachingCacheStorage$find$1 = new CachingCacheStorage$find$1(this, continuation);
        }
        Object obj = cachingCacheStorage$find$1.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = cachingCacheStorage$find$1.label;
        if (i3 == 0) {
            b.b(obj);
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Url url2 = (Url) cachingCacheStorage$find$1.L$3;
        Map map2 = (Map) cachingCacheStorage$find$1.L$2;
        Url url3 = (Url) cachingCacheStorage$find$1.L$0;
        b.b(obj);
        map2.put(url2, obj);
        kotlin.collections.b.e(url3, null);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object c(Url url, CachedResponseData cachedResponseData, ContinuationImpl continuationImpl) {
        CachingCacheStorage$store$1 cachingCacheStorage$store$1;
        if (continuationImpl instanceof CachingCacheStorage$store$1) {
            cachingCacheStorage$store$1 = (CachingCacheStorage$store$1) continuationImpl;
            int i2 = cachingCacheStorage$store$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cachingCacheStorage$store$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cachingCacheStorage$store$1 = new CachingCacheStorage$store$1(this, continuationImpl);
            }
        } else {
            cachingCacheStorage$store$1 = new CachingCacheStorage$store$1(this, continuationImpl);
        }
        Object obj = cachingCacheStorage$store$1.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = cachingCacheStorage$store$1.label;
        if (i3 == 0) {
            b.b(obj);
            cachingCacheStorage$store$1.L$0 = url;
            cachingCacheStorage$store$1.label = 1;
            throw null;
        }
        if (i3 == 1) {
            Url url2 = (Url) cachingCacheStorage$store$1.L$0;
            b.b(obj);
            cachingCacheStorage$store$1.L$0 = null;
            cachingCacheStorage$store$1.L$1 = url2;
            cachingCacheStorage$store$1.label = 2;
            throw null;
        }
        if (i3 != 2) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Url url3 = (Url) cachingCacheStorage$store$1.L$1;
        Map map = (Map) cachingCacheStorage$store$1.L$0;
        b.b(obj);
        map.put(url3, obj);
        return Unit.a;
    }
}
