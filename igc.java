package defpackage;

import android.content.ComponentName;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class igc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ hgc b;

    public /* synthetic */ igc(hgc hgcVar, int i2) {
        this.a = i2;
        this.b = hgcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        hgc hgcVar = this.b;
        switch (i2) {
            case 0:
                xfc xfcVar = hgcVar.c;
                xfcVar.e = null;
                xfcVar.Y();
                break;
            default:
                xfc xfcVar2 = hgcVar.c;
                ComponentName componentName = new ComponentName(((oec) xfcVar2.b).a, "com.google.android.gms.measurement.AppMeasurementService");
                xfcVar2.I();
                if (xfcVar2.e != null) {
                    xfcVar2.e = null;
                    xfcVar2.zzj().o.b("Disconnected from device MeasurementService", componentName);
                    xfcVar2.I();
                    xfcVar2.T();
                }
                break;
        }
    }
}
