package io.ktor.client.plugins.cache.storage;

import defpackage.cz5;
import defpackage.j2b;
import defpackage.m55;
import defpackage.nd3;
import io.ktor.client.plugins.cache.HttpCacheKt;
import io.ktor.util.logging.LoggerJvmKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", i = {0, 0}, l = {252}, m = "deleteCache", n = {"urlHex", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
final class FileCacheStorage$deleteCache$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FileCacheStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileCacheStorage$deleteCache$1(FileCacheStorage fileCacheStorage, Continuation<? super FileCacheStorage$deleteCache$1> continuation) {
        super(continuation);
        this.this$0 = fileCacheStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        FileCacheStorage fileCacheStorage = this.this$0;
        fileCacheStorage.getClass();
        int i2 = this.label;
        if ((i2 & Integer.MIN_VALUE) != 0) {
            this.label = i2 - Integer.MIN_VALUE;
        } else {
            this = new FileCacheStorage$deleteCache$1(fileCacheStorage, this);
        }
        Object obj2 = this.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            b.b(obj2);
            throw null;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Mutex mutex = (Mutex) this.L$1;
        String str = (String) this.L$0;
        b.b(obj2);
        try {
            File file = new File((File) null, str);
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Exception e) {
                    cz5 cz5Var = HttpCacheKt.a;
                    if (LoggerJvmKt.a(cz5Var)) {
                        cz5Var.trace("Exception during cache deletion in a file: " + nd3.b(e));
                    }
                }
            }
            Unit unit = Unit.a;
            mutex.b(null);
            return Unit.a;
        } catch (Throwable th) {
            mutex.b(null);
            throw th;
        }
    }
}
