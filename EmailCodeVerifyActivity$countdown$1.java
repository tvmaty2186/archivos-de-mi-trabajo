package com.newleaf.app.android.victor.login.email;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.jg8;
import defpackage.m55;
import java.util.Iterator;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity$countdown$1", f = "EmailCodeVerifyActivity.kt", i = {0, 0, 0, 0, 0, 0}, l = {362}, m = "invokeSuspend", n = {"$this$flow", "$this$forEach$iv", "element$iv", "$i$f$forEach", "it", "$i$a$-forEach-EmailCodeVerifyActivity$countdown$1$1"}, nl = {385}, s = {"L$0", "L$1", "L$3", "I$0", "I$1", "I$2"}, v = 2)
final class EmailCodeVerifyActivity$countdown$1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $duration;
    final /* synthetic */ int $interval;
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailCodeVerifyActivity$countdown$1(int i2, int i3, Continuation<? super EmailCodeVerifyActivity$countdown$1> continuation) {
        super(2, continuation);
        this.$duration = i2;
        this.$interval = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmailCodeVerifyActivity$countdown$1 emailCodeVerifyActivity$countdown$1 = new EmailCodeVerifyActivity$countdown$1(this.$duration, this.$interval, continuation);
        emailCodeVerifyActivity$countdown$1.L$0 = obj;
        return emailCodeVerifyActivity$countdown$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((EmailCodeVerifyActivity$countdown$1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterable iterable;
        Iterator it;
        int i2;
        ir3 ir3Var = (ir3) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            kotlin.ranges.a aVarI = jg8.i(jg8.h(this.$duration - this.$interval, -1), this.$interval);
            iterable = aVarI;
            it = aVarI.iterator();
            i2 = 0;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.I$0;
            it = (Iterator) this.L$2;
            iterable = (Iterable) this.L$1;
            kotlin.b.b(obj);
        }
        while (it.hasNext()) {
            Object next = it.next();
            int iIntValue = ((Number) next).intValue();
            Integer numBoxInt = Boxing.boxInt(iIntValue);
            this.L$0 = ir3Var;
            this.L$1 = SpillingKt.nullOutSpilledVariable(iterable);
            this.L$2 = it;
            this.L$3 = SpillingKt.nullOutSpilledVariable(next);
            this.I$0 = i2;
            this.I$1 = iIntValue;
            this.I$2 = 0;
            this.label = 1;
            if (ir3Var.emit(numBoxInt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }
}
