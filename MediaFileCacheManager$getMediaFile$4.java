package io.bidmachine.util.cache;

import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ofa;
import defpackage.ws1;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lkotlin/Result;", "Ljava/io/File;", "<anonymous>", "(Lws1;)Lkotlin/Result;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$4", f = "MediaFileCacheManager.kt", i = {1}, l = {181, 184}, m = "invokeSuspend", n = {"result"}, s = {"L$0"})
final class MediaFileCacheManager$getMediaFile$4 extends SuspendLambda implements Function2<ws1, Continuation<? super Result<? extends File>>, Object> {
    final /* synthetic */ List<String> $mediaUrlList;
    Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaFileCacheManager$getMediaFile$4(a aVar, List<String> list, Continuation<? super MediaFileCacheManager$getMediaFile$4> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$mediaUrlList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MediaFileCacheManager$getMediaFile$4(this.this$0, this.$mediaUrlList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Result<? extends File>> continuation) {
        return ((MediaFileCacheManager$getMediaFile$4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objA;
        Object obj2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            a aVar = this.this$0;
            List<String> list = this.$mediaUrlList;
            this.label = 1;
            objA = a.a(aVar, list, this);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            kotlin.b.b(obj);
            objA = ((Result) obj).getValue();
        } else {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.L$0;
            kotlin.b.b(obj);
        }
        objA = obj2;
        return Result.m805boximpl(objA);
        File file = (File) (Result.m812isFailureimpl(objA) ? null : objA);
        if (file != null) {
            a aVar2 = this.this$0;
            if (ofa.k(file)) {
                b bVarB = a.b(aVar2);
                this.L$0 = objA;
                this.label = 2;
                Object objS = ki1.S(bVarB.a.a(), new MediaFileMetadataManager$trackUsage$2(bVarB, file, null), this);
                if (objS != coroutine_suspended) {
                    Object obj3 = objA;
                    obj = objS;
                    obj2 = obj3;
                    objA = obj2;
                }
                return coroutine_suspended;
            }
            a.b(aVar2).b(file);
        }
        return Result.m805boximpl(objA);
    }
}
