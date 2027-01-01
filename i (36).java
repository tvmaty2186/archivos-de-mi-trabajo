package h;

import com.newleaf.app.android.victor.launch.StartupExtensionException;
import defpackage.dx;
import defpackage.j2b;
import defpackage.m55;
import defpackage.py5;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ dx b;
    public final /* synthetic */ Class c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(dx dxVar, Class cls, Continuation continuation) {
        super(2, continuation);
        this.b = dxVar;
        this.c = cls;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new i(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws StartupExtensionException {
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
        Class cls = this.c;
        HashSet hashSet = new HashSet();
        this.a = 1;
        py5 py5Var = dx.p;
        Object objB = dxVar.b(cls, hashSet, this);
        return objB == coroutine_suspended ? coroutine_suspended : objB;
    }
}
