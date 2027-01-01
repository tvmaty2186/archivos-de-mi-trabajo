package com.crazymaple.im.core;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/crazymaple/im/core/AndroidNetworkAvailability;", "", "Landroid/net/ConnectivityManager;", "manager", "", "initialize", "(Landroid/net/ConnectivityManager;)V", "", "isAvailable", "()Z", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AndroidNetworkAvailability {

    @NotNull
    public static final AndroidNetworkAvailability INSTANCE = new AndroidNetworkAvailability();
    public static volatile ConnectivityManager a;

    public final void initialize(@NotNull ConnectivityManager manager) {
        manager.getClass();
        a = manager;
    }

    public final boolean isAvailable() {
        ConnectivityManager connectivityManager = a;
        if (connectivityManager == null) {
            return true;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return false;
        }
        return networkCapabilities.hasCapability(12);
    }
}
