package io.ktor.client.plugins.cache.storage;

import defpackage.cz5;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.nd3;
import defpackage.ws1;
import io.ktor.client.plugins.cache.HttpCacheKt;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.jvm.javaio.WritingKt;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCacheUnsafe$2", f = "FileCacheStorage.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
final class FileCacheStorage$writeCacheUnsafe$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Object>, Object> {
    final /* synthetic */ List<CachedResponseData> $caches;
    final /* synthetic */ String $urlHex;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FileCacheStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileCacheStorage$writeCacheUnsafe$2(FileCacheStorage fileCacheStorage, String str, List<CachedResponseData> list, Continuation<? super FileCacheStorage$writeCacheUnsafe$2> continuation) {
        super(2, continuation);
        this.this$0 = fileCacheStorage;
        this.$urlHex = str;
        this.$caches = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileCacheStorage$writeCacheUnsafe$2 fileCacheStorage$writeCacheUnsafe$2 = new FileCacheStorage$writeCacheUnsafe$2(this.this$0, this.$urlHex, this.$caches, continuation);
        fileCacheStorage$writeCacheUnsafe$2.L$0 = obj;
        return fileCacheStorage$writeCacheUnsafe$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<Object> continuation) {
        return ((FileCacheStorage$writeCacheUnsafe$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Closeable closeable;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            ws1 ws1Var = (ws1) this.L$0;
            ByteChannel byteChannel = new ByteChannel(false);
            try {
                this.this$0.getClass();
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File((File) null, this.$urlHex)), 8192);
                try {
                    ki1.C(ws1Var, null, null, new FileCacheStorage$writeCacheUnsafe$2$1$1(byteChannel, this.$caches, this.this$0, null), 3);
                    this.L$0 = bufferedOutputStream;
                    this.label = 1;
                    obj = WritingKt.a(byteChannel, bufferedOutputStream, Long.MAX_VALUE, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable = bufferedOutputStream;
                } catch (Throwable th) {
                    th = th;
                    closeable = bufferedOutputStream;
                    throw th;
                }
            } catch (Exception e) {
                cz5 cz5Var = HttpCacheKt.a;
                if (LoggerJvmKt.a(cz5Var)) {
                    cz5Var.trace("Exception during saving a cache to a file: " + nd3.b(e));
                }
                return Unit.a;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            closeable = (Closeable) this.L$0;
            try {
                b.b(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    l8c.b(closeable, th);
                    throw th3;
                }
            }
        }
        Long lBoxLong = Boxing.boxLong(((Number) obj).longValue());
        l8c.b(closeable, null);
        return lBoxLong;
    }
}
