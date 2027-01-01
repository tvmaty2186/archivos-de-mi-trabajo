package com.newleaf.app.android.victor.login.email.v2;

import android.content.Intent;
import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.do3;
import defpackage.j2b;
import defpackage.k63;
import defpackage.m55;
import defpackage.n7;
import defpackage.ws1;
import defpackage.x39;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailCodeActivity$initView$2$3$1", f = "EmailCodeActivity.kt", i = {0}, l = {168}, m = "invokeSuspend", n = {"code"}, nl = {181}, s = {"L$0"}, v = 2)
final class EmailCodeActivity$initView$2$3$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ n7 $this_run;
    Object L$0;
    int label;
    final /* synthetic */ EmailCodeActivity this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.v2.EmailCodeActivity$initView$2$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "resp", "Lcom/newleaf/app/android/victor/base/BaseResp;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailCodeActivity$initView$2$3$1$1", f = "EmailCodeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<BaseResp<Object>, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EmailCodeActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EmailCodeActivity emailCodeActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = emailCodeActivity;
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
            int i2 = EmailPasswordSettingActivity.F;
            EmailCodeActivity emailCodeActivity = this.this$0;
            int i3 = EmailCodeActivity.G;
            String str = ((k63) emailCodeActivity.D()).f3458h;
            String code = ((n7) this.this$0.C()).s.getCode();
            String str2 = ((k63) this.this$0.D()).f3459i;
            String str3 = ((k63) this.this$0.D()).j;
            String str4 = ((k63) this.this$0.D()).k;
            String str5 = ((k63) this.this$0.D()).l;
            do3.r(str, code, str2, str3, str4);
            str5.getClass();
            Intent intent = new Intent(emailCodeActivity, (Class<?>) EmailPasswordSettingActivity.class);
            intent.putExtra("email", str);
            intent.putExtra("emailCode", code);
            intent.putExtra("fromPage", str2);
            intent.putExtra("scene", str3);
            intent.putExtra("userScene", str4);
            intent.putExtra("pageName", str5);
            emailCodeActivity.startActivity(intent);
            this.this$0.finish();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailCodeActivity$initView$2$3$1(n7 n7Var, EmailCodeActivity emailCodeActivity, Continuation<? super EmailCodeActivity$initView$2$3$1> continuation) {
        super(2, continuation);
        this.$this_run = n7Var;
        this.this$0 = emailCodeActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmailCodeActivity$initView$2$3$1(this.$this_run, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EmailCodeActivity$initView$2$3$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            String code = this.$this_run.s.getCode();
            EmailCodeActivity emailCodeActivity = this.this$0;
            int i3 = EmailCodeActivity.G;
            k63 k63Var = (k63) emailCodeActivity.D();
            code.getClass();
            j jVar = new j(new g(new h(new x39(new EmailCodeViewModel$checkEmailCode$1(k63Var, code, null)), new EmailCodeViewModel$checkEmailCode$2(k63Var, null)), new EmailCodeViewModel$checkEmailCode$3(k63Var, null)), new EmailCodeViewModel$checkEmailCode$4(k63Var, null));
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(code);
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
