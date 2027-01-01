package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class yfc implements Runnable {
    public final /* synthetic */ int a;
    public /* synthetic */ xfc b;

    public /* synthetic */ yfc(int i2) {
        this.a = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        xfc xfcVar = this.b;
        switch (i2) {
            case 0:
                adc adcVar = xfcVar.e;
                if (adcVar == null) {
                    xfcVar.zzj().g.a("Failed to send Dma consent settings to service");
                } else {
                    try {
                        zzp zzpVarA0 = xfcVar.a0(false);
                        Preconditions.checkNotNull(zzpVarA0);
                        adcVar.E(zzpVarA0);
                        xfcVar.Z();
                    } catch (RemoteException e) {
                        xfcVar.zzj().g.b("Failed to send Dma consent settings to the service", e);
                        return;
                    }
                }
                break;
            default:
                adc adcVar2 = xfcVar.e;
                if (adcVar2 == null) {
                    xfcVar.zzj().g.a("Failed to send storage consent settings to service");
                } else {
                    try {
                        zzp zzpVarA1 = xfcVar.a0(false);
                        Preconditions.checkNotNull(zzpVarA1);
                        adcVar2.A(zzpVarA1);
                        xfcVar.Z();
                    } catch (RemoteException e2) {
                        xfcVar.zzj().g.b("Failed to send storage consent settings to the service", e2);
                    }
                }
                break;
        }
    }
}
