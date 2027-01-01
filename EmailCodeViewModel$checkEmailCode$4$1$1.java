package com.newleaf.app.android.victor.login.email.v2;

import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.k63;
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
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailCodeViewModel$checkEmailCode$4$1$1", f = "EmailCodeViewModel.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, nl = {68}, s = {}, v = 2)
public final class EmailCodeViewModel$checkEmailCode$4$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ErrException $err;
    int label;
    final /* synthetic */ k63 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailCodeViewModel$checkEmailCode$4$1$1(k63 k63Var, ErrException errException, Continuation<? super EmailCodeViewModel$checkEmailCode$4$1$1> continuation) {
        super(2, continuation);
        this.this$0 = k63Var;
        this.$err = errException;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmailCodeViewModel$checkEmailCode$4$1$1(this.this$0, this.$err, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EmailCodeViewModel$checkEmailCode$4$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            b0 b0Var = this.this$0.m;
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
