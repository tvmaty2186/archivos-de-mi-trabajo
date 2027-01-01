package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class s74 implements gv9 {
    public final qya a;
    public final TaskCompletionSource b;

    public s74(qya qyaVar, TaskCompletionSource taskCompletionSource) {
        this.a = qyaVar;
        this.b = taskCompletionSource;
    }

    @Override // defpackage.gv9
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // defpackage.gv9
    public final boolean b(m90 m90Var) {
        if (m90Var.b == PersistedInstallation$RegistrationStatus.REGISTERED && !this.a.a(m90Var)) {
            String str = m90Var.c;
            if (str != null) {
                this.b.setResult(new e90(str, m90Var.e, m90Var.f));
                return true;
            }
            j2b.o("Null token");
        }
        return false;
    }
}
