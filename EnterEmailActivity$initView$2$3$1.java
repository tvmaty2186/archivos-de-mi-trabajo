package com.newleaf.app.android.victor.login.email.v2;

import android.content.Intent;
import defpackage.j2b;
import defpackage.m55;
import defpackage.nl4;
import defpackage.u93;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EnterEmailActivity$initView$2$3$1", f = "EnterEmailActivity.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, nl = {157}, s = {}, v = 2)
final class EnterEmailActivity$initView$2$3$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    int label;
    final /* synthetic */ EnterEmailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterEmailActivity$initView$2$3$1(EnterEmailActivity enterEmailActivity, String str, Continuation<? super EnterEmailActivity$initView$2$3$1> continuation) {
        super(2, continuation);
        this.this$0 = enterEmailActivity;
        this.$email = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterEmailActivity$initView$2$3$1(this.this$0, this.$email, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EnterEmailActivity$initView$2$3$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            EnterEmailActivity enterEmailActivity = this.this$0;
            int i3 = EnterEmailActivity.F;
            u93 u93Var = (u93) enterEmailActivity.D();
            String str = this.$email;
            str.getClass();
            j jVar = new j(new g(new h(new x39(new EnterEmailViewModel$checkEmail$1(str, u93Var, 1, null)), new EnterEmailViewModel$checkEmail$2(u93Var, null)), new EnterEmailViewModel$checkEmail$3(u93Var, null)), new EnterEmailViewModel$checkEmail$4(u93Var, null));
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$email, null);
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

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.v2.EnterEmailActivity$initView$2$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EnterEmailActivity$initView$2$3$1$1", f = "EnterEmailActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        /* synthetic */ int I$0;
        int label;
        final /* synthetic */ EnterEmailActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EnterEmailActivity enterEmailActivity, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = enterEmailActivity;
            this.$email = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$email, continuation);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        public final Object invoke(int i2, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(Integer.valueOf(i2), continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i2 = this.I$0;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            EnterEmailActivity enterEmailActivity = this.this$0;
            int i3 = EnterEmailActivity.F;
            if (i2 == ((u93) enterEmailActivity.D()).f4267h) {
                int i4 = EmailLoginActivityV2.F;
                EnterEmailActivity enterEmailActivity2 = this.this$0;
                String str = this.$email;
                String str2 = enterEmailActivity2.D;
                String str3 = ((u93) enterEmailActivity2.D()).k;
                String str4 = ((u93) this.this$0.D()).l;
                str.getClass();
                str2.getClass();
                str3.getClass();
                str4.getClass();
                Intent intent = new Intent(enterEmailActivity2, (Class<?>) EmailLoginActivityV2.class);
                intent.putExtra("_pre_page_name", str2);
                intent.putExtra("userScene", str3);
                intent.putExtra("sceneName", str4);
                intent.putExtra("email", str);
                intent.putExtra("pageName", "email_login");
                enterEmailActivity2.startActivity(intent);
            } else {
                int i5 = EmailCodeActivity.G;
                EnterEmailActivity enterEmailActivity3 = this.this$0;
                nl4.B(enterEmailActivity3, this.$email, "from_register", "", ((u93) enterEmailActivity3.D()).k, "email_login");
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
        }
    }
}
