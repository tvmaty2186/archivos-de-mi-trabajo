package com.newleaf.app.android.victor.login.email.v2;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.login.email.BindEmailResp;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.os6;
import defpackage.ql4;
import defpackage.ws1;
import defpackage.xxa;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$3", f = "EmailPasswordSettingActivity.kt", i = {}, l = {Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 245}, m = "invokeSuspend", n = {}, nl = {244, 271}, s = {}, v = 2)
final class EmailPasswordSettingActivity$initView$2$3$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $inputPassword;
    int label;
    final /* synthetic */ EmailPasswordSettingActivity this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/bean/UserInfo;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$3$1", f = "EmailPasswordSettingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<BaseResp<UserInfo>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ EmailPasswordSettingActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EmailPasswordSettingActivity emailPasswordSettingActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = emailPasswordSettingActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(BaseResp<UserInfo> baseResp, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(baseResp, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BaseResp baseResp = (BaseResp) this.L$0;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            int reward_coin = ((UserInfo) baseResp.data).getReward_coin();
            if (reward_coin > 0) {
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                EmailPasswordSettingActivity emailPasswordSettingActivity = this.this$0;
                int i2 = EmailPasswordSettingActivity.F;
                cVar.O("main_scene", ((f) emailPasswordSettingActivity.D()).l, "", "", Boxing.boxInt(0), "vc_02", Boxing.boxInt(reward_coin), Boxing.boxInt(xxa.a.y() + reward_coin), "register_get", "", (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : null, (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : null);
            }
            int i3 = EmailSuccessActivity.E;
            EmailPasswordSettingActivity emailPasswordSettingActivity2 = this.this$0;
            int i4 = EmailPasswordSettingActivity.F;
            ql4.C(emailPasswordSettingActivity2, ((f) emailPasswordSettingActivity2.D()).f2131i, ((f) this.this$0.D()).g, ((f) this.this$0.D()).l, ((f) this.this$0.D()).j, reward_coin);
            this.this$0.finish();
            os6.a.b("BindEmailActivityV3");
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$3$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/login/email/BindEmailResp;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$3$2", f = "EmailPasswordSettingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<BaseResp<BindEmailResp>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ EmailPasswordSettingActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(EmailPasswordSettingActivity emailPasswordSettingActivity, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = emailPasswordSettingActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(BaseResp<BindEmailResp> baseResp, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(baseResp, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BaseResp baseResp = (BaseResp) this.L$0;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            int reward_coin = ((BindEmailResp) baseResp.data).getReward_coin();
            if (reward_coin > 0) {
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                EmailPasswordSettingActivity emailPasswordSettingActivity = this.this$0;
                int i2 = EmailPasswordSettingActivity.F;
                cVar.O("main_scene", ((f) emailPasswordSettingActivity.D()).l, "", "", Boxing.boxInt(0), "vc_02", Boxing.boxInt(reward_coin), Boxing.boxInt(xxa.a.y() + reward_coin), "bind_email_get", "", (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : null, (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : null);
            }
            int i3 = EmailSuccessActivity.E;
            EmailPasswordSettingActivity emailPasswordSettingActivity2 = this.this$0;
            int i4 = EmailPasswordSettingActivity.F;
            ql4.C(emailPasswordSettingActivity2, ((f) emailPasswordSettingActivity2.D()).f2131i, ((f) this.this$0.D()).g, ((f) this.this$0.D()).l, ((f) this.this$0.D()).j, reward_coin);
            this.this$0.finish();
            os6.a.b("BindEmailActivityV3");
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailPasswordSettingActivity$initView$2$3$3(EmailPasswordSettingActivity emailPasswordSettingActivity, String str, Continuation<? super EmailPasswordSettingActivity$initView$2$3$3> continuation) {
        super(2, continuation);
        this.this$0 = emailPasswordSettingActivity;
        this.$inputPassword = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmailPasswordSettingActivity$initView$2$3$3(this.this$0, this.$inputPassword, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EmailPasswordSettingActivity$initView$2$3$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (kotlinx.coroutines.flow.e.f(r8, r1, r7) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a2, code lost:
    
        if (kotlinx.coroutines.flow.e.f(r8, r1, r7) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a4, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L16
            if (r1 != r2) goto L10
            goto L16
        L10:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r4
        L16:
            kotlin.b.b(r8)
            goto La5
        L1b:
            kotlin.b.b(r8)
            com.newleaf.app.android.victor.manager.l r8 = defpackage.xxa.a
            int r8 = r8.w()
            com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity r1 = r7.this$0
            if (r8 != 0) goto L46
            int r8 = com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity.F
            com.newleaf.app.android.victor.base.mvvm.a r8 = r1.D()
            com.newleaf.app.android.victor.login.email.v2.f r8 = (com.newleaf.app.android.victor.login.email.v2.f) r8
            java.lang.String r1 = r7.$inputPassword
            kotlinx.coroutines.flow.j r8 = r8.j(r1)
            com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$3$1 r1 = new com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$3$1
            com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity r2 = r7.this$0
            r1.<init>(r2, r4)
            r7.label = r3
            java.lang.Object r7 = kotlinx.coroutines.flow.e.f(r8, r1, r7)
            if (r7 != r0) goto La5
            goto La4
        L46:
            int r8 = com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity.F
            com.newleaf.app.android.victor.base.mvvm.a r8 = r1.D()
            com.newleaf.app.android.victor.login.email.v2.f r8 = (com.newleaf.app.android.victor.login.email.v2.f) r8
            com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity r1 = r7.this$0
            com.newleaf.app.android.victor.base.mvvm.a r1 = r1.D()
            com.newleaf.app.android.victor.login.email.v2.f r1 = (com.newleaf.app.android.victor.login.email.v2.f) r1
            java.lang.String r1 = r1.g
            java.lang.String r3 = r7.$inputPassword
            com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity r5 = r7.this$0
            com.newleaf.app.android.victor.base.mvvm.a r5 = r5.D()
            com.newleaf.app.android.victor.login.email.v2.f r5 = (com.newleaf.app.android.victor.login.email.v2.f) r5
            java.lang.String r5 = r5.f2130h
            r1.getClass()
            r3.getClass()
            r5.getClass()
            com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingViewModel$bindEmail$1 r6 = new com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingViewModel$bindEmail$1
            r6.<init>(r1, r3, r5, r4)
            x39 r1 = new x39
            r1.<init>(r6)
            com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingViewModel$bindEmail$2 r3 = new com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingViewModel$bindEmail$2
            r3.<init>(r8, r4)
            kotlinx.coroutines.flow.h r5 = new kotlinx.coroutines.flow.h
            r5.<init>(r1, r3)
            com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingViewModel$bindEmail$3 r1 = new com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingViewModel$bindEmail$3
            r1.<init>(r8, r4)
            kotlinx.coroutines.flow.g r3 = new kotlinx.coroutines.flow.g
            r3.<init>(r5, r1)
            com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingViewModel$bindEmail$4 r1 = new com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingViewModel$bindEmail$4
            r1.<init>(r8, r4)
            kotlinx.coroutines.flow.j r8 = new kotlinx.coroutines.flow.j
            r8.<init>(r3, r1)
            com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$3$2 r1 = new com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$3$2
            com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity r3 = r7.this$0
            r1.<init>(r3, r4)
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.flow.e.f(r8, r1, r7)
            if (r7 != r0) goto La5
        La4:
            return r0
        La5:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
