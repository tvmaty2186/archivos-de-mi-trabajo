package com.cms.ad.sdk.device;

import android.app.Application;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import defpackage.cd1;
import defpackage.l2c;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0003J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0003J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0007J\b\u0010\u0015\u001a\u00020\u0014H\u0007J\b\u0010\u0016\u001a\u00020\u0005H\u0007J\b\u0010\u0017\u001a\u00020\u0005H\u0007J\b\u0010\u0018\u001a\u00020\u0014H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/cms/ad/sdk/device/NetworkManager;", "", "<init>", "()V", "TAG", "", "getNetworkType", "Lcom/cms/ad/sdk/device/NetworkManager$NetworkType;", "getCellularNetworkType", "connectivityManager", "Landroid/net/ConnectivityManager;", "network", "Landroid/net/Network;", "getNetworkTypeFromTelephony", "telephonyManager", "Landroid/telephony/TelephonyManager;", "getCellularNetworkTypeLegacy", "networkInfo", "Landroid/net/NetworkInfo;", "isWifiConnected", "", "isMobileConnected", "getNetworkTypeName", "getMobileNetworkSubType", "isFastNetwork", "NetworkType", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NetworkManager {

    @NotNull
    private final String TAG = "NetworkManager";

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/cms/ad/sdk/device/NetworkManager$NetworkType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "WIFI", "CELLULAR_2G", "CELLULAR_3G", "CELLULAR_4G", "CELLULAR_5G", "ETHERNET", "VPN", "NONE", "CELLULAR", "NULL", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum NetworkType {
        WIFI(1),
        CELLULAR_2G(2),
        CELLULAR_3G(3),
        CELLULAR_4G(4),
        CELLULAR_5G(5),
        ETHERNET(6),
        VPN(7),
        NONE(8),
        CELLULAR(9),
        NULL(0);

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
        private final int value;

        NetworkType(int i2) {
            this.value = i2;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkType.values().length];
            try {
                iArr[NetworkType.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkType.CELLULAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkType.CELLULAR_2G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NetworkType.CELLULAR_3G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NetworkType.CELLULAR_4G.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NetworkType.CELLULAR_5G.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NetworkType.ETHERNET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NetworkType.VPN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[NetworkType.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[NetworkType.NULL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final NetworkType getCellularNetworkType(ConnectivityManager connectivityManager, Network network) {
        Application applicationContext = AdSdkCoreKt.getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("phone") : null;
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        return telephonyManager == null ? NetworkType.CELLULAR : getNetworkTypeFromTelephony(telephonyManager);
    }

    private final NetworkType getCellularNetworkTypeLegacy(NetworkInfo networkInfo) {
        int subtype = networkInfo.getSubtype();
        if (subtype == 20) {
            return NetworkType.CELLULAR_5G;
        }
        switch (subtype) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return NetworkType.CELLULAR_2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return NetworkType.CELLULAR_3G;
            case 13:
                return NetworkType.CELLULAR_4G;
            default:
                return NetworkType.CELLULAR;
        }
    }

    private final NetworkType getNetworkTypeFromTelephony(TelephonyManager telephonyManager) {
        try {
            int dataNetworkType = Build.VERSION.SDK_INT >= 29 ? telephonyManager.getDataNetworkType() : telephonyManager.getNetworkType();
            if (dataNetworkType == 20) {
                return NetworkType.CELLULAR_5G;
            }
            switch (dataNetworkType) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return NetworkType.CELLULAR_2G;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return NetworkType.CELLULAR_3G;
                case 13:
                    return NetworkType.CELLULAR_4G;
                default:
                    return NetworkType.CELLULAR;
            }
        } catch (SecurityException unused) {
            return NetworkType.CELLULAR;
        } catch (Exception unused2) {
            return NetworkType.CELLULAR;
        }
    }

    @NotNull
    public final String getMobileNetworkSubType() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        if (!isMobileConnected()) {
            return "N/A";
        }
        Application applicationContext = AdSdkCoreKt.getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("connectivity") : null;
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return "Unknown";
        }
        return (Build.VERSION.SDK_INT < 29 || !networkCapabilities.hasCapability(11)) ? "Mobile" : "WiFi";
    }

    @NotNull
    public final NetworkType getNetworkType() {
        Application applicationContext = AdSdkCoreKt.getApplicationContext();
        if (applicationContext == null) {
            return NetworkType.NONE;
        }
        Object systemService = applicationContext.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null) {
            return NetworkType.NONE;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return NetworkType.NONE;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            return NetworkType.NONE;
        }
        if (networkCapabilities.hasTransport(1)) {
            return NetworkType.WIFI;
        }
        if (networkCapabilities.hasTransport(0)) {
            return getCellularNetworkType(connectivityManager, activeNetwork);
        }
        if (networkCapabilities.hasTransport(3)) {
            return NetworkType.ETHERNET;
        }
        return networkCapabilities.hasTransport(4) ? NetworkType.VPN : NetworkType.NONE;
    }

    @NotNull
    public final String getNetworkTypeName() {
        switch (WhenMappings.$EnumSwitchMapping$0[getNetworkType().ordinal()]) {
            case 1:
                return "WiFi";
            case 2:
                return "Mobile";
            case 3:
                return "2G";
            case 4:
                return "3G";
            case 5:
                return "4G";
            case 6:
                return "5G";
            case 7:
                return "Ethernet";
            case 8:
                return "VPN";
            case 9:
                return "None";
            case 10:
                return "Null";
            default:
                l2c.g();
                return null;
        }
    }

    public final boolean isFastNetwork() {
        NetworkType networkType = getNetworkType();
        if (networkType == NetworkType.WIFI || networkType == NetworkType.ETHERNET) {
            return true;
        }
        if (networkType != NetworkType.CELLULAR) {
            return false;
        }
        return cd1.i("4G", "5G").contains(getMobileNetworkSubType());
    }

    public final boolean isMobileConnected() {
        NetworkType networkType = getNetworkType();
        return networkType == NetworkType.CELLULAR || networkType == NetworkType.CELLULAR_2G || networkType == NetworkType.CELLULAR_3G || networkType == NetworkType.CELLULAR_4G || networkType == NetworkType.CELLULAR_5G;
    }

    public final boolean isWifiConnected() {
        return getNetworkType() == NetworkType.WIFI;
    }
}
