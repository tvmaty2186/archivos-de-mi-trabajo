package com.newleaf.app.android.victor.login.rstvauth;

import defpackage.j2b;
import defpackage.m55;
import defpackage.v19;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lv19;", "<anonymous>", "(Lws1;)Lv19;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel$loadAccount$1$current$1", f = "RstvAuthViewModel.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
public final class RstvAuthViewModel$loadAccount$1$current$1 extends SuspendLambda implements Function2<ws1, Continuation<? super v19>, Object> {
    final /* synthetic */ boolean $retrying;
    int label;
    final /* synthetic */ RstvAuthViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RstvAuthViewModel$loadAccount$1$current$1(RstvAuthViewModel rstvAuthViewModel, boolean z, Continuation<? super RstvAuthViewModel$loadAccount$1$current$1> continuation) {
        super(2, continuation);
        this.this$0 = rstvAuthViewModel;
        this.$retrying = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RstvAuthViewModel$loadAccount$1$current$1(this.this$0, this.$retrying, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super v19> continuation) {
        return ((RstvAuthViewModel$loadAccount$1$current$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        RstvAuthViewModel rstvAuthViewModel = this.this$0;
        b bVar = rstvAuthViewModel.f2137i;
        boolean z = rstvAuthViewModel.r;
        boolean z2 = this.$retrying || z;
        this.label = 1;
        Object objA = bVar.a(z, z2, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
