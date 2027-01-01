package com.newleaf.app.android.victor.appchannel;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.eq9;
import defpackage.ft;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xo;
import defpackage.xxa;
import java.util.List;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.appchannel.AppChannelActivity$taskClickAction$3$1", f = "AppChannelActivity.kt", i = {0}, l = {Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE}, m = "invokeSuspend", n = {"taskId"}, nl = {237}, s = {"I$0"}, v = 2)
final class AppChannelActivity$taskClickAction$3$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<AppInfoBean.TaskDetailBean> $it;
    int I$0;
    int label;
    final /* synthetic */ AppChannelActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppChannelActivity$taskClickAction$3$1(List<AppInfoBean.TaskDetailBean> list, AppChannelActivity appChannelActivity, Continuation<? super AppChannelActivity$taskClickAction$3$1> continuation) {
        super(2, continuation);
        this.$it = list;
        this.this$0 = appChannelActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppChannelActivity$taskClickAction$3$1(this.$it, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AppChannelActivity$taskClickAction$3$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        int i2;
        UserInfo userInfoB;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            int task_id = this.$it.get(0).getTask_id();
            AppChannelActivity appChannelActivity = this.this$0;
            int i4 = AppChannelActivity.L;
            AppChannelActivity appChannelActivity2 = this.this$0;
            String str = appChannelActivity2.E;
            xo xoVar = new xo(3);
            ft ftVar = new ft(appChannelActivity2, 3);
            this.I$0 = task_id;
            this.label = 1;
            objA = com.newleaf.app.android.victor.util.ext.a.a(xoVar, ftVar, new AppChannelViewModel$claimReward$2(str, task_id, null), this);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = task_id;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.I$0;
            kotlin.b.b(obj);
            objA = obj;
        }
        TaskClaimResponse taskClaimResponse = (TaskClaimResponse) objA;
        if (taskClaimResponse != null) {
            if (taskClaimResponse.getHasRedPoint()) {
                LiveEventBus.get(EventBusConfigKt.EVENT_EARN_REWARD_POINT_UPDATE, Boolean.TYPE).post(Boxing.boxBoolean(true));
            }
            AppChannelActivity appChannelActivity3 = this.this$0;
            TaskClaimResponse.RewardBean reward = taskClaimResponse.getReward();
            new com.newleaf.app.android.victor.rewards.b(appChannelActivity3, appChannelActivity3, String.valueOf(reward != null ? reward.getBonus() : 0)).show();
            eq9.c("rs_audio_getGold.mp3");
            if (taskClaimResponse.getAccount() != null && (userInfoB = xxa.a.B()) != null) {
                UserInfoDetail user_info = userInfoB.getUser_info();
                if (user_info != null) {
                    user_info.setBonus(taskClaimResponse.getAccount().getBonus());
                }
                UserInfoDetail user_info2 = userInfoB.getUser_info();
                if (user_info2 != null) {
                    user_info2.setCoins(taskClaimResponse.getAccount().getCoins());
                }
            }
            c cVar = lt8.a;
            AppChannelActivity appChannelActivity4 = this.this$0;
            String str2 = appChannelActivity4.F;
            String str3 = appChannelActivity4.G;
            TaskClaimResponse.RewardBean reward2 = taskClaimResponse.getReward();
            c.L(this.this$0.H + 1, 768, cVar, "claim_click", str2, String.valueOf(reward2 != null ? reward2.getBonus() : 0), str3, str3, String.valueOf(this.this$0.J));
            TaskClaimResponse.RewardBean reward3 = taskClaimResponse.getReward();
            Integer numBoxInt = Boxing.boxInt(reward3 != null ? reward3.getBonus() : 0);
            TaskClaimResponse.AccountBean account = taskClaimResponse.getAccount();
            cVar.O("main_scene", "app_download", "", "", null, "vc_02", numBoxInt, Boxing.boxInt(account != null ? account.getBonus() : 0), "more_games_task_get", "", (13312 & 1024) != 0 ? null : String.valueOf(i2), (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : null, (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : null);
            ((b) this.this$0.D()).j(this.this$0.E);
        }
        return Unit.a;
    }
}
