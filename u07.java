package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class u07 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ v07 a;

    public u07(v07 v07Var) {
        this.a = v07Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        network.getClass();
        networkCapabilities.getClass();
        vy5 vy5VarC = vy5.c();
        String str = w07.a;
        Objects.toString(networkCapabilities);
        vy5VarC.getClass();
        int i2 = Build.VERSION.SDK_INT;
        v07 v07Var = this.a;
        v07Var.b(i2 >= 28 ? new o07(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18)) : w07.a(v07Var.f));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        vy5 vy5VarC = vy5.c();
        String str = w07.a;
        vy5VarC.getClass();
        v07 v07Var = this.a;
        v07Var.b(w07.a(v07Var.f));
    }
}
