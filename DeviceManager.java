package com.cms.ad.sdk.device;

import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.util.UniqueIdGenerator;
import com.unity3d.services.core.di.ServiceProvider;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u0005J\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\u0005J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0005J\u0006\u0010\u0018\u001a\u00020\u0005J\u0006\u0010\u0019\u001a\u00020\u0005J\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u0005J\b\u0010\u001e\u001a\u00020\u001fH\u0007J\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020\u0005J\u0006\u0010#\u001a\u00020\u0016J\u0006\u0010$\u001a\u00020\u0016J\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160&J\b\u0010'\u001a\u00020\u0005H\u0007J\b\u0010(\u001a\u00020\u0005H\u0007J\b\u0010)\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006*"}, d2 = {"Lcom/cms/ad/sdk/device/DeviceManager;", "", "<init>", "()V", "TAG", "", "deviceUA", "Lcom/cms/ad/sdk/device/DeviceUA;", "networkManager", "Lcom/cms/ad/sdk/device/NetworkManager;", "processId", "deviceId", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "getProcessId", "getManufacturer", "getModel", "getBrand", "getAndroidVersion", "getSdkInt", "", "getDeviceLanguage", "getLanguageCode", "getCountry", "getAndroidId", "context", "Landroid/content/Context;", "getUA", "getNetworkType", "Lcom/cms/ad/sdk/device/NetworkManager$NetworkType;", "isNetworkAvailable", "", "getDeviceType", "getScreenWidth", "getScreenHeight", "getScreenSize", "Lkotlin/Pair;", "getCarrierName", "getCarrierCode", "getSimCarrierCode", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceManager {

    @NotNull
    private static final String TAG = "DeviceManager";

    @Nullable
    private static String deviceId;

    @NotNull
    public static final DeviceManager INSTANCE = new DeviceManager();

    @NotNull
    private static final DeviceUA deviceUA = new DeviceUA();

    @NotNull
    private static final NetworkManager networkManager = new NetworkManager();

    @NotNull
    private static final String processId = UniqueIdGenerator.INSTANCE.generateShortId(10);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkManager.NetworkType.values().length];
            try {
                iArr[NetworkManager.NetworkType.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkManager.NetworkType.CELLULAR_2G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkManager.NetworkType.CELLULAR_3G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NetworkManager.NetworkType.CELLULAR_4G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NetworkManager.NetworkType.CELLULAR_5G.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DeviceManager() {
    }

    @NotNull
    public final String getAndroidId(@NotNull Context context) {
        context.getClass();
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            return string == null ? "" : string;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    public final String getAndroidVersion() {
        String str = Build.VERSION.RELEASE;
        str.getClass();
        return str;
    }

    @NotNull
    public final String getBrand() {
        String str = Build.BRAND;
        str.getClass();
        return str;
    }

    @NotNull
    public final String getCarrierCode() {
        String networkOperator;
        Application applicationContext = AdSdkCoreKt.getApplicationContext();
        if (applicationContext == null) {
            return "";
        }
        try {
            Object systemService = applicationContext.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            return (telephonyManager == null || (networkOperator = telephonyManager.getNetworkOperator()) == null) ? "" : networkOperator;
        } catch (SecurityException | Exception unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    @NotNull
    public final String getCarrierName() {
        String str;
        CharSequence simCarrierIdName;
        String string;
        Application applicationContext = AdSdkCoreKt.getApplicationContext();
        if (applicationContext == null) {
            return "";
        }
        try {
            Object systemService = applicationContext.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (telephonyManager == null) {
                return "";
            }
            if (Build.VERSION.SDK_INT < 28 || (simCarrierIdName = telephonyManager.getSimCarrierIdName()) == null || (string = simCarrierIdName.toString()) == null) {
                str = "";
            } else {
                str = string.length() > 0 ? string : null;
                if (str == null) {
                    str = "";
                }
            }
            if (str.length() != 0) {
                return str;
            }
            String networkOperatorName = telephonyManager.getNetworkOperatorName();
            return networkOperatorName == null ? "" : networkOperatorName;
        } catch (SecurityException | Exception unused) {
            return "";
        }
    }

    @NotNull
    public final String getCountry() {
        String country = Locale.getDefault().getCountry();
        country.getClass();
        return country;
    }

    @Nullable
    public final String getDeviceId() {
        return deviceId;
    }

    @NotNull
    public final String getDeviceLanguage() {
        String language = Locale.getDefault().getLanguage();
        if (Intrinsics.b(language, "zh")) {
            return "cn";
        }
        language.getClass();
        return language;
    }

    @NotNull
    public final String getDeviceType() {
        Application applicationContext = AdSdkCoreKt.getApplicationContext();
        if (applicationContext == null) {
            return "phone";
        }
        String str = Build.MANUFACTURER;
        str.getClass();
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        String str2 = Build.MODEL;
        str2.getClass();
        Locale locale2 = Locale.getDefault();
        locale2.getClass();
        String lowerCase2 = str2.toLowerCase(locale2);
        lowerCase2.getClass();
        String str3 = Build.BRAND;
        str3.getClass();
        Locale locale3 = Locale.getDefault();
        locale3.getClass();
        String lowerCase3 = str3.toLowerCase(locale3);
        lowerCase3.getClass();
        if (StringsKt.M(lowerCase, "apple", false) || StringsKt.M(lowerCase2, "mac", false) || StringsKt.M(lowerCase3, "apple", false)) {
            return "mac";
        }
        String str4 = Build.FINGERPRINT;
        str4.getClass();
        Locale locale4 = Locale.getDefault();
        locale4.getClass();
        String lowerCase4 = str4.toLowerCase(locale4);
        lowerCase4.getClass();
        String str5 = Build.HARDWARE;
        str5.getClass();
        Locale locale5 = Locale.getDefault();
        locale5.getClass();
        String lowerCase5 = str5.toLowerCase(locale5);
        lowerCase5.getClass();
        if (StringsKt.M(lowerCase4, "generic", false) || StringsKt.M(lowerCase4, "unknown", false) || StringsKt.M(lowerCase2, ServiceProvider.NAMED_SDK, false) || StringsKt.M(lowerCase2, "emulator", false) || StringsKt.M(lowerCase2, "android sdk", false) || StringsKt.M(lowerCase, "genymotion", false) || StringsKt.M(lowerCase, "unknown", false) || StringsKt.M(lowerCase5, "goldfish", false) || StringsKt.M(lowerCase5, "ranchu", false) || StringsKt.M(lowerCase5, "vbox86", false)) {
            return "pc";
        }
        int i2 = applicationContext.getResources().getConfiguration().screenLayout & 15;
        if (i2 == 3 || i2 == 4) {
            return "tablet";
        }
        DisplayMetrics displayMetrics = applicationContext.getResources().getDisplayMetrics();
        float f = displayMetrics.widthPixels / displayMetrics.xdpi;
        float f2 = displayMetrics.heightPixels / displayMetrics.ydpi;
        return Math.sqrt((double) ((f2 * f2) + (f * f))) >= 7.0d ? "tablet" : "phone";
    }

    @NotNull
    public final String getLanguageCode() {
        Locale locale = Locale.getDefault();
        String country = locale.getCountry();
        country.getClass();
        if (country.length() <= 0) {
            String language = locale.getLanguage();
            language.getClass();
            return language;
        }
        return locale.getLanguage() + '_' + country;
    }

    @NotNull
    public final String getManufacturer() {
        String str = Build.MANUFACTURER;
        str.getClass();
        return str;
    }

    @NotNull
    public final String getModel() {
        String str = Build.MODEL;
        str.getClass();
        return str;
    }

    @NotNull
    public final NetworkManager.NetworkType getNetworkType() {
        NetworkManager.NetworkType networkType = networkManager.getNetworkType();
        int i2 = WhenMappings.$EnumSwitchMapping$0[networkType.ordinal()];
        return (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) ? networkType : NetworkManager.NetworkType.NULL;
    }

    @NotNull
    public final String getProcessId() {
        return processId;
    }

    public final int getScreenHeight() {
        Application applicationContext = AdSdkCoreKt.getApplicationContext();
        if (applicationContext == null) {
            return 0;
        }
        try {
            return applicationContext.getResources().getDisplayMetrics().heightPixels;
        } catch (Exception unused) {
            return 0;
        }
    }

    @NotNull
    public final Pair<Integer, Integer> getScreenSize() {
        Application applicationContext = AdSdkCoreKt.getApplicationContext();
        if (applicationContext == null) {
            return new Pair<>(0, 0);
        }
        try {
            DisplayMetrics displayMetrics = applicationContext.getResources().getDisplayMetrics();
            return new Pair<>(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
        } catch (Exception unused) {
            return new Pair<>(0, 0);
        }
    }

    public final int getScreenWidth() {
        Application applicationContext = AdSdkCoreKt.getApplicationContext();
        if (applicationContext == null) {
            return 0;
        }
        try {
            return applicationContext.getResources().getDisplayMetrics().widthPixels;
        } catch (Exception unused) {
            return 0;
        }
    }

    public final int getSdkInt() {
        return Build.VERSION.SDK_INT;
    }

    @NotNull
    public final String getSimCarrierCode() {
        String simOperator;
        Application applicationContext = AdSdkCoreKt.getApplicationContext();
        if (applicationContext == null) {
            return "";
        }
        try {
            Object systemService = applicationContext.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            return (telephonyManager == null || (simOperator = telephonyManager.getSimOperator()) == null) ? "" : simOperator;
        } catch (SecurityException | Exception unused) {
            return "";
        }
    }

    @NotNull
    public final String getUA() {
        Application applicationContext = AdSdkCoreKt.getApplicationContext();
        return applicationContext != null ? deviceUA.getSystemUserAgent(applicationContext) : "";
    }

    public final boolean isNetworkAvailable() {
        NetworkCapabilities networkCapabilities;
        try {
            Application applicationContext = AdSdkCoreKt.getApplicationContext();
            if (applicationContext == null) {
                return true;
            }
            Object systemService = applicationContext.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null) {
                return true;
            }
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasCapability(12);
        } catch (Throwable unused) {
            return true;
        }
    }

    public final void setDeviceId(@Nullable String str) {
        deviceId = str;
    }
}
