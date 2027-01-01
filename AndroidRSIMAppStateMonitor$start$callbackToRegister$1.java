package com.crazymaple.im.core;

import android.net.ConnectivityManager;
import android.net.Network;
import defpackage.ae;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/crazymaple/im/core/AndroidRSIMAppStateMonitor$start$callbackToRegister$1", "Landroid/net/ConnectivityManager$NetworkCallback;", "onAvailable", "", "network", "Landroid/net/Network;", "onLost", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AndroidRSIMAppStateMonitor$start$callbackToRegister$1 extends ConnectivityManager.NetworkCallback {
    public static final /* synthetic */ int c = 0;
    public final /* synthetic */ AndroidRSIMAppStateMonitor a;
    public final /* synthetic */ RSIMAppStateCallback b;

    public AndroidRSIMAppStateMonitor$start$callbackToRegister$1(AndroidRSIMAppStateMonitor androidRSIMAppStateMonitor, RSIMAppStateCallback rSIMAppStateCallback) {
        this.a = androidRSIMAppStateMonitor;
        this.b = rSIMAppStateCallback;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(@NotNull Network network) {
        network.getClass();
        AndroidRSIMAppStateMonitor androidRSIMAppStateMonitor = this.a;
        Runnable runnable = androidRSIMAppStateMonitor.g;
        if (runnable != null) {
            androidRSIMAppStateMonitor.f.removeCallbacks(runnable);
        }
        ae aeVar = new ae(5, androidRSIMAppStateMonitor, this.b);
        androidRSIMAppStateMonitor.g = aeVar;
        androidRSIMAppStateMonitor.f.post(aeVar);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(@NotNull Network network) {
        network.getClass();
        AndroidRSIMAppStateMonitor androidRSIMAppStateMonitor = this.a;
        Runnable runnable = androidRSIMAppStateMonitor.g;
        if (runnable != null) {
            androidRSIMAppStateMonitor.f.removeCallbacks(runnable);
        }
        androidRSIMAppStateMonitor.g = null;
    }
}
