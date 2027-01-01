package com.aliyun.common.aio_util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.aliyun.aio.keep.CalledByNative;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class NetworkObserver extends BroadcastReceiver {
    private Context a;
    private volatile String b = "";
    private volatile boolean c = false;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class a {
        private static final NetworkObserver a = new NetworkObserver();
    }

    private synchronized void a(Context context) {
        if (!this.c) {
            this.a = context;
            try {
                context.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.c = true;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    private void b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                this.b = "NoActive";
                return;
            }
            String subtypeName = activeNetworkInfo.getSubtypeName();
            if (activeNetworkInfo.getType() == 1) {
                subtypeName = "WIFI";
            } else if (activeNetworkInfo.getType() == 0) {
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        subtypeName = "2G";
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        subtypeName = "3G";
                        break;
                    case 13:
                    case 19:
                        subtypeName = "4G";
                        break;
                    case 18:
                        subtypeName = "IWLAN";
                        break;
                    case 20:
                        subtypeName = "5G";
                        break;
                    default:
                        if ("TD-SCDMA".equalsIgnoreCase(subtypeName) || "WCDMA".equalsIgnoreCase(subtypeName) || "CDMA2000".equalsIgnoreCase(subtypeName)) {
                            subtypeName = "3G";
                        } else {
                            subtypeName = "Mobile:" + subtypeName;
                        }
                        break;
                }
            } else if (activeNetworkInfo.getType() == 7) {
                subtypeName = "BlueTooth";
            } else if (activeNetworkInfo.getType() == 9) {
                subtypeName = "EtherNet";
            } else if (activeNetworkInfo.getType() == 17) {
                subtypeName = "VPN";
            }
            this.b = subtypeName;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @CalledByNative
    public static String getNetworkType(Context context) {
        NetworkObserver networkObserverA = a();
        if (!networkObserverA.c && context != null) {
            networkObserverA.a(context);
            networkObserverA.b(context);
        }
        return networkObserverA.b;
    }

    @CalledByNative
    public static boolean isNetworkAvailable(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        b(this.a);
    }

    private static NetworkObserver a() {
        return a.a;
    }
}
