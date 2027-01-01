package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class is3 implements ir3 {
    public final /* synthetic */ Ref$ObjectRef a;

    public is3(Ref$ObjectRef ref$ObjectRef) {
        this.a = ref$ObjectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        this.a.element = obj;
        throw new AbortFlowException(this);
    }
}
