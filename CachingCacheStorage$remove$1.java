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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.cache.storage.CachingCacheStorage", f = "FileCacheStorage.kt", i = {0}, l = {63, 64}, m = "remove", n = {"url"}, s = {"L$0"})
final class CachingCacheStorage$remove$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CachingCacheStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CachingCacheStorage$remove$1(CachingCacheStorage cachingCacheStorage, Continuation<? super CachingCacheStorage$remove$1> continuation) {
        super(continuation);
        this.this$0 = cachingCacheStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        CachingCacheStorage cachingCacheStorage = this.this$0;
        cachingCacheStorage.getClass();
        int i2 = this.label;
        if ((i2 & Integer.MIN_VALUE) != 0) {
            this.label = i2 - Integer.MIN_VALUE;
        } else {
            this = new CachingCacheStorage$remove$1(cachingCacheStorage, this);
        }
        Object obj2 = this.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            b.b(obj2);
            this.L$0 = null;
            this.label = 1;
            throw null;
        }
        if (i3 == 1) {
            Url url = (Url) this.L$0;
            b.b(obj2);
            this.L$0 = null;
            this.L$1 = url;
            this.label = 2;
            throw null;
        }
        if (i3 != 2) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Url url2 = (Url) this.L$1;
        Map map = (Map) this.L$0;
        b.b(obj2);
        map.put(url2, obj2);
        return Unit.a;
    }
}
