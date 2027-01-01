package defpackage;

import android.text.TextUtils;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.a;
import com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class no3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public /* synthetic */ no3(a aVar, int i2) {
        this.a = i2;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m90 m90VarG;
        m90 m90VarF;
        int i2 = this.a;
        a aVar = this.b;
        switch (i2) {
            case 0:
                aVar.a();
                return;
            case 1:
                aVar.a();
                return;
            default:
                Object obj = a.m;
                synchronized (obj) {
                    try {
                        go3 go3Var = aVar.a;
                        go3Var.a();
                        py5 py5VarC = py5.c(go3Var.a);
                        try {
                            m90VarG = aVar.c.G();
                            if (py5VarC != null) {
                                py5VarC.H();
                            }
                        } catch (Throwable th) {
                            if (py5VarC != null) {
                                py5VarC.H();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    PersistedInstallation$RegistrationStatus persistedInstallation$RegistrationStatus = m90VarG.b;
                    PersistedInstallation$RegistrationStatus persistedInstallation$RegistrationStatus2 = PersistedInstallation$RegistrationStatus.REGISTER_ERROR;
                    if (persistedInstallation$RegistrationStatus == persistedInstallation$RegistrationStatus2) {
                        m90VarF = aVar.f(m90VarG);
                    } else {
                        if (persistedInstallation$RegistrationStatus == PersistedInstallation$RegistrationStatus.UNREGISTERED) {
                            m90VarF = aVar.f(m90VarG);
                        } else if (!aVar.d.a(m90VarG)) {
                            return;
                        } else {
                            m90VarF = aVar.b(m90VarG);
                        }
                    }
                    synchronized (obj) {
                        try {
                            go3 go3Var2 = aVar.a;
                            go3Var2.a();
                            py5 py5VarC2 = py5.c(go3Var2.a);
                            try {
                                aVar.c.B(m90VarF);
                                if (py5VarC2 != null) {
                                    py5VarC2.H();
                                }
                            } catch (Throwable th3) {
                                if (py5VarC2 != null) {
                                    py5VarC2.H();
                                }
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    synchronized (aVar) {
                        try {
                            if (aVar.k.size() != 0 && !TextUtils.equals(m90VarG.a, m90VarF.a)) {
                                Iterator it = aVar.k.iterator();
                                if (it.hasNext()) {
                                    if (it.next() != null) {
                                        throw new ClassCastException();
                                    }
                                    throw null;
                                }
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    if (m90VarF.b == PersistedInstallation$RegistrationStatus.REGISTERED) {
                        String str = m90VarF.a;
                        synchronized (aVar) {
                            aVar.j = str;
                        }
                    }
                    PersistedInstallation$RegistrationStatus persistedInstallation$RegistrationStatus3 = m90VarF.b;
                    if (persistedInstallation$RegistrationStatus3 == persistedInstallation$RegistrationStatus2) {
                        aVar.g(new FirebaseInstallationsException(FirebaseInstallationsException.Status.BAD_CONFIG));
                        return;
                    } else if (persistedInstallation$RegistrationStatus3 == PersistedInstallation$RegistrationStatus.NOT_GENERATED || persistedInstallation$RegistrationStatus3 == PersistedInstallation$RegistrationStatus.ATTEMPT_MIGRATION) {
                        aVar.g(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        aVar.h(m90VarF);
                        return;
                    }
                } catch (FirebaseInstallationsException e) {
                    aVar.g(e);
                    return;
                }
        }
    }
}
