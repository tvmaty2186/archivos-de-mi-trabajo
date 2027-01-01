package io.adjoe.core.net;

import android.app.usage.UsageEvents;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.telephony.TelephonyManager;
import com.cms.ad.sdk.api.Const;
import com.tapjoy.TJDeviceNetworkKt;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b0 {
    public static String a(Context context, ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return "unknown";
        }
        if (networkCapabilities.hasTransport(0)) {
            switch (((TelephonyManager) context.getSystemService("phone")).getNetworkType()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return "2g";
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
                    return "3g";
                case 13:
                case 18:
                case 19:
                    return "4g";
                case 20:
                    return "5g";
                default:
                    return "other";
            }
        }
        if (networkCapabilities.hasTransport(1)) {
            return TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI;
        }
        if (networkCapabilities.hasTransport(3)) {
            return "ethernet";
        }
        if (networkCapabilities.hasTransport(2)) {
            return "bluetooth";
        }
        return networkCapabilities.hasTransport(4) ? "vpn" : "unknown";
    }

    public static String b(Context context) {
        UsageStatsManager usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
        if (usageStatsManager == null) {
            return null;
        }
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<UsageStats> listQueryUsageStats = usageStatsManager.queryUsageStats(4, jCurrentTimeMillis - Const.EXPIRED_SPLASH_TIME, jCurrentTimeMillis);
        if (listQueryUsageStats != null && !listQueryUsageStats.isEmpty()) {
            Collections.sort(listQueryUsageStats, new a0());
            String packageName = listQueryUsageStats.get(0).getPackageName();
            int i2 = 1;
            while (true) {
                long j = i2;
                if (j > 16) {
                    break;
                }
                UsageEvents usageEventsQueryEvents = usageStatsManager.queryEvents(jCurrentTimeMillis - (j * 900000), jCurrentTimeMillis - (((long) (i2 - 1)) * 900000));
                UsageEvents.Event event = null;
                UsageEvents.Event event2 = null;
                while (usageEventsQueryEvents.hasNextEvent()) {
                    UsageEvents.Event event3 = new UsageEvents.Event();
                    usageEventsQueryEvents.getNextEvent(event3);
                    if (event3.getEventType() == 1) {
                        event = event3;
                    }
                    if (event3.getPackageName().equals(packageName)) {
                        event2 = event3;
                    }
                }
                if (event != null) {
                    if (!event.getPackageName().equals(packageName)) {
                        if (event.getTimeStamp() > listQueryUsageStats.get(0).getLastTimeUsed()) {
                            return event.getPackageName();
                        }
                        if (event2 != null && event2.getEventType() != 1) {
                            return event.getPackageName();
                        }
                    }
                    return packageName;
                }
                i2++;
            }
        }
        return null;
    }

    public static String a(Context context) {
        try {
            return b(context);
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn.withError(e);
            logWarn.log();
            u4 u4Var = new u4("usage-collection");
            u4Var.e = "Exception in getActivePackage";
            u4Var.f = e;
            u4Var.a();
            return null;
        }
    }
}
