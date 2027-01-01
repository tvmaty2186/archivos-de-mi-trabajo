package defpackage;

import android.os.IBinder;
import android.os.Messenger;
import androidx.media.MediaBrowserServiceCompat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ib6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ si5 b;
    public final /* synthetic */ fo4 c;

    public /* synthetic */ ib6(fo4 fo4Var, si5 si5Var, int i2) {
        this.a = i2;
        this.c = fo4Var;
        this.b = si5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        fo4 fo4Var = this.c;
        si5 si5Var = this.b;
        switch (i2) {
            case 0:
                bb6 bb6Var = (bb6) ((MediaBrowserServiceCompat) fo4Var.a).c.remove(((Messenger) si5Var.b).getBinder());
                if (bb6Var != null) {
                    ((Messenger) bb6Var.d.b).getBinder().unlinkToDeath(bb6Var, 0);
                }
                break;
            default:
                IBinder binder = ((Messenger) si5Var.b).getBinder();
                bb6 bb6Var2 = (bb6) ((MediaBrowserServiceCompat) fo4Var.a).c.remove(binder);
                if (bb6Var2 != null) {
                    binder.unlinkToDeath(bb6Var2, 0);
                }
                break;
        }
    }
}
