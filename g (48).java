package h;

import defpackage.dx;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ou9;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ dx b;
    public final /* synthetic */ Class c;
    public final /* synthetic */ ou9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(dx dxVar, Class cls, ou9 ou9Var, Continuation continuation) {
        super(2, continuation);
        this.b = dxVar;
        this.c = cls;
        this.d = ou9Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.b, this.c, this.d, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((ws1) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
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
        dx dxVar = this.b;
        String strConcat = "StartupRun::".concat(this.c.getSimpleName());
        Class cls = this.c;
        f fVar = new f(this.d, this.b, null);
        this.a = 1;
        Object objD = dx.d(dxVar, strConcat, cls, fVar, this);
        return objD == coroutine_suspended ? coroutine_suspended : objD;
    }
}
