package h;

import android.content.Context;
import defpackage.dx;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ou9;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends SuspendLambda implements Function1 {
    public int a;
    public final /* synthetic */ ou9 b;
    public final /* synthetic */ dx c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ou9 ou9Var, dx dxVar, Continuation continuation) {
        super(1, continuation);
        this.b = ou9Var;
        this.c = dxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new f(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new f(this.b, this.c, (Continuation) obj).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ou9 ou9Var = this.b;
        Context context = this.c.l;
        this.a = 1;
        Object objC = ou9Var.c(context, this);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }
}
