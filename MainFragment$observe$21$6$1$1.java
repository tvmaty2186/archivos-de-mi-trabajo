package com.newleaf.app.android.victor.hall;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.MsgRedPointBean;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.util.g;
import defpackage.eq8;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.ws1;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.MainFragment$observe$21$6$1$1", f = "MainFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class MainFragment$observe$21$6$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp<MsgRedPointBean> $resp;
    final /* synthetic */ MsgRedPointBean $this_apply;
    int label;
    final /* synthetic */ MainFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainFragment$observe$21$6$1$1(BaseResp<MsgRedPointBean> baseResp, MsgRedPointBean msgRedPointBean, MainFragment mainFragment, Continuation<? super MainFragment$observe$21$6$1$1> continuation) {
        super(2, continuation);
        this.$resp = baseResp;
        this.$this_apply = msgRedPointBean;
        this.this$0 = mainFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainFragment$observe$21$6$1$1(this.$resp, this.$this_apply, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MainFragment$observe$21$6$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        eq8 eq8Var = eq8.a;
        MsgRedPointBean msgRedPointBean = this.$resp.data;
        msgRedPointBean.getClass();
        eq8.k = msgRedPointBean;
        Class cls = Boolean.TYPE;
        LiveEventBus.get(EventBusConfigKt.EVENT_PROFILE_POINT_UPDATE, cls).post(Boxing.boxBoolean(this.$this_apply.getFeedBackReplyCount() > 0 || this.$this_apply.getMyFollowedActorPoint() || this.$this_apply.getMsgCenterCount() > 0));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_HAS_CHECK_IN, cls).post(Boxing.boxBoolean(this.$this_apply.getHasVipCheckIn()));
        g gVar = g.a;
        long jH = g.h();
        if (jH != 0 && ji1.a(jH) < 1) {
            MsgRedPointBean msgRedPointBean2 = this.$this_apply;
            MainFragment mainFragment = this.this$0;
            boolean z = msgRedPointBean2.getUnclaimedBonus() > 0 || this.$this_apply.getHasVipCheckIn() || this.$this_apply.getVipTaskPoints() > 0;
            LinkedHashSet linkedHashSet = MainFragment.L;
            mainFragment.a0(z);
        } else if (this.$this_apply.getDailyRemainBonus() > 0) {
            MainFragment mainFragment2 = this.this$0;
            int dailyRemainBonus = this.$this_apply.getDailyRemainBonus();
            LinkedHashSet linkedHashSet2 = MainFragment.L;
            mainFragment2.Y(dailyRemainBonus);
        }
        return Unit.a;
    }
}
