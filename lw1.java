package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface lw1 {
    boolean isAvailableOnDevice();

    void onClearCredential(q81 q81Var, CancellationSignal cancellationSignal, Executor executor, iw1 iw1Var);

    void onCreateCredential(Context context, qv1 qv1Var, CancellationSignal cancellationSignal, Executor executor, iw1 iw1Var);

    void onGetCredential(Context context, w74 w74Var, CancellationSignal cancellationSignal, Executor executor, iw1 iw1Var);
}
