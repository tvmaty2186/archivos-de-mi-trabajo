package defpackage;

import android.content.Intent;
import com.google.android.gms.measurement.internal.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class pgc extends ibc {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pgc(Object obj, vec vecVar, int i2) {
        super(vecVar);
        this.e = i2;
        this.f = obj;
    }

    @Override // defpackage.ibc
    public final void c() {
        int i2 = this.e;
        Object obj = this.f;
        switch (i2) {
            case 0:
                tp3 tp3Var = (tp3) obj;
                ngc ngcVar = (ngc) tp3Var.e;
                ngcVar.I();
                oec oecVar = (oec) ngcVar.b;
                tp3Var.a(oecVar.n.elapsedRealtime(), false, false);
                n9c n9cVar = oecVar.q;
                oec.d(n9cVar);
                n9cVar.M(oecVar.n.elapsedRealtime());
                break;
            case 1:
                rgc rgcVar = (rgc) obj;
                rgcVar.P();
                rgcVar.zzj().o.a("Starting upload from DelayedRunnable");
                rgcVar.c.g0();
                break;
            default:
                b bVar = (b) obj;
                bVar.zzl().I();
                String str = (String) bVar.q.pollFirst();
                if (str != null) {
                    bVar.I = bVar.zzb().elapsedRealtime();
                    bVar.zzj().o.b("Sending trigger URI notification to app", str);
                    Intent intent = new Intent();
                    intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intent.setPackage(str);
                    bVar.l.a.sendBroadcast(intent);
                }
                bVar.F();
                break;
        }
    }
}
