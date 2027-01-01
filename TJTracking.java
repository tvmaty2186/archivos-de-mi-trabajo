package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.tapjoy.internal.k1;
import com.unity3d.services.UnityAdsConstants;
import defpackage.zd;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0014J\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u0017J\r\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0014J\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u0017J\r\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u0017J\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u0017J\r\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0017J\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u0017J\u000f\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b&\u0010\u0014J\r\u0010'\u001a\u00020\u000f¢\u0006\u0004\b'\u0010\u0014J\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\u0017J\r\u0010)\u001a\u00020\u000f¢\u0006\u0004\b)\u0010\u0014J\r\u0010*\u001a\u00020\t¢\u0006\u0004\b*\u0010\u0017J\r\u0010+\u001a\u00020\t¢\u0006\u0004\b+\u0010\u0017J\u000f\u0010,\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b,\u0010\u0014J\u000f\u0010-\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b-\u0010\u0014¨\u0006."}, d2 = {"Lcom/tapjoy/TJTracking;", "", "", "init", "()V", "Landroid/content/Context;", "context", "fetchAdvertisingID", "(Landroid/content/Context;)V", "", "optOut", "optOutAdvertisingID", "(Landroid/content/Context;Z)V", "getOptOutAdvertisingID", "(Landroid/content/Context;)Z", "", "id", "setAppSetID", "(Ljava/lang/String;)V", "getAppSetID", "()Ljava/lang/String;", "getAdvertisingID", "isAdvertisingIdPresent", "()Z", "getAndroidID", "isAndroidIdPresent", "getInstallID", "isGpsManifestConfigured", "isGpsAvailable", "isLegacyIdFallbackAllowed", "isGooglePlayServiceIntegrated", "isAdvertisingIdAllowed", "", "getPackagedGpsVersion", "()Ljava/lang/Integer;", "", "getDeviceGpsVersion", "()Ljava/lang/Long;", "getAndroidIDIfAllowed", "getAdvertisingIdIfAllowed", "getAdTrackingEnableIfPresent", "getTestID", "getAdIdCheckDisabled", "getLegacyIdFallbackAllowed", "getUnityAdsIdfi", "getLevelPlayAuid", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJTracking {
    public static String a = null;
    public static String b = null;
    public static String c = "";
    public static String d = "";
    public static String e = "";
    public static String f = "";
    public static String g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f2466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f2467i;
    public static boolean j;
    public static boolean k;
    public static boolean l;
    public static long m;
    public static int n;
    public static boolean o;
    public static boolean p;
    public static AdvertisingIdClient.Info q;
    public static SharedPreferences r;

    @NotNull
    public static final TJTracking INSTANCE = new TJTracking();
    public static final Lazy s = kotlin.a.b(k1.a);

    public static String b() {
        SharedPreferences sharedPreferences = r;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(TapjoyConstants.PREF_TEST_ID, "");
            String str = string != null ? string : "";
            f = str;
            if (str.length() == 0) {
                try {
                    String string2 = UUID.randomUUID().toString();
                    string2.getClass();
                    f = string2;
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(TapjoyConstants.PREF_TEST_ID, f);
                    editorEdit.apply();
                } catch (Exception e2) {
                    TapjoyLog.d("Error generating test id: " + e2.getMessage());
                }
            }
        }
        return f;
    }

    public final void a(Context context, boolean z) {
        boolean z2;
        TapjoyLog.d("Looking for Google Play Services...");
        if (!k || !l) {
            TapjoyLog.i("Google Play Services not found");
            return;
        }
        TapjoyLog.d("Packaged Google Play Services found, fetching advertisingID...");
        TapjoyLog.d("Packaged Google Play Services version: " + n);
        if (isAdvertisingIdAllowed()) {
            try {
                q = AdvertisingIdClient.getAdvertisingIdInfo(context);
                z2 = true;
            } catch (Error | Exception unused) {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        j = z2;
        try {
            TapjoyLog.d("Device's Google Play Services version: " + m);
        } catch (Exception unused2) {
            TapjoyLog.d("Error getting device's Google Play Services version");
        }
        try {
            long longVersionCode = Build.VERSION.SDK_INT >= 28 ? context.getPackageManager().getPackageInfo("com.google.android.gms", 0).getLongVersionCode() : context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            m = longVersionCode;
            TapjoyLog.d("Device's Google Play Services version: " + longVersionCode);
        } catch (Exception unused3) {
            TapjoyLog.d("Error getting device's Google Play Services version");
        }
        if (!j) {
            TapjoyLog.d("Error getting advertisingID from Google Play Services");
            if (z) {
                f2467i = false;
                if (isAdvertisingIdAllowed()) {
                    c = "00000000-0000-0000-0000-000000000000";
                    j = true;
                    return;
                } else {
                    c = "";
                    j = false;
                    return;
                }
            }
            return;
        }
        AdvertisingIdClient.Info info = q;
        String id = info != null ? info.getId() : null;
        c = id != null ? id : "";
        AdvertisingIdClient.Info info2 = q;
        f2467i = !(info2 != null ? info2.isLimitAdTrackingEnabled() : true);
        TapjoyLog.d("Found advertising ID: " + c);
        TapjoyLog.d("Is ad tracking enabled: " + f2467i);
    }

    public final void fetchAdvertisingID(@Nullable Context context) {
        if (f2466h || context == null) {
            return;
        }
        try {
            a(context, !isLegacyIdFallbackAllowed());
            f2466h = true;
        } catch (Exception e2) {
            TapjoyLog.e("Error fetching advertising id: " + e2.getMessage());
        }
    }

    public final boolean getAdIdCheckDisabled() {
        return o;
    }

    public final boolean getAdTrackingEnableIfPresent() {
        if (isAdvertisingIdPresent()) {
            return f2467i;
        }
        return false;
    }

    @NotNull
    public final String getAdvertisingID() {
        return c;
    }

    @NotNull
    public final String getAdvertisingIdIfAllowed() {
        return (isAdvertisingIdPresent() && isAdvertisingIdAllowed()) ? c : "";
    }

    @NotNull
    public final String getAndroidID() {
        return e;
    }

    @Nullable
    public final String getAndroidIDIfAllowed() {
        if ((!isLegacyIdFallbackAllowed() || isAdvertisingIdPresent()) && isGooglePlayServiceIntegrated()) {
            return null;
        }
        return e;
    }

    @NotNull
    public final String getAppSetID() {
        return g;
    }

    @Nullable
    public final Long getDeviceGpsVersion() {
        long j2 = m;
        if (j2 != 0) {
            return Long.valueOf(j2);
        }
        return null;
    }

    @NotNull
    public final String getInstallID() {
        return d;
    }

    public final boolean getLegacyIdFallbackAllowed() {
        return p;
    }

    @Nullable
    public final String getLevelPlayAuid() {
        return b;
    }

    public final boolean getOptOutAdvertisingID(@Nullable Context context) {
        if (context == null) {
            return false;
        }
        r = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
        return !isAdvertisingIdAllowed();
    }

    @Nullable
    public final Integer getPackagedGpsVersion() {
        int i2 = n;
        if (i2 != 0) {
            return Integer.valueOf(i2);
        }
        return null;
    }

    @NotNull
    public final String getTestID() {
        return f;
    }

    @Nullable
    public final String getUnityAdsIdfi() {
        return a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    public final void init() {
        String lowerCase;
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null) {
            r = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
            INSTANCE.getClass();
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if ("9774d56d682e549c".equals(string) || string == null) {
                lowerCase = "";
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (lowerCase == null) {
                    lowerCase = "";
                }
            }
            e = lowerCase;
            d = a();
            f = b();
            a = context.getSharedPreferences(UnityAdsConstants.Preferences.PREF_NAME_IDFI, 0).getString(UnityAdsConstants.Preferences.PREF_KEY_IDFI, null);
            b = context.getSharedPreferences(UnityAdsConstants.Preferences.PREF_NAME_AUID, 0).getString(UnityAdsConstants.Preferences.PREF_KEY_AUID, null);
            if (!k) {
                try {
                    context.getClassLoader().loadClass("com.google.android.gms.ads.identifier.AdvertisingIdClient");
                    k = true;
                } catch (Error unused) {
                    k = false;
                } catch (Exception unused2) {
                    k = false;
                }
            }
            if (!l) {
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    applicationInfo.getClass();
                    n = applicationInfo.metaData.getInt("com.google.android.gms.version");
                    l = true;
                } catch (Exception unused3) {
                    l = false;
                }
            }
            if (TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK) != null) {
                String connectFlagValue = TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK);
                connectFlagValue.getClass();
                if (connectFlagValue.length() > 0) {
                    String connectFlagValue2 = TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK);
                    connectFlagValue2.getClass();
                    String lowerCase2 = connectFlagValue2.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    p = Intrinsics.b(lowerCase2, "true");
                }
            }
            if (TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK) != null) {
                String connectFlagValue3 = TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK);
                connectFlagValue3.getClass();
                if (connectFlagValue3.length() > 0) {
                    String connectFlagValue4 = TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK);
                    connectFlagValue4.getClass();
                    String lowerCase3 = connectFlagValue4.toLowerCase(Locale.ROOT);
                    lowerCase3.getClass();
                    o = Intrinsics.b(lowerCase3, "true");
                }
            }
        }
    }

    public final boolean isAdvertisingIdAllowed() {
        SharedPreferences sharedPreferences = r;
        if (sharedPreferences == null || !sharedPreferences.contains(TapjoyConstants.PREF_OPTOUT_ADVERTISING_ID)) {
            return true;
        }
        SharedPreferences sharedPreferences2 = r;
        return !(sharedPreferences2 != null ? sharedPreferences2.getBoolean(TapjoyConstants.PREF_OPTOUT_ADVERTISING_ID, false) : false);
    }

    public final boolean isAdvertisingIdPresent() {
        return c.length() > 0;
    }

    public final boolean isAndroidIdPresent() {
        return e.length() > 0;
    }

    public final boolean isGooglePlayServiceIntegrated() {
        String connectFlagValue = TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK);
        return ((k || l) && connectFlagValue != null && connectFlagValue.equals("true")) ? false : true;
    }

    public final boolean isGpsAvailable() {
        return k;
    }

    public final boolean isGpsManifestConfigured() {
        return l;
    }

    public final boolean isLegacyIdFallbackAllowed() {
        return TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK) != null && Intrinsics.b(TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK), "true");
    }

    public final void optOutAdvertisingID(@Nullable Context context, boolean optOut) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit = (context == null || (sharedPreferences = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0)) == null) ? null : sharedPreferences.edit();
        if (editorEdit != null) {
            editorEdit.putBoolean(TapjoyConstants.PREF_OPTOUT_ADVERTISING_ID, optOut);
        }
        if (editorEdit != null) {
            editorEdit.apply();
        }
        if (Tapjoy.isConnected()) {
            if (optOut) {
                c = "";
            } else if (c.length() == 0 || Intrinsics.b(c, "00000000-0000-0000-0000-000000000000")) {
                f2466h = false;
                ((ExecutorService) s.getValue()).submit(new zd(context, 5));
            }
        }
    }

    public final void setAppSetID(@NotNull String id) {
        id.getClass();
        g = id;
    }

    public static String a() {
        SharedPreferences sharedPreferences = r;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(TapjoyConstants.PREF_INSTALL_ID, "");
            String str = string != null ? string : "";
            d = str;
            if (str.length() == 0) {
                try {
                    String strSHA256 = TapjoyUtil.SHA256(UUID.randomUUID().toString() + System.currentTimeMillis());
                    strSHA256.getClass();
                    d = strSHA256;
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(TapjoyConstants.PREF_INSTALL_ID, d);
                    editorEdit.apply();
                } catch (Exception e2) {
                    TapjoyLog.d("Error generating install id: " + e2.getMessage());
                }
            }
        }
        return d;
    }

    public static final void a(Context context) {
        if (context != null) {
            INSTANCE.fetchAdvertisingID(context);
        }
    }
}
