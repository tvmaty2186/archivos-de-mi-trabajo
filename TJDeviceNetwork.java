package com.tapjoy;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Locale;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b$\bÆ\u0002\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\"\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\"\u0010\u001d\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR\"\u0010!\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\"\u0010%\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\b¨\u0006&"}, d2 = {"Lcom/tapjoy/TJDeviceNetwork;", "", "", "a", "Ljava/lang/String;", "getCarrierName", "()Ljava/lang/String;", "setCarrierName", "(Ljava/lang/String;)V", "carrierName", "b", "getCarrierNameSim", "setCarrierNameSim", "carrierNameSim", "c", "getCarrierCountryCode", "setCarrierCountryCode", "carrierCountryCode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getMobileCountryCode", "setMobileCountryCode", "mobileCountryCode", "e", "getMobileNetworkCode", "setMobileNetworkCode", "mobileNetworkCode", "f", "getConnectionType", "setConnectionType", "connectionType", "g", "getConnectionSubType", "setConnectionSubType", "connectionSubType", "h", "getDeviceCountrySIM", "setDeviceCountrySIM", "deviceCountrySIM", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJDeviceNetwork {

    @NotNull
    public static final TJDeviceNetwork INSTANCE = new TJDeviceNetwork();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static String carrierName = "";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static String carrierNameSim = "";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static String carrierCountryCode = "";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static String mobileCountryCode = "";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static String mobileNetworkCode = "";

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static String connectionType = "";

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static String connectionSubType = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static String deviceCountrySIM = "";

    static {
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null) {
            c(context);
            connectionType = b(context);
            connectionSubType = a(context);
        }
    }

    public static String a(Context context) {
        String str = "";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                String subtypeName = activeNetworkInfo != null ? activeNetworkInfo.getSubtypeName() : null;
                if (subtypeName != null) {
                    str = subtypeName;
                }
                TapjoyLog.d("connection_sub_type: ".concat(str));
            }
            return str;
        } catch (Exception e) {
            TapjoyLog.d("getConnectionSubType error: " + e);
            return str;
        }
    }

    public static String b(Context context) {
        Network activeNetwork;
        String str = "";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                str = (networkCapabilities == null || !networkCapabilities.hasTransport(1)) ? TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE : TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI;
                TapjoyLog.d("connectivity: " + (networkCapabilities != null ? networkCapabilities.toString() : null));
                TapjoyLog.d("connection_type: ".concat(str));
            }
            return str;
        } catch (Exception e) {
            TapjoyLog.d("getConnectionType error: " + e);
            return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    public static void c(Context context) {
        String upperCase;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            try {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                networkOperatorName.getClass();
                carrierName = networkOperatorName;
                String simOperatorName = telephonyManager.getSimOperatorName();
                simOperatorName.getClass();
                carrierNameSim = simOperatorName;
                String networkCountryIso = telephonyManager.getNetworkCountryIso();
                networkCountryIso.getClass();
                carrierCountryCode = networkCountryIso;
                String networkOperator = telephonyManager.getNetworkOperator();
                if (networkOperator != null && (networkOperator.length() == 5 || networkOperator.length() == 6)) {
                    mobileCountryCode = networkOperator.substring(0, 3);
                    mobileNetworkCode = networkOperator.substring(3);
                }
                String simCountryIso = telephonyManager.getSimCountryIso();
                if (simCountryIso != null) {
                    Locale locale = Locale.US;
                    locale.getClass();
                    upperCase = simCountryIso.toUpperCase(locale);
                    upperCase.getClass();
                    if (upperCase == null) {
                        upperCase = "";
                    }
                } else {
                    upperCase = "";
                }
                deviceCountrySIM = upperCase;
            } catch (SecurityException unused) {
                TapjoyLog.d("Error accessing network operator info");
            } catch (Exception e) {
                TapjoyLog.d("Error getting carrier info: " + e.getMessage());
            }
        }
    }

    @NotNull
    public final String getCarrierCountryCode() {
        return carrierCountryCode;
    }

    @NotNull
    public final String getCarrierName() {
        return carrierName;
    }

    @NotNull
    public final String getCarrierNameSim() {
        return carrierNameSim;
    }

    @NotNull
    public final String getConnectionSubType() {
        return connectionSubType;
    }

    @NotNull
    public final String getConnectionType() {
        return connectionType;
    }

    @NotNull
    public final String getDeviceCountrySIM() {
        return deviceCountrySIM;
    }

    @NotNull
    public final String getMobileCountryCode() {
        return mobileCountryCode;
    }

    @NotNull
    public final String getMobileNetworkCode() {
        return mobileNetworkCode;
    }

    public final void setCarrierCountryCode(@NotNull String str) {
        str.getClass();
        carrierCountryCode = str;
    }

    public final void setCarrierName(@NotNull String str) {
        str.getClass();
        carrierName = str;
    }

    public final void setCarrierNameSim(@NotNull String str) {
        str.getClass();
        carrierNameSim = str;
    }

    public final void setConnectionSubType(@NotNull String str) {
        str.getClass();
        connectionSubType = str;
    }

    public final void setConnectionType(@NotNull String str) {
        str.getClass();
        connectionType = str;
    }

    public final void setDeviceCountrySIM(@NotNull String str) {
        str.getClass();
        deviceCountrySIM = str;
    }

    public final void setMobileCountryCode(@NotNull String str) {
        str.getClass();
        mobileCountryCode = str;
    }

    public final void setMobileNetworkCode(@NotNull String str) {
        str.getClass();
        mobileNetworkCode = str;
    }
}
