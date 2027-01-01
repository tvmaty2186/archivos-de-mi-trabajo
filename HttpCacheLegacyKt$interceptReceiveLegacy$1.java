package io.ktor.client.plugins.cache;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ti1;
import defpackage.wd0;
import io.ktor.client.plugins.cache.storage.HttpCacheStorage;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.events.Events;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.util.pipeline.PipelineContext;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.cache.HttpCacheLegacyKt", f = "HttpCacheLegacy.kt", i = {0}, l = {61, 62, 82}, m = "interceptReceiveLegacy", n = {"$this$interceptReceiveLegacy"}, s = {"L$0"})
final class HttpCacheLegacyKt$interceptReceiveLegacy$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public HttpCacheLegacyKt$interceptReceiveLegacy$1(Continuation<? super HttpCacheLegacyKt$interceptReceiveLegacy$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object next;
        HttpCacheEntry httpCacheEntryA;
        Map.Entry entry;
        HttpResponse httpResponseA;
        PipelineContext pipelineContext;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        if (this instanceof HttpCacheLegacyKt$interceptReceiveLegacy$1) {
            int i2 = this.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                this.label = i2 - Integer.MIN_VALUE;
            } else {
                this = new HttpCacheLegacyKt$interceptReceiveLegacy$1(this);
            }
        } else {
            this = new HttpCacheLegacyKt$interceptReceiveLegacy$1(this);
        }
        Object objA = this.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        HttpResponse httpResponse = null;
        Object[] objArr = 0;
        HttpResponse httpResponse2 = null;
        PipelineContext pipelineContext2 = null;
        Object[] objArr2 = 0;
        HttpResponse httpResponse3 = null;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        HttpResponse httpResponse4 = null;
        HttpResponse httpResponse5 = null;
        HttpResponse httpResponse6 = null;
        if (i3 == 0) {
            b.b(objA);
            HttpStatusCode c = httpResponse.getC();
            c.getClass();
            int i4 = c.a;
            if (200 > i4 || i4 >= 300) {
                HttpStatusCode c2 = httpResponse6.getC();
                HttpStatusCode.c.getClass();
                if (Intrinsics.b(c2, HttpStatusCode.j)) {
                    HttpRequest httpRequestE = httpResponse5.getA().e();
                    Url b = httpResponse4.getA().e().getB();
                    List listA = HttpMessagePropertiesKt.a(null);
                    CacheControl.a.getClass();
                    HttpCacheStorage httpCacheStorage = listA.contains(CacheControl.d) ? (objArr == true ? 1 : 0).b : (objArr4 == true ? 1 : 0).a;
                    Map mapC = HttpCacheEntryKt.c(null);
                    if (mapC.isEmpty()) {
                        wd0 wd0VarA = HttpCacheKt.a(httpRequestE.getD(), new HttpCacheLegacyKt$findResponse$requestHeaders$1(httpRequestE.getD()), new HttpCacheLegacyKt$findResponse$requestHeaders$2(httpRequestE.getD()));
                        Iterator it = CollectionsKt.i0(httpCacheStorage.b(b), new Comparator() { // from class: io.ktor.client.plugins.cache.HttpCacheLegacyKt$findResponse$$inlined$sortedByDescending$1
                            @Override // java.util.Comparator
                            public final int compare(Object obj2, Object obj3) {
                                return ti1.b(((HttpCacheEntry) obj3).b.getF(), ((HttpCacheEntry) obj2).b.getF());
                            }
                        }).iterator();
                        loop0: while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            Map map = ((HttpCacheEntry) next).a;
                            if (!map.isEmpty()) {
                                Iterator it2 = map.entrySet().iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        break loop0;
                                    }
                                    entry = (Map.Entry) it2.next();
                                } while (wd0VarA.invoke((String) entry.getKey()).equals((String) entry.getValue()));
                            } else {
                                break;
                            }
                        }
                        httpCacheEntryA = (HttpCacheEntry) next;
                    } else {
                        httpCacheEntryA = httpCacheStorage.a(b, mapC);
                    }
                    if (httpCacheEntryA == null) {
                        httpResponseA = null;
                    } else {
                        (objArr3 == true ? 1 : 0).getClass();
                        httpCacheStorage.c(b, new HttpCacheEntry(HttpCacheEntryKt.b(null, false), httpCacheEntryA.a, httpCacheEntryA.b, httpCacheEntryA.c));
                        httpResponseA = httpCacheEntryA.a();
                    }
                    if (httpResponseA == null) {
                        throw new InvalidCacheStateException(httpResponse3.getA().e().getB());
                    }
                    if (HttpCacheEntryKt.c(httpResponseA).size() != HttpCacheEntryKt.c(null).size()) {
                        HttpCacheKt.a.warn("Vary header mismatch on cached response for " + httpResponse2.getA().e().getB() + ". Received 304 Not Modified with Vary: " + HttpCacheEntryKt.c(null) + " but cached response has Vary: " + HttpCacheEntryKt.c(httpResponseA) + ". According to RFC 7232 §4.1 and RFC 9111 §4.1, the server must include the full Vary header in 304 responses. Proceeding with cached response despite mismatch. Consider reporting this issue to the server maintainers.");
                    }
                    Events events = (objArr2 == true ? 1 : 0).j;
                    HttpCache.e.getClass();
                    events.a(HttpCache.g, httpResponseA);
                    this.label = 3;
                    if (pipelineContext2.g(httpResponseA, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.a;
            }
            this.L$0 = null;
            this.label = 1;
            objA = HttpCacheLegacyKt.a(null, null, this);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            pipelineContext = null;
            this.L$0 = null;
            this.label = 2;
            if (pipelineContext.g((HttpResponse) objA, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i3 == 1) {
            pipelineContext = (PipelineContext) this.L$0;
            b.b(objA);
            this.L$0 = null;
            this.label = 2;
            if (pipelineContext.g((HttpResponse) objA, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    b.b(objA);
                    return Unit.a;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objA);
        }
        return Unit.a;
    }
}
