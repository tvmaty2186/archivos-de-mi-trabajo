package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface m41 extends fb9 {
    public static final k41 W8 = k41.a;

    void h(CancellationException cancellationException);

    et0 iterator();

    Object j(ContinuationImpl continuationImpl);

    Object l();

    Object o(Continuation continuation);

    boolean t();
}
