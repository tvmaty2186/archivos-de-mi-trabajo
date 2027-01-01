package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdw;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class xw implements afc {
    public final zzdw a;
    public final /* synthetic */ AppMeasurementDynamiteService b;

    public xw(AppMeasurementDynamiteService appMeasurementDynamiteService, zzdw zzdwVar) {
        this.b = appMeasurementDynamiteService;
        this.a = zzdwVar;
    }

    @Override // defpackage.afc
    public final void a(Bundle bundle, String str, String str2, long j) {
        try {
            this.a.zza(str, str2, bundle, j);
        } catch (RemoteException e) {
            oec oecVar = this.b.a;
            if (oecVar != null) {
                odc odcVar = oecVar.f3800i;
                oec.e(odcVar);
                odcVar.j.b("Event listener threw exception", e);
            }
        }
    }
}
