package io.ktor.client.plugins.cache.storage;

import defpackage.abc;
import defpackage.j2b;
import defpackage.m55;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2}, l = {254, 257, 258}, m = "remove", n = {"varyKeys", "urlHex", "this_$iv", "$this$withLock_u24default$iv$iv", "varyKeys", "urlHex", "this_$iv", "$this$withLock_u24default$iv$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0"})
final class FileCacheStorage$remove$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FileCacheStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileCacheStorage$remove$1(FileCacheStorage fileCacheStorage, Continuation<? super FileCacheStorage$remove$1> continuation) {
        super(continuation);
        this.this$0 = fileCacheStorage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        ?? r10;
        FileCacheStorage fileCacheStorage;
        String str;
        Map map;
        ArrayList arrayList;
        ?? r11;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        FileCacheStorage fileCacheStorage2 = this.this$0;
        fileCacheStorage2.getClass();
        int i2 = this.label;
        if ((i2 & Integer.MIN_VALUE) != 0) {
            this.label = i2 - Integer.MIN_VALUE;
        } else {
            this = new FileCacheStorage$remove$1(fileCacheStorage2, this);
        }
        Object objH = this.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        if (r1 == 0) {
            b.b(objH);
            FileCacheStorage.e(null);
            int i3 = FileCacheStorage$updateCache$mutex$1.a;
            throw null;
        }
        try {
            try {
                if (r1 == 1) {
                    Mutex mutex = (Mutex) this.L$3;
                    fileCacheStorage = (FileCacheStorage) this.L$2;
                    String str2 = (String) this.L$1;
                    Map map2 = (Map) this.L$0;
                    b.b(objH);
                    this.L$0 = map2;
                    this.L$1 = str2;
                    this.L$2 = fileCacheStorage;
                    this.L$3 = mutex;
                    this.label = 2;
                    objH = fileCacheStorage.h(str2, this);
                    if (objH != coroutine_suspended) {
                        str = str2;
                        map = map2;
                        r1 = mutex;
                    }
                    return coroutine_suspended;
                }
                if (r1 == 2) {
                    Mutex mutex2 = (Mutex) this.L$3;
                    fileCacheStorage = (FileCacheStorage) this.L$2;
                    str = (String) this.L$1;
                    map = (Map) this.L$0;
                    b.b(objH);
                    r1 = mutex2;
                } else {
                    if (r1 != 3) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r10 = (Mutex) this.L$0;
                    try {
                        b.b(objH);
                        r11 = r10;
                    } catch (Throwable th) {
                        th = th;
                        r10.b(null);
                        throw th;
                    }
                }
                r11.b(null);
                return Unit.a;
                fileCacheStorage.getClass();
                if (abc.v(new FileCacheStorage$writeCacheUnsafe$2(fileCacheStorage, str, arrayList, null), this) != coroutine_suspended) {
                    r11 = r1;
                    r11.b(null);
                    return Unit.a;
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                r10 = r1;
                r10.b(null);
                throw th;
            }
            arrayList = new ArrayList();
            for (Object obj2 : (Set) objH) {
                if (!Intrinsics.b(((CachedResponseData) obj2).f3285h, map)) {
                    arrayList.add(obj2);
                }
            }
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
