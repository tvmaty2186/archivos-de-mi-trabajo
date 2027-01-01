package com.crazymaple.reelshort.common.base;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.DeeplinkRecommendJumpInfo;
import defpackage.j2b;
import defpackage.m55;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.common.base.BaseBookViewModel$getRecommendHallByType$2", f = "BaseBookViewModel.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, nl = {191}, s = {}, v = 2)
final class BaseBookViewModel$getRecommendHallByType$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBookViewModel$getRecommendHallByType$2(a aVar, String str, Continuation<? super BaseBookViewModel$getRecommendHallByType$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$bookId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseBookViewModel$getRecommendHallByType$2(this.this$0, this.$bookId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BaseBookViewModel$getRecommendHallByType$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            BaseBookViewModel$getRecommendHallByType$2$resp$1 baseBookViewModel$getRecommendHallByType$2$resp$1 = new BaseBookViewModel$getRecommendHallByType$2$resp$1(this.$bookId, null);
            this.label = 1;
            obj = com.newleaf.app.android.victor.util.b.d(baseBookViewModel$getRecommendHallByType$2$resp$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        BaseResp baseResp = (BaseResp) obj;
        if (baseResp == null || !baseResp.isResponceOk() || ((DeeplinkRecommendJumpInfo) baseResp.data).getCurrentLevel1TabId() <= 0) {
            throw new Exception("getRecommendHallByType error");
        }
        this.this$0.S = (DeeplinkRecommendJumpInfo) baseResp.data;
        return Unit.a;
    }
}
