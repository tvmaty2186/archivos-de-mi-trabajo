package com.newleaf.app.android.victor.login.email.v2;

import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.j2b;
import defpackage.m55;
import defpackage.os6;
import defpackage.ql4;
import defpackage.ws1;
import defpackage.x39;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$2", f = "EmailPasswordSettingActivity.kt", i = {}, l = {200}, m = "invokeSuspend", n = {}, nl = {212}, s = {}, v = 2)
final class EmailPasswordSettingActivity$initView$2$3$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $inputPassword;
    int label;
    final /* synthetic */ EmailPasswordSettingActivity this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/base/BaseResp;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity$initView$2$3$2$1", f = "EmailPasswordSettingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<BaseResp<Object>, Continuation<? super Unit>, Object> {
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
        public final Object invoke(BaseResp<Object> baseResp, Continuation<? super Unit> continuation) {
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
            int i2 = EmailSuccessActivity.E;
            EmailPasswordSettingActivity emailPasswordSettingActivity = this.this$0;
            int i3 = EmailPasswordSettingActivity.F;
            ql4.C(emailPasswordSettingActivity, ((f) emailPasswordSettingActivity.D()).f2131i, ((f) this.this$0.D()).g, ((f) this.this$0.D()).l, ((f) this.this$0.D()).j, -1);
            this.this$0.finish();
            os6.a.b("EnterEmailActivity");
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailPasswordSettingActivity$initView$2$3$2(EmailPasswordSettingActivity emailPasswordSettingActivity, String str, Continuation<? super EmailPasswordSettingActivity$initView$2$3$2> continuation) {
        super(2, continuation);
        this.this$0 = emailPasswordSettingActivity;
        this.$inputPassword = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmailPasswordSettingActivity$initView$2$3$2(this.this$0, this.$inputPassword, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EmailPasswordSettingActivity$initView$2$3$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            EmailPasswordSettingActivity emailPasswordSettingActivity = this.this$0;
            int i3 = EmailPasswordSettingActivity.F;
            f fVar = (f) emailPasswordSettingActivity.D();
            String str = ((f) this.this$0.D()).g;
            String str2 = this.$inputPassword;
            String str3 = ((f) this.this$0.D()).f2130h;
            str.getClass();
            str2.getClass();
            str3.getClass();
            j jVar = new j(new g(new h(new x39(new EmailPasswordSettingViewModel$resetEmailPassword$1(str, str2, str3, null)), new EmailPasswordSettingViewModel$resetEmailPassword$2(fVar, null)), new EmailPasswordSettingViewModel$resetEmailPassword$3(fVar, null)), new EmailPasswordSettingViewModel$resetEmailPassword$4(fVar, null));
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (kotlinx.coroutines.flow.e.f(jVar, anonymousClass1, this) == coroutine_suspended) {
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
