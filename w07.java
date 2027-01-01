package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w07 {
    public static final String a = vy5.e("NetworkStateTracker");

    public static final o07 a(ConnectivityManager connectivityManager) {
        boolean zE;
        connectivityManager.getClass();
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        try {
            NetworkCapabilities networkCapabilitiesB = iw6.B(connectivityManager, jx6.n(connectivityManager));
            zE = networkCapabilitiesB != null ? iw6.E(networkCapabilitiesB) : false;
        } catch (SecurityException e) {
            vy5.c().b(a, "Unable to validate active network", e);
        }
        return new o07(z, zE, ju1.C(connectivityManager), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true);
    }
}
