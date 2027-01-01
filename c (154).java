package com.moloco.sdk.internal.services;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public final Context a;
    public final q b;

    public c(Context context, q qVar) {
        qVar.getClass();
        this.a = context;
        this.b = qVar;
    }

    public final com.facebook.appevents.m a() {
        NetworkCapabilities networkCapabilities;
        b bVar = b.c;
        Object systemService = this.a.getSystemService("connectivity");
        systemService.getClass();
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        if (connectivityManager.getActiveNetwork() == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) {
            return bVar;
        }
        if (networkCapabilities.hasTransport(1)) {
            return b.d;
        }
        return networkCapabilities.hasTransport(0) ? new a(this.b.a().g) : bVar;
    }
}
