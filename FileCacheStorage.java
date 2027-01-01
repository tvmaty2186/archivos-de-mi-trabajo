package io.ktor.client.plugins.cache.storage;

import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import io.ktor.http.Url;
import io.ktor.util.CryptoKt;
import java.security.MessageDigest;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/storage/FileCacheStorage;", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class FileCacheStorage implements CacheStorage {
    /* JADX WARN: Code duplicated, block: B:25:0x00e7 A[PHI: r12 r13
      0x00e7: PHI (r12v12 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
      (r12v9 io.ktor.client.plugins.cache.storage.CachedResponseData)
      (r12v15 io.ktor.client.plugins.cache.storage.CachedResponseData)
     binds: [B:40:0x017e, B:24:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r13v11 io.ktor.utils.io.ByteChannel) = (r13v8 io.ktor.utils.io.ByteChannel), (r13v14 io.ktor.utils.io.ByteChannel) binds: [B:40:0x017e, B:24:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0146  */
    /* JADX WARN: Code duplicated, block: B:39:0x0162 A[PHI: r12 r13
      0x0162: PHI (r12v9 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
      (r12v6 io.ktor.client.plugins.cache.storage.CachedResponseData)
      (r12v11 io.ktor.client.plugins.cache.storage.CachedResponseData)
     binds: [B:37:0x015e, B:26:0x00eb] A[DONT_GENERATE, DONT_INLINE]
      0x0162: PHI (r13v8 io.ktor.utils.io.ByteChannel) = (r13v5 io.ktor.utils.io.ByteChannel), (r13v10 io.ktor.utils.io.ByteChannel) binds: [B:37:0x015e, B:26:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x019c  */
    /* JADX WARN: Code duplicated, block: B:48:0x01bb A[LOOP:1: B:46:0x01b5->B:48:0x01bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x01eb A[PHI: r1 r11 r13
      0x01eb: PHI (r1v16 io.ktor.utils.io.ByteChannel) = (r1v9 io.ktor.utils.io.ByteChannel), (r1v15 io.ktor.utils.io.ByteChannel), (r1v18 io.ktor.utils.io.ByteChannel) binds: [B:53:0x01e7, B:60:0x0243, B:21:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x01eb: PHI (r11v24 java.util.Iterator) = (r11v21 java.util.Iterator), (r11v23 java.util.Iterator), (r11v28 java.util.Iterator) binds: [B:53:0x01e7, B:60:0x0243, B:21:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x01eb: PHI (r13v22 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
      (r13v15 io.ktor.client.plugins.cache.storage.CachedResponseData)
      (r13v21 io.ktor.client.plugins.cache.storage.CachedResponseData)
      (r13v25 io.ktor.client.plugins.cache.storage.CachedResponseData)
     binds: [B:53:0x01e7, B:60:0x0243, B:21:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x0225 A[PHI: r1 r11 r12 r13
      0x0225: PHI (r1v15 io.ktor.utils.io.ByteChannel) = (r1v14 io.ktor.utils.io.ByteChannel), (r1v16 io.ktor.utils.io.ByteChannel) binds: [B:22:0x00b3, B:57:0x0221] A[DONT_GENERATE, DONT_INLINE]
      0x0225: PHI (r11v23 java.util.Iterator) = (r11v22 java.util.Iterator), (r11v24 java.util.Iterator) binds: [B:22:0x00b3, B:57:0x0221] A[DONT_GENERATE, DONT_INLINE]
      0x0225: PHI (r12v21 java.lang.String) = (r12v20 java.lang.String), (r12v29 java.lang.String) binds: [B:22:0x00b3, B:57:0x0221] A[DONT_GENERATE, DONT_INLINE]
      0x0225: PHI (r13v21 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
      (r13v20 io.ktor.client.plugins.cache.storage.CachedResponseData)
      (r13v22 io.ktor.client.plugins.cache.storage.CachedResponseData)
     binds: [B:22:0x00b3, B:57:0x0221] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0243 -> B:54:0x01eb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0302 -> B:15:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(io.ktor.client.plugins.cache.storage.FileCacheStorage r11, io.ktor.utils.io.ByteChannel r12, io.ktor.client.plugins.cache.storage.CachedResponseData r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 854
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage.d(io.ktor.client.plugins.cache.storage.FileCacheStorage, io.ktor.utils.io.ByteChannel, io.ktor.client.plugins.cache.storage.CachedResponseData, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static String e(Url url) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(d.n(url.getUrlString()));
        bArrDigest.getClass();
        return CryptoKt.b(bArrDigest);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object a(Url url, ContinuationImpl continuationImpl) throws Throwable {
        FileCacheStorage$findAll$1 fileCacheStorage$findAll$1;
        if (continuationImpl instanceof FileCacheStorage$findAll$1) {
            fileCacheStorage$findAll$1 = (FileCacheStorage$findAll$1) continuationImpl;
            int i2 = fileCacheStorage$findAll$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fileCacheStorage$findAll$1.label = i2 - Integer.MIN_VALUE;
            } else {
                fileCacheStorage$findAll$1 = new FileCacheStorage$findAll$1(this, continuationImpl);
            }
        } else {
            fileCacheStorage$findAll$1 = new FileCacheStorage$findAll$1(this, continuationImpl);
        }
        Object objG = fileCacheStorage$findAll$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = fileCacheStorage$findAll$1.label;
        if (i3 == 0) {
            b.b(objG);
            e(url);
            fileCacheStorage$findAll$1.label = 1;
            objG = g(fileCacheStorage$findAll$1);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objG);
        }
        return CollectionsKt.t0((Iterable) objG);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object b(Url url, Map map, Continuation continuation) throws Throwable {
        FileCacheStorage$find$1 fileCacheStorage$find$1;
        if (continuation instanceof FileCacheStorage$find$1) {
            fileCacheStorage$find$1 = (FileCacheStorage$find$1) continuation;
            int i2 = fileCacheStorage$find$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fileCacheStorage$find$1.label = i2 - Integer.MIN_VALUE;
            } else {
                fileCacheStorage$find$1 = new FileCacheStorage$find$1(this, continuation);
            }
        } else {
            fileCacheStorage$find$1 = new FileCacheStorage$find$1(this, continuation);
        }
        Object objG = fileCacheStorage$find$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = fileCacheStorage$find$1.label;
        if (i3 == 0) {
            b.b(objG);
            e(url);
            fileCacheStorage$find$1.L$0 = map;
            fileCacheStorage$find$1.label = 1;
            objG = g(fileCacheStorage$find$1);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = (Map) fileCacheStorage$find$1.L$0;
            b.b(objG);
        }
        for (Object obj : (Set) objG) {
            CachedResponseData cachedResponseData = (CachedResponseData) obj;
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (!Intrinsics.b(cachedResponseData.f3285h.get(str), (String) entry.getValue())) {
                    }
                }
            }
            return obj;
        }
        return null;
    }

    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object c(Url url, CachedResponseData cachedResponseData, ContinuationImpl continuationImpl) throws Throwable {
        Object objS = ki1.S(null, new FileCacheStorage$store$2(this, url, cachedResponseData, null), continuationImpl);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0324  */
    /* JADX WARN: Code duplicated, block: B:71:0x0342  */
    /* JADX WARN: Code duplicated, block: B:75:0x036f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x0484 -> B:101:0x048f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x036f -> B:76:0x0373). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(io.ktor.utils.io.ByteReadChannel r25, kotlin.coroutines.jvm.internal.ContinuationImpl r26) {
        /*
            Method dump skipped, instruction units count: 1346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage.f(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(ContinuationImpl continuationImpl) throws Throwable {
        FileCacheStorage$readCache$1 fileCacheStorage$readCache$1;
        Mutex mutex;
        if (continuationImpl instanceof FileCacheStorage$readCache$1) {
            fileCacheStorage$readCache$1 = (FileCacheStorage$readCache$1) continuationImpl;
            int i2 = fileCacheStorage$readCache$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fileCacheStorage$readCache$1.label = i2 - Integer.MIN_VALUE;
            } else {
                fileCacheStorage$readCache$1 = new FileCacheStorage$readCache$1(this, continuationImpl);
            }
        } else {
            fileCacheStorage$readCache$1 = new FileCacheStorage$readCache$1(this, continuationImpl);
        }
        Object objH = fileCacheStorage$readCache$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = fileCacheStorage$readCache$1.label;
        if (i3 == 0) {
            b.b(objH);
            throw null;
        }
        if (i3 == 1) {
            Mutex mutex2 = (Mutex) fileCacheStorage$readCache$1.L$1;
            String str = (String) fileCacheStorage$readCache$1.L$0;
            b.b(objH);
            try {
                fileCacheStorage$readCache$1.L$0 = mutex2;
                fileCacheStorage$readCache$1.L$1 = null;
                fileCacheStorage$readCache$1.label = 2;
                objH = h(str, fileCacheStorage$readCache$1);
                if (objH == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
            } catch (Throwable th) {
                th = th;
                mutex = mutex2;
                mutex.b(null);
                throw th;
            }
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex = (Mutex) fileCacheStorage$readCache$1.L$0;
            try {
                b.b(objH);
            } catch (Throwable th2) {
                th = th2;
                mutex.b(null);
                throw th;
            }
        }
        Set set = (Set) objH;
        mutex.b(null);
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b5 A[Catch: all -> 0x00d4, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00d4, blocks: (B:42:0x00b5, B:50:0x00d7, B:35:0x0090), top: B:66:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r12v0, types: [io.ktor.client.plugins.cache.storage.FileCacheStorage] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.io.BufferedInputStream, java.io.InputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ca -> B:46:0x00cd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(java.lang.String r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage.h(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
