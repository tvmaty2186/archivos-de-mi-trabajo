package com.newleaf.app.android.victor.profile;

import android.text.TextUtils;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.EmailBindDialogConfig;
import com.newleaf.app.android.victor.bean.SubscribeInfoText;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import defpackage.a98;
import defpackage.eq8;
import defpackage.gd7;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xxa;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.ProfileViewModel$refreshUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1", f = "ProfileViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class ProfileViewModel$refreshUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a98 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileViewModel$refreshUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, a98 a98Var) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.this$0 = a98Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ProfileViewModel$refreshUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 profileViewModel$refreshUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 = new ProfileViewModel$refreshUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.this$0);
        profileViewModel$refreshUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1.L$0 = obj;
        return profileViewModel$refreshUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ProfileViewModel$refreshUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SubscriptionCouponInfo subscriptionCouponInfo;
        UserInfo userInfoB;
        UserInfo userInfoB2;
        UserInfo userInfoB3;
        Object next;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$resp$inlined.isResponceOk()) {
            UserInfo userInfo = (UserInfo) this.$resp$inlined.data;
            a98 a98Var = this.this$0;
            List<SubscriptionCouponInfo> claimable_subscription_coupons = userInfo.getClaimable_subscription_coupons();
            if (claimable_subscription_coupons != null) {
                Iterator<T> it = claimable_subscription_coupons.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    SubscriptionCouponInfo subscriptionCouponInfo2 = (SubscriptionCouponInfo) next;
                    if (subscriptionCouponInfo2.getType() == 2 || (Intrinsics.b(subscriptionCouponInfo2.getHave_coupon(), Boxing.boxBoolean(false)) && !TextUtils.isEmpty(subscriptionCouponInfo2.getOrder_id()))) {
                        break;
                    }
                }
                subscriptionCouponInfo = (SubscriptionCouponInfo) next;
            } else {
                subscriptionCouponInfo = null;
            }
            a98Var.n = subscriptionCouponInfo;
            l lVar = xxa.a;
            lVar.A0(userInfo.getUser_info());
            SubscribeInfoText vipEntrance = userInfo.getVipEntrance();
            if (vipEntrance != null && (userInfoB3 = lVar.B()) != null) {
                userInfoB3.setVipEntrance(vipEntrance);
            }
            String incentive_video_ad_unit = userInfo.getIncentive_video_ad_unit();
            if (incentive_video_ad_unit != null && incentive_video_ad_unit.length() > 0 && (userInfoB2 = lVar.B()) != null) {
                userInfoB2.setIncentive_video_ad_unit(incentive_video_ad_unit);
            }
            this.this$0.g.setValue(Boxing.boxBoolean(true));
            k kVar = k.k;
            if (kVar.r().getUgcCreatorPermanentCfg() != null && (userInfoB = lVar.B()) != null) {
                userInfoB.setCreatorUnreadCount(userInfo.getCreatorUnreadCount());
            }
            kVar.u(Boxing.boxInt(userInfo.getUac_privilege()));
            a98 a98Var2 = this.this$0;
            a98Var2.getClass();
            a98Var2.h("api/video/hall/redPoint", new gd7(18), new ProfileViewModel$updateMsgRedPoint$2(eq8.a.b(), a98Var2, null));
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_INFO_UPDATE).post("");
            EmailBindDialogConfig email_bind_task_cfg = userInfo.getEmail_bind_task_cfg();
            if (email_bind_task_cfg != null) {
                this.this$0.m.setValue(email_bind_task_cfg);
            }
        }
        return Unit.a;
    }
}
