package com.google.android.gms.internal.pal;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcz {
    private NetworkCapabilities zza;

    public zzcz(ConnectivityManager connectivityManager) {
        if (connectivityManager != null) {
            try {
                connectivityManager.registerDefaultNetworkCallback(new zzcy(this));
            } catch (RuntimeException unused) {
                synchronized (zzcz.class) {
                    this.zza = null;
                }
            }
        }
    }

    public final NetworkCapabilities zza() {
        return this.zza;
    }
}
