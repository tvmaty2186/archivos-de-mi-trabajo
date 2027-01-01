package h;

import defpackage.cx;
import defpackage.dx;
import defpackage.j2b;
import defpackage.m55;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c extends ContinuationImpl {
    public dx a;
    public /* synthetic */ Object b;
    public final /* synthetic */ dx c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(dx dxVar, Continuation continuation) {
        super(continuation);
        this.c = dxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        dx dxVar = this.c;
        dxVar.getClass();
        int i2 = this.d;
        if ((i2 & Integer.MIN_VALUE) != 0) {
            this.d = i2 - Integer.MIN_VALUE;
        } else {
            this = new c(dxVar, this);
        }
        Object obj2 = this.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.d;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj2);
                d dVar = new d(dxVar, null);
                this.a = dxVar;
                this.d = 1;
                if (kotlinx.coroutines.c.j(0L, dVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dxVar = this.a;
                kotlin.b.b(obj2);
            }
            return Unit.a;
        } catch (CancellationException e) {
            dxVar.d.set(true);
            cx cxVar = (cx) dxVar.c.get();
            if (cxVar != null) {
                cxVar.c.h(null);
            }
            throw e;
        }
    }
}
