package h;

import defpackage.dx;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends ContinuationImpl {
    public dx a;
    public Function2 b;
    public /* synthetic */ Object c;
    public int d;

    public a(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        int i2 = this.d | Integer.MIN_VALUE;
        this.d = i2;
        if ((i2 & Integer.MIN_VALUE) != 0) {
            this.d = i2 - Integer.MIN_VALUE;
        } else {
            this = new a(this);
        }
        Object obj2 = this.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.d;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            this.a = null;
            this.b = null;
            this.d = 1;
            throw null;
        }
        if (i3 == 1) {
            Function2 function2 = this.b;
            dx dxVar = this.a;
            kotlin.b.b(obj2);
            this.a = null;
            this.b = null;
            this.d = 2;
            if (function2.invoke(dxVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj2);
        }
        return Unit.a;
    }
}
