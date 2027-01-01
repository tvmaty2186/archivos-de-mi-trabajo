package com.aliyun.sls.android.core.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.aliyun.sls.android.core.SLSLog;
import com.aliyun.sls.android.core.utdid.Utdid;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class DeviceUtils {
    private static final String NETWORK_CLASS_2_G = "2G";
    private static final String NETWORK_CLASS_3_G = "3G";
    private static final String NETWORK_CLASS_4_G = "4G";
    public static final String NETWORK_CLASS_WIFI = "Wi-Fi";
    private static final String TAG = "DeviceUtils";
    private static String cpuName;
    private static final String NETWORK_CLASS_UNKNOWN = "Unknown";
    private static final String[] NETWORK_INFO_DEFAULT = {NETWORK_CLASS_UNKNOWN, NETWORK_CLASS_UNKNOWN};
    private static final String[] NETWORK_INFO = {NETWORK_CLASS_UNKNOWN, NETWORK_CLASS_UNKNOWN};
    private static String imsi = null;
    private static String imei = null;

    private DeviceUtils() {
    }

    public static String getAccessName(Context context) {
        return getNetworkType(context)[0];
    }

    public static String getAccessSubTypeName(Context context) {
        String[] networkType = getNetworkType(context);
        String str = networkType[0];
        return (networkType.length <= 1 || str == null || NETWORK_CLASS_WIFI.equals(str)) ? NETWORK_INFO_DEFAULT[1] : networkType[1];
    }

    public static String getCarrier(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getCountry() {
        try {
            return Locale.getDefault().getCountry();
        } catch (Exception e) {
            SLSLog.e(TAG, "get country error: " + e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0051 A[Catch: Exception -> 0x0054, TRY_LEAVE, TryCatch #7 {Exception -> 0x0054, blocks: (B:27:0x004c, B:29:0x0051), top: B:42:0x004c }] */
    public static String getCpuName() throws Throwable {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        String line;
        String str = cpuName;
        if (str != null) {
            return str;
        }
        try {
            try {
                fileReader = new FileReader("/proc/cpuinfo");
                try {
                    bufferedReader = new BufferedReader(fileReader);
                    do {
                        try {
                            line = bufferedReader.readLine();
                            if (line == null) {
                                fileReader.close();
                            }
                        } catch (IOException unused) {
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            if (bufferedReader != null) {
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                } catch (Exception unused2) {
                                    throw th;
                                }
                            } else if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            throw th;
                        }
                        bufferedReader.close();
                        return null;
                    } while (!line.contains("Hardware"));
                    String str2 = line.split(":")[1];
                    cpuName = str2;
                    try {
                        fileReader.close();
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                    return str2;
                } catch (IOException unused4) {
                    bufferedReader = null;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            } catch (Exception unused5) {
            }
        } catch (IOException unused6) {
            bufferedReader = null;
            fileReader = null;
        } catch (Throwable th4) {
            fileReader = null;
            th = th4;
            bufferedReader = null;
        }
    }

    public static String getLanguage() {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Exception e) {
            SLSLog.e(TAG, "get country error: " + e.getMessage());
            return null;
        }
    }

    private static String getNetworkClass(int i2) {
        switch (i2) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return NETWORK_CLASS_2_G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return NETWORK_CLASS_3_G;
            case 13:
            case 18:
                return NETWORK_CLASS_4_G;
            case 19:
            default:
                return NETWORK_CLASS_UNKNOWN;
            case 20:
                return "5G";
        }
    }

    @SuppressLint({"WrongConstant", "MissingPermission"})
    public static String[] getNetworkType(Context context) {
        if (context == null) {
            return NETWORK_INFO_DEFAULT;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return NETWORK_INFO_DEFAULT;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return NETWORK_INFO_DEFAULT;
            }
            if (activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    String[] strArr = NETWORK_INFO;
                    strArr[0] = NETWORK_CLASS_WIFI;
                    return strArr;
                }
                if (activeNetworkInfo.getType() == 0) {
                    String[] strArr2 = NETWORK_INFO;
                    strArr2[0] = getNetworkClass(activeNetworkInfo.getSubtype());
                    strArr2[1] = activeNetworkInfo.getSubtypeName();
                    return strArr2;
                }
            }
            return NETWORK_INFO_DEFAULT;
        } catch (Throwable unused) {
        }
    }

    public static String getResolution(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int i2 = displayMetrics.widthPixels;
            int i3 = displayMetrics.heightPixels;
            if (i2 > i3) {
                int i4 = i2 ^ i3;
                i3 ^= i4;
                i2 = i4 ^ i3;
            }
            return i3 + Marker.ANY_MARKER + i2;
        } catch (Exception e) {
            SLSLog.e(TAG, "DeviceUtils getResolution: error: " + e.getMessage());
            return NETWORK_CLASS_UNKNOWN;
        }
    }

    public static String getUtdid(Context context) {
        try {
            return Utdid.getInstance().getUtdid(context);
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean isRoot() {
        return RootUtil.isDeviceRooted();
    }
}
