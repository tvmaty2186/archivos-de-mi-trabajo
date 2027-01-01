package com.cicada.player.utils.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.ParcelFileDescriptor;
import com.aliyun.utils.DeviceInfoUtils;
import com.cicada.player.utils.Logger;
import com.cicada.player.utils.NativeUsed;
import com.google.android.gms.ads.RequestConfiguration;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class NICStatusManager {
    private static final Object LOCK = new Object();
    private static final int NETWORK_CELLULAR = 1;
    private static final int NETWORK_WIFI = 2;
    private static final int NO_NETWORK = 0;
    private static final String TAG = "NetworkStatus";
    private static volatile Network cellularNetwork = null;
    private static ConnectivityManager connectivityManager = null;
    private static volatile boolean isListenerRegistered = false;
    private static Context sAppContext;
    private static volatile Network wifiNetwork;

    private static boolean bindSocketToNetwork(int i2, Network network) {
        String str;
        if (network == null) {
            str = "Network is null";
        } else {
            try {
                ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(i2);
                network.bindSocket(parcelFileDescriptorFromFd.getFileDescriptor());
                parcelFileDescriptorFromFd.close();
                Logger.i(TAG, "Socket " + i2 + " bound to network");
                return true;
            } catch (Exception e) {
                str = "bindSocket failed " + e;
            }
        }
        Logger.e(TAG, str);
        return false;
    }

    @NativeUsed
    public static boolean bindSocketToNetworkType(int i2, int i3) {
        Network network;
        if (i3 == 1) {
            Logger.i(TAG, "cellular is not null");
            Logger.i(TAG, cellularNetwork == null ? "cellular is null" : "cellular is not null");
            network = cellularNetwork;
        } else {
            if (i3 != 2) {
                return false;
            }
            Logger.i(TAG, wifiNetwork != null ? "wifi is not null" : "wifi is null");
            network = wifiNetwork;
        }
        return bindSocketToNetwork(i2, network);
    }

    @NativeUsed
    public static int getActiveNetworkType() {
        String networkType = DeviceInfoUtils.getNetworkType();
        if ("WIFI".equals(networkType)) {
            return 2;
        }
        return (networkType.contains(RequestConfiguration.MAX_AD_CONTENT_RATING_G) || networkType.contains("Mobile:")) ? 1 : 0;
    }

    @NativeUsed
    public static int getAvailableNetworkType() {
        int i2 = cellularNetwork != null ? 1 : 0;
        return wifiNetwork != null ? i2 | 2 : i2;
    }

    private static void registerCellularNetworkListener(Context context) {
        try {
            if (connectivityManager == null) {
                connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            }
            connectivityManager.requestNetwork(new NetworkRequest.Builder().addTransportType(0).addCapability(12).build(), new ConnectivityManager.NetworkCallback() { // from class: com.cicada.player.utils.network.NICStatusManager.1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    super.onAvailable(network);
                    Network unused = NICStatusManager.cellularNetwork = network;
                    Logger.i(NICStatusManager.TAG, "cellular is available");
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    super.onLost(network);
                    Network unused = NICStatusManager.cellularNetwork = null;
                }
            });
        } catch (Exception e) {
            Logger.e(TAG, "registerWifiNetworkListener failed " + e);
        }
    }

    public static void registerNICListener(Context context) {
        if (context != null) {
            context = context.getApplicationContext();
        }
        sAppContext = context;
        if (isListenerRegistered) {
            return;
        }
        synchronized (LOCK) {
            try {
                if (!isListenerRegistered) {
                    registerCellularNetworkListener(sAppContext);
                    registerWifiNetworkListener(sAppContext);
                    isListenerRegistered = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void registerWifiNetworkListener(Context context) {
        try {
            if (connectivityManager == null) {
                connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            }
            connectivityManager.requestNetwork(new NetworkRequest.Builder().addTransportType(1).addCapability(12).build(), new ConnectivityManager.NetworkCallback() { // from class: com.cicada.player.utils.network.NICStatusManager.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    super.onAvailable(network);
                    Network unused = NICStatusManager.wifiNetwork = network;
                    Logger.i(NICStatusManager.TAG, "wifi is available");
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    super.onLost(network);
                    Network unused = NICStatusManager.wifiNetwork = null;
                }
            });
        } catch (Exception e) {
            Logger.e(TAG, "registerWifiNetworkListener failed " + e);
        }
    }
}
