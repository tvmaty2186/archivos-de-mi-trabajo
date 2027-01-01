package com.crazymaple.reelshort.common.base;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.DeeplinkRecommendJumpInfo;
import defpackage.gi1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qp;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/bean/DeeplinkRecommendJumpInfo;", "<anonymous>", "(Lws1;)Lcom/newleaf/app/android/victor/base/BaseResp;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.common.base.BaseBookViewModel$getRecommendHallByType$2$resp$1", f = "BaseBookViewModel.kt", i = {}, l = {PsExtractor.PRIVATE_STREAM_1}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
public final class BaseBookViewModel$getRecommendHallByType$2$resp$1 extends SuspendLambda implements Function2<ws1, Continuation<? super BaseResp<DeeplinkRecommendJumpInfo>>, Object> {
    final /* synthetic */ String $bookId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBookViewModel$getRecommendHallByType$2$resp$1(String str, Continuation<? super BaseBookViewModel$getRecommendHallByType$2$resp$1> continuation) {
        super(2, continuation);
        this.$bookId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseBookViewModel$getRecommendHallByType$2$resp$1(this.$bookId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super BaseResp<DeeplinkRecommendJumpInfo>> continuation) {
        return ((BaseBookViewModel$getRecommendHallByType$2$resp$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        gi1 gi1VarB = qp.b();
        String str = this.$bookId;
        this.label = 1;
        Object objA = gi1VarB.A(str, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
