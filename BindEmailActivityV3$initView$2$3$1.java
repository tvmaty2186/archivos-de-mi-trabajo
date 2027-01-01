package com.newleaf.app.android.victor.login.email.v2;

import defpackage.es3;
import defpackage.gs3;
import defpackage.j2b;
import defpackage.jo1;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.BindEmailActivityV3$initView$2$3$1", f = "BindEmailActivityV3.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, nl = {157}, s = {}, v = 2)
final class BindEmailActivityV3$initView$2$3$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    int label;
    final /* synthetic */ BindEmailActivityV3 this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.v2.BindEmailActivityV3$initView$2$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.BindEmailActivityV3$initView$2$3$1$1", f = "BindEmailActivityV3.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        int label;
        final /* synthetic */ BindEmailActivityV3 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BindEmailActivityV3 bindEmailActivityV3, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = bindEmailActivityV3;
            this.$email = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$email, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(obj, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            int i2 = EmailCodeActivity.G;
            BindEmailActivityV3 bindEmailActivityV3 = this.this$0;
            String str = this.$email;
            int i3 = BindEmailActivityV3.F;
            nl4.B(bindEmailActivityV3, str, ((u93) bindEmailActivityV3.D()).f4268i, ((u93) this.this$0.D()).j, ((u93) this.this$0.D()).k, "email_bind");
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindEmailActivityV3$initView$2$3$1(BindEmailActivityV3 bindEmailActivityV3, String str, Continuation<? super BindEmailActivityV3$initView$2$3$1> continuation) {
        super(2, continuation);
        this.this$0 = bindEmailActivityV3;
        this.$email = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BindEmailActivityV3$initView$2$3$1(this.this$0, this.$email, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BindEmailActivityV3$initView$2$3$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            BindEmailActivityV3 bindEmailActivityV3 = this.this$0;
            int i3 = BindEmailActivityV3.F;
            u93 u93Var = (u93) bindEmailActivityV3.D();
            String str = this.$email;
            str.getClass();
            x39 x39Var = new x39(new EnterEmailViewModel$checkAndSendCode$1(str, null));
            EnterEmailViewModel$checkAndSendCode$2 enterEmailViewModel$checkAndSendCode$2 = new EnterEmailViewModel$checkAndSendCode$2(str, 2, null);
            int i4 = gs3.a;
            j jVar = new j(new g(new h(new jo1(new es3(x39Var, enterEmailViewModel$checkAndSendCode$2, 0), 2), new EnterEmailViewModel$checkAndSendCode$3(u93Var, null)), new EnterEmailViewModel$checkAndSendCode$4(u93Var, null)), new EnterEmailViewModel$checkAndSendCode$5(u93Var, null));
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
}
