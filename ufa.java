package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ufa extends BroadcastReceiver {
    public vfa a;

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        vfa vfaVar = this.a;
        if (vfaVar == null) {
            return;
        }
        if (vfaVar.d()) {
            vfa vfaVar2 = this.a;
            ((tfa) vfaVar2.f).f.schedule(vfaVar2, 0L, TimeUnit.SECONDS);
            context.unregisterReceiver(this);
            this.a = null;
        }
    }
}
