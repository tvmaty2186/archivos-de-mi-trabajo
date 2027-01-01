package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class egc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ zzp b;
    public final /* synthetic */ xfc c;

    public /* synthetic */ egc(xfc xfcVar, zzp zzpVar, int i2) {
        this.a = i2;
        this.b = zzpVar;
        this.c = xfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i2 = this.a;
        xfc xfcVar = this.c;
        zzp zzpVar = this.b;
        switch (i2) {
            case 0:
                adc adcVar = xfcVar.e;
                if (adcVar != null) {
                    try {
                        Preconditions.checkNotNull(zzpVar);
                        adcVar.u(zzpVar);
                    } catch (RemoteException e) {
                        xfcVar.zzj().g.b("Failed to reset data on the service: remote exception", e);
                    }
                    xfcVar.Z();
                } else {
                    xfcVar.zzj().g.a("Failed to reset data on the service: not connected to service");
                }
                break;
            case 1:
                adc adcVar2 = xfcVar.e;
                if (adcVar2 == null) {
                    xfcVar.zzj().g.a("Discarding data. Failed to send app launch");
                } else {
                    try {
                        Preconditions.checkNotNull(zzpVar);
                        adcVar2.t(zzpVar);
                        ((oec) xfcVar.b).k().S();
                        xfcVar.R(adcVar2, null, zzpVar);
                        xfcVar.Z();
                    } catch (RemoteException e2) {
                        xfcVar.zzj().g.b("Failed to send app launch to the service", e2);
                        return;
                    }
                }
                break;
            case 2:
                adc adcVar3 = xfcVar.e;
                if (adcVar3 == null) {
                    xfcVar.zzj().j.a("Failed to send app backgrounded");
                } else {
                    try {
                        Preconditions.checkNotNull(zzpVar);
                        adcVar3.r(zzpVar);
                        xfcVar.Z();
                    } catch (RemoteException e3) {
                        xfcVar.zzj().g.b("Failed to send app backgrounded to the service", e3);
                        return;
                    }
                }
                break;
            case 3:
                adc adcVar4 = xfcVar.e;
                if (adcVar4 == null) {
                    xfcVar.zzj().g.a("Failed to send measurementEnabled to service");
                } else {
                    try {
                        Preconditions.checkNotNull(zzpVar);
                        adcVar4.z(zzpVar);
                        xfcVar.Z();
                    } catch (RemoteException e4) {
                        xfcVar.zzj().g.b("Failed to send measurementEnabled to the service", e4);
                        return;
                    }
                }
                break;
            default:
                adc adcVar5 = xfcVar.e;
                if (adcVar5 == null) {
                    xfcVar.zzj().g.a("Failed to send consent settings to service");
                } else {
                    try {
                        Preconditions.checkNotNull(zzpVar);
                        adcVar5.C(zzpVar);
                        xfcVar.Z();
                    } catch (RemoteException e5) {
                        xfcVar.zzj().g.b("Failed to send consent settings to the service", e5);
                    }
                }
                break;
        }
    }
}
