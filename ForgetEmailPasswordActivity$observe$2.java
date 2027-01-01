package com.newleaf.app.android.victor.login.email;

import android.content.Intent;
import androidx.lifecycle.Lifecycle$State;
import defpackage.b8;
import defpackage.j2b;
import defpackage.jx3;
import defpackage.m55;
import defpackage.qr5;
import defpackage.ws1;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.ForgetEmailPasswordActivity$observe$2", f = "ForgetEmailPasswordActivity.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, nl = {167}, s = {}, v = 2)
final class ForgetEmailPasswordActivity$observe$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ForgetEmailPasswordActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgetEmailPasswordActivity$observe$2(ForgetEmailPasswordActivity forgetEmailPasswordActivity, Continuation<? super ForgetEmailPasswordActivity$observe$2> continuation) {
        super(2, continuation);
        this.this$0 = forgetEmailPasswordActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForgetEmailPasswordActivity$observe$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForgetEmailPasswordActivity$observe$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            qr5 lifecycle = this.this$0.getLifecycle();
            Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.ForgetEmailPasswordActivity$observe$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.ForgetEmailPasswordActivity$observe$2$1", f = "ForgetEmailPasswordActivity.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, nl = {166}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ForgetEmailPasswordActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ForgetEmailPasswordActivity forgetEmailPasswordActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = forgetEmailPasswordActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                ForgetEmailPasswordActivity forgetEmailPasswordActivity = this.this$0;
                int i3 = ForgetEmailPasswordActivity.F;
                b0 b0Var = ((jx3) forgetEmailPasswordActivity.D()).f3442h;
                C03961 c03961 = new C03961(this.this$0, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.e.f(b0Var, c03961, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.ForgetEmailPasswordActivity$observe$2$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.ForgetEmailPasswordActivity$observe$2$1$1", f = "ForgetEmailPasswordActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        public static final class C03961 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ ForgetEmailPasswordActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03961(ForgetEmailPasswordActivity forgetEmailPasswordActivity, Continuation<? super C03961> continuation) {
                super(2, continuation);
                this.this$0 = forgetEmailPasswordActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03961 c03961 = new C03961(this.this$0, continuation);
                c03961.I$0 = ((Number) obj).intValue();
                return c03961;
            }

            public final Object invoke(int i2, Continuation<? super Unit> continuation) {
                return ((C03961) create(Integer.valueOf(i2), continuation)).invokeSuspend(Unit.a);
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
                if (i2 == 0) {
                    ForgetEmailPasswordActivity forgetEmailPasswordActivity = this.this$0;
                    int i3 = ForgetEmailPasswordActivity.F;
                    String strJ = y02.j(((b8) forgetEmailPasswordActivity.C()).r);
                    int i4 = EmailCodeVerifyActivity.F;
                    ForgetEmailPasswordActivity forgetEmailPasswordActivity2 = this.this$0;
                    forgetEmailPasswordActivity2.getClass();
                    strJ.getClass();
                    Intent intent = new Intent(forgetEmailPasswordActivity2, (Class<?>) EmailCodeVerifyActivity.class);
                    intent.putExtra("_pre_page_name", "");
                    intent.putExtra("from", 3);
                    intent.putExtra("email", strJ);
                    forgetEmailPasswordActivity2.startActivity(intent);
                }
                return Unit.a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
            }
        }
    }
}
