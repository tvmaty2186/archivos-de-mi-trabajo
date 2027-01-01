package io.ktor.client.plugins.cache.storage;

import defpackage.abc;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import io.ktor.http.Url;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$store$2", f = "FileCacheStorage.kt", i = {0, 0, 0, 1, 1, 1, 2}, l = {254, 257, 258}, m = "invokeSuspend", n = {"urlHex", "this_$iv", "$this$withLock_u24default$iv$iv", "urlHex", "this_$iv", "$this$withLock_u24default$iv$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$0"})
final class FileCacheStorage$store$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ CachedResponseData $data;
    final /* synthetic */ Url $url;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ FileCacheStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileCacheStorage$store$2(FileCacheStorage fileCacheStorage, Url url, CachedResponseData cachedResponseData, Continuation<? super FileCacheStorage$store$2> continuation) {
        super(2, continuation);
        this.this$0 = fileCacheStorage;
        this.$url = url;
        this.$data = cachedResponseData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileCacheStorage$store$2(this.this$0, this.$url, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((FileCacheStorage$store$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? r11;
        CachedResponseData cachedResponseData;
        FileCacheStorage fileCacheStorage;
        String str;
        ArrayList arrayListC0;
        ?? r12;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        if (r1 == 0) {
            b.b(obj);
            FileCacheStorage fileCacheStorage2 = this.this$0;
            Url url = this.$url;
            fileCacheStorage2.getClass();
            FileCacheStorage.e(url);
            this.this$0.getClass();
            int i2 = FileCacheStorage$updateCache$mutex$1.a;
            throw null;
        }
        try {
            try {
                if (r1 == 1) {
                    Mutex mutex = (Mutex) this.L$3;
                    cachedResponseData = (CachedResponseData) this.L$2;
                    FileCacheStorage fileCacheStorage3 = (FileCacheStorage) this.L$1;
                    String str2 = (String) this.L$0;
                    b.b(obj);
                    this.L$0 = str2;
                    this.L$1 = fileCacheStorage3;
                    this.L$2 = cachedResponseData;
                    this.L$3 = mutex;
                    this.label = 2;
                    obj = fileCacheStorage3.h(str2, this);
                    if (obj != coroutine_suspended) {
                        fileCacheStorage = fileCacheStorage3;
                        str = str2;
                        r1 = mutex;
                    }
                    return coroutine_suspended;
                }
                if (r1 == 2) {
                    Mutex mutex2 = (Mutex) this.L$3;
                    cachedResponseData = (CachedResponseData) this.L$2;
                    fileCacheStorage = (FileCacheStorage) this.L$1;
                    str = (String) this.L$0;
                    b.b(obj);
                    r1 = mutex2;
                } else {
                    if (r1 != 3) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r11 = (Mutex) this.L$0;
                    try {
                        b.b(obj);
                        r12 = r11;
                    } catch (Throwable th) {
                        th = th;
                        r11.b(null);
                        throw th;
                    }
                }
                r12.b(null);
                return Unit.a;
                fileCacheStorage.getClass();
                if (abc.v(new FileCacheStorage$writeCacheUnsafe$2(fileCacheStorage, str, arrayListC0, null), this) != coroutine_suspended) {
                    r12 = r1;
                    r12.b(null);
                    return Unit.a;
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                r11 = r1;
                r11.b(null);
                throw th;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Set) obj) {
                if (!Intrinsics.b(((CachedResponseData) obj2).f3285h, cachedResponseData.f3285h)) {
                    arrayList.add(obj2);
                }
            }
            arrayListC0 = CollectionsKt.c0(arrayList, cachedResponseData);
            this.L$0 = r1;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 3;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
