package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class py1 extends cz1 {
    public final /* synthetic */ Context b;

    public py1(Context context) {
        this.b = context;
    }

    @Override // defpackage.cz1
    public final void onCustomTabsServiceConnected(ComponentName componentName, vy1 vy1Var) {
        try {
            vy1Var.a.warmup(0L);
        } catch (RemoteException unused) {
        }
        this.b.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
