package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class udc extends BroadcastReceiver {
    public final b a;
    public boolean b;
    public boolean c;

    public udc(b bVar) {
        Preconditions.checkNotNull(bVar);
        this.a = bVar;
    }

    public final void a() {
        b bVar = this.a;
        bVar.f0();
        bVar.zzl().I();
        bVar.zzl().I();
        if (this.b) {
            bVar.zzj().o.a("Unregistering connectivity change receiver");
            this.b = false;
            this.c = false;
            try {
                bVar.l.a.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                bVar.zzj().g.b("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        b bVar = this.a;
        bVar.f0();
        String action = intent.getAction();
        bVar.zzj().o.b("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            bVar.zzj().j.b("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        sdc sdcVar = bVar.b;
        b.w(sdcVar);
        boolean zR = sdcVar.R();
        if (this.c != zR) {
            this.c = zR;
            bVar.zzl().R(new cfa(this, zR));
        }
    }
}
