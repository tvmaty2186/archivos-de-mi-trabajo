package io.bidmachine.util.cache;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.d33;
import defpackage.j2b;
import defpackage.m55;
import defpackage.sy2;
import defpackage.ws1;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lkotlin/Result;", "Lsy2;", "<anonymous>", "(Lws1;)Lkotlin/Result;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1", f = "MediaFileCacheManager.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE}, m = "invokeSuspend", n = {}, s = {})
public final class MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Result<? extends sy2>>, Object> {
    final /* synthetic */ long $headRequestTimeout;
    final /* synthetic */ String $mediaUrl;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1(a aVar, String str, long j, Continuation<? super MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$mediaUrl = str;
        this.$headRequestTimeout = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1(this.this$0, this.$mediaUrl, this.$headRequestTimeout, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Result<sy2>> continuation) {
        return ((MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objB;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            io.bidmachine.util.download.b bVar = this.this$0.b;
            String str = this.$mediaUrl;
            d33 d33Var = new d33(this.$headRequestTimeout);
            this.label = 1;
            objB = bVar.b(str, d33Var, this);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            objB = ((Result) obj).getValue();
        }
        return Result.m805boximpl(objB);
    }
}
