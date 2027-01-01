package io.bidmachine.util.cache;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lws1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$withContextAndLock$2", f = "MediaFileCacheManager.kt", i = {0, 0, 1}, l = {601, TTAdConstant.AD_ID_IS_NULL_CODE}, m = "invokeSuspend", n = {"$this$withContext", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
final class MediaFileCacheManager$withContextAndLock$2 extends SuspendLambda implements Function2<ws1, Continuation<Object>, Object> {
    final /* synthetic */ Function2<ws1, Continuation<Object>, Object> $block;
    final /* synthetic */ Mutex $mutex;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MediaFileCacheManager$withContextAndLock$2(Mutex mutex, Function2<? super ws1, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super MediaFileCacheManager$withContextAndLock$2> continuation) {
        super(2, continuation);
        this.$mutex = mutex;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        MediaFileCacheManager$withContextAndLock$2 mediaFileCacheManager$withContextAndLock$2 = new MediaFileCacheManager$withContextAndLock$2(this.$mutex, this.$block, continuation);
        mediaFileCacheManager$withContextAndLock$2.L$0 = obj;
        return mediaFileCacheManager$withContextAndLock$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<Object> continuation) {
        return ((MediaFileCacheManager$withContextAndLock$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        ws1 ws1Var;
        Mutex mutex;
        Function2<ws1, Continuation<Object>, Object> function2;
        Throwable th;
        Mutex mutex2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                ws1Var = (ws1) this.L$0;
                mutex = this.$mutex;
                function2 = this.$block;
                this.L$0 = ws1Var;
                this.L$1 = mutex;
                this.L$2 = function2;
                this.label = 1;
                if (mutex.a(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = (Mutex) this.L$0;
                try {
                    kotlin.b.b(obj);
                    mutex2.b(null);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.b(null);
                    throw th;
                }
            }
            function2 = (Function2) this.L$2;
            Mutex mutex3 = (Mutex) this.L$1;
            ws1Var = (ws1) this.L$0;
            kotlin.b.b(obj);
            mutex = mutex3;
            this.L$0 = mutex;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            Object objInvoke = function2.invoke(ws1Var, this);
            if (objInvoke != coroutine_suspended) {
                Mutex mutex4 = mutex;
                obj = objInvoke;
                mutex2 = mutex4;
                mutex2.b(null);
                return obj;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.b(null);
            throw th;
        }
    }
}
