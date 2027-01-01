package com.newleaf.app.android.victor.login.email.v2;

import com.newleaf.app.android.victor.base.UIStatus;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u93;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EnterEmailViewModel$checkEmail$2", f = "EnterEmailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class EnterEmailViewModel$checkEmail$2 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ u93 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterEmailViewModel$checkEmail$2(u93 u93Var, Continuation<? super EnterEmailViewModel$checkEmail$2> continuation) {
        super(2, continuation);
        this.this$0 = u93Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterEmailViewModel$checkEmail$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((EnterEmailViewModel$checkEmail$2) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.g.setValue(UIStatus.STATE_SHOW_LOADING);
        return Unit.a;
    }
}
