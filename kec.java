package defpackage;

import com.google.android.gms.internal.measurement.zzdq;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class kec implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ zzdq b;
    public final /* synthetic */ AppMeasurementDynamiteService c;

    public /* synthetic */ kec(AppMeasurementDynamiteService appMeasurementDynamiteService, zzdq zzdqVar, int i2) {
        this.a = i2;
        this.b = zzdqVar;
        this.c = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = false;
        switch (this.a) {
            case 0:
                xfc xfcVarN = this.c.a.n();
                zzdq zzdqVar = this.b;
                xfcVarN.I();
                xfcVarN.N();
                xfcVarN.S(new ky0(xfcVarN, xfcVarN.a0(false), zzdqVar, false, 26));
                break;
            default:
                AppMeasurementDynamiteService appMeasurementDynamiteService = this.c;
                hhc hhcVar = appMeasurementDynamiteService.a.l;
                oec.b(hhcVar);
                zzdq zzdqVar2 = this.b;
                oec oecVar = appMeasurementDynamiteService.a;
                if (oecVar.B != null && oecVar.B.booleanValue()) {
                    z = true;
                }
                hhcVar.g0(zzdqVar2, z);
                break;
        }
    }
}
