package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.g;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface an6 extends CoroutineContext.Element {
    @Override // kotlin.coroutines.CoroutineContext.Element
    default g getKey() {
        return ds8.f;
    }

    Object i(Function1 function1, ContinuationImpl continuationImpl);
}
