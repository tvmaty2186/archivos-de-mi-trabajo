package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dz1 {
    public final Object a = new Object();
    public final ICustomTabsService b;
    public final uy1 c;
    public final ComponentName d;

    public dz1(ICustomTabsService iCustomTabsService, uy1 uy1Var, ComponentName componentName) {
        this.b = iCustomTabsService;
        this.c = uy1Var;
        this.d = componentName;
    }

    public final void a(String str) {
        Bundle bundle = new Bundle();
        synchronized (this.a) {
            try {
                try {
                    this.b.postMessage(this.c, str, bundle);
                } catch (RemoteException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
