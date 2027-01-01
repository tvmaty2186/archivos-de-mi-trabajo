package com.newleaf.app.android.victor.login.email;

import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.manager.l;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.j63;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ol4;
import defpackage.os6;
import defpackage.qr5;
import defpackage.ws1;
import defpackage.xxa;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity$observe$5", f = "EmailCodeVerifyActivity.kt", i = {}, l = {296}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE}, s = {}, v = 2)
final class EmailCodeVerifyActivity$observe$5 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EmailCodeVerifyActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailCodeVerifyActivity$observe$5(EmailCodeVerifyActivity emailCodeVerifyActivity, Continuation<? super EmailCodeVerifyActivity$observe$5> continuation) {
        super(2, continuation);
        this.this$0 = emailCodeVerifyActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmailCodeVerifyActivity$observe$5(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EmailCodeVerifyActivity$observe$5) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity$observe$5$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity$observe$5$1", f = "EmailCodeVerifyActivity.kt", i = {}, l = {297}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.LINK_COMMAND_OPEN_FAILED_VALUE}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EmailCodeVerifyActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EmailCodeVerifyActivity emailCodeVerifyActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = emailCodeVerifyActivity;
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
                EmailCodeVerifyActivity emailCodeVerifyActivity = this.this$0;
                int i3 = EmailCodeVerifyActivity.F;
                b0 b0Var = ((j63) emailCodeVerifyActivity.D()).o;
                C03931 c03931 = new C03931(this.this$0, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.e.f(b0Var, c03931, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity$observe$5$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity$observe$5$1$1", f = "EmailCodeVerifyActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        public static final class C03931 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ EmailCodeVerifyActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03931(EmailCodeVerifyActivity emailCodeVerifyActivity, Continuation<? super C03931> continuation) {
                super(2, continuation);
                this.this$0 = emailCodeVerifyActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03931 c03931 = new C03931(this.this$0, continuation);
                c03931.I$0 = ((Number) obj).intValue();
                return c03931;
            }

            public final Object invoke(int i2, Continuation<? super Unit> continuation) {
                return ((C03931) create(Integer.valueOf(i2), continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                UserInfoDetail user_info;
                int i2 = this.I$0;
                m55.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                if (i2 == 0) {
                    EmailCodeVerifyActivity emailCodeVerifyActivity = this.this$0;
                    int i3 = EmailCodeVerifyActivity.F;
                    if (((j63) emailCodeVerifyActivity.D()).f3372h == 2) {
                        l lVar = xxa.a;
                        UserInfo userInfoB = lVar.B();
                        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
                            user_info.setLoginEmail(((j63) this.this$0.D()).f3373i);
                        }
                        String strQ0 = lVar.q0();
                        if (strQ0 == null) {
                            strQ0 = "";
                        }
                        lt8.a.Y("bind_success", ((j63) this.this$0.D()).f3373i, strQ0, ((j63) this.this$0.D()).k);
                        int i4 = EmailOperateSuccessActivity.F;
                        ol4.C(2, this.this$0);
                        os6.a.b("EmailBindingAccountActivity");
                        this.this$0.finish();
                    }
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
