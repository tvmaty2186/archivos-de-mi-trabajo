package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.media.MediaBrowserServiceCompat;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hb6 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ si5 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;
    public final /* synthetic */ fo4 f;

    public hb6(fo4 fo4Var, si5 si5Var, String str, int i2, int i3, Bundle bundle) {
        this.f = fo4Var;
        this.b = si5Var;
        this.d = str;
        this.c = i2;
        this.e = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        bb6 bb6Var = null;
        fo4 fo4Var = this.f;
        switch (i2) {
            case 0:
                si5 si5Var = this.b;
                IBinder binder = ((Messenger) si5Var.b).getBinder();
                ((MediaBrowserServiceCompat) fo4Var.a).c.remove(binder);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = (MediaBrowserServiceCompat) fo4Var.a;
                int i3 = this.c;
                int i4 = this.e;
                String str = this.d;
                bb6 bb6Var2 = new bb6(mediaBrowserServiceCompat, str, i3, i4, si5Var);
                if (mediaBrowserServiceCompat.a() == null) {
                    StringBuilder sbO = js1.o("No root for client ", str, " from service ");
                    sbO.append(hb6.class.getName());
                    Log.i("MBServiceCompat", sbO.toString());
                    try {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 2;
                        messageObtain.arg1 = 2;
                        messageObtain.setData(null);
                        ((Messenger) si5Var.b).send(messageObtain);
                    } catch (RemoteException unused) {
                        return;
                    }
                } else {
                    try {
                        mediaBrowserServiceCompat.c.put(binder, bb6Var2);
                        binder.linkToDeath(bb6Var2, 0);
                    } catch (RemoteException unused2) {
                        mediaBrowserServiceCompat.c.remove(binder);
                        return;
                    }
                }
                break;
            default:
                si5 si5Var2 = this.b;
                IBinder binder2 = ((Messenger) si5Var2.b).getBinder();
                ((MediaBrowserServiceCompat) fo4Var.a).c.remove(binder2);
                MediaBrowserServiceCompat mediaBrowserServiceCompat2 = (MediaBrowserServiceCompat) fo4Var.a;
                Iterator it = mediaBrowserServiceCompat2.b.iterator();
                while (it.hasNext()) {
                    bb6 bb6Var3 = (bb6) it.next();
                    if (bb6Var3.c == this.c) {
                        bb6Var = (TextUtils.isEmpty(this.d) || this.e <= 0) ? new bb6(mediaBrowserServiceCompat2, bb6Var3.a, bb6Var3.b, bb6Var3.c, si5Var2) : null;
                        it.remove();
                        break;
                    }
                }
                if (bb6Var == null) {
                    bb6Var = new bb6(mediaBrowserServiceCompat2, this.d, this.e, this.c, si5Var2);
                }
                mediaBrowserServiceCompat2.c.put(binder2, bb6Var);
                try {
                    binder2.linkToDeath(bb6Var, 0);
                } catch (RemoteException unused3) {
                    return;
                }
                break;
        }
    }

    public hb6(fo4 fo4Var, si5 si5Var, int i2, String str, int i3, Bundle bundle) {
        this.f = fo4Var;
        this.b = si5Var;
        this.c = i2;
        this.d = str;
        this.e = i3;
    }
}
