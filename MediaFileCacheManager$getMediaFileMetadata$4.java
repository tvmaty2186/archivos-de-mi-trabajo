package io.bidmachine.util.cache;

import defpackage.dd6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ws1;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Ldd6;", "<anonymous>", "(Lws1;)Ldd6;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileMetadata$4", f = "MediaFileCacheManager.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
final class MediaFileCacheManager$getMediaFileMetadata$4 extends SuspendLambda implements Function2<ws1, Continuation<? super dd6>, Object> {
    final /* synthetic */ String $mediaUrl;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaFileCacheManager$getMediaFileMetadata$4(a aVar, String str, Continuation<? super MediaFileCacheManager$getMediaFileMetadata$4> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$mediaUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MediaFileCacheManager$getMediaFileMetadata$4(this.this$0, this.$mediaUrl, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super dd6> continuation) {
        return ((MediaFileCacheManager$getMediaFileMetadata$4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        a aVar = this.this$0;
        File fileG = aVar.g(this.$mediaUrl);
        if (fileG == null) {
            return null;
        }
        this.label = 1;
        Object objS = ki1.S(aVar.d.a(), new MediaFileCacheManager$getMediaFileMetadata$2(aVar, fileG, null), this);
        return objS == coroutine_suspended ? coroutine_suspended : objS;
    }
}
