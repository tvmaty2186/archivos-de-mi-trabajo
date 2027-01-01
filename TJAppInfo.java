package com.tapjoy;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Base64;
import com.tapjoy.sdk.R;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import defpackage.kd4;
import defpackage.t76;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u0007J\u0017\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0007J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0007J\u0017\u0010\u0016\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0007J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/tapjoy/TJAppInfo;", "", "", "getInstallTime", "()J", "", "getInstaller", "()Ljava/lang/String;", "getPkgId", "getPkgVer", "", "getPkgRev", "()Ljava/lang/Integer;", "getPkgSign", "getAppVersion", "appGroupId", "", "setAppGroupId", "(Ljava/lang/String;)V", "getAppGroupId", "getAppCategory", "deviceID", "setManagedDeviceID", "getManagedDeviceID", "getTargetSdkVersion", "getMinSdkVersion", "", "getAdUnitThemeChanged", "()Ljava/lang/Boolean;", "getWebThemeChanged", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJAppInfo {

    @NotNull
    public static final TJAppInfo INSTANCE = new TJAppInfo();
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final Integer f;
    public static final Integer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Integer f2455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Boolean f2456i;
    public static final Boolean j;
    public static String k;
    public static final String l;
    public static String m;
    public static final TJKeyValueStorage n;

    /* JADX WARN: Code duplicated, block: B:16:0x0070  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ed  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0070 -> B:17:0x0071). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00ed -> B:54:0x00ee). Please report as a decompilation issue!!! */
    static {
        Signature[] apkContentsSigners;
        String strEncodeToString;
        String str;
        int longVersionCode;
        String installerPackageName;
        String string;
        InstallSourceInfo installSourceInfo;
        SigningInfo signingInfo;
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null) {
            TJKeyValueStorage tJKeyValueStorage = new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE);
            n = tJKeyValueStorage;
            SharedPreferences sharedPreferences = context.getSharedPreferences("fiverocks", 0);
            sharedPreferences.getClass();
            new TJPreferencesMigration(tJKeyValueStorage, sharedPreferences, t76.c(new Pair("it", "pref_installed")), EmptyList.INSTANCE).migrateAllKeysIfExists();
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            c = packageName;
            packageManager.getClass();
            packageName.getClass();
            String lowerCase = null;
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 134217728);
                    if (packageInfo == null || (signingInfo = packageInfo.signingInfo) == null) {
                        apkContentsSigners = null;
                    } else {
                        apkContentsSigners = signingInfo.getApkContentsSigners();
                    }
                } else {
                    PackageInfo packageInfo2 = packageManager.getPackageInfo(packageName, 64);
                    if (packageInfo2 != null) {
                        apkContentsSigners = packageInfo2.signatures;
                    } else {
                        apkContentsSigners = null;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (apkContentsSigners == null || apkContentsSigners.length == 0) {
                strEncodeToString = null;
            } else {
                try {
                    strEncodeToString = Base64.encodeToString(MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).digest(apkContentsSigners[0].toByteArray()), 2);
                } catch (NoSuchAlgorithmException e2) {
                    kd4.k(e2);
                    return;
                }
            }
            d = strEncodeToString;
            INSTANCE.getClass();
            try {
                PackageInfo packageInfo3 = packageManager.getPackageInfo(packageName, 0);
                str = packageInfo3 != null ? packageInfo3.versionName : null;
            } catch (PackageManager.NameNotFoundException unused2) {
            }
            e = str;
            INSTANCE.getClass();
            try {
                PackageInfo packageInfo4 = packageManager.getPackageInfo(packageName, 0);
                packageInfo4.getClass();
                longVersionCode = Build.VERSION.SDK_INT >= 28 ? (int) packageInfo4.getLongVersionCode() : packageInfo4.versionCode;
            } catch (Exception unused3) {
                longVersionCode = 0;
            }
            f = Integer.valueOf(longVersionCode);
            INSTANCE.getClass();
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    PackageManager packageManager2 = context.getPackageManager();
                    if (packageManager2 == null || (installSourceInfo = packageManager2.getInstallSourceInfo(packageName)) == null) {
                        installerPackageName = null;
                    } else {
                        installerPackageName = installSourceInfo.getInstallingPackageName();
                    }
                } else {
                    PackageManager packageManager3 = context.getPackageManager();
                    if (packageManager3 != null) {
                        installerPackageName = packageManager3.getInstallerPackageName(packageName);
                    } else {
                        installerPackageName = null;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused4) {
            }
            if (installerPackageName != null && installerPackageName.length() > 0) {
                b = installerPackageName;
            }
            try {
                a = packageManager.getPackageInfo(packageName, 0).versionName;
            } catch (PackageManager.NameNotFoundException unused5) {
            }
            g = Integer.valueOf(context.getApplicationInfo().targetSdkVersion);
            TJAppInfo tJAppInfo = INSTANCE;
            tJAppInfo.getClass();
            f2455h = Integer.valueOf(context.getApplicationInfo().minSdkVersion);
            tJAppInfo.getClass();
            f2456i = Boolean.valueOf(a(packageManager, packageName, "com.tapjoy.TJAdUnitActivity"));
            j = Boolean.valueOf(a(packageManager, packageName, "com.tapjoy.TJWebViewActivity"));
            if (Build.VERSION.SDK_INT >= 26) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 0);
                applicationInfo.getClass();
                CharSequence categoryTitle = ApplicationInfo.getCategoryTitle(context, applicationInfo.category);
                if (categoryTitle != null && (string = categoryTitle.toString()) != null) {
                    lowerCase = string.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                }
            }
            l = lowerCase;
        }
    }

    public static boolean a(PackageManager packageManager, String str, String str2) {
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(str, str2), 0);
            activityInfo.getClass();
            return activityInfo.getThemeResource() != R.style.TranslucentTheme;
        } catch (Exception unused) {
        }
    }

    @Nullable
    public final Boolean getAdUnitThemeChanged() {
        return f2456i;
    }

    @Nullable
    public final String getAppCategory() {
        return l;
    }

    @Nullable
    public final String getAppGroupId() {
        return k;
    }

    @Nullable
    public final String getAppVersion() {
        return a;
    }

    public final long getInstallTime() {
        TJKeyValueStorage tJKeyValueStorage = n;
        long j2 = tJKeyValueStorage != null ? tJKeyValueStorage.getLong("pref_installed", 0L) : 0L;
        if (j2 != 0) {
            return j2;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (tJKeyValueStorage != null) {
            tJKeyValueStorage.setValue("pref_installed", Long.valueOf(jCurrentTimeMillis));
        }
        return jCurrentTimeMillis;
    }

    @Nullable
    public final String getInstaller() {
        return b;
    }

    @Nullable
    public final String getManagedDeviceID() {
        return m;
    }

    @Nullable
    public final Integer getMinSdkVersion() {
        return f2455h;
    }

    @Nullable
    public final String getPkgId() {
        return c;
    }

    @Nullable
    public final Integer getPkgRev() {
        return f;
    }

    @Nullable
    public final String getPkgSign() {
        return d;
    }

    @Nullable
    public final String getPkgVer() {
        return e;
    }

    @Nullable
    public final Integer getTargetSdkVersion() {
        return g;
    }

    @Nullable
    public final Boolean getWebThemeChanged() {
        return j;
    }

    public final void setAppGroupId(@Nullable String appGroupId) {
        k = appGroupId;
    }

    public final void setManagedDeviceID(@Nullable String deviceID) {
        m = deviceID;
    }
}
