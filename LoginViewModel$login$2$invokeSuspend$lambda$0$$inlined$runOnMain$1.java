package com.newleaf.app.android.victor.login;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import defpackage.j2b;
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
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.LoginViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1", f = "LoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class LoginViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HashMap $params$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(Continuation continuation, a aVar, BaseResp baseResp, HashMap map) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$resp$inlined = baseResp;
        this.$params$inlined = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoginViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 loginViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 = new LoginViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined, this.$params$inlined);
        loginViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1.L$0 = obj;
        return loginViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((LoginViewModel$login$2$invokeSuspend$lambda$0$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        this.this$0.f2126h.setValue(UIStatus.STATE_HIDE_LOADING);
        if (this.$resp$inlined.isResponceOk()) {
            a aVar = this.this$0;
            HashMap map = this.$params$inlined;
            aVar.getClass();
            try {
                String str = (String) map.get("sid");
                if (str != null) {
                    int i2 = Integer.parseInt(str);
                    g gVar = g.a;
                    g.r0(i2);
                    if (i2 == 2) {
                        g.l0();
                    } else if (i2 == 3) {
                        g.m0();
                    } else if (i2 == 4) {
                        g.k0();
                    } else if (i2 == 5) {
                        g.n0();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            g gVar2 = g.a;
            g.b0(this.$params$inlined);
            l lVar = xxa.a;
            lVar.w0((UserInfo) this.$resp$inlined.data);
            c cVar = lt8.a;
            cVar.B(false);
            int add_welcome_bonus_success = ((UserInfo) this.$resp$inlined.data).getAdd_welcome_bonus_success();
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).post(this.this$0.j);
            com.newleaf.app.android.victor.fcm.b.b();
            com.newleaf.app.android.victor.util.b.j();
            String strD = lVar.d();
            a aVar2 = this.this$0;
            cVar.d(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, strD, aVar2.l, "singin", aVar2.k);
            cVar.v1("singin");
            if (add_welcome_bonus_success > 0) {
                cVar.O("main_scene", "singin", "", "", Boxing.boxInt(0), "vc_02", Boxing.boxInt(add_welcome_bonus_success), Boxing.boxInt(lVar.g()), "login_reward_get", "", (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : null, (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : null);
            }
            com.newleaf.app.android.victor.util.b.l();
            UserInfo userInfoB = lVar.B();
            if (userInfoB != null ? userInfoB.getIs_russia_user() : false) {
                Lazy lazy = s2b.a;
                if (!s2b.q()) {
                    com.newleaf.app.android.victor.util.b.h();
                }
            }
        } else {
            rea.g(R.string.login_fail);
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_FAILED).post("");
            c.r(lt8.a, String.valueOf(this.$resp$inlined.code), this.$resp$inlined.msg, "binding", null, null, 120);
        }
        return Unit.a;
    }
}
