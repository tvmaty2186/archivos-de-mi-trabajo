package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.work.impl.constraints.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class l07 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ yt9 a;
    public final /* synthetic */ e88 b;

    public l07(yt9 yt9Var, e88 e88Var) {
        this.a = yt9Var;
        this.b = e88Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        network.getClass();
        networkCapabilities.getClass();
        this.a.h(null);
        vy5 vy5VarC = vy5.c();
        int i2 = c.b;
        vy5VarC.getClass();
        ((b88) this.b).f(so1.a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        this.a.h(null);
        vy5 vy5VarC = vy5.c();
        int i2 = c.b;
        vy5VarC.getClass();
        ((b88) this.b).f(new to1(7));
    }
}
