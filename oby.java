package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.c0;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.config.AppConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.tiktok.util.UrlConst;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.yz0;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import org.apache.http.HttpHost;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class oby {
    private static final HashSet<String> ea;
    private static final byte[] ok;
    private static final byte[] ry;
    private static String syc;
    private static String xkz;
    public static Integer ycx;
    private static final ExecutorService zb = Executors.newSingleThreadExecutor();
    private static volatile boolean sya = false;
    private static final AtomicInteger dj = new AtomicInteger(0);
    private static volatile String lud = "";
    private static final ReentrantLock lt = new ReentrantLock();
    private static String ul = null;
    private static String fby = null;
    private static String jw = null;
    private static final HashSet<String> jc = new HashSet<>(Arrays.asList("Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"));

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.oby$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class AnonymousClass2 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TextUtils.isEmpty(oby.lud)) {
                    com.bytedance.sdk.component.jw.fby fbyVar = new com.bytedance.sdk.component.jw.fby(com.bytedance.sdk.openadsdk.core.pmi.ycx(), com.bytedance.sdk.component.jw.fby.sya.USER_AGENT);
                    fbyVar.setWebViewClient(new com.bytedance.sdk.component.jw.fby.ycx());
                    String unused = oby.lud = fbyVar.getUserAgentString();
                    com.bytedance.sdk.component.utils.bhi.ycx(fbyVar);
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuTDoU=", "Sfsj", 371);
                com.bytedance.sdk.component.utils.htf.ycx("TTAD.ToolUtils", "", e);
            } catch (NoClassDefFoundError e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuTDoU=", "Sfsj", 373);
                com.bytedance.sdk.component.utils.htf.ycx("TTAD.ToolUtils", "", e2);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class sya {
        private static final int ycx;

        static {
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.ToolUtils", "init hasBindingAdapterPositionMethod start status = 0");
            int i2 = 2;
            try {
                int i3 = c0.b;
                if (c0.class.getDeclaredMethod("getBindingAdapterPosition", null) != null) {
                    i2 = 0;
                }
            } catch (ClassNotFoundException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuTDvtclgiIJ1fqKIc=", "B+0hnA21fZk=", 1725);
                i2 = 1;
            } catch (NoSuchMethodException e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuTDvtclgiIJ1fqKIc=", "B+0hnA21fZk=", 1727);
            }
            ycx = i2;
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.ToolUtils", "init hasBindingAdapterPositionMethod end status = ".concat(String.valueOf(i2)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements Callable<String> {
        private final int ycx;

        public ycx(int i2) {
            this.ycx = i2;
        }

        private synchronized String sya() {
            final String[] strArr;
            strArr = new String[]{"unKnow"};
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.oby.ycx.1
                @Override // java.lang.Runnable
                public void run() {
                    strArr[0] = oby.kgy();
                    String str = strArr[0];
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(2L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuTDvBYmCSzLUnPKpANqF3Gk0E=", "XOs5oga+X86FXeJc", 470);
                com.bytedance.sdk.component.utils.htf.sya("TTAD.ToolUtils", e.getMessage());
            }
            return strArr[0];
        }

        private String zb() {
            String property;
            Throwable th;
            try {
                property = System.getProperty("http.agent");
                if (property != null) {
                    try {
                        if (!"unKnow".equals(property)) {
                            com.bytedance.sdk.openadsdk.core.sya.ycx().ycx("android_system_ua", property);
                            return property;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuTDvBYmCSzLUnPKpANqF3Gk0E=", "XOs5tA24e8iJTuREnwWlJW7v", 451);
                        com.bytedance.sdk.component.utils.htf.sya("getUA", "e:" + th.getMessage());
                        return property;
                    }
                }
                return property;
            } catch (Throwable th3) {
                property = "unKnow";
                th = th3;
            }
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public synchronized String call() throws Exception {
            String strZb;
            try {
                strZb = "unKnow";
                int i2 = this.ycx;
                if (i2 == 1) {
                    strZb = sya();
                } else if (i2 == 2) {
                    strZb = zb();
                }
            } catch (Throwable th) {
                throw th;
            }
            return strZb;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb {
        public final ComponentName ycx;
        public final int zb;

        public zb(ComponentName componentName, int i2) {
            this.ycx = componentName;
            this.zb = i2;
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        ea = hashSet;
        hashSet.addAll(Arrays.asList("America/Eirunepe", "America/Rio_Branco", "America/Boa_Vista", "America/Campo_Grande", "America/Cuiaba", "America/Manaus", "America/Porto_Velho", "America/Araguaina", "America/Bahia", "America/Belem", "America/Fortaleza", "America/Maceio", "America/Recife", "America/Santarem", "America/Sao_Paulo", "America/Noronha"));
        ycx = null;
        ok = new byte[]{108, 111, 97, 100, 105, 110, 103};
        ry = new byte[]{97, 114, 98, 105, 116, 114, 97, 103, 101};
    }

    public static int aeu() {
        return sya.ycx;
    }

    public static String av() {
        String str = xkz;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = new String(ok);
        xkz = str2;
        return str2;
    }

    public static boolean bhi() {
        return dj.get() == 1;
    }

    public static String dj() {
        if (!TextUtils.isEmpty(lud)) {
            return lud;
        }
        com.bytedance.sdk.openadsdk.uh.ycx.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx());
        String strYcx = com.bytedance.sdk.openadsdk.core.jc.ycx("sdk_local_web_ua", 86400000L);
        lud = strYcx;
        if (TextUtils.isEmpty(strYcx)) {
            ReentrantLock reentrantLock = lt;
            try {
                if (reentrantLock.tryLock()) {
                    try {
                        if (TextUtils.isEmpty(lud)) {
                            lud = WebSettings.getDefaultUserAgent(com.bytedance.sdk.openadsdk.core.pmi.ycx());
                        }
                        com.bytedance.sdk.openadsdk.core.jc.ycx("sdk_local_web_ua", lud);
                        reentrantLock.unlock();
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5oga+X86FXeJ8", 385);
                        com.bytedance.sdk.component.utils.htf.ycx("TTAD.ToolUtils", "", e);
                        lt.unlock();
                    } catch (NoClassDefFoundError e2) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5oga+X86FXeJ8", 387);
                        com.bytedance.sdk.component.utils.htf.ycx("TTAD.ToolUtils", "", e2);
                        lt.unlock();
                    }
                }
            } catch (Throwable th) {
                lt.unlock();
                throw th;
            }
        }
        return lud;
    }

    public static String dv() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5oQqxbP2PRNJ+hQW5", 978);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.ToolUtils", e.toString());
            return "";
        }
    }

    public static int dy() {
        return com.bytedance.sdk.openadsdk.core.sya.ycx().zb("is_root", -1);
    }

    public static boolean ea(String str) {
        if (com.bytedance.sdk.openadsdk.core.syc.lud()) {
            return true;
        }
        com.bytedance.sdk.component.utils.htf.sya(yz0.h("You must use method '", str, "' after initialization, please check."), new Object[0]);
        return false;
    }

    public static synchronized String fby() {
        try {
            if (TextUtils.isEmpty(jw) && com.bytedance.sdk.openadsdk.core.pmi.ycx() != null) {
                try {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.pmi.ycx().getPackageManager().getPackageInfo(lt(), 0);
                    fby = String.valueOf(packageInfo.versionCode);
                    jw = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5owaues6PRPlcgRQ=", 531);
                    com.bytedance.sdk.component.utils.htf.ycx("TTAD.ToolUtils", "ToolUtils getVersionName throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return jw;
    }

    public static int hf() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static List<String> htf() {
        ArrayList arrayList = new ArrayList();
        Set<String> setQn = com.bytedance.sdk.openadsdk.core.pmi.dj().qn();
        if (setQn != null && !setQn.isEmpty()) {
            for (String str : setQn) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    private static boolean ifb() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XvY5kBGyaMutT9pSngiBPlrnIZQBsGw=", 740);
            return false;
        }
    }

    public static long jc(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length == 0) {
                return 0L;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(strArrSplit[0]);
            for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                String str2 = strArrSplit[i2];
                if (!fby(str2)) {
                    return 0L;
                }
                if (str2.length() == 1) {
                    sb.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    sb.append(str2);
                } else {
                    sb.append(str2);
                }
                if (sb.length() > 18) {
                    return 0L;
                }
            }
            String string = sb.toString();
            if (TextUtils.isEmpty(string)) {
                return 0L;
            }
            return Long.parseLong(string);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5sxawZfSEQeFYngKpJ1XNIpEG", 1434);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.ToolUtils", e.getMessage());
            return 0L;
        }
    }

    public static void jw(Context context) {
        try {
            AtomicInteger atomicInteger = dj;
            if (atomicInteger.get() != 0) {
                return;
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            boolean zIsEnabled = accessibilityManager.isEnabled();
            boolean zIsTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
            if (!zIsEnabled || !zIsTouchExplorationEnabled) {
                atomicInteger.set(2);
            } else {
                atomicInteger.set(1);
                com.bytedance.sdk.openadsdk.dy.dj.ycx().sya();
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "UuAkgTe9ZcyCS9RWqR+hKlfr", 1506);
            dj.set(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String kgy() {
        try {
            WebView webView = new WebView(com.bytedance.sdk.openadsdk.core.pmi.ycx());
            webView.setWebViewClient(new com.bytedance.sdk.component.jw.fby.ycx());
            String userAgentString = webView.getSettings().getUserAgentString();
            if (userAgentString == null || "unKnow".equals(userAgentString)) {
                return userAgentString;
            }
            com.bytedance.sdk.openadsdk.core.sya.ycx().ycx("webview_ua", userAgentString);
            return userAgentString;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5oga+X86FXeJc", TTAdConstant.IMAGE_CODE);
            com.bytedance.sdk.component.utils.htf.sya("getUA", "e:" + th.getMessage());
            return "unKnow";
        }
    }

    public static synchronized String lt() {
        Context contextYcx;
        try {
            if (TextUtils.isEmpty(ul) && (contextYcx = com.bytedance.sdk.openadsdk.core.pmi.ycx()) != null) {
                try {
                    ul = contextYcx.getPackageName();
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5pQK/YsaHT/lcgRQ=", 493);
                    com.bytedance.sdk.component.utils.htf.ycx("TTAD.ToolUtils", "ToolUtils getPackageName throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return ul;
    }

    public static String lud(String str) {
        if (TextUtils.isEmpty(str)) {
            str = com.bytedance.sdk.openadsdk.core.pmi.dj().nji();
        }
        if (TextUtils.isEmpty(str)) {
            return "https://api16-access-ttp.tiktokpangle.us/service/2/app_log/";
        }
        return !str.startsWith(HttpHost.DEFAULT_SCHEME_NAME) ? UrlConst.HTTPS.concat(str) : str;
    }

    public static long ok() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5oQyoaMupRMNYnh+hJGj6IocCu2z0iVDS", 694);
            return 0L;
        }
    }

    public static int oty() {
        try {
            String id = TimeZone.getDefault().getID();
            if (jc.contains(id)) {
                return 2;
            }
            if (id != null && id.startsWith("Asia/")) {
                return 2;
            }
            if (id == null || !id.startsWith("Europe/")) {
                return (id == null || !id.startsWith("America/") || ea.contains(id)) ? 3 : 5;
            }
            return 4;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5oQqxbP2PRNI=", 1013);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.ToolUtils", th.toString());
            return 0;
        }
    }

    public static String pmi() {
        String strDwi = com.bytedance.sdk.openadsdk.core.pmi.dj().dwi();
        return TextUtils.isEmpty(strDwi) ? tn.ycx() : strDwi;
    }

    public static String rmf() {
        String str = syc;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = new String(ry);
        syc = str2;
        return str2;
    }

    public static long ry() {
        return com.bytedance.sdk.openadsdk.core.sya.ycx().zb("free_internal_storage", 0L).longValue();
    }

    public static String sya(String str) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String line;
        try {
            fileReader = new FileReader(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO);
            try {
                bufferedReader = new BufferedReader(fileReader, 4096);
                do {
                    try {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5uAaxQMmGRf5EnBQ=", 647);
                            com.bytedance.sdk.component.utils.htf.sya("TTAD.ToolUtils", th.getMessage());
                            return null;
                        } finally {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception e) {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5uAaxQMmGRf5EnBQ=", 653);
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception e2) {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5uAaxQMmGRf5EnBQ=", 659);
                                }
                            }
                        }
                    }
                } while (!line.contains(str));
                if (line == null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception e3) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5uAaxQMmGRf5EnBQ=", 653);
                    }
                    try {
                        fileReader.close();
                    } catch (Exception e4) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5uAaxQMmGRf5EnBQ=", 659);
                    }
                    return null;
                }
                String str2 = line.split("\\s+")[1];
                try {
                    bufferedReader.close();
                } catch (Exception e5) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e5, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5uAaxQMmGRf5EnBQ=", 653);
                }
                try {
                    fileReader.close();
                } catch (Exception e6) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e6, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5uAaxQMmGRf5EnBQ=", 659);
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
            bufferedReader = null;
        }
    }

    public static long syc() {
        try {
            if (!ifb()) {
                return 0L;
            }
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5pge/aNWEed5HiQ==", 728);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.ToolUtils", th.getMessage());
            return 0L;
        }
    }

    public static String thx() {
        String strCi = com.bytedance.sdk.openadsdk.core.settings.ea.ci();
        if (!TextUtils.isEmpty(strCi)) {
            return strCi;
        }
        String strOby = com.bytedance.sdk.openadsdk.core.pmi.dj().oby();
        return TextUtils.isEmpty(strOby) ? tn.ycx() : strOby;
    }

    public static String tn() {
        return "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/renderer/package_tx.json";
    }

    public static String tru() {
        int i2 = -hf();
        return i2 >= 0 ? "Etc/GMT+".concat(String.valueOf(i2)) : "Etc/GMT".concat(String.valueOf(i2));
    }

    public static String uh() {
        String strUjb = com.bytedance.sdk.openadsdk.core.pmi.dj().ujb();
        if (!TextUtils.isEmpty(strUjb)) {
            return strUjb;
        }
        String strYcx = tn.ycx();
        return !TextUtils.isEmpty(strYcx) ? yz0.h(UrlConst.HTTPS, strYcx, "/service/2/dual_events/") : strUjb;
    }

    public static synchronized String ul() {
        try {
            if (TextUtils.isEmpty(fby) && com.bytedance.sdk.openadsdk.core.pmi.ycx() != null) {
                try {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.pmi.ycx().getPackageManager().getPackageInfo(lt(), 0);
                    fby = String.valueOf(packageInfo.versionCode);
                    jw = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5owaues6PRPRSiBQ=", 512);
                    com.bytedance.sdk.component.utils.htf.ycx("TTAD.ToolUtils", "ToolUtils getVersionCode throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return fby;
    }

    public static boolean wie() {
        try {
            return new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "Uv0fmgyo", 759);
            return false;
        }
    }

    public static String wwx() {
        return "https://log.byteoversea.com/service/2/app_log_test/";
    }

    private static String xkz(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("aid", "1371").appendQueryParameter(Keys.WebAuth.QUERY_PLATFORM, "android").appendQueryParameter("version_code", ul()).toString();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "Wuoppgq7Z/eBWNZQnw==", 919);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.ToolUtils", e.getMessage());
            return str;
        }
    }

    public static int ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        str.getClass();
        switch (str) {
            case "banner_ad":
                return 2;
            case "rewarded_video":
                return 7;
            case "open_ad":
            case "cache_splash_ad":
                return 4;
            case "fullscreen_interstitial_ad":
                return 5;
            case "interaction":
                return 3;
            default:
                return 1;
        }
    }

    public static String zb() {
        String str = "unKnow";
        com.bytedance.sdk.openadsdk.uh.ycx.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx());
        try {
            String strZb = com.bytedance.sdk.openadsdk.core.sya.ycx().zb("android_system_ua", "unKnow");
            if (strZb != null && !"unKnow".equals(strZb)) {
                return strZb;
            }
            FutureTask futureTask = new FutureTask(new ycx(2));
            zb.execute(futureTask);
            str = (String) futureTask.get(500L, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5tA24e8iJTuREnwWlJW7P", Sdk.SDKError.Reason.GENERATE_JSON_DATA_ERROR_VALUE);
        }
        com.bytedance.sdk.component.utils.htf.sya("getUA", " getAndroidSystemUA userAgent".concat(String.valueOf(str)));
        return str;
    }

    public static String ea() {
        return sya("MemTotal");
    }

    public static String lud() {
        return tru.ycx();
    }

    public static void ok(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        com.bytedance.sdk.component.utils.htf.sya(yz0.h("You should use method '", str, "' on the asynchronous thread,it may cause anr, please check."), new Object[0]);
    }

    public static boolean lud(int i2) {
        return i2 == 5;
    }

    public static boolean lud(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "Uv0MhQiVZ+OFSMJa", 1345);
            return false;
        }
    }

    public static boolean lt(int i2) {
        return i2 == 6;
    }

    public static String lt(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return !str.startsWith(HttpHost.DEFAULT_SCHEME_NAME) ? UrlConst.HTTPS.concat(str) : str;
    }

    public static int lt(Context context) {
        try {
            return context.getApplicationInfo().targetSdkVersion;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5oQKubsKUedNWuhSyO1LhIw==", 1361);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.ToolUtils", th.getMessage());
            return -1;
        }
    }

    public static long xkz() {
        return com.bytedance.sdk.openadsdk.core.sya.ycx().zb("total_sdcard_storage", 0L).longValue();
    }

    public static String jw(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", AppConstants.BRAND_NAME_OPPO);
        }
        return str.contains("kllk") ? str.replace("kllk", "oppo") : "";
    }

    public static String jw() {
        try {
            ActivityManager activityManager = (ActivityManager) com.bytedance.sdk.openadsdk.core.pmi.ycx().getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            long j = memoryInfo.totalMem;
            if (j > 0) {
                return String.valueOf(j / 1024);
            }
            return null;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5oQyoaMutT9pSngiCMXrtOZwVtX3erUvZXIsUsg==", EventTypeExtended.EVENT_TYPE_EXTENDED_MUTE_VALUE);
            return null;
        }
    }

    public static boolean fby(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("^[+-]?([0-9]|([1-9][0-9]*))(\\.[0-9]+)?").matcher(str).matches();
    }

    public static int ul(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 4) {
            return 1;
        }
        if (i2 == 5) {
            return 4;
        }
        if (i2 != 6) {
            return i2;
        }
        return 5;
    }

    public static boolean ul(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "Uv0Omg2oaM6Oad9UghSzLQ==", 1182);
            return false;
        }
    }

    public static int fby(Context context) {
        return ul(com.bytedance.sdk.component.utils.hf.ycx(context, 0L));
    }

    public static boolean fby(int i2) {
        if (i2 <= 0) {
            return false;
        }
        return i2 >= 100 || new Random(System.currentTimeMillis()).nextInt(100) + 1 <= i2;
    }

    public static long ul(Context context) {
        int i2;
        try {
            i2 = context.getApplicationInfo().minSdkVersion;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5uAqyWsOLfNJPnxivJg==", 1379);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.ToolUtils", th.getMessage());
            i2 = -1;
        }
        return i2;
    }

    public static String zb(int i2) {
        if (i2 == 1) {
            return "embeded_ad_landingpage";
        }
        if (i2 == 2) {
            return "banner_ad_landingpage";
        }
        if (i2 == 3) {
            return "interaction_landingpage";
        }
        if (i2 == 4) {
            return "splash_ad_landingpage";
        }
        if (i2 == 5) {
            return "fullscreen_interstitial_ad";
        }
        if (i2 != 7) {
            return "unknow";
        }
        return "rewarded_video_landingpage";
    }

    public static int zb(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (tnVar == null) {
            return -1;
        }
        int iAn = tnVar.an();
        int i2 = 1;
        if (iAn == 1) {
            return 2;
        }
        if (iAn == 3) {
            return 4;
        }
        if (iAn != 5) {
            i2 = 7;
            if (iAn != 7) {
                return iAn != 8 ? -1 : 5;
            }
        }
        return i2;
    }

    public static boolean zb(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str)));
                if (!(context instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                com.bytedance.sdk.component.utils.zb.ycx(context, intent, null);
                return true;
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "SPoshxeMYciOT+RenhSlJg==", 160);
            }
        }
        return false;
    }

    public static Intent ycx(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static long zb(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "SO8rkDCoe86OTeNSoB6uLw==", 591);
            return 0L;
        }
    }

    public static long zb(Context context) {
        return com.bytedance.sdk.openadsdk.core.sya.ycx().zb("total_internal_storage", 0L).longValue();
    }

    @NonNull
    public static zb ycx(Context context, Intent intent) {
        return new zb(null, 0);
    }

    public static boolean ycx() {
        return (com.bytedance.sdk.openadsdk.core.dy.ycx() == null || com.bytedance.sdk.openadsdk.core.dy.ycx().dj()) ? false : true;
    }

    public static String ycx(int i2) {
        if (i2 == 1) {
            return "embeded_ad";
        }
        if (i2 == 2) {
            return "banner_ad";
        }
        if (i2 == 3) {
            return "interaction";
        }
        if (i2 == 4) {
            return "open_ad";
        }
        if (i2 == 5) {
            return "fullscreen_interstitial_ad";
        }
        if (i2 != 7) {
            return null;
        }
        return "rewarded_video";
    }

    public static String jc() {
        return com.bytedance.sdk.openadsdk.core.sya.ycx().zb("total_memory", MBridgeConstans.ENDCARD_URL_TYPE_PL);
    }

    public static int jc(Context context) {
        List<ResolveInfo> listQueryIntentActivities;
        Integer num = ycx;
        if (num != null) {
            return num.intValue();
        }
        if (context == null || (listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("https://www.example.com")), 0)) == null) {
            return 0;
        }
        int size = listQueryIntentActivities.size();
        ycx = Integer.valueOf(size);
        return size;
    }

    public static String ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (tnVar == null) {
            return null;
        }
        try {
            return sya(tnVar.an());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5oQK7S96tS8NYnhihJHbrOZQ=", Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE);
            return null;
        }
    }

    public static void ycx(@NonNull com.bytedance.sdk.openadsdk.core.model.tn tnVar, @NonNull View view) {
    }

    public static boolean dj(Context context) {
        return false;
    }

    public static String ycx(Context context) {
        String strZb = com.bytedance.sdk.openadsdk.core.sya.ycx().zb("total_memory", (String) null);
        if (strZb != null && zb(strZb) > 0) {
            return strZb;
        }
        String strSya = sya("MemTotal");
        if (zb(strSya) <= 0) {
            strSya = jw();
        }
        com.bytedance.sdk.openadsdk.core.sya.ycx().ycx("total_memory", strSya);
        return strSya;
    }

    public static boolean dj(int i2) {
        return i2 == 4;
    }

    public static String dj(String str) {
        return ycx(str, false, false);
    }

    public static boolean dj(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        return tnVar != null && tnVar.liq() == 3 && tnVar.yw() && (tnVar.ff() == 4 || tnVar.ff() == 5);
    }

    public static String ycx(@NonNull String str, boolean z, boolean z2) {
        String strPmi;
        if (str != null && !str.startsWith("/")) {
            str = "/".concat(str);
        }
        if (z2) {
            strPmi = thx();
        } else {
            strPmi = pmi();
        }
        if (TextUtils.isEmpty(strPmi)) {
            strPmi = "api16-access-ttp.tiktokpangle.us";
        }
        String strH = yz0.h(UrlConst.HTTPS, strPmi, str);
        if (!TextUtils.isEmpty(str) && (str.equals("/api/ad/union/sdk/compliance_status/") || str.equals("/api/ad/union/sdk/register_status/"))) {
            return strH;
        }
        if (ifb.ycx() && !z) {
            strH = ifb.ycx(strH);
        }
        return z ? xkz(strH) : strH;
    }

    public static List<String> ycx(@NonNull String str, boolean z) {
        if (!TextUtils.isEmpty(str) && !str.startsWith("/")) {
            str = "/".concat(str);
        }
        ArrayList arrayList = new ArrayList();
        Set<String> setVbt = com.bytedance.sdk.openadsdk.core.pmi.dj().vbt();
        if (setVbt != null && !setVbt.isEmpty()) {
            for (String str2 : setVbt) {
                if (!TextUtils.isEmpty(str2)) {
                    String strH = yz0.h(UrlConst.HTTPS, str2, str);
                    if (ifb.ycx() && !z) {
                        strH = ifb.ycx(strH);
                    }
                    if (z) {
                        strH = xkz(strH);
                    }
                    arrayList.add(strH);
                }
            }
        }
        return arrayList;
    }

    public static void sya() {
        com.bytedance.sdk.openadsdk.dy.dj.ycx("recycle_version_not_valid", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.utils.oby.1
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("method_exist", oby.aeu());
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("recycle_version_not_valid").zb(jSONObject.toString());
            }
        });
    }

    public static String sya(int i2) {
        if (i2 == 1) {
            return "banner_ad";
        }
        if (i2 == 2) {
            return "interaction";
        }
        if (i2 == 3 || i2 == 4) {
            return "open_ad";
        }
        if (i2 == 7) {
            return "rewarded_video";
        }
        if (i2 != 8) {
            return "embeded_ad";
        }
        return "fullscreen_interstitial_ad";
    }

    public static JSONObject ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, long j, com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
        if (tnVar == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, tnVar.m336if());
            jSONObject.put("buffers_time", j);
            com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarCi = tnVar.ci();
            if (zbVarCi != null) {
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, zbVarCi.lud());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, zbVarCi.jw());
            }
            ycx(jSONObject, ycxVar);
            return jSONObject;
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5owq4bMihScNUgx8=", 1151);
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.ToolUtils", "getVideoAction json error", e);
            return jSONObject;
        }
    }

    public static String sya(@NonNull Context context) {
        try {
            return context.getResources().getConfiguration().getLocales().get(0).getLanguage();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5thaue8KOXvtcgha1KVzr", 1062);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.ToolUtils", e.toString());
            return "";
        }
    }

    private static void ycx(JSONObject jSONObject, com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
        if (jSONObject.has(CampaignEx.JSON_KEY_VIDEO_RESOLUTION) || ycxVar == null) {
            return;
        }
        try {
            jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(ycxVar.dj()), Integer.valueOf(ycxVar.lud())));
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "WOYolgiKYMOFReVYnx6sPU/nIps=", 1167);
        }
    }

    public static boolean sya(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (tnVar == null) {
            return true;
        }
        int iZb = com.bytedance.sdk.openadsdk.core.pmi.dj().zb(tnVar.ksy());
        int iSya = com.bytedance.sdk.component.utils.pmi.sya(com.bytedance.sdk.openadsdk.core.pmi.ycx());
        if (iZb == 1) {
            return dj(iSya);
        }
        if (iZb == 2) {
            return lud(iSya) || dj(iSya) || lt(iSya);
        }
        if (iZb != 3) {
            return iZb != 5 || dj(iSya) || lt(iSya);
        }
        return false;
    }

    public static void ycx(String str, String str2, Context context) {
        int i2;
        if (TextUtils.isEmpty(str2) || !lud(context)) {
            return;
        }
        int length = str2.length();
        int i3 = 1;
        if (length % 3572 == 0) {
            i2 = length / 3572;
        } else {
            i2 = (length / 3572) + 1;
        }
        int i4 = 3572;
        int i5 = 0;
        while (i3 <= i2) {
            if (i4 < length) {
                str2.substring(i5, i4);
                i3++;
                i5 = i4;
                i4 += 3572;
            } else {
                str2.substring(i5);
                return;
            }
        }
    }

    public static void ycx(StringBuilder sb, String str, String str2) {
        int iIndexOf;
        if (sb == null || TextUtils.isEmpty(str) || (iIndexOf = sb.indexOf(str)) <= 0) {
            return;
        }
        sb.replace(iIndexOf, str.length() + iIndexOf, str2);
    }

    public static com.bytedance.sdk.openadsdk.common.lud ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, com.bytedance.sdk.component.jw.fby fbyVar, Context context, String str) {
        int iFf = tnVar.ff();
        if (!tnVar.yw()) {
            return null;
        }
        if (iFf != 1 && iFf != 3) {
            return null;
        }
        fbyVar.ycx(true, (View) new com.bytedance.sdk.openadsdk.common.dj(context));
        return new com.bytedance.sdk.openadsdk.common.lud(tnVar, fbyVar, str, false);
    }

    public static void ycx(JSONObject jSONObject) {
        int iIntValue;
        try {
            Pair<String, Long> pairDj = com.bytedance.sdk.openadsdk.core.jc.dj("oem_store");
            int i2 = -1;
            if (pairDj != null && ((iIntValue = Integer.valueOf((String) pairDj.first).intValue()) != -2 || System.currentTimeMillis() - ((Long) pairDj.second).longValue() < com.bytedance.sdk.openadsdk.dv.lud.ycx("oem_store_state_time", 259200000))) {
                i2 = iIntValue;
            }
            jSONObject.put("oem_store", i2);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "S/s5ugaxWtOPWNI=", 1579);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.ToolUtils", th.getMessage());
        }
    }

    public static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, com.bytedance.sdk.component.jw.fby fbyVar) {
        ycx(tnVar, fbyVar, false);
    }

    public static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, com.bytedance.sdk.component.jw.fby fbyVar, boolean z) {
        com.bytedance.sdk.component.jw.fby fbyVar2;
        com.bytedance.sdk.openadsdk.core.model.fby fbyVarHf;
        List<Integer> list;
        if (tnVar == null || fbyVar == null) {
            return;
        }
        int iFf = tnVar.ff();
        if (!tnVar.yw() || (!(iFf == 2 || iFf == 3 || iFf == 5) || (fbyVarHf = tnVar.hf()) == null)) {
            fbyVar2 = fbyVar;
        } else {
            List<Integer> listLt = fbyVarHf.lt();
            ArrayList arrayList = new ArrayList();
            if (z) {
                for (int i2 = 0; i2 < listLt.size(); i2++) {
                    arrayList.add(Integer.valueOf(listLt.get(i2).intValue() - 1));
                }
                list = arrayList;
            } else {
                list = listLt;
            }
            fbyVar2 = fbyVar;
            fbyVar2.ycx(true, fbyVarHf.dj(), fbyVarHf.lud(), list, fbyVarHf.ul(), fbyVarHf.sya());
        }
        int iWw = tnVar.ww();
        long jFiz = tnVar.fiz();
        if ((iWw == 1 || iWw == 2) && jFiz > 0) {
            fbyVar2.ycx(iWw, jFiz);
        }
    }

    public static int ycx(WebView webView) {
        if (webView == null) {
            return -1;
        }
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
            int size = webBackForwardListCopyBackForwardList.getSize();
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < size; i2++) {
                WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(i2);
                if (itemAtIndex != null) {
                    String url = itemAtIndex.getUrl();
                    if (!arrayList.contains(url)) {
                        arrayList.add(url);
                    }
                }
            }
            return arrayList.indexOf(webView.getUrl()) + 1;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "XOs5thaue8KOXuJPgDiuLF72", 1672);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.ToolUtils", th.toString());
            return -1;
        }
    }

    public static JSONObject ycx(AdSlot adSlot) {
        JSONObject jSONObject = new JSONObject();
        if (adSlot != null) {
            try {
                jSONObject.put("is_sb", !TextUtils.isEmpty(adSlot.getBidAdm()));
                return jSONObject;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+EimTaoYMuT", "Uv0ekBGqbNWiQ9NZhR+n", 1687);
            }
        }
        return jSONObject;
    }
}
