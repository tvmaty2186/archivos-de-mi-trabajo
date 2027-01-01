package com.newleaf.app.android.victor.login.email;

import android.content.Intent;
import androidx.lifecycle.Lifecycle$State;
import defpackage.b63;
import defpackage.j2b;
import defpackage.m55;
import defpackage.m7;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailBindingAccountActivity$observe$2", f = "EmailBindingAccountActivity.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, nl = {308}, s = {}, v = 2)
final class EmailBindingAccountActivity$observe$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EmailBindingAccountActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailBindingAccountActivity$observe$2(EmailBindingAccountActivity emailBindingAccountActivity, Continuation<? super EmailBindingAccountActivity$observe$2> continuation) {
        super(2, continuation);
        this.this$0 = emailBindingAccountActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmailBindingAccountActivity$observe$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EmailBindingAccountActivity$observe$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailBindingAccountActivity$observe$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailBindingAccountActivity$observe$2$1", f = "EmailBindingAccountActivity.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, nl = {307}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EmailBindingAccountActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EmailBindingAccountActivity emailBindingAccountActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = emailBindingAccountActivity;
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
                EmailBindingAccountActivity emailBindingAccountActivity = this.this$0;
                int i3 = EmailBindingAccountActivity.F;
                b0 b0Var = ((b63) emailBindingAccountActivity.D()).f321i;
                C03891 c03891 = new C03891(this.this$0, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.e.f(b0Var, c03891, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailBindingAccountActivity$observe$2$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailBindingAccountActivity$observe$2$1$1", f = "EmailBindingAccountActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        public static final class C03891 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ EmailBindingAccountActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03891(EmailBindingAccountActivity emailBindingAccountActivity, Continuation<? super C03891> continuation) {
                super(2, continuation);
                this.this$0 = emailBindingAccountActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03891 c03891 = new C03891(this.this$0, continuation);
                c03891.I$0 = ((Number) obj).intValue();
                return c03891;
            }

            public final Object invoke(int i2, Continuation<? super Unit> continuation) {
                return ((C03891) create(Integer.valueOf(i2), continuation)).invokeSuspend(Unit.a);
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
                    EmailBindingAccountActivity emailBindingAccountActivity = this.this$0;
                    int i3 = EmailBindingAccountActivity.F;
                    String strJ = y02.j(((m7) emailBindingAccountActivity.C()).s);
                    String strJ2 = y02.j(((m7) this.this$0.C()).t);
                    int i4 = EmailCodeVerifyActivity.F;
                    EmailBindingAccountActivity emailBindingAccountActivity2 = this.this$0;
                    String str = ((b63) emailBindingAccountActivity2.D()).f320h;
                    strJ.getClass();
                    strJ2.getClass();
                    str.getClass();
                    Intent intent = new Intent(emailBindingAccountActivity2, (Class<?>) EmailCodeVerifyActivity.class);
                    intent.putExtra("_pre_page_name", "");
                    intent.putExtra("from", 2);
                    intent.putExtra("email", strJ);
                    intent.putExtra("password", strJ2);
                    intent.putExtra("appEntry", str);
                    emailBindingAccountActivity2.startActivity(intent);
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
