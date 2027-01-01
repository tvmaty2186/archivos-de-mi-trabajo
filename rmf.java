package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class rmf {
    private static volatile boolean dj = true;
    private static String sya;
    private static String ycx;
    private static String zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx extends com.bytedance.sdk.component.fby.zb.sya {
        public static AtomicBoolean ycx = new AtomicBoolean(false);
        private static final AtomicLong zb = new AtomicLong(0);

        public ycx(String str, int i2) {
            super(str, i2);
        }

        public static void ycx() {
            if (ycx.get()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            AtomicLong atomicLong = zb;
            if (jCurrentTimeMillis - atomicLong.get() < 600000) {
                return;
            }
            atomicLong.set(jCurrentTimeMillis);
            yzp.sya((Runnable) new ycx("UpdateSimStatusTask", 5));
        }

        @Override // java.lang.Runnable
        public void run() {
            ycx.set(true);
            rmf.lud();
            ycx.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lud() {
        String simOperatorName;
        String simOperator;
        String strSubstring;
        if (com.bytedance.sdk.openadsdk.core.pmi.ycx() == null) {
            return;
        }
        dj = true;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) com.bytedance.sdk.openadsdk.core.pmi.ycx().getSystemService("phone");
            try {
                int simState = telephonyManager.getSimState();
                if (simState == 0 || simState == 1) {
                    dj = false;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aOcgoBe1ZdQ=", "UuAkgQ==", 48);
                com.bytedance.sdk.component.utils.htf.sya("SimUtils", th.getMessage());
            }
            String str = null;
            try {
                simOperatorName = telephonyManager.getSimOperatorName();
            } catch (Throwable th2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aOcgoBe1ZdQ=", "UuAkgQ==", 55);
                simOperatorName = null;
            }
            try {
                simOperator = telephonyManager.getNetworkOperator();
            } catch (Throwable th3) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aOcgoBe1ZdQ=", "UuAkgQ==", 61);
                simOperator = null;
            }
            if (simOperator == null || simOperator.length() < 5) {
                try {
                    simOperator = telephonyManager.getSimOperator();
                } catch (Throwable th4) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aOcgoBe1ZdQ=", "UuAkgQ==", 67);
                }
            }
            if (TextUtils.isEmpty(simOperator) || simOperator.length() <= 4) {
                strSubstring = null;
            } else {
                String strSubstring2 = simOperator.substring(0, 3);
                strSubstring = simOperator.substring(3);
                str = strSubstring2;
            }
            if (!TextUtils.isEmpty(simOperatorName)) {
                ycx = simOperatorName;
            }
            if (!TextUtils.isEmpty(str)) {
                zb = str;
            }
            if (TextUtils.isEmpty(strSubstring)) {
                return;
            }
            sya = strSubstring;
        } catch (Throwable th5) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th5, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aOcgoBe1ZdQ=", "UuAkgQ==", 87);
        }
    }

    public static String sya() {
        ycx.ycx();
        return sya;
    }

    public static String ycx() {
        ycx.ycx();
        return ycx;
    }

    public static String zb() {
        try {
            ycx.ycx();
            if (!dj) {
                com.bytedance.sdk.component.utils.htf.sya("MCC", "getMCC".concat(dj ? "Have SIM card" : "No SIM card, MCC returns null"));
                return null;
            }
            Configuration configuration = com.bytedance.sdk.openadsdk.core.pmi.ycx().getResources().getConfiguration();
            int i2 = configuration.mcc;
            String strValueOf = i2 != 0 ? String.valueOf(i2) : zb;
            com.bytedance.sdk.component.utils.htf.sya("MCC", "config=" + configuration.mcc + ",sMCC=" + zb);
            return strValueOf;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aOcgoBe1ZdQ=", "XOs5uCCf", 110);
            com.bytedance.sdk.component.utils.htf.sya("SimUtils", th.getMessage());
            return null;
        }
    }
}
