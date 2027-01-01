package com.newleaf.app.android.victor.player.ad;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainRecommendData$2$invokeSuspend$$inlined$runOnMain$1", f = "VideoCardManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class VideoCardManager$tryAgainRecommendData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallBookBean $item$inlined;
    final /* synthetic */ u44 $onSuccess$inlined;
    final /* synthetic */ String $playerUrl$inlined;
    final /* synthetic */ BaseResp $ret$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCardManager$tryAgainRecommendData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, u44 u44Var, HallBookBean hallBookBean, String str, BaseResp baseResp) {
        super(2, continuation);
        this.$onSuccess$inlined = u44Var;
        this.$item$inlined = hallBookBean;
        this.$playerUrl$inlined = str;
        this.$ret$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoCardManager$tryAgainRecommendData$2$invokeSuspend$$inlined$runOnMain$1 videoCardManager$tryAgainRecommendData$2$invokeSuspend$$inlined$runOnMain$1 = new VideoCardManager$tryAgainRecommendData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$onSuccess$inlined, this.$item$inlined, this.$playerUrl$inlined, this.$ret$inlined);
        videoCardManager$tryAgainRecommendData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return videoCardManager$tryAgainRecommendData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VideoCardManager$tryAgainRecommendData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        u44 u44Var = this.$onSuccess$inlined;
        HallBookBean hallBookBean = this.$item$inlined;
        String str = this.$playerUrl$inlined;
        T t = this.$ret$inlined.data;
        t.getClass();
        u44Var.invoke(hallBookBean, str, Boxing.boxInt(((VideoCardData) t).getRequest_delay_seconds()));
        return Unit.a;
    }
}
