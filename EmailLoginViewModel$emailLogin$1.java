package com.newleaf.app.android.victor.login.email;

import android.util.Base64;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.android.gms.common.Scopes;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.util.SBUtil;
import com.newleaf.app.android.victor.util.g;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.gi1;
import defpackage.gx;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.kp2;
import defpackage.lt8;
import defpackage.m55;
import defpackage.qp;
import defpackage.r32;
import defpackage.rv;
import defpackage.u44;
import defpackage.ws1;
import defpackage.x39;
import defpackage.xxa;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailLoginViewModel$emailLogin$1", f = "EmailLoginViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE}, s = {}, v = 2)
final class EmailLoginViewModel$emailLogin$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    final /* synthetic */ String $password;
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailLoginViewModel$emailLogin$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailLoginViewModel$emailLogin$1$1", f = "EmailLoginViewModel.kt", i = {0}, l = {63}, m = "invokeSuspend", n = {"loginParams"}, nl = {64}, s = {"L$0"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        final /* synthetic */ String $password;
        Object L$0;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = eVar;
            this.$email = str;
            this.$password = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$email, this.$password, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ErrException {
            String strEncryptSrc;
            HashMap map;
            Object objA;
            UserInfoDetail user_info;
            UserInfoDetail user_info2;
            String openid;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            String str = "";
            if (i2 == 0) {
                kotlin.b.b(obj);
                e eVar = this.this$0;
                String str2 = this.$email;
                String str3 = this.$password;
                int i3 = SBUtil.PRIVATE_KEY_VERSION;
                str3.getClass();
                try {
                    Charset charset = StandardCharsets.UTF_8;
                    charset.getClass();
                    byte[] bytes = str3.getBytes(charset);
                    bytes.getClass();
                    try {
                        strEncryptSrc = SBUtil.encryptSrc(Base64.encodeToString(rv.p(bytes), 0), i3);
                    } catch (Exception e) {
                        e.printStackTrace();
                        strEncryptSrc = "";
                    }
                    if (strEncryptSrc == null) {
                        strEncryptSrc = "";
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                eVar.getClass();
                map = new HashMap();
                map.put("login_email", str2);
                map.put("login_pass", strEncryptSrc);
                map.put("sid", "4");
                map.put("dev_model", gx.h());
                map.put("network_operator", r32.u());
                map.put("login_mode", "2");
                map.put("time_zone", ji1.q());
                map.put("reinstall", xxa.a.C());
                r32.b(map);
                gi1 gi1VarB = qp.b();
                this.L$0 = map;
                this.label = 1;
                objA = gi1VarB.a(map, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                HashMap map2 = (HashMap) this.L$0;
                kotlin.b.b(obj);
                map = map2;
                objA = obj;
            }
            BaseResp baseResp = (BaseResp) objA;
            if (!baseResp.isResponceOk()) {
                throw new ErrException(String.valueOf(baseResp.code), baseResp.msg, null, 4, null);
            }
            g gVar = g.a;
            int sid = 4;
            g.r0(4);
            g.k0();
            l lVar = xxa.a;
            lVar.w0((UserInfo) baseResp.data);
            UserInfo userInfoB = lVar.B();
            if (userInfoB != null && (user_info2 = userInfoB.getUser_info()) != null && (openid = user_info2.getOpenid()) != null) {
                str = openid;
            }
            map.put(Scopes.OPEN_ID, str);
            UserInfo userInfoB2 = lVar.B();
            if (userInfoB2 != null && (user_info = userInfoB2.getUser_info()) != null) {
                sid = user_info.getSid();
            }
            map.put("sid", String.valueOf(sid));
            g.b0(map);
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            cVar.B(false);
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).post(this.this$0.f2128h);
            com.newleaf.app.android.victor.fcm.b.b();
            com.newleaf.app.android.victor.util.b.j();
            e eVar2 = this.this$0;
            cVar.d(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "email", eVar2.j, "singin", eVar2.f2129i);
            cVar.v1("singin");
            int add_welcome_bonus_success = ((UserInfo) baseResp.data).getAdd_welcome_bonus_success();
            if (add_welcome_bonus_success > 0) {
                cVar.O("main_scene", "singin", "", "", Boxing.boxInt(0), "vc_02", Boxing.boxInt(add_welcome_bonus_success), Boxing.boxInt(lVar.g()), "login_reward_get", "", (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : null, (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : null);
            }
            com.newleaf.app.android.victor.util.b.l();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailLoginViewModel$emailLogin$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailLoginViewModel$emailLogin$1$2", f = "EmailLoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(e eVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ir3Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.this$0.g.setValue(UIStatus.STATE_SHOW_LOADING);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailLoginViewModel$emailLogin$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailLoginViewModel$emailLogin$1$3", f = "EmailLoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements u44 {
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(e eVar, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.this$0 = eVar;
        }

        @Override // defpackage.u44
        public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass3(this.this$0, continuation).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.this$0.g.setValue(UIStatus.STATE_HIDE_LOADING);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailLoginViewModel$emailLogin$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailLoginViewModel$emailLogin$1$4", f = "EmailLoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass4 extends SuspendLambda implements u44 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(e eVar, Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
            this.this$0 = eVar;
        }

        @Override // defpackage.u44
        public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, continuation);
            anonymousClass4.L$0 = th;
            return anonymousClass4.invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_FAILED).post("");
            e eVar = this.this$0;
            kp2 kp2Var = new kp2(eVar, 10);
            eVar.getClass();
            com.newleaf.app.android.victor.base.mvvm.a.e(th, "api/video/user/userLogin", kp2Var);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailLoginViewModel$emailLogin$1(e eVar, String str, String str2, Continuation<? super EmailLoginViewModel$emailLogin$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$email = str;
        this.$password = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmailLoginViewModel$emailLogin$1(this.this$0, this.$email, this.$password, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EmailLoginViewModel$emailLogin$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            j jVar = new j(new kotlinx.coroutines.flow.g(new h(new x39(new AnonymousClass1(this.this$0, this.$email, this.$password, null)), new AnonymousClass2(this.this$0, null)), new AnonymousClass3(this.this$0, null)), new AnonymousClass4(this.this$0, null));
            this.label = 1;
            if (kotlinx.coroutines.flow.e.e(jVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
