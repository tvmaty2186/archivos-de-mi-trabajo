package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class tl9 implements sl9, ws1, fb9 {
    public abstract Object a(Function0 function0, ContinuationImpl continuationImpl);

    @Override // defpackage.fb9
    public abstract boolean v(Throwable th);

    @Override // defpackage.fb9
    public abstract Object x(Object obj, Continuation continuation);
}
