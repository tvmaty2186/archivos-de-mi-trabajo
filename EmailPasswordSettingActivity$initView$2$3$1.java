package com.newleaf.app.android.victor.login.email.v2;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.UserInfo;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.os6;
import defpackage.ql4;
import defpackage.v10;
import defpackage.ws1;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.j;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$1", f = "EmailPasswordSettingActivity.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, nl = {195}, s = {}, v = 2)
final class EmailPasswordSettingActivity$initView$2$3$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $inputPassword;
    int label;
    final /* synthetic */ EmailPasswordSettingActivity this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/bean/UserInfo;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$1$1", f = "EmailPasswordSettingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<BaseResp<UserInfo>, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EmailPasswordSettingActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EmailPasswordSettingActivity emailPasswordSettingActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = emailPasswordSettingActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(BaseResp<UserInfo> baseResp, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(baseResp, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            EmailPasswordSettingActivity emailPasswordSettingActivity = this.this$0;
            int i2 = EmailPasswordSettingActivity.F;
            String str = ((f) emailPasswordSettingActivity.D()).f2131i;
            if (Intrinsics.b(str, "from_register")) {
                String str2 = ((f) emailPasswordSettingActivity.D()).l;
                String str3 = ((f) emailPasswordSettingActivity.D()).g;
                LinkedHashMap linkedHashMapP = dv9.p(str2, str3, "_scene_name", "main_scene");
                linkedHashMapP.put("_page_name", str2);
                linkedHashMapP.put("_action", "signup");
                linkedHashMapP.put("sub_page", "signup_success");
                linkedHashMapP.put("email", str3);
                lt8.a.I("m_custom_event", "email_login_page_click", linkedHashMapP);
            } else if (Intrinsics.b(str, "from_forget_password")) {
                String str4 = ((f) emailPasswordSettingActivity.D()).l;
                String str5 = ((f) emailPasswordSettingActivity.D()).g;
                LinkedHashMap linkedHashMapP2 = dv9.p(str4, str5, "_scene_name", "main_scene");
                linkedHashMapP2.put("_page_name", str4);
                linkedHashMapP2.put("_action", "signup");
                linkedHashMapP2.put("sub_page", "reset_pwd");
                linkedHashMapP2.put("email", str5);
                lt8.a.I("m_custom_event", "email_login_page_click", linkedHashMapP2);
            } else {
                String str6 = ((f) emailPasswordSettingActivity.D()).l;
                String str7 = ((f) emailPasswordSettingActivity.D()).g;
                String strL = emailPasswordSettingActivity.L();
                str6.getClass();
                str7.getClass();
                LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", str6);
                linkedHashMapN.put("_action", "signup");
                linkedHashMapN.put("sub_page", "create_account");
                linkedHashMapN.put("email", str7);
                linkedHashMapN.put("entry", strL);
                lt8.a.I("m_custom_event", "email_bind_page_click", linkedHashMapN);
            }
            int i3 = EmailSuccessActivity.E;
            EmailPasswordSettingActivity emailPasswordSettingActivity2 = this.this$0;
            ql4.C(emailPasswordSettingActivity2, ((f) emailPasswordSettingActivity2.D()).f2131i, ((f) this.this$0.D()).g, ((f) this.this$0.D()).l, ((f) this.this$0.D()).j, -1);
            this.this$0.finish();
            if (((f) this.this$0.D()).n) {
                os6.a.b("EnterEmailActivity");
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailPasswordSettingActivity$initView$2$3$1(EmailPasswordSettingActivity emailPasswordSettingActivity, String str, Continuation<? super EmailPasswordSettingActivity$initView$2$3$1> continuation) {
        super(2, continuation);
        this.this$0 = emailPasswordSettingActivity;
        this.$inputPassword = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmailPasswordSettingActivity$initView$2$3$1(this.this$0, this.$inputPassword, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EmailPasswordSettingActivity$initView$2$3$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            EmailPasswordSettingActivity emailPasswordSettingActivity = this.this$0;
            int i3 = EmailPasswordSettingActivity.F;
            j jVarJ = ((f) emailPasswordSettingActivity.D()).j(this.$inputPassword);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (kotlinx.coroutines.flow.e.f(jVarJ, anonymousClass1, this) == coroutine_suspended) {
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
