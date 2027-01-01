package io.adjoe.sdk.internal;

import android.app.AppOpsManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.d5c;
import defpackage.eya;
import defpackage.ib;
import defpackage.q4c;
import defpackage.qub;
import io.adjoe.core.net.Cif;
import io.adjoe.core.net.a2;
import io.adjoe.core.net.b0;
import io.adjoe.core.net.c0;
import io.adjoe.core.net.c1;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.d1;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.fe;
import io.adjoe.core.net.g7;
import io.adjoe.core.net.g9;
import io.adjoe.core.net.gd;
import io.adjoe.core.net.gg;
import io.adjoe.core.net.hg;
import io.adjoe.core.net.ig;
import io.adjoe.core.net.jg;
import io.adjoe.core.net.o6;
import io.adjoe.core.net.q1;
import io.adjoe.core.net.q8;
import io.adjoe.core.net.t4;
import io.adjoe.core.net.td;
import io.adjoe.core.net.u4;
import io.adjoe.core.net.v;
import io.adjoe.core.net.z3;
import io.adjoe.internal.InitType;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.protection.AdjoeProtectionLibrary;
import io.adjoe.protection.AdjoeProtectionNativeException;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.OffsetDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.ZonedDateTime;
import j$.time.format.DateTimeFormatter;
import j$.util.DateRetargetClass;
import j$.util.DesugarDate;
import j$.util.DesugarTimeZone;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o {
    public static final LogTag a = f7.c;

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 8051. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static java.lang.String a(long r20) {
        /*
            Method dump skipped, instruction units count: 805
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.o.a(long):java.lang.String");
    }

    public static void b(Context context, String str) {
        Context context2;
        if (str.isEmpty()) {
            return;
        }
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                context.startActivity(launchIntentForPackage);
                return;
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).debug("Starting App Using Launch Intent Failed"), new LogTag[]{a}, e);
        }
        if (!r(context) || Build.VERSION.SDK_INT < 33) {
            context2 = context;
        } else {
            try {
                context2 = context;
                try {
                    context.getPackageManager().getLaunchIntentSenderForPackage(str).sendIntent(context2, 0, null, null, null);
                    return;
                } catch (IntentSender.SendIntentException e2) {
                    e = e2;
                    IntentSender.SendIntentException sendIntentException = e;
                    JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Starting App Using IntentSender Failed");
                    logDebug.withTag(a);
                    logDebug.withError(sendIntentException);
                    logDebug.log();
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=".concat(str)));
                    intent.addFlags(872415232);
                    intent.setPackage("com.android.vending");
                    context2.startActivity(intent);
                }
            } catch (IntentSender.SendIntentException e3) {
                e = e3;
                context2 = context;
            }
        }
        try {
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=".concat(str)));
            intent2.addFlags(872415232);
            intent2.setPackage("com.android.vending");
            context2.startActivity(intent2);
        } catch (Exception e4) {
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("launchApp: App Market Launch Failed with Exception");
            logError.withTag(a);
            logError.withError(e4);
            logError.log();
            throw new PlaytimeException("launchApp: App Market Launch Failed with Exception", e4);
        }
    }

    public static boolean c() {
        try {
            String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
            for (int i2 = 0; i2 < 9; i2++) {
                if (new File(strArr[i2]).exists()) {
                    return true;
                }
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error checking device root status"), new LogTag[]{a}, e);
        }
        return false;
    }

    public static boolean d(String str) {
        if (str == null) {
            return false;
        }
        try {
            return str.length() >= 24 && str.trim().matches("^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d{3}(Z|[+-]\\d{2}(:?\\d{2})?)$");
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Date time format isn't valid."), new LogTag[]{a}, e);
        }
    }

    public static String e(Context context) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            double d = displayMetrics.widthPixels / displayMetrics.xdpi;
            double d2 = displayMetrics.heightPixels / displayMetrics.ydpi;
            return Math.sqrt((d2 * d2) + (d * d)) >= 6.7d ? "tablet" : "phone";
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error getting device type"), new LogTag[]{a}, e);
            return "error";
        }
    }

    public static String f(String str) {
        String strSubstring;
        String str2;
        if (str.isEmpty()) {
            return null;
        }
        try {
            String strReplaceAll = str.replaceAll("^\\.*", "").replaceAll("\\s+", "");
            if (strReplaceAll.isEmpty()) {
                return null;
            }
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i2 < strReplaceAll.length() && (strReplaceAll.charAt(i2) == '+' || strReplaceAll.charAt(i2) == '-')) {
                if (strReplaceAll.charAt(i2) == '+') {
                    i3++;
                } else {
                    i4++;
                }
                i2++;
            }
            if (i3 > 0 && i4 > 0) {
                return null;
            }
            String str3 = i4 > 0 ? "-" : Marker.ANY_NON_NULL_MARKER;
            String strReplaceAll2 = strReplaceAll.substring(i2).replaceAll("[^\\d:]", "");
            if (strReplaceAll2.length() < 2) {
                return null;
            }
            String strSubstring2 = "00";
            if (strReplaceAll2.contains(":")) {
                String[] strArrSplit = strReplaceAll2.split(":");
                str2 = strArrSplit[0];
                if (strArrSplit.length > 1) {
                    strSubstring2 = strArrSplit[1];
                }
            } else {
                if (strReplaceAll2.length() >= 4) {
                    strSubstring = strReplaceAll2.substring(0, 2);
                    strSubstring2 = strReplaceAll2.substring(2);
                } else {
                    if (strReplaceAll2.length() == 3) {
                        strSubstring = strReplaceAll2.substring(0, 1);
                        strSubstring2 = strReplaceAll2.substring(1);
                    }
                    str2 = strReplaceAll2;
                }
                strReplaceAll2 = strSubstring;
                str2 = strReplaceAll2;
            }
            return str3 + a(str2, 2) + ":" + a(strSubstring2, 2);
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Error normalizing timezone part");
            logWarn.withData("tzPart", str);
            qub.r(logWarn, new LogTag[]{a}, e);
            return null;
        }
    }

    public static Date g(String str) {
        if (Cif.a(str) || "null".equals(str)) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.indexOf(84) < 0 && strTrim.indexOf(32) >= 0) {
            strTrim = strTrim.replace(' ', 'T');
        }
        if (Build.VERSION.SDK_INT < 26) {
            return a(strTrim);
        }
        try {
            return DesugarDate.from(ZonedDateTime.parse(strTrim).toInstant());
        } catch (Exception e) {
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("ZonedDateTime parse failed");
            logError.withData("date", strTrim);
            qub.r(logError, new LogTag[]{a}, e);
            try {
                return DesugarDate.from(OffsetDateTime.parse(strTrim).toInstant());
            } catch (Exception e2) {
                JoeLogger.Log logError2 = ((JoeLogger) e7.a.getValue()).error("OffsetDateTime parse failed");
                logError2.withData("date", strTrim);
                qub.r(logError2, new LogTag[]{a}, e2);
                try {
                    return DesugarDate.from(Instant.parse(strTrim));
                } catch (Exception e3) {
                    JoeLogger.Log logError3 = ((JoeLogger) e7.a.getValue()).error("Instant parse failed");
                    logError3.withData("date", strTrim);
                    qub.r(logError3, new LogTag[]{a}, e3);
                    try {
                        return DesugarDate.from(LocalDateTime.parse(strTrim, DateTimeFormatter.ISO_LOCAL_DATE_TIME).toInstant(ZoneOffset.UTC));
                    } catch (Exception e4) {
                        JoeLogger.Log logError4 = ((JoeLogger) e7.a.getValue()).error("LocalDateTime (UTC) parse failed");
                        logError4.withData("date", strTrim);
                        logError4.withTag(a);
                        logError4.withError(e4);
                        logError4.log();
                        return a(strTrim);
                    }
                }
            }
        }
    }

    public static String h(Context context) {
        String networkCountryIso;
        if (context == null) {
            return "unknown";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return (telephonyManager == null || (networkCountryIso = telephonyManager.getNetworkCountryIso()) == null || networkCountryIso.isEmpty()) ? "unknown" : networkCountryIso;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error getting network country code"), new LogTag[]{a}, e);
        }
    }

    public static String i(Context context) {
        String networkOperator;
        if (context == null) {
            return "unknown";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return (telephonyManager == null || (networkOperator = telephonyManager.getNetworkOperator()) == null || networkOperator.isEmpty()) ? "unknown" : networkOperator;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error getting network operator"), new LogTag[]{a}, e);
        }
    }

    public static String j(Context context) {
        int phoneType;
        if (context == null) {
            return "unknown";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null || (phoneType = telephonyManager.getPhoneType()) == 0) {
                return "unknown";
            }
            if (phoneType == 1) {
                return "GSM";
            }
            if (phoneType != 2) {
                return phoneType != 3 ? String.valueOf(phoneType) : "SIP";
            }
            return "CDMA";
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error getting phone type"), new LogTag[]{a}, e);
            return "unknown";
        }
    }

    public static long k(Context context) {
        try {
            return Build.VERSION.SDK_INT >= 28 ? context.getPackageManager().getPackageInfo(context.getPackageName(), 0).getLongVersionCode() : context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1L;
        }
    }

    public static String l(Context context) {
        String simCountryIso;
        if (context == null) {
            return "unknown";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return (telephonyManager == null || (simCountryIso = telephonyManager.getSimCountryIso()) == null || simCountryIso.isEmpty()) ? "unknown" : simCountryIso;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error getting SIM country code"), new LogTag[]{a}, e);
        }
    }

    public static Point m(Context context) {
        Point point = new Point();
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            point.x = displayMetrics.widthPixels;
            point.y = displayMetrics.heightPixels;
            windowManager.getDefaultDisplay().getRealSize(point);
            return point;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error getting screen size"), new LogTag[]{a}, e);
            return point;
        }
    }

    public static String n(Context context) {
        String simOperator;
        if (context == null) {
            return "unknown";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return (telephonyManager == null || (simOperator = telephonyManager.getSimOperator()) == null || simOperator.isEmpty()) ? "unknown" : simOperator;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error getting SIM operator"), new LogTag[]{a}, e);
        }
    }

    public static int o(Context context) {
        try {
            return context.getApplicationContext().getApplicationInfo().targetSdkVersion;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Exception while retrieving TargetSDKVersion"), new LogTag[]{a}, e);
            return 0;
        }
    }

    public static boolean p(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("hasNetworkConnection: false due to null connectivityManager");
            logDebug.withTag(a);
            logDebug.log();
            return false;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork != null) {
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(activeNetwork);
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            return networkInfo != null && networkCapabilities != null && networkInfo.isConnected() && (networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(2) || networkCapabilities.hasTransport(3) || networkCapabilities.hasTransport(4));
        }
        JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("hasNetworkConnection: false due to null Network");
        logDebug2.withTag(a);
        logDebug2.log();
        return false;
    }

    public static boolean q(Context context) {
        String string = "basic";
        if (context == null) {
            return false;
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                string = bundle.getString("adjoe_integration_type", "basic");
            }
        } catch (Exception e) {
            u4 u4Var = new u4("custom-integration");
            u4Var.e = "unable to read manifest meta data";
            o6 o6Var = o6.FATAL;
            o6Var.getClass();
            u4Var.d = o6Var;
            u4Var.f = e;
            u4Var.a();
        }
        return "custom".equalsIgnoreCase(string);
    }

    public static boolean r(Context context) {
        if (Build.VERSION.SDK_INT <= 29) {
            return false;
        }
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion > 29;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean s(Context context) {
        try {
            if (((KeyguardManager) context.getSystemService("keyguard")).isKeyguardLocked()) {
                return false;
            }
            return ((PowerManager) context.getSystemService("power")).isInteractive();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Exception while retrieving screen-on status"), new LogTag[]{a}, e);
            return true;
        }
    }

    public static boolean t(Context context) {
        int i2 = Build.VERSION.SDK_INT;
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            if (i2 >= 29) {
                return appOpsManager.unsafeCheckOpNoThrow("android:get_usage_stats", applicationInfo.uid, applicationInfo.packageName) == 0;
            }
            return appOpsManager.checkOpNoThrow("android:get_usage_stats", applicationInfo.uid, applicationInfo.packageName) == 0;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error checking usage tracking permission"), new LogTag[]{a}, e);
            return false;
        }
    }

    public static Unit u(Context context) {
        try {
            w(context);
            ConcurrentLinkedQueue concurrentLinkedQueue = v.b;
            concurrentLinkedQueue.add(context);
            if (concurrentLinkedQueue.size() <= 1) {
                v.b(context);
            }
            boolean zBooleanValue = ((Boolean) ((cf) z3.Z.getValue()).a("i", Boolean.class, Boolean.FALSE)).booleanValue();
            if (zBooleanValue && t(context)) {
                z3.b().d(context);
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Collect usage on init");
                logDebug.withTag(a);
                logDebug.log();
                new a2().c(context);
            }
            if (!zBooleanValue) {
                return null;
            }
            z3.b().b(context);
            return null;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error collecting usage"), new LogTag[]{a}, e);
            return null;
        }
    }

    public static void v(Context context) throws Exception {
        cf cfVar = (cf) z3.Z.getValue();
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context.getApplicationContext());
            String id = advertisingIdInfo.getId();
            boolean zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
            cfVar.a("ilate", Boolean.valueOf(zIsLimitAdTrackingEnabled));
            String str = (String) cfVar.a("c", String.class, null);
            if (str != null && !Cif.d(str) && zIsLimitAdTrackingEnabled) {
                JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("OldGaid exist but AdTracking is limited");
                logError.withTag(a);
                logError.withError(PlaytimeException.Errors.OLD_GAID_EXIST.m669getThrowable());
                logError.log();
            }
            if (!Cif.c(id) || Cif.d(id)) {
                cfVar.a("c", "00000000-0000-0000-0000-000000000000");
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("GAID is invalid. Setting it manually to all 0s");
                logDebug.withTag(a);
                logDebug.log();
            } else {
                cfVar.a("c", id);
                JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("GAID is valid and is saved");
                logDebug2.withTag(a);
                logDebug2.log();
            }
            if (zIsLimitAdTrackingEnabled || !Cif.d(id)) {
                return;
            }
            JoeLogger.Log logError2 = ((JoeLogger) e7.a.getValue()).error("Non opt-out device has zero/null Google advertising id");
            logError2.withData("gaid", String.valueOf(id));
            logError2.withTag(a);
            logError2.withError(new IllegalStateException("Non opt-out device has zero/null Google advertising gaid"));
            logError2.log();
        } catch (Exception e) {
            if (((String) cfVar.a("c", String.class, null)) != null) {
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Unsuccessful refresh of GAID, while the shared-preferences contains value from previous calls");
                logWarn.withTag(a);
                logWarn.withError(new IllegalStateException("Unsuccessful refresh of GAID"));
                logWarn.log();
            }
            throw e;
        }
    }

    public static void w(Context context) {
        cf cfVar = (cf) z3.Z.getValue();
        Boolean bool = Boolean.FALSE;
        if (((Boolean) cfVar.a("am", Boolean.class, bool)).booleanValue() || ((Boolean) cfVar.a("an", Boolean.class, bool)).booleanValue()) {
            return;
        }
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Requesting data for previously installed apps");
        logDebug.withTag(a);
        logDebug.log();
        g9.a().execute(new d5c(12, context, (Object) cfVar));
    }

    public static Context x(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getApplicationContext();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Exception while retrieving App Context."), new LogTag[]{a}, e);
            return null;
        }
    }

    public static Locale d(Context context) {
        return context.getResources().getConfiguration().getLocales().get(0);
    }

    public static String c(String str) {
        if (str == null || str.isEmpty() || str.equals("error_reading")) {
            return "error_reading";
        }
        try {
            try {
                return q1.a(q1.a(str));
            } catch (Exception e) {
                qub.r(((JoeLogger) e7.a.getValue()).warn("Error hashing device ID"), new LogTag[]{a}, e);
                return "error_hashing";
            }
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    public static String c(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.android.chrome", 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
            return "unknown";
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error getting Chrome version"), new LogTag[]{a}, e);
            return "unknown";
        }
    }

    public static boolean e(String str) {
        return str == null || str.isEmpty() || str.equals("null") || str.equals(AdError.UNDEFINED_DOMAIN);
    }

    public static void b(Context context, JSONArray jSONArray) {
        g9.a(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d(5, context, jSONArray));
    }

    public static void b(Context context, PlaytimeInitialisationListener playtimeInitialisationListener) {
        g9.a().execute(new d5c(10, context, (Object) playtimeInitialisationListener));
    }

    public static String b(PackageManager packageManager, String str) {
        Signature[] apkContentsSigners;
        StringBuilder sb = new StringBuilder();
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = packageManager.getPackageInfo(str, 134217728).signingInfo;
                if (signingInfo == null) {
                    return "error_reading";
                }
                apkContentsSigners = signingInfo.getApkContentsSigners();
            } else {
                apkContentsSigners = packageManager.getPackageInfo(str, 64).signatures;
            }
            if (apkContentsSigners == null) {
                return "error_reading";
            }
            try {
                for (Signature signature : apkContentsSigners) {
                    for (byte b : MessageDigest.getInstance("SHA-256").digest(signature.toByteArray())) {
                        sb.append(String.format("%02x", Byte.valueOf(b)));
                    }
                    sb.append(";");
                }
                sb.setLength(sb.length() - 1);
                return sb.toString();
            } catch (NoSuchAlgorithmException unused) {
                return "error_reading";
            }
        } catch (Exception e) {
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Error getting signature for package");
            logTrace.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, str);
            qub.r(logTrace, new LogTag[]{a}, e);
            return "error_reading";
        }
    }

    public static String b(Context context) {
        try {
            LocaleList locales = context.getResources().getConfiguration().getLocales();
            int size = locales.size();
            for (int i2 = 0; i2 < size; i2++) {
                Locale locale = locales.get(i2);
                if (!locale.getLanguage().isEmpty() && !locale.getCountry().isEmpty()) {
                    return locale.getLanguage() + "_" + locale.getCountry();
                }
            }
            String language = Locale.getDefault().getLanguage();
            String country = Locale.getDefault().getCountry();
            if (!language.isEmpty() && !country.isEmpty()) {
                return language + "_" + country;
            }
            return "xx_XX";
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Exception while retrieving locale"), new LogTag[]{a}, e);
            return "xx_XX";
        }
    }

    public static int b(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty() && !"error_reading".equals(str)) {
                    return (Integer.parseInt(str.substring(str.length() - 3), 16) % 3) + 1;
                }
            } catch (Exception e) {
                qub.r(((JoeLogger) e7.a.getValue()).warn("Error getting device ID mod 3"), new LogTag[]{a}, e);
            }
        }
        return 0;
    }

    public static int f(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0);
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error getting flight mode"), new LogTag[]{a}, e);
            return 0;
        }
    }

    public static String b() {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                return ZoneId.systemDefault().getId();
            }
            return TimeZone.getDefault().getID();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).error("Exception while retrieving system default TZ identifier."), new LogTag[]{a}, e);
            return null;
        }
    }

    public static String g(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            return connectivityManager == null ? "unknown" : b0.a(context, connectivityManager);
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error getting network connection type"), new LogTag[]{a}, e);
            return "unknown";
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean a(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() > 0;
        }
        if (obj instanceof Long) {
            return ((Long) obj).longValue() > 0;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue() > 0.0d;
        }
        if (obj instanceof Float) {
            return ((Float) obj).floatValue() > 0.0f;
        }
        if (obj instanceof String) {
            return !((String) obj).isEmpty();
        }
        return false;
    }

    public static void a(Context context, OnSuccessListener onSuccessListener) {
        AppSet.getClient(context).getAppSetIdInfo().addOnCompleteListener(new eya(onSuccessListener, 24));
    }

    public static void a(OnSuccessListener onSuccessListener, Task task) {
        if (task.isSuccessful()) {
            onSuccessListener.onSuccess((AppSetIdInfo) task.getResult());
        } else if (task.getException() != null) {
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error(task.getException().getMessage());
            logError.withTag(a);
            logError.withError(task.getException());
            logError.log();
        }
    }

    public static void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Unable to close the stream");
            logWarn.withTag(c1.n);
            logWarn.withError(e);
            logWarn.log();
        }
    }

    public static void a(Context context, cf cfVar) {
        try {
            z3.b().a(context, new hg(context));
            z3.b().a(context, new ig(context, cfVar));
        } catch (q8 e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("PlaytimeClientException while retrieving data for previously installed apps");
            logWarn.withTag(a);
            logWarn.withError(e);
            logWarn.log();
        } catch (Exception e2) {
            qub.r(((JoeLogger) e7.a.getValue()).error("Exception while retrieving data for previously installed apps"), new LogTag[]{a}, e2);
        }
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Requested data for previously installed apps");
        logDebug.withTag(a);
        logDebug.log();
    }

    public static void a(Context context, PlaytimeParams playtimeParams, PlaytimeInitialisationListener playtimeInitialisationListener, cf cfVar) {
        Context context2;
        try {
            try {
                c1 c1VarB = z3.b();
                InitType initType = InitType.IMPLICIT;
                c1VarB.getClass();
                PlaytimeOptions playtimeOptions = new PlaytimeOptions();
                playtimeOptions.setUserId(null);
                playtimeOptions.userProfile = null;
                playtimeOptions.e = playtimeParams;
                context2 = context;
                try {
                    c1VarB.a(context2, playtimeOptions, true, false, initType);
                    a(context2, false);
                    try {
                        if (!t(context2) && !((Boolean) cfVar.a("bl", Boolean.class, Boolean.FALSE)).booleanValue()) {
                            if (playtimeInitialisationListener != null) {
                                JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Successfully accepted the TOS");
                                logInfo.withTag(f7.a);
                                logInfo.log();
                                playtimeInitialisationListener.onInitialisationFinished();
                                return;
                            }
                            return;
                        }
                        a(context2);
                        t4.a(context2);
                        if (playtimeInitialisationListener != null) {
                            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("Successfully accepted the TOS");
                            logInfo2.withTag(f7.a);
                            logInfo2.log();
                            playtimeInitialisationListener.onInitialisationFinished();
                        }
                    } catch (Exception e) {
                        if (playtimeInitialisationListener != null) {
                            JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info("An error occurred while accepting the TOS");
                            logInfo3.withData("error", e);
                            logInfo3.withTag(f7.a);
                            logInfo3.log();
                            playtimeInitialisationListener.onInitialisationError(e);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    Exception exc = e;
                    Lazy lazy = e7.a;
                    qub.r(((JoeLogger) lazy.getValue()).warn("Error accepting TOS"), new LogTag[]{a}, exc);
                    cfVar.a("i", Boolean.FALSE);
                    AdjoeProtectionLibrary.setTosAccepted(context2, false);
                    if (playtimeInitialisationListener != null) {
                        JoeLogger.Log logInfo4 = ((JoeLogger) lazy.getValue()).info("An error occurred while accepting the TOS");
                        logInfo4.withData("error", exc);
                        logInfo4.withTag(f7.a);
                        logInfo4.log();
                        playtimeInitialisationListener.onInitialisationError(exc);
                    }
                }
            } catch (d1 e3) {
                if (e3.a != 406) {
                    throw e3;
                }
                if (playtimeInitialisationListener != null) {
                    JoeLogger.Log logInfo5 = ((JoeLogger) e7.a.getValue()).info("Successfully accepted the TOS");
                    logInfo5.withTag(f7.a);
                    logInfo5.log();
                    playtimeInitialisationListener.onInitialisationFinished();
                }
            }
        } catch (Exception e4) {
            e = e4;
            context2 = context;
        }
    }

    public static void a(Context context, PlaytimeParams playtimeParams, PlaytimeInitialisationListener playtimeInitialisationListener) {
        cf cfVar = (cf) z3.Z.getValue();
        if (((Boolean) cfVar.a("i", Boolean.class, Boolean.FALSE)).booleanValue()) {
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationFinished();
            }
        } else {
            cfVar.a("i", Boolean.TRUE);
            cfVar.a("j", a(System.currentTimeMillis()));
            Playtime playtime = Playtime.INSTANCE;
            cfVar.a(CampaignEx.JSON_KEY_AD_K, 40502200);
            AdjoeProtectionLibrary.setTosAccepted(context, true);
            g9.a().execute(new q4c(context, playtimeParams, playtimeInitialisationListener, cfVar, 4));
        }
    }

    public static void a(Context context, PlaytimeInitialisationListener playtimeInitialisationListener) {
        if (!t(context)) {
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationError(PlaytimeException.Errors.USAGE_PERMISSION_NOT_GIVEN.m669getThrowable());
                return;
            }
            return;
        }
        try {
            a(context, false);
            c1 c1VarB = z3.b();
            PlaytimeParams playtimeParams = PlaytimeParams.EMPTY;
            InitType initType = InitType.IMPLICIT;
            c1VarB.getClass();
            PlaytimeOptions playtimeOptions = new PlaytimeOptions();
            playtimeOptions.setUserId(null);
            playtimeOptions.userProfile = null;
            playtimeOptions.e = playtimeParams;
            c1VarB.a(context, playtimeOptions, true, false, initType);
            a(context);
            t4.a(context);
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationFinished();
            }
        } catch (d1 e) {
            if (e.a != 406) {
                throw e;
            }
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationFinished();
            }
        } catch (Exception e2) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error setting usage permission"), new LogTag[]{a}, e2);
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationError(new PlaytimeException("internal error", e2));
            }
        }
    }

    public static void a(Context context, boolean z) throws AdjoeProtectionNativeException {
        Context applicationContext = context.getApplicationContext();
        cf cfVar = (cf) z3.Z.getValue();
        Playtime.CampaignType campaignTypeValueOf = null;
        String str = (String) cfVar.a("h", String.class, null);
        String str2 = (String) cfVar.a("f", String.class, null);
        String str3 = (String) cfVar.a("g", String.class, null);
        String str4 = (String) cfVar.a("s", String.class, null);
        if (str4 != null) {
            try {
                campaignTypeValueOf = Playtime.CampaignType.valueOf(str4);
            } catch (Exception e) {
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Unknown campaign type");
                logWarn.withData("campaignType", str4);
                qub.r(logWarn, new LogTag[]{a}, e);
            }
        }
        AdjoeProtectionLibrary.setClientUserId(str3);
        try {
            boolean zEquals = Boolean.TRUE.equals(cfVar.a("config_DisableDrm", Boolean.class, Boolean.FALSE));
            Playtime playtime = Playtime.INSTANCE;
            AdjoeProtectionLibrary.initWithException(applicationContext, str, str2, "4.5.2", a(campaignTypeValueOf), zEquals, z, new gg(z, (cf) z3.Z.getValue()));
        } catch (AdjoeProtectionNativeException e2) {
            u4 u4Var = new u4("protection-init");
            u4Var.e = "Native Library Exception on Protection Init";
            u4Var.f = e2;
            u4Var.a();
            throw e2;
        } catch (Exception e3) {
            u4 u4Var2 = new u4("protection-init");
            u4Var2.e = "Exception on Protection Init";
            u4Var2.f = e3;
            u4Var2.a();
        }
    }

    public static void a(Context context, ArrayList arrayList) {
        HashMap map = new HashMap();
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int size2 = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            PlaytimePartnerApp playtimePartnerApp = (PlaytimePartnerApp) obj;
            List list = playtimePartnerApp.m;
            map.put(playtimePartnerApp.b, list);
            size2 += list.size();
        }
        try {
            fe feVarA = fe.b.a(context);
            ArrayList arrayList2 = new ArrayList(size2);
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                int i3 = -1;
                for (PlaytimePartnerApp.RewardLevel rewardLevel : (List) entry.getValue()) {
                    gd gdVar = new gd();
                    int i4 = rewardLevel.a;
                    gdVar.a = i4;
                    gdVar.b = str;
                    gdVar.c = rewardLevel.b;
                    gdVar.d = rewardLevel.c;
                    gdVar.e = rewardLevel.e;
                    arrayList2.add(gdVar);
                    if (i4 > i3) {
                        i3 = i4;
                    }
                }
                if (i3 > -1) {
                    feVarA.a(str, i3);
                }
            }
            feVarA.a(arrayList2);
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).error("Error updating Reward Config"), new LogTag[]{a}, e);
        }
    }

    public static AdjoeProtectionLibrary.CampaignType a(Playtime.CampaignType campaignType) {
        if (campaignType == null) {
            return AdjoeProtectionLibrary.CampaignType.NONE;
        }
        int i2 = jg.a[campaignType.ordinal()];
        if (i2 == 1) {
            return AdjoeProtectionLibrary.CampaignType.ORGANIC;
        }
        if (i2 == 2) {
            return AdjoeProtectionLibrary.CampaignType.AFFILIATE;
        }
        if (i2 == 3) {
            return AdjoeProtectionLibrary.CampaignType.INCENT;
        }
        if (i2 != 4) {
            return AdjoeProtectionLibrary.CampaignType.NONE;
        }
        return AdjoeProtectionLibrary.CampaignType.NETWORK;
    }

    public static String a() {
        return Build.MANUFACTURER;
    }

    public static void a(Context context) {
        g9.a(new ib(context, 23));
    }

    public static String a(PackageManager packageManager, String str) {
        int i2 = Build.VERSION.SDK_INT;
        String originatingPackageName = "unknown";
        if (i2 >= 30) {
            try {
                InstallSourceInfo installSourceInfo = packageManager.getInstallSourceInfo(str);
                if (installSourceInfo.getInitiatingPackageName() != null) {
                    originatingPackageName = installSourceInfo.getInitiatingPackageName();
                } else if (installSourceInfo.getOriginatingPackageName() != null) {
                    originatingPackageName = installSourceInfo.getOriginatingPackageName();
                }
            } catch (PackageManager.NameNotFoundException e) {
                JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Called get Installer. Package name is unknown. It can not detect the install source");
                logError.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, str);
                logError.withTag(a);
                logError.withError(e);
                logError.log();
                return "unknown";
            }
        } else if (packageManager.getInstallerPackageName(str) != null) {
            originatingPackageName = packageManager.getInstallerPackageName(str);
        }
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Called get Installer");
        logDebug.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, str);
        logDebug.withData("sdkVersion", Integer.valueOf(i2));
        logDebug.withData("installer", originatingPackageName);
        logDebug.withTag(a);
        logDebug.log();
        return originatingPackageName;
    }

    public static Unit a(Context context, JSONArray jSONArray) {
        int i2;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            fe feVarA = fe.b.a(context);
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Creating campaigns");
            logDebug.withData("count", Integer.valueOf(jSONArray.length()));
            logDebug.withTag(a);
            logDebug.log();
            ArrayList arrayList = new ArrayList(jSONArray.length());
            ArrayList arrayList2 = new ArrayList();
            int i3 = 0;
            int i4 = 0;
            while (i4 < jSONArray.length()) {
                JSONObject jSONObject = jSONArray.getJSONObject(i4);
                String string = jSONObject.getString("AppID");
                g7 g7VarC = feVarA.c(string);
                if (g7VarC == null) {
                    g7VarC = new g7();
                }
                g7VarC.a = string;
                g7VarC.b = jSONObject.getString("Title");
                g7VarC.f3051h = jSONObject.getString("CreativeSetUUID");
                g7VarC.f3052i = jSONObject.getString("TargetingGroupUUID");
                g7VarC.j = jSONObject.getString("ClickURL");
                g7VarC.k = jSONObject.getString("ViewURL");
                g7VarC.l = jSONObject.getString("CampaignUUID");
                g7VarC.p = jSONObject.optInt("PostInstallRewardCoins", i3);
                g7VarC.c = jSONObject.optString("CampaignType");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("RewardConfig");
                if (jSONArrayOptJSONArray != null) {
                    int i5 = i3;
                    i2 = -1;
                    while (i5 < jSONArrayOptJSONArray.length()) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i5);
                        gd gdVar = new gd();
                        gdVar.a = jSONObject2.getInt("Level");
                        gdVar.b = string;
                        long j = jCurrentTimeMillis;
                        gdVar.c = jSONObject2.getLong("Seconds");
                        gdVar.d = jSONObject2.getLong("Coins");
                        gdVar.e = jSONObject2.getString("Currency");
                        int i6 = gdVar.a;
                        if (i6 > i2) {
                            i2 = i6;
                        }
                        arrayList2.add(gdVar);
                        i5++;
                        jCurrentTimeMillis = j;
                    }
                } else {
                    i2 = -1;
                }
                long j2 = jCurrentTimeMillis;
                if (i2 > -1) {
                    feVarA.a(string, i2);
                }
                arrayList.add(g7VarC);
                i4++;
                jCurrentTimeMillis = j2;
                i3 = 0;
            }
            long j3 = jCurrentTimeMillis;
            feVarA.b(arrayList);
            feVarA.a(arrayList2);
            JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("Created campaigns");
            logDebug2.withData("count", Integer.valueOf(jSONArray.length()));
            logDebug2.withData("durationMs", Long.valueOf(System.currentTimeMillis() - j3));
            logDebug2.withTag(a);
            logDebug2.log();
            return null;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error saving campaigns to database"), new LogTag[]{a}, e);
            return null;
        }
    }

    public static String a(Date date) {
        ZoneId zoneIdSystemDefault;
        try {
            try {
                zoneIdSystemDefault = Build.VERSION.SDK_INT >= 26 ? ZoneId.systemDefault() : null;
            } catch (Exception e) {
                JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Exception while retrieving system default TZ.");
                logError.withTag(a);
                logError.withError(e);
                logError.log();
            }
            if (Build.VERSION.SDK_INT >= 26 && zoneIdSystemDefault != null) {
                return ZonedDateTime.ofInstant(DateRetargetClass.toInstant(date), zoneIdSystemDefault).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
            }
        } catch (Exception e2) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error while formatting Date as ISO8601-Zone String"), new LogTag[]{a}, e2);
        }
        return null;
    }

    public static long a(Context context, String str) {
        long j;
        long j2 = -1;
        if (str == null) {
            return -1L;
        }
        try {
            td tdVar = fe.b;
            fe feVarA = tdVar.a(context);
            g7 g7VarC = tdVar.a(context).c(str);
            if (g7VarC == null) {
                return -1L;
            }
            TreeSet<c0> treeSetA = feVarA.a(str);
            long j3 = 0;
            for (c0 c0Var : treeSetA) {
                if (c0Var.d || !c0Var.a()) {
                    j = j2;
                } else {
                    j = j2;
                    try {
                        j3 += c0Var.c - c0Var.b;
                    } catch (Exception e) {
                        e = e;
                    }
                }
                j2 = j;
            }
            long j4 = j2;
            long j5 = g7VarC.m + j3;
            long j6 = 1000;
            gd gdVarA = feVarA.a(str, j5 / 1000);
            int i2 = gdVarA == null ? 0 : gdVarA.a;
            long j7 = g7VarC.n;
            long jMax = 0;
            for (c0 c0Var2 : treeSetA) {
                long j8 = c0Var2.b;
                long j9 = j6;
                long j10 = c0Var2.c;
                if (j10 > j8 && j10 > j7) {
                    jMax += j10 - Math.max(j8, j7);
                }
                j6 = j9;
            }
            long j11 = j6;
            boolean zBooleanValue = ((Boolean) ((cf) z3.Z.getValue()).a("config_RepeatMaxLevel", Boolean.class, Boolean.FALSE)).booleanValue();
            gd gdVarB = feVarA.b(str);
            if (zBooleanValue && gdVarB != null && gdVarB.a == i2) {
                long j12 = g7VarC.m + jMax;
                long jB = fe.b.a(context).b(gdVarB.b, gdVarB.a) * j11;
                long j13 = gdVarB.c * j11;
                long j14 = j13 - ((j12 - jB) % j13);
                return j14 == 0 ? j13 : j14;
            }
            long jB2 = feVarA.b(str, i2 + 1);
            if (jB2 == j4) {
                return j4;
            }
            long j15 = (jB2 * j11) - (g7VarC.m + jMax);
            if (j15 >= 0 || ((zBooleanValue || gdVarB == null || gdVarB.a == i2) && (!zBooleanValue || gdVarB == null || gdVarB.a == i2))) {
                return j15;
            }
            u4 u4Var = new u4("usage-collection");
            u4Var.e = "Frontend has unsent usage";
            u4Var.b.put("SentUsage", Long.valueOf(g7VarC.m / j11));
            u4Var.b.put("UnsentUsage", Long.valueOf(jMax / j11));
            u4Var.b.put("CurrentRewardLevel", Integer.valueOf(i2));
            String str2 = g7VarC.a;
            str2.getClass();
            u4Var.b.put("PartnerApp", str2);
            u4Var.a();
            return j4;
        } catch (Exception e2) {
            e = e2;
            j = j2;
        }
        qub.r(((JoeLogger) e7.a.getValue()).warn("Error getting remaining until next reward"), new LogTag[]{a}, e);
        return j;
    }

    public static HashMap a(Object... objArr) {
        int length = objArr.length;
        HashMap map = new HashMap();
        if (length % 2 == 0) {
            for (int i2 = 0; i2 < length - 1; i2 += 2) {
                try {
                    map.put((String) objArr[i2], objArr[i2 + 1]);
                } catch (Exception unused) {
                }
            }
        }
        return map;
    }

    public static Date a(String str) {
        if (Cif.a(str)) {
            return null;
        }
        try {
            if (str.charAt(str.length() - 1) == 'Z') {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
                return simpleDateFormat.parse(str);
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).error("Could not parse UTC ISO8601 Date"), new LogTag[]{a}, e);
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US).parse(str);
        } catch (Exception e2) {
            qub.r(((JoeLogger) e7.a.getValue()).error("Could not parse Zoned ISO8601 Date"), new LogTag[]{a}, e2);
            return null;
        }
    }

    public static String a(String str, int i2) {
        if (str != null) {
            try {
                if (!str.trim().isEmpty()) {
                    return String.format(Locale.US, "%0" + i2 + DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, Integer.valueOf(Integer.parseInt(str)));
                }
            } catch (Exception e) {
                qub.r(((JoeLogger) e7.a.getValue()).warn("Trying to add the missing zeros to the number failed."), new LogTag[]{a}, e);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        }
        return sb.toString();
    }
}
