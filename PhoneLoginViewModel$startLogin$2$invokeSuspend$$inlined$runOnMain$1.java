package com.newleaf.app.android.victor.login.phone.viewmodel;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.android.gms.common.Scopes;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.login.phone.bean.PhoneLoginState;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.util.g;
import defpackage.g58;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.rea;
import defpackage.s2b;
import defpackage.ws1;
import defpackage.xxa;
import java.util.HashMap;
import kotlin.Lazy;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.login.phone.viewmodel.PhoneLoginViewModel$startLogin$2$invokeSuspend$$inlined$runOnMain$1", f = "PhoneLoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PhoneLoginViewModel$startLogin$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HashMap $params$inlined;
    final /* synthetic */ String $phone$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneLoginViewModel$startLogin$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, c cVar, BaseResp baseResp, HashMap map, String str) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$resp$inlined = baseResp;
        this.$params$inlined = map;
        this.$phone$inlined = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhoneLoginViewModel$startLogin$2$invokeSuspend$$inlined$runOnMain$1 phoneLoginViewModel$startLogin$2$invokeSuspend$$inlined$runOnMain$1 = new PhoneLoginViewModel$startLogin$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined, this.$params$inlined, this.$phone$inlined);
        phoneLoginViewModel$startLogin$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return phoneLoginViewModel$startLogin$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PhoneLoginViewModel$startLogin$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0138  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strO;
        String openid;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.l.setValue(UIStatus.STATE_HIDE_LOADING);
        String str = "";
        if (this.$resp$inlined.isResponceOk()) {
            c cVar = this.this$0;
            HashMap map = this.$params$inlined;
            UserInfo userInfo = (UserInfo) this.$resp$inlined.data;
            UserInfoDetail user_info = userInfo != null ? userInfo.getUser_info() : null;
            int i2 = c.t;
            cVar.getClass();
            if (user_info != null && (openid = user_info.getOpenid()) != null) {
                str = openid;
            }
            map.put(Scopes.OPEN_ID, str);
            map.put("sid", String.valueOf(user_info != null ? user_info.getSid() : 7));
            map.remove("phone");
            map.remove("sms_code");
            g gVar = g.a;
            g.r0(7);
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var.g("continue_phone", true);
            g.b0(this.$params$inlined);
            l lVar = xxa.a;
            lVar.w0((UserInfo) this.$resp$inlined.data);
            com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
            cVar2.B(false);
            com.newleaf.app.android.victor.fcm.b.b();
            com.newleaf.app.android.victor.util.b.j();
            String strD = lVar.d();
            c cVar3 = this.this$0;
            cVar2.d(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, strD, cVar3.n, "phone_setting", cVar3.o);
            cVar2.v1("phone_setting");
            int add_welcome_bonus_success = ((UserInfo) this.$resp$inlined.data).getAdd_welcome_bonus_success();
            if (add_welcome_bonus_success > 0) {
                cVar2.O("main_scene", "phone_setting", "", "", Boxing.boxInt(0), "vc_02", Boxing.boxInt(add_welcome_bonus_success), Boxing.boxInt(lVar.g()), "login_reward_get", "", (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : null, (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : null);
            }
            com.newleaf.app.android.victor.util.b.l();
            UserInfo userInfoB = lVar.B();
            if (userInfoB != null ? userInfoB.getIs_russia_user() : false) {
                Lazy lazy = s2b.a;
                if (!s2b.q()) {
                    com.newleaf.app.android.victor.util.b.h();
                }
            }
            c cVar4 = this.this$0;
            a.o(cVar4, "success", cVar4.n, "login", this.$phone$inlined, 48);
            this.this$0.s.setValue(this.$resp$inlined.data);
        } else {
            BaseResp baseResp = this.$resp$inlined;
            if (baseResp.code == 20011) {
                this.this$0.k.setValue(PhoneLoginState.CODE_ERROR);
            } else {
                String str2 = baseResp.msg;
                if (str2 == null) {
                    strO = ji1.o(R.string.login_fail);
                } else {
                    strO = str2.length() > 0 ? str2 : null;
                    if (strO == null) {
                        strO = ji1.o(R.string.login_fail);
                    }
                }
                rea.j(strO);
            }
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_FAILED).post("");
            com.newleaf.app.android.victor.report.kissreport.c.r(lt8.a, String.valueOf(this.$resp$inlined.code), this.$resp$inlined.msg, "binding", null, null, 120);
            a.n("fail", this.this$0.n, "login", this.$phone$inlined, String.valueOf(this.$resp$inlined.code), this.$resp$inlined.msg);
        }
        return Unit.a;
    }
}
