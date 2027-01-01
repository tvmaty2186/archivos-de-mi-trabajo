package h;

import defpackage.dx;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends ContinuationImpl {
    public String a;
    public int b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ dx e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(dx dxVar, Continuation continuation) {
        super(continuation);
        this.e = dxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return dx.d(this.e, null, null, null, this);
    }
}
