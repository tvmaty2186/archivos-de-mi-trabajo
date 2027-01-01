package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class nbc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ wbc b;

    public /* synthetic */ nbc(wbc wbcVar, int i2) {
        this.a = i2;
        this.b = wbcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        wbc wbcVar = this.b;
        switch (i2) {
            case 0:
                if (wbcVar.k != null) {
                    if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                        Log.i("ServiceConnMgrImpl", "Unbind from service.");
                    }
                    Context context = wbcVar.b;
                    zp6 zp6Var = wbcVar.j;
                    zp6Var.getClass();
                    context.unbindService(zp6Var);
                    wbcVar.f = false;
                    wbcVar.k = null;
                    wbcVar.j = null;
                    ArrayList arrayList = wbcVar.d;
                    synchronized (arrayList) {
                        arrayList.clear();
                        break;
                    }
                    Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in unbind()");
                    wbcVar.b();
                    return;
                }
                return;
            default:
                if (wbcVar.k != null) {
                    wbcVar.k = null;
                    Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in reportBinderDeath()");
                    wbcVar.b();
                    return;
                }
                return;
        }
    }
}
