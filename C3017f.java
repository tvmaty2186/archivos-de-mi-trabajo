package io.adjoe.foundation;

import android.app.Activity;
import android.os.CancellationSignal;
import androidx.credentials.exceptions.CreateCredentialProviderConfigurationException;
import defpackage.g84;
import defpackage.jw1;
import defpackage.lw1;
import defpackage.w74;
import defpackage.yv1;
import defpackage.z51;
import io.adjoe.executor.JoExecutor;

/* JADX INFO: renamed from: io.adjoe.foundation.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3017f {
    public final androidx.credentials.a a;

    public C3017f(androidx.credentials.a aVar) {
        aVar.getClass();
        this.a = aVar;
    }

    public final void a(Activity activity, String str, JoExecutor joExecutor, CancellationSignal cancellationSignal, J j, H h2) {
        activity.getClass();
        str.getClass();
        joExecutor.getClass();
        j.getClass();
        h2.getClass();
        androidx.credentials.a aVar = this.a;
        yv1 yv1Var = new yv1(str);
        C3013d c3013d = new C3013d(h2, j);
        jw1 jw1Var = (jw1) aVar;
        jw1Var.getClass();
        lw1 lw1VarA = z51.a(new z51(jw1Var.a));
        if (lw1VarA == null) {
            c3013d.onError(new CreateCredentialProviderConfigurationException("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            lw1VarA.onCreateCredential(activity, yv1Var, cancellationSignal, joExecutor, c3013d);
        }
    }

    public final void a(Activity activity, String str, JoExecutor joExecutor, CancellationSignal cancellationSignal, J j, I i2) {
        activity.getClass();
        str.getClass();
        joExecutor.getClass();
        j.getClass();
        i2.getClass();
        ((jw1) this.a).c(activity, new w74(kotlin.collections.a.b(new g84(str))), cancellationSignal, joExecutor, new C3015e(i2, j));
    }
}
