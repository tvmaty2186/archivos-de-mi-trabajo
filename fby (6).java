package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import com.facebook.react.ReactActivity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.core.fid.Constants;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby {
    private static final AtomicReference<Boolean> ycx = new AtomicReference<>(null);
    private static final AtomicReference<String> zb = new AtomicReference<>(null);

    private static boolean dj() {
        if (ea()) {
            return true;
        }
        String[] strArr = {"sm-f9000", "sm-f9160", "sm-f9260", "sm-f9360", "sm-f9460", "sm-f9560", "sm-f7000", "sm-f7070", "sm-f7110", "sm-f7210", "sm-f7310", "sm-f7410"};
        String[] strArr2 = {"winner", "f2q", "q2q", "q4q", "q5q", "q6q", "bloomq", "bloomxq", "b2q", "b4q", "b5q", "b6q"};
        try {
            String lowerCase = Build.DEVICE.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i2 = 0; i2 < 12; i2++) {
                    if (lowerCase.contains(strArr2[i2])) {
                        return true;
                    }
                }
            }
            String lowerCase2 = Build.MODEL.toLowerCase();
            if (TextUtils.isEmpty(lowerCase2)) {
                return false;
            }
            for (int i3 = 0; i3 < 12; i3++) {
                if (lowerCase2.contains(strArr[i3])) {
                    return true;
                }
            }
            if (zb()) {
                String strYcx = com.bytedance.sdk.openadsdk.dv.lud.ycx("fold_config", "fold_samung", "");
                if (TextUtils.isEmpty(strYcx)) {
                    return false;
                }
                for (String str : strYcx.split(",")) {
                    if (lowerCase2.contains(str)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean ea() {
        try {
            Class<?> cls = Class.forName("com.samsung.android.feature.SemFloatingFeature");
            Object objInvoke = cls.getMethod(Constants.GET_INSTANCE, null).invoke(null, null);
            Method declaredMethod = cls.getDeclaredMethod("getString", String.class);
            return "TRUE".equalsIgnoreCase((String) declaredMethod.invoke(objInvoke, "SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD")) || "TRUE".equalsIgnoreCase((String) declaredMethod.invoke(objInvoke, "SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FLIP"));
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            com.bytedance.sdk.component.utils.htf.sya("PAG_BANNER", "get ss fold device error: " + e.getMessage());
            return false;
        }
    }

    private static boolean fby() {
        try {
            return ((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, "persist.sys.muiltdisplay_type", 0)).intValue() == 2;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.htf.sya("BED", "isXiaomiFold return false " + th.getMessage());
            return false;
        }
    }

    private static boolean jc() {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Object objInvoke = cls.getDeclaredMethod("hasFeature", String.class).invoke(cls.getMethod(Constants.GET_INSTANCE, null).invoke(null, null), "oplus.hardware.type.fold");
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
            return false;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            com.bytedance.sdk.component.utils.htf.sya("BED", "get oppo fold properties error, msg: " + e.getMessage());
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean jw() {
        if (jc()) {
            return true;
        }
        String[] strArr = {"CPH2439", "CPH2437", "CPH2499", "CPH2519", "PEUM00", "PGU110", "PGT110", "PHN110", "PHT110"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i2 = 0; i2 < 9; i2++) {
                    if (lowerCase.contains(strArr[i2].toLowerCase())) {
                        return true;
                    }
                }
                if (zb()) {
                    String strSya = sya();
                    if (TextUtils.isEmpty(strSya)) {
                        return false;
                    }
                    for (String str : strSya.split(",")) {
                        if (lowerCase.contains(str.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean lt() {
        if (ul()) {
            return true;
        }
        String[] strArr = {"V2330", "V2178A", "V2229A", "V2303A", "V2337A", "V2256A", "V2266A"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i2 = 0; i2 < 7; i2++) {
                    if (lowerCase.contains(strArr[i2].toLowerCase())) {
                        return true;
                    }
                }
                if (zb()) {
                    String strSya = sya();
                    if (TextUtils.isEmpty(strSya)) {
                        return false;
                    }
                    for (String str : strSya.split(",")) {
                        if (lowerCase.contains(str.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean lud() {
        if (fby()) {
            return true;
        }
        String[] strArr = {"M2011J18C", "22061218C", "2308CPXD0C", "24072PX77C", "2405CPX3DC", "2405CPX3DG"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i2 = 0; i2 < 6; i2++) {
                    if (lowerCase.contains(strArr[i2])) {
                        return true;
                    }
                }
                if (zb()) {
                    String strSya = sya();
                    if (TextUtils.isEmpty(strSya)) {
                        return false;
                    }
                    for (String str : strSya.split(",")) {
                        if (lowerCase.contains(str)) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String sya(Context context) {
        try {
            return String.valueOf(context.getApplicationInfo().targetSdkVersion);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0089  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ca  */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0057. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean ul(Context context) {
        boolean z;
        boolean zLud;
        boolean zLud2;
        try {
            AtomicReference<Boolean> atomicReference = ycx;
            Boolean bool = atomicReference.get();
            if (bool != null) {
                return bool.booleanValue();
            }
            String lowerCase = Build.BRAND;
            if (!TextUtils.isEmpty(lowerCase)) {
                lowerCase = lowerCase.toLowerCase();
            }
            String lowerCase2 = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(lowerCase2)) {
                lowerCase2 = lowerCase2.toLowerCase();
            }
            if (TextUtils.isEmpty(lowerCase) && TextUtils.isEmpty(lowerCase2)) {
                Boolean bool2 = Boolean.FALSE;
                while (!atomicReference.compareAndSet(null, bool2) && atomicReference.get() == null) {
                }
                return false;
            }
            if (!TextUtils.isEmpty(lowerCase)) {
                switch (lowerCase.hashCode()) {
                    case -759499589:
                        if (!lowerCase.equals("xiaomi")) {
                            z = true;
                            zLud = false;
                        } else {
                            zLud2 = lud();
                            zLud = zLud2;
                            z = false;
                        }
                        break;
                    case 3418016:
                        if (!lowerCase.equals("oppo")) {
                            z = true;
                            zLud = false;
                        } else {
                            zLud2 = jw();
                            zLud = zLud2;
                            z = false;
                        }
                        break;
                    case 3620012:
                        if (!lowerCase.equals("vivo")) {
                            z = true;
                            zLud = false;
                        } else {
                            zLud2 = lt();
                            zLud = zLud2;
                            z = false;
                        }
                        break;
                    case 1864941562:
                        if (!lowerCase.equals("samsung")) {
                            z = true;
                            zLud = false;
                        } else {
                            zLud2 = dj();
                            zLud = zLud2;
                            z = false;
                        }
                        break;
                    default:
                        z = true;
                        zLud = false;
                        break;
                }
            } else {
                z = false;
                zLud = false;
            }
            if (z && !TextUtils.isEmpty(lowerCase2)) {
                switch (lowerCase2.hashCode()) {
                    case -759499589:
                        if (!lowerCase2.equals("xiaomi")) {
                            zLud = false;
                        } else {
                            zLud = lud();
                        }
                        break;
                    case 3418016:
                        if (!lowerCase2.equals("oppo")) {
                            zLud = false;
                        } else {
                            zLud = jw();
                        }
                        break;
                    case 3620012:
                        if (!lowerCase2.equals("vivo")) {
                            zLud = false;
                        } else {
                            zLud = lt();
                        }
                        break;
                    case 1864941562:
                        if (!lowerCase2.equals("samsung")) {
                            zLud = false;
                        } else {
                            zLud = dj();
                        }
                        break;
                    default:
                        zLud = false;
                        break;
                }
            }
            Boolean boolValueOf = Boolean.valueOf(zLud);
            while (!atomicReference.compareAndSet(null, boolValueOf)) {
                if (atomicReference.get() != null) {
                    return zLud;
                }
            }
            return zLud;
        } catch (Throwable unused) {
            AtomicReference<Boolean> atomicReference2 = ycx;
            Boolean bool3 = Boolean.FALSE;
            while (!atomicReference2.compareAndSet(null, bool3) && atomicReference2.get() == null) {
            }
            return false;
        }
    }

    public static void ycx(JSONObject jSONObject, Context context) {
        if (context == null) {
            return;
        }
        try {
            if (zb()) {
                com.bytedance.sdk.openadsdk.core.sya syaVarYcx = com.bytedance.sdk.openadsdk.core.sya.ycx();
                String strZb = syaVarYcx.zb("md", com.bytedance.sdk.openadsdk.core.jc.zb().ul());
                if (!TextUtils.isEmpty(strZb)) {
                    jSONObject.put("md", strZb);
                }
                int iZb = syaVarYcx.zb("bp", zb(context));
                if (iZb != 4) {
                    jSONObject.put("bp", iZb);
                }
                String strZb2 = syaVarYcx.zb("t_ver", sya(context));
                if (!TextUtils.isEmpty(strZb2)) {
                    jSONObject.put("t_ver", strZb2);
                }
                jSONObject.put("is_fold", syaVarYcx.zb("is_fold", ul(context) ? 1 : 0));
                jSONObject.put(CampaignEx.JSON_KEY_AAB, syaVarYcx.zb(CampaignEx.JSON_KEY_AAB, dj(context)));
                String strZb3 = syaVarYcx.zb("abi", ycx());
                if (TextUtils.isEmpty(strZb3)) {
                    return;
                }
                jSONObject.put("abi", strZb3);
            }
        } catch (Throwable unused) {
        }
    }

    public static void zb(JSONObject jSONObject, Context context) {
        try {
            if (zb()) {
                String strZb = com.bytedance.sdk.openadsdk.core.sya.ycx().zb("w_ver", lud(context));
                if (TextUtils.isEmpty(strZb)) {
                    return;
                }
                jSONObject.put("w_ver", strZb);
            }
        } catch (Throwable unused) {
        }
    }

    public static String sya() {
        return com.bytedance.sdk.openadsdk.dv.lud.ycx("fold_config", "fold_default", "");
    }

    public static int zb(Context context) {
        if (fby(context)) {
            return 1;
        }
        if (jw(context)) {
            return 2;
        }
        return jc(context) ? 3 : 4;
    }

    public static boolean zb() {
        return com.bytedance.sdk.openadsdk.dv.lud.ycx("fold_config", "enable", 0) == 1;
    }

    private static boolean fby(Context context) {
        try {
            Class.forName("com.unity3d.player.UnityPlayerActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libunity.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    private static boolean jc(Context context) {
        try {
            int i2 = ReactActivity.z;
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libreactnativejni.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    public static String lud(Context context) {
        String str;
        try {
            AtomicReference<String> atomicReference = zb;
            String str2 = atomicReference.get();
            if (str2 != null) {
                return str2;
            }
            PackageInfo packageInfoLt = lt(context);
            if (packageInfoLt == null) {
                str = "";
            } else {
                str = packageInfoLt.versionName;
            }
            while (!atomicReference.compareAndSet(null, str) && atomicReference.get() == null) {
            }
            return str;
        } catch (Throwable unused) {
            AtomicReference<String> atomicReference2 = zb;
            while (!atomicReference2.compareAndSet(null, "") && atomicReference2.get() == null) {
            }
            return "";
        }
    }

    private static PackageInfo ea(Context context) {
        try {
            String str = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", null).invoke(null, null);
            if (str == null) {
                return null;
            }
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static PackageInfo lt(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                return WebView.getCurrentWebViewPackage();
            }
            PackageInfo packageInfo = (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
            return packageInfo != null ? packageInfo : ea(context);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    private static boolean jw(Context context) {
        try {
            Class.forName("io.flutter.embedding.android.FlutterActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libflutter.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    public static String ycx() {
        try {
            return Build.SUPPORTED_ABIS[0];
        } catch (Exception unused) {
            return "";
        }
    }

    public static void ycx(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (zb()) {
                com.bytedance.sdk.openadsdk.core.sya syaVarYcx = com.bytedance.sdk.openadsdk.core.sya.ycx();
                syaVarYcx.ycx("w_ver", lud(context));
                syaVarYcx.ycx("bp", zb(context));
                syaVarYcx.ycx("is_fold", ul(context) ? 1 : 0);
                syaVarYcx.ycx("abi", ycx());
                syaVarYcx.ycx("t_ver", sya(context));
                syaVarYcx.ycx(CampaignEx.JSON_KEY_AAB, dj(context));
            }
        } catch (Throwable unused) {
        }
    }

    public static int dj(Context context) {
        try {
            Class.forName("com.google.android.play.core.splitinstall.SplitInstallManager");
            return 1;
        } catch (ClassNotFoundException unused) {
            return 0;
        }
    }

    private static boolean ul() {
        try {
            return "foldable".equals(Class.forName("android.util.FtDeviceInfo").getMethod("getDeviceType", null).invoke(null, null));
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.htf.sya("BED", "isVIVOFoldDevice return false " + th.getMessage());
            return false;
        }
    }
}
