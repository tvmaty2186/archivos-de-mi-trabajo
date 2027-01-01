package com.newleaf.app.android.victor.player.ad;

import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qp;
import defpackage.u3b;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/player/ad/VideoCardData;", "<anonymous>", "(Lws1;)Lcom/newleaf/app/android/victor/base/BaseResp;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainVipSubscribeData$2$ret$1", f = "VideoCardManager.kt", i = {}, l = {1652}, m = "invokeSuspend", n = {}, nl = {1656}, s = {}, v = 2)
public final class VideoCardManager$tryAgainVipSubscribeData$2$ret$1 extends SuspendLambda implements Function2<ws1, Continuation<? super BaseResp<VideoCardData>>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ u3b $cacheData;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCardManager$tryAgainVipSubscribeData$2$ret$1(String str, u3b u3bVar, d dVar, Continuation<? super VideoCardManager$tryAgainVipSubscribeData$2$ret$1> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$cacheData = u3bVar;
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoCardManager$tryAgainVipSubscribeData$2$ret$1(this.$bookId, this.$cacheData, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super BaseResp<VideoCardData>> continuation) {
        return ((VideoCardManager$tryAgainVipSubscribeData$2$ret$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
        n3b n3bVarC = qp.c();
        String str = this.$bookId;
        String card_id = this.$cacheData.b.getCard_id();
        String strL = this.this$0.l();
        this.label = 1;
        Object objP1 = n3bVarC.P1(str, card_id, strL, this);
        return objP1 == coroutine_suspended ? coroutine_suspended : objP1;
    }
}
