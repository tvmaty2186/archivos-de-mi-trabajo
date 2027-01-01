package defpackage;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ggc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ adc b;
    public final /* synthetic */ hgc c;

    public /* synthetic */ ggc(hgc hgcVar, adc adcVar, int i2) {
        this.a = i2;
        this.b = adcVar;
        this.c = hgcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                synchronized (this.c) {
                    try {
                        this.c.a = false;
                        if (!this.c.c.V()) {
                            this.c.c.zzj().o.a("Connected to service");
                            xfc xfcVar = this.c.c;
                            adc adcVar = this.b;
                            xfcVar.I();
                            Preconditions.checkNotNull(adcVar);
                            xfcVar.e = adcVar;
                            xfcVar.Z();
                            xfcVar.Y();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                synchronized (this.c) {
                    try {
                        this.c.a = false;
                        if (!this.c.c.V()) {
                            this.c.c.zzj().n.a("Connected to remote service");
                            xfc xfcVar2 = this.c.c;
                            adc adcVar2 = this.b;
                            xfcVar2.I();
                            Preconditions.checkNotNull(adcVar2);
                            xfcVar2.e = adcVar2;
                            xfcVar2.Z();
                            xfcVar2.Y();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }
}
