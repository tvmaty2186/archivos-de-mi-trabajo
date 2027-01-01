package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.MsgRedPointBean;
import defpackage.dq8;
import defpackage.eq8;
import defpackage.gi1;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getEarnRewardsStatus$2", f = "PlayerViewModel.kt", i = {}, l = {3040}, m = "invokeSuspend", n = {}, nl = {3039}, s = {}, v = 2)
final class PlayerViewModel$getEarnRewardsStatus$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ dq8 $myListQuery;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$getEarnRewardsStatus$2(dq8 dq8Var, h hVar, Continuation<? super PlayerViewModel$getEarnRewardsStatus$2> continuation) {
        super(2, continuation);
        this.$myListQuery = dq8Var;
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$getEarnRewardsStatus$2(this.$myListQuery, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$getEarnRewardsStatus$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z = true;
        if (i2 == 0) {
            kotlin.b.b(obj);
            Object objN = ji1.n(gi1.class);
            objN.getClass();
            this.label = 1;
            obj = ((gi1) objN).H(1, 1, "1", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        BaseResp baseResp = (BaseResp) obj;
        if (baseResp.isResponceOk()) {
            eq8 eq8Var = eq8.a;
            dq8 dq8Var = this.$myListQuery;
            T t = baseResp.data;
            t.getClass();
            eq8Var.a(dq8Var, (MsgRedPointBean) t);
            T t2 = baseResp.data;
            h hVar = this.this$0;
            MsgRedPointBean msgRedPointBean = (MsgRedPointBean) t2;
            msgRedPointBean.getClass();
            eq8.k = msgRedPointBean;
            if (msgRedPointBean.getDailyRemainBonus() <= 0 && msgRedPointBean.getUnclaimedBonus() <= 0) {
                z = false;
            }
            hVar.N = z;
        } else {
            rv.C("PlayDate", "[AdPay] redPoint fail");
        }
        return Unit.a;
    }
}
