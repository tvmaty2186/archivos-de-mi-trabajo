package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c84 implements gv9 {
    public final TaskCompletionSource a;

    public c84(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // defpackage.gv9
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // defpackage.gv9
    public final boolean b(m90 m90Var) {
        PersistedInstallation$RegistrationStatus persistedInstallation$RegistrationStatus = m90Var.b;
        if (persistedInstallation$RegistrationStatus != PersistedInstallation$RegistrationStatus.UNREGISTERED && persistedInstallation$RegistrationStatus != PersistedInstallation$RegistrationStatus.REGISTERED && persistedInstallation$RegistrationStatus != PersistedInstallation$RegistrationStatus.REGISTER_ERROR) {
            return false;
        }
        this.a.trySetResult(m90Var.a);
        return true;
    }
}
