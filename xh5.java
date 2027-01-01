package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public interface xh5 extends CoroutineContext.Element {
    Sequence U();

    dx2 Y(boolean z, boolean z2, Function1 function1);

    CancellationException Z();

    c61 d0(d dVar);

    boolean g0();

    void h(CancellationException cancellationException);

    boolean isActive();

    boolean isCancelled();

    Object m0(Continuation continuation);

    dx2 r(Function1 function1);

    boolean start();
}
