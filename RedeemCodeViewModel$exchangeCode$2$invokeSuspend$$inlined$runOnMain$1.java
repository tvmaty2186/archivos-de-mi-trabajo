package com.newleaf.app.android.victor.profile.redeemcode;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.mq8;
import defpackage.qc4;
import defpackage.rea;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeViewModel$exchangeCode$2$invokeSuspend$$inlined$runOnMain$1", f = "RedeemCodeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class RedeemCodeViewModel$exchangeCode$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ mq8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedeemCodeViewModel$exchangeCode$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, mq8 mq8Var, BaseResp baseResp, String str) {
        super(2, continuation);
        this.this$0 = mq8Var;
        this.$resp$inlined = baseResp;
        this.$code$inlined = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RedeemCodeViewModel$exchangeCode$2$invokeSuspend$$inlined$runOnMain$1 redeemCodeViewModel$exchangeCode$2$invokeSuspend$$inlined$runOnMain$1 = new RedeemCodeViewModel$exchangeCode$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined, this.$code$inlined);
        redeemCodeViewModel$exchangeCode$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return redeemCodeViewModel$exchangeCode$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RedeemCodeViewModel$exchangeCode$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String json;
        UserInfoDetail user_info;
        Account account;
        UserInfoDetail user_info2;
        Account account2;
        UserInfoDetail user_info3;
        Account account3;
        UserInfoDetail user_info4;
        Account account4;
        Long timestamp;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        this.this$0.j.setValue(UIStatus.STATE_HIDE_LOADING);
        mq8 mq8Var = this.this$0;
        ExchangeCodeResponse exchangeCodeResponse = (ExchangeCodeResponse) this.$resp$inlined.data;
        mq8Var.n = (exchangeCodeResponse == null || (timestamp = exchangeCodeResponse.getTimestamp()) == null) ? 0L : timestamp.longValue();
        if (this.$resp$inlined.isResponceOk()) {
            ExchangeCodeResponse exchangeCodeResponse2 = (ExchangeCodeResponse) this.$resp$inlined.data;
            Account account5 = exchangeCodeResponse2.getAccount();
            if (account5 != null) {
                if (exchangeCodeResponse2.getSingtel_vip() != null) {
                    l lVar = xxa.a;
                    int otpVip = account5.getOtpVip();
                    UserInfo userInfoB = lVar.B();
                    if (userInfoB != null && (user_info4 = userInfoB.getUser_info()) != null && (account4 = user_info4.getAccount()) != null) {
                        account4.setOtpVip(otpVip);
                    }
                    int otpSource = account5.getOtpSource();
                    UserInfo userInfoB2 = lVar.B();
                    if (userInfoB2 != null && (user_info3 = userInfoB2.getUser_info()) != null && (account3 = user_info3.getAccount()) != null) {
                        account3.setOtpSource(otpSource);
                    }
                    int otpVipType = account5.getOtpVipType();
                    UserInfo userInfoB3 = lVar.B();
                    if (userInfoB3 != null && (user_info2 = userInfoB3.getUser_info()) != null && (account2 = user_info2.getAccount()) != null) {
                        account2.setOtpVipType(otpVipType);
                    }
                    String otpPhone = account5.getOtpPhone();
                    if (otpPhone == null) {
                        otpPhone = "";
                    }
                    UserInfo userInfoB4 = lVar.B();
                    if (userInfoB4 != null && (user_info = userInfoB4.getUser_info()) != null && (account = user_info.getAccount()) != null) {
                        account.setOtpPhone(otpPhone);
                    }
                } else {
                    l lVar2 = xxa.a;
                    lVar2.y0(account5.getCoins());
                    lVar2.x0(account5.getBonus());
                }
            }
            ExchangeCodeRewards reward = exchangeCodeResponse2.getReward();
            if (reward != null && reward.getBonus() > 0) {
                this.this$0.k.setValue(reward);
                lt8.a.O("main_scene", "redemption_code", "", "", Boxing.boxInt(0), "vc_02", Boxing.boxInt(reward.getBonus()), Boxing.boxInt(xxa.a.g()), "redemption_code_get", "", (13312 & 1024) != 0 ? null : "", (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : "", (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : null);
            }
            SingtelVipData singtel_vip = exchangeCodeResponse2.getSingtel_vip();
            if (singtel_vip != null) {
                if (singtel_vip.getBenefit_not_effective()) {
                    mq8 mq8Var2 = this.this$0;
                    Long benefit_start_at = singtel_vip.getBenefit_start_at();
                    mq8Var2.o = benefit_start_at != null ? benefit_start_at.longValue() : 0L;
                    this.this$0.l.setValue(Boxing.boxInt(-10000));
                } else {
                    SubScribeSuccessPopupInfo vip_activated = exchangeCodeResponse2.getVip_activated();
                    if (vip_activated != null) {
                        this.this$0.m.setValue(vip_activated);
                    }
                }
            }
            c cVar = lt8.a;
            int i2 = this.$resp$inlined.code;
            String str2 = this.$code$inlined;
            ExchangeCodeRewards reward2 = exchangeCodeResponse2.getReward();
            if (reward2 == null || (json = qc4.a.toJson(reward2)) == null) {
                SingtelVipData singtel_vip2 = exchangeCodeResponse2.getSingtel_vip();
                String json2 = singtel_vip2 != null ? qc4.a.toJson(singtel_vip2) : null;
                str = json2 == null ? "" : json2;
            } else {
                str = json;
            }
            c.S0(i2, 1, cVar, str2, str, this.this$0.f3668i);
        } else {
            mq8 mq8Var3 = this.this$0;
            int i3 = this.$resp$inlined.code;
            mq8Var3.getClass();
            if (i3 == 6400001 || i3 == 6400002 || i3 == 6400003 || i3 == 6400004 || i3 == 6400005) {
                this.this$0.l.setValue(Boxing.boxInt(this.$resp$inlined.code));
            } else {
                rea.j(this.$resp$inlined.msg);
            }
            c.S0(this.$resp$inlined.code, 9, lt8.a, this.$code$inlined, null, this.this$0.f3668i);
        }
        return Unit.a;
    }
}
