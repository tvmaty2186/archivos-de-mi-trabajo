package com.newleaf.app.android.victor.rewards.bindemail;

import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.cm0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeViewModel$checkEmailCode$4$1$3", f = "BindEmailCodeViewModel.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, nl = {91}, s = {}, v = 2)
public final class BindEmailCodeViewModel$checkEmailCode$4$1$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ErrException $err;
    int label;
    final /* synthetic */ cm0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindEmailCodeViewModel$checkEmailCode$4$1$3(cm0 cm0Var, ErrException errException, Continuation<? super BindEmailCodeViewModel$checkEmailCode$4$1$3> continuation) {
        super(2, continuation);
        this.this$0 = cm0Var;
        this.$err = errException;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BindEmailCodeViewModel$checkEmailCode$4$1$3(this.this$0, this.$err, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BindEmailCodeViewModel$checkEmailCode$4$1$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            b0 b0Var = this.this$0.f459i;
            ErrException errException = this.$err;
            this.label = 1;
            if (b0Var.emit(errException, this) == coroutine_suspended) {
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
