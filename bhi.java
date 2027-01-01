package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import defpackage.ij6;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class bhi {
    private static int lt = Integer.MAX_VALUE;
    private static String lud = null;
    public static boolean ycx = false;
    public static boolean zb = false;
    private static final CharSequence sya = "amigo";
    private static final CharSequence dj = "funtouch";
    private static final ConcurrentHashMap<String, String> ul = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements Callable<String> {
        private final String ycx;

        public ycx(String str) {
            this.ycx = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            String str = (String) bhi.ul.get(this.ycx);
            if (str != null) {
                return str;
            }
            System.currentTimeMillis();
            String strSya = bhi.sya(this.ycx);
            System.currentTimeMillis();
            if (strSya != null) {
                bhi.ul.put(this.ycx, strSya);
            }
            return strSya;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static String dj(String str) {
        String str2;
        String str3 = ul.get(str);
        if (str3 != null) {
            return str3;
        }
        try {
            if (TextUtils.isEmpty("")) {
                final com.bytedance.sdk.component.fby.zb.zb zbVar = new com.bytedance.sdk.component.fby.zb.zb(new ycx(str), 5, 2);
                yzp.sya((Runnable) new com.bytedance.sdk.component.fby.zb.sya("_getSystemPropertyTask") { // from class: com.bytedance.sdk.openadsdk.utils.bhi.1
                    @Override // java.lang.Runnable
                    public void run() {
                        zbVar.run();
                    }
                });
                str2 = (String) zbVar.get(1L, TimeUnit.SECONDS);
            } else {
                str2 = "";
            }
        } catch (Throwable unused) {
        }
        return str2 == null ? "" : str2;
    }

    public static boolean dy() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    public static String ea() {
        if (!ok()) {
            return "";
        }
        return "eui_" + dj("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    public static boolean fby() {
        String strDj = dj("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strDj) && strDj.toLowerCase().contains(dj);
    }

    public static String htf() {
        if (!uh()) {
            return "";
        }
        return "coloros_" + dj(oby.jw("ro.build.version.kllkrom")) + "_" + Build.DISPLAY;
    }

    public static String jc() {
        return Build.DISPLAY + "_" + dj("ro.gn.sv.version");
    }

    public static boolean jw() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(sya);
    }

    public static boolean lt() {
        if (!zb) {
            try {
                Class.forName("miui.os.Build");
                ycx = true;
                zb = true;
                return true;
            } catch (Exception unused) {
                zb = true;
            }
        }
        return ycx;
    }

    public static boolean lud() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static boolean ok() {
        return !TextUtils.isEmpty(dj("ro.letv.release.version"));
    }

    public static String pmi() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    public static String ry() {
        if (!lt()) {
            return "";
        }
        return "miui_" + dj("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String sya(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        String line = "";
        Process process = null;
        try {
            try {
                try {
                    Process processExec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
                        try {
                            line = bufferedReader.readLine();
                            processExec.exitValue();
                        } catch (IllegalThreadStateException unused) {
                            process = processExec;
                            try {
                                process.destroy();
                            } catch (Throwable unused2) {
                            }
                            if (bufferedReader != null) {
                            }
                            return line;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                com.bytedance.sdk.component.utils.htf.ycx("ToolUtils", "Unable to read sysprop ".concat(String.valueOf(str)), th);
                                return line;
                            } finally {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e) {
                                        com.bytedance.sdk.component.utils.htf.ycx("ToolUtils", "Exception while closing InputStream", e);
                                    }
                                }
                            }
                        }
                    } catch (IllegalThreadStateException unused3) {
                        bufferedReader = null;
                    }
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th = th3;
                }
            } catch (IllegalThreadStateException unused4) {
                bufferedReader = null;
            }
            bufferedReader.close();
        } catch (IOException e2) {
            com.bytedance.sdk.component.utils.htf.ycx("ToolUtils", "Exception while closing InputStream", e2);
        }
        return line;
    }

    public static String syc() {
        return dj("ro.build.version.emui");
    }

    public static boolean thx() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("huawei")) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2) || !str2.toLowerCase().startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static String tn() {
        if (dy()) {
            return wie();
        }
        if (lt()) {
            return ry();
        }
        if (sya()) {
            return pmi();
        }
        if (uh()) {
            return htf();
        }
        String strXkz = xkz();
        if (!TextUtils.isEmpty(strXkz)) {
            return strXkz;
        }
        if (fby()) {
            return ul();
        }
        if (jw()) {
            return jc();
        }
        if (lud()) {
            return dj();
        }
        String strEa = ea();
        return !TextUtils.isEmpty(strEa) ? strEa : Build.DISPLAY;
    }

    public static boolean uh() {
        if (lt == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String strJw = oby.jw("kllk");
            if (TextUtils.isEmpty(str) || !str.toLowerCase().contains(strJw)) {
                lt = 0;
            } else {
                lt = 1;
            }
        }
        return lt == 1;
    }

    public static String ul() {
        return dj("ro.vivo.os.build.display.id") + "_" + dj("ro.vivo.product.version");
    }

    public static String wie() {
        if (dy()) {
            try {
                return "smartisan_".concat(String.valueOf(dj("ro.smartisan.version")));
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static String xkz() {
        String strSyc = syc();
        if (strSyc == null || !strSyc.toLowerCase().contains("emotionui")) {
            return "";
        }
        StringBuilder sbS = ij6.s(strSyc, "_");
        sbS.append(Build.DISPLAY);
        return sbS.toString();
    }

    public static String ycx() {
        if (!TextUtils.isEmpty(lud)) {
            return lud;
        }
        String strYcx = com.bytedance.sdk.openadsdk.core.jc.ycx("sdk_local_rom_info", 604800000L);
        lud = strYcx;
        if (TextUtils.isEmpty(strYcx)) {
            String strTn = tn();
            lud = strTn;
            com.bytedance.sdk.openadsdk.core.jc.ycx("sdk_local_rom_info", strTn);
        }
        return lud;
    }

    public static boolean zb() {
        try {
            String strYcx = ycx();
            if (TextUtils.isEmpty(strYcx) || !strYcx.startsWith("miui")) {
                return false;
            }
            String str = Build.VERSION.INCREMENTAL;
            return !TextUtils.isEmpty(str) && str.toLowerCase().startsWith("v12");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            str = syc();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || thx();
    }

    public static String dj() {
        return dj("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static boolean sya() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }
}
