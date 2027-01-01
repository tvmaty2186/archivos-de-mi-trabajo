package com.newleaf.app.android.victor.login.email;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity$countdown$3", f = "EmailCodeVerifyActivity.kt", i = {0}, l = {364}, m = "invokeSuspend", n = {"$this$onStart"}, nl = {-1}, s = {"L$0"}, v = 2)
final class EmailCodeVerifyActivity$countdown$3 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $duration;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailCodeVerifyActivity$countdown$3(int i2, Continuation<? super EmailCodeVerifyActivity$countdown$3> continuation) {
        super(2, continuation);
        this.$duration = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmailCodeVerifyActivity$countdown$3 emailCodeVerifyActivity$countdown$3 = new EmailCodeVerifyActivity$countdown$3(this.$duration, continuation);
        emailCodeVerifyActivity$countdown$3.L$0 = obj;
        return emailCodeVerifyActivity$countdown$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((EmailCodeVerifyActivity$countdown$3) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ir3 ir3Var = (ir3) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            Integer numBoxInt = Boxing.boxInt(this.$duration);
            this.L$0 = SpillingKt.nullOutSpilledVariable(ir3Var);
            this.label = 1;
            if (ir3Var.emit(numBoxInt, this) == coroutine_suspended) {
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
