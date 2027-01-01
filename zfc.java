package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzp;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class zfc implements Runnable {
    public final /* synthetic */ int a = 0;
    public /* synthetic */ AtomicReference b;
    public /* synthetic */ zzp c;
    public /* synthetic */ Bundle d;
    public /* synthetic */ xfc e;

    public zfc(xfc xfcVar, AtomicReference atomicReference, zzp zzpVar, Bundle bundle) {
        this.b = atomicReference;
        this.c = zzpVar;
        this.d = bundle;
        this.e = xfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                xfc xfcVar = this.e;
                AtomicReference atomicReference = this.b;
                zzp zzpVar = this.c;
                Bundle bundle = this.d;
                synchronized (atomicReference) {
                    try {
                        adc adcVar = xfcVar.e;
                        if (adcVar == null) {
                            xfcVar.zzj().g.a("Failed to request trigger URIs; not connected to service");
                            return;
                        }
                        Preconditions.checkNotNull(zzpVar);
                        adcVar.m(zzpVar, bundle, new cgc(atomicReference));
                        xfcVar.Z();
                        return;
                    } catch (RemoteException e) {
                        xfcVar.zzj().g.b("Failed to request trigger URIs; remote exception", e);
                        atomicReference.notifyAll();
                    }
                }
                break;
            default:
                synchronized (this.b) {
                    try {
                        try {
                            xfc xfcVar2 = this.e;
                            adc adcVar2 = xfcVar2.e;
                            if (adcVar2 == null) {
                                xfcVar2.zzj().g.a("Failed to get trigger URIs; not connected to service");
                                this.b.notify();
                                return;
                            }
                            Preconditions.checkNotNull(this.c);
                            this.b.set(adcVar2.a(this.d, this.c));
                            this.e.Z();
                            this.b.notify();
                            return;
                        } catch (RemoteException e2) {
                            this.e.zzj().g.b("Failed to get trigger URIs; remote exception", e2);
                            this.b.notify();
                        }
                    } catch (Throwable th) {
                        this.b.notify();
                        throw th;
                    }
                }
                break;
        }
    }

    public /* synthetic */ zfc() {
    }
}
