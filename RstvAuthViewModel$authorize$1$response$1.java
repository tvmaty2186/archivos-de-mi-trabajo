package com.newleaf.app.android.victor.login.rstvauth;

import defpackage.fy8;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u19;
import defpackage.v19;
import defpackage.w19;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/newleaf/app/android/victor/login/rstvauth/RstvAuthResponse;", "<anonymous>", "(Lws1;)Lcom/newleaf/app/android/victor/login/rstvauth/RstvAuthResponse;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel$authorize$1$response$1", f = "RstvAuthViewModel.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
public final class RstvAuthViewModel$authorize$1$response$1 extends SuspendLambda implements Function2<ws1, Continuation<? super RstvAuthResponse>, Object> {
    final /* synthetic */ v19 $current;
    final /* synthetic */ u19 $pending;
    int label;
    final /* synthetic */ RstvAuthViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RstvAuthViewModel$authorize$1$response$1(RstvAuthViewModel rstvAuthViewModel, u19 u19Var, v19 v19Var, Continuation<? super RstvAuthViewModel$authorize$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = rstvAuthViewModel;
        this.$pending = u19Var;
        this.$current = v19Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RstvAuthViewModel$authorize$1$response$1(this.this$0, this.$pending, this.$current, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super RstvAuthResponse> continuation) {
        return ((RstvAuthViewModel$authorize$1$response$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        b bVar = this.this$0.f2137i;
        u19 u19Var = this.$pending;
        v19 v19Var = this.$current;
        this.label = 1;
        bVar.getClass();
        Object objCreate = fy8.j.e().create(w19.class);
        objCreate.getClass();
        Object objA = ((w19) objCreate).a(String.valueOf(v19Var.a), v19Var.b, u19Var.b, "S256", this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
