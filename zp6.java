package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zp6 implements ServiceConnection {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zp6(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        dp4 dp4Var;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                componentName.getClass();
                iBinder.getClass();
                e eVar = (e) obj;
                int i3 = aq6.b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(dp4.e9);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof dp4)) {
                    cp4 cp4Var = new cp4();
                    cp4Var.a = iBinder;
                    dp4Var = cp4Var;
                } else {
                    dp4Var = (dp4) iInterfaceQueryLocalInterface;
                }
                eVar.g = dp4Var;
                try {
                    eVar.f = dp4Var.n(eVar.j, eVar.a);
                } catch (RemoteException unused) {
                    return;
                }
                break;
            case 1:
                mzb mzbVar = (mzb) obj;
                mzbVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                mzbVar.a().post(new hzb(this, iBinder));
                break;
            default:
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "onServiceConnected: ".concat(String.valueOf(componentName)));
                }
                ((wbc) obj).c(new y7a(12, this, iBinder));
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                componentName.getClass();
                ((e) obj).g = null;
                break;
            case 1:
                mzb mzbVar = (mzb) obj;
                mzbVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                mzbVar.a().post(new jzb(this, 0));
                break;
            default:
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "onServiceDisconnected: ".concat(String.valueOf(componentName)));
                }
                ((wbc) obj).c(new cfa(this, 14));
                break;
        }
    }
}
