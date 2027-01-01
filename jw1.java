package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import androidx.credentials.a;
import androidx.credentials.exceptions.GetCredentialProviderConfigurationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jw1 implements a {
    public final Context a;

    public jw1(Context context) {
        context.getClass();
        this.a = context;
    }

    public final void c(Context context, w74 w74Var, CancellationSignal cancellationSignal, Executor executor, iw1 iw1Var) {
        context.getClass();
        executor.getClass();
        lw1 lw1VarA = z51.a(new z51(context));
        if (lw1VarA == null) {
            iw1Var.onError(new GetCredentialProviderConfigurationException("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            lw1VarA.onGetCredential(context, w74Var, cancellationSignal, executor, iw1Var);
        }
    }
}
