package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class hf {
    private static final Object ycx = new Object();
    private static final Map<ycx, Object> zb = new ConcurrentHashMap();
    private static final AtomicInteger sya = new AtomicInteger();
    private static AtomicBoolean dj = new AtomicBoolean(false);
    private static volatile int lud = -1;
    private static volatile long lt = 0;
    private static volatile int ul = 60000;
    private static uh fby = null;
    private static final AtomicBoolean jw = new AtomicBoolean(false);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx(Context context, Intent intent, boolean z, int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb extends BroadcastReceiver {
        private zb() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                hf.zb(context, intent, hf.sya.get() > 0, false);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "b9oDkBerZtWLf8NUgALkBl76OpoRt1vCg0/eS4kD", "VOAfkAC5YNGF", 268);
            }
        }
    }

    private static int sya(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    return type != 1 ? 1 : 4;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 2;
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
                        return 3;
                    case 13:
                    case 18:
                    case 19:
                        uh uhVar = fby;
                        return (uhVar == null || !uhVar.ycx(context, telephonyManager)) ? 5 : 6;
                    case 20:
                        return 6;
                    default:
                        String subtypeName = activeNetworkInfo.getSubtypeName();
                        return (TextUtils.isEmpty(subtypeName) || !(subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000"))) ? 1 : 3;
                }
            }
            return 0;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "b9oDkBerZtWLf8NUgAI=", "XOs5uwaofsiSQeNEnBQ=", 212);
            return 1;
        }
    }

    public static void ycx(ycx ycxVar, Context context) {
        if (ycxVar == null) {
            return;
        }
        if (!dj.get()) {
            try {
                context.registerReceiver(new zb(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                dj.set(true);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "b9oDkBerZtWLf8NUgAI=", "SesqnBCobNWuT8NKgwOrBVTgJIEMrg==", 231);
            }
        }
        Map<ycx, Object> map = zb;
        map.put(ycxVar, ycx);
        sya.set(map.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zb(Context context, Intent intent, int i2, boolean z) {
        Map<ycx, Object> map = zb;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (ycx ycxVar : map.keySet()) {
            if (ycxVar != null) {
                try {
                    ycxVar.ycx(context, intent, !z, i2);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "b9oDkBerZtWLf8NUgAI=", "X+EOlA+wS8aDQQ==", 128);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zb(final Context context, final Intent intent, final boolean z, final boolean z2) {
        if (!z && z2) {
            lud = 0;
        } else if (jw.compareAndSet(false, true)) {
            com.bytedance.sdk.component.fby.ycx.ycx(new Runnable() { // from class: com.bytedance.sdk.component.utils.hf.1
                @Override // java.lang.Runnable
                public void run() {
                    int unused = hf.lud = z2 ? 0 : hf.zb(context);
                    hf.jw.set(false);
                    boolean z3 = hf.lud == 0;
                    boolean z4 = z;
                    if ((z4 || !z3) && z4) {
                        hf.zb(context, intent, hf.lud, z2);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zb(Context context) {
        lud = sya(context);
        lt = SystemClock.elapsedRealtime();
        return lud;
    }

    public static int ycx(Context context, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (lt + j <= jElapsedRealtime) {
            return zb(context);
        }
        if (lud == -1) {
            return zb(context);
        }
        if (jElapsedRealtime - lt >= ul) {
            zb(context, (Intent) null, false, false);
        }
        return lud;
    }

    public static void ycx(ycx ycxVar) {
        if (ycxVar == null) {
            return;
        }
        Map<ycx, Object> map = zb;
        map.remove(ycxVar);
        sya.set(map.size());
    }
}
