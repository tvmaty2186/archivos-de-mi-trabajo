package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.measurement.zzby;
import com.google.android.gms.internal.measurement.zzbz;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class aec implements ServiceConnection {
    public final String a;
    public final /* synthetic */ bec b;

    public aec(bec becVar, String str) {
        this.b = becVar;
        this.a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        oec oecVar = this.b.a;
        if (iBinder == null) {
            odc odcVar = oecVar.f3800i;
            oec.e(odcVar);
            odcVar.j.a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            zzbz zzbzVarZza = zzby.zza(iBinder);
            if (zzbzVarZza == null) {
                odc odcVar2 = oecVar.f3800i;
                oec.e(odcVar2);
                odcVar2.j.a("Install Referrer Service implementation was not found");
            } else {
                odc odcVar3 = oecVar.f3800i;
                oec.e(odcVar3);
                odcVar3.o.a("Install Referrer Service connected");
                gec gecVar = oecVar.j;
                oec.e(gecVar);
                gecVar.R(new y7a(this, zzbzVarZza, this));
            }
        } catch (RuntimeException e) {
            odc odcVar4 = oecVar.f3800i;
            oec.e(odcVar4);
            odcVar4.j.b("Exception occurred while calling Install Referrer API", e);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        odc odcVar = this.b.a.f3800i;
        oec.e(odcVar);
        odcVar.o.a("Install Referrer Service disconnected");
    }
}
