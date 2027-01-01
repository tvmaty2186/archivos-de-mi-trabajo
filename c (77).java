package androidx.compose.animation.core;

import defpackage.abc;
import defpackage.rv;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public final AtomicReference a = new AtomicReference(null);
    public final kotlinx.coroutines.sync.a b = rv.a();

    public static Object a(c cVar, Function1 function1, Continuation continuation) {
        MutatePriority mutatePriority = MutatePriority.Default;
        cVar.getClass();
        return abc.v(new MutatorMutex$mutate$2(mutatePriority, cVar, function1, null), continuation);
    }
}
