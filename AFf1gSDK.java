package com.appsflyer.internal;

import android.content.Context;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFf1gSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static long areAllFieldsValid = -1409163911305914L;
    private static int component2 = 0;
    private static int hashCode = 1;

    @NonNull
    private final AFf1eSDK AFAdRevenueData;

    @Nullable
    private volatile String component1;
    private volatile String component4;
    private long getMediationNetwork;

    @NonNull
    private final AFc1iSDK getMonetizationNetwork;
    Map<String, Object> getRevenue;
    private boolean getCurrencyIso4217Code = false;
    private volatile boolean component3 = false;

    public AFf1gSDK(@NonNull AFc1iSDK aFc1iSDK, @NonNull AFf1eSDK aFf1eSDK) {
        this.getMonetizationNetwork = aFc1iSDK;
        this.AFAdRevenueData = aFf1eSDK;
    }

    public static void AFAdRevenueData(Map<String, Object> map, AFc1pSDK aFc1pSDK) {
        int i2 = component2 + 59;
        hashCode = i2 % 128;
        if (i2 % 2 == 0) {
            AFk1ySDK.getMonetizationNetwork(aFc1pSDK.AFAdRevenueData);
            throw null;
        }
        int i3 = 0;
        if (AFk1ySDK.getMonetizationNetwork(aFc1pSDK.AFAdRevenueData)) {
            String strAFAdRevenueData = aFc1pSDK.AFAdRevenueData("com.appsflyer.security.uuid");
            if (AFk1ySDK.getMonetizationNetwork(strAFAdRevenueData)) {
                int i4 = component2 + 39;
                hashCode = i4 % 128;
                if (i4 % 2 == 0) {
                    AFc1pSDK.getMediationNetwork();
                    throw null;
                }
                strAFAdRevenueData = AFc1pSDK.getMediationNetwork();
                component2 = (hashCode + 31) % 128;
            }
            aFc1pSDK.AFAdRevenueData = strAFAdRevenueData.substring(0, 8);
        }
        String str = aFc1pSDK.AFAdRevenueData;
        try {
            Object[] objArr = new Object[1];
            a("鉸깲\uea5c♊扄븵免㘱爅踍쫶ۦ", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 15372, objArr);
            long j = Long.parseLong(String.valueOf(map.get(((String) objArr[0]).intern())));
            char[] charArray = str.toCharArray();
            int i5 = ((int) (j % 94)) + 33;
            while (i3 < charArray.length) {
                charArray[i3] = (char) (charArray[i3] ^ i5);
                i3++;
                hashCode = (component2 + 11) % 128;
            }
            map.put("sbid", new String(charArray));
        } catch (Exception e) {
            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "Exception occurred while generating sbid ", e);
        }
    }

    private static void a(String str, int i2, Object[] objArr) {
        int i3 = ($10 + 43) % 128;
        $11 = i3;
        Object charArray = str;
        if (str != null) {
            int i4 = i3 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 48 / 0;
                charArray = str.toCharArray();
            } else {
                charArray = str.toCharArray();
            }
        }
        char[] cArr = (char[]) charArray;
        AFk1mSDK aFk1mSDK = new AFk1mSDK();
        aFk1mSDK.getMediationNetwork = i2;
        int length = cArr.length;
        long[] jArr = new long[length];
        aFk1mSDK.AFAdRevenueData = 0;
        while (true) {
            int i6 = aFk1mSDK.AFAdRevenueData;
            if (i6 >= cArr.length) {
                break;
            }
            jArr[i6] = (((long) cArr[i6]) ^ (((long) i6) * ((long) aFk1mSDK.getMediationNetwork))) ^ (areAllFieldsValid ^ 6508216601014138719L);
            aFk1mSDK.AFAdRevenueData = i6 + 1;
        }
        char[] cArr2 = new char[length];
        aFk1mSDK.AFAdRevenueData = 0;
        while (true) {
            int i7 = aFk1mSDK.AFAdRevenueData;
            if (i7 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            } else {
                cArr2[i7] = (char) jArr[i7];
                aFk1mSDK.AFAdRevenueData = i7 + 1;
                $11 = ($10 + 33) % 128;
            }
        }
    }

    private long component3() {
        int i2 = hashCode + 3;
        int i3 = i2 % 128;
        component2 = i3;
        int i4 = i2 % 2;
        long j = this.getMediationNetwork;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        hashCode = i5 % 128;
        if (i5 % 2 != 0) {
            return j;
        }
        throw null;
    }

    private boolean component4() {
        int i2 = (hashCode + 69) % 128;
        component2 = i2;
        Map<String, Object> map = this.getRevenue;
        if (map == null) {
            return false;
        }
        int i3 = i2 + 105;
        hashCode = i3 % 128;
        if (i3 % 2 != 0) {
            return !map.isEmpty();
        }
        map.isEmpty();
        throw null;
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFf1gSDK aFf1gSDK = (AFf1gSDK) objArr[0];
        String str = (String) objArr[1];
        component2 = (hashCode + 65) % 128;
        aFf1gSDK.component1 = str;
        int i2 = hashCode + 39;
        component2 = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final void areAllFieldsValid() {
        int i2 = component2 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        hashCode = i2 % 128;
        this.getRevenue.put("ttr", Long.valueOf(i2 % 2 == 0 ? System.currentTimeMillis() % this.getMediationNetwork : System.currentTimeMillis() - this.getMediationNetwork));
        this.getRevenue.put("lvl_timestamp", Long.valueOf(component3()));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0070 A[Catch: Exception -> 0x007c, InvocationTargetException -> 0x007e, TRY_LEAVE, TryCatch #2 {InvocationTargetException -> 0x007e, Exception -> 0x007c, blocks: (B:18:0x0052, B:22:0x0070), top: B:50:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    @Nullable
    public final String getCurrencyIso4217Code(AFc1qSDK aFc1qSDK) {
        String str;
        boolean z = AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI, false);
        String monetizationNetwork = aFc1qSDK.getMonetizationNetwork("imeiCached", (String) null);
        if (z && AFk1ySDK.getMonetizationNetwork(this.component1)) {
            int i2 = component2 + 31;
            int i3 = i2 % 128;
            hashCode = i3;
            int i4 = i2 % 2;
            AFc1iSDK aFc1iSDK = this.getMonetizationNetwork;
            if (i4 == 0) {
                Context context = aFc1iSDK.getRevenue;
                throw null;
            }
            Context context2 = aFc1iSDK.getRevenue;
            if (context2 != null) {
                int i5 = i3 + 89;
                component2 = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 36 / 0;
                    if (getCurrencyIso4217Code(context2)) {
                        hashCode = (component2 + 25) % 128;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) context2.getSystemService("phone");
                            str = (String) telephonyManager.getClass().getMethod("getDeviceId", null).invoke(telephonyManager, null);
                            if (str == null) {
                                if (monetizationNetwork != null) {
                                    AFLogger.afDebugLog("use cached IMEI: ".concat(String.valueOf(monetizationNetwork)));
                                } else {
                                    monetizationNetwork = null;
                                }
                                str = monetizationNetwork;
                            }
                        } catch (InvocationTargetException e) {
                            if (monetizationNetwork != null) {
                                AFLogger.afDebugLog("use cached IMEI: ".concat(monetizationNetwork));
                            } else {
                                monetizationNetwork = null;
                            }
                            StringBuilder sb = new StringBuilder("WARNING: Can't collect IMEI because of missing permissions: ");
                            sb.append(e.getMessage());
                            AFLogger.afErrorLog(sb.toString(), e);
                        } catch (Exception e2) {
                            if (monetizationNetwork != null) {
                                AFLogger.afDebugLog("use cached IMEI: ".concat(monetizationNetwork));
                            } else {
                                monetizationNetwork = null;
                            }
                            StringBuilder sb2 = new StringBuilder("WARNING: Can't collect IMEI: other reason: ");
                            sb2.append(e2.getMessage());
                            AFLogger.afErrorLog(sb2.toString(), e2);
                            component2 = (hashCode + 1) % 128;
                        }
                    } else {
                        str = null;
                    }
                } else if (getCurrencyIso4217Code(context2)) {
                    hashCode = (component2 + 25) % 128;
                    TelephonyManager telephonyManager2 = (TelephonyManager) context2.getSystemService("phone");
                    str = (String) telephonyManager2.getClass().getMethod("getDeviceId", null).invoke(telephonyManager2, null);
                    if (str == null) {
                        if (monetizationNetwork != null) {
                            AFLogger.afDebugLog("use cached IMEI: ".concat(String.valueOf(monetizationNetwork)));
                        } else {
                            monetizationNetwork = null;
                        }
                        str = monetizationNetwork;
                    }
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
        } else if (this.component1 != null) {
            str = this.component1;
        } else {
            str = null;
        }
        if (AFk1ySDK.getMonetizationNetwork(str)) {
            AFLogger.afInfoLog("IMEI was not collected.");
            return null;
        }
        aFc1qSDK.getCurrencyIso4217Code("imeiCached", str);
        return str;
    }

    public final Map<String, Object> getMediationNetwork(Map<String, Object> map) {
        try {
            try {
                Object[] objArr = {map, this.getMonetizationNetwork.getRevenue};
                Map map2 = AFa1kSDK.e;
                Object declaredConstructor = map2.get(611220697);
                if (declaredConstructor == null) {
                    declaredConstructor = ((Class) AFa1kSDK.getMediationNetwork(TextUtils.indexOf("", "") + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, (char) (TextUtils.lastIndexOf("", '0', 0) + 1), 37 - (ViewConfiguration.getJumpTapTimeout() >> 16))).getDeclaredConstructor(Map.class, Context.class);
                    map2.put(611220697, declaredConstructor);
                }
                Map<String, Object> map3 = (Map) ((Constructor) declaredConstructor).newInstance(objArr);
                int i2 = hashCode + 75;
                component2 = i2 % 128;
                if (i2 % 2 == 0) {
                    return map3;
                }
                throw null;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        } catch (Throwable th2) {
            AFLogger.afErrorLogForExcManagerOnly("AFCksmV3: reflection init failed", th2);
            return new HashMap();
        }
    }

    @NonNull
    public final Map<String, Object> getMonetizationNetwork() {
        HashMap map = new HashMap();
        if (component4()) {
            component2 = (hashCode + 65) % 128;
            map.put("lvl", this.getRevenue);
        } else if (this.getCurrencyIso4217Code) {
            this.getRevenue = new HashMap();
            areAllFieldsValid();
            this.getRevenue.put("error", "pending LVL response");
            map.put("lvl", this.getRevenue);
            hashCode = (component2 + 95) % 128;
        }
        int i2 = component2 + 21;
        hashCode = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 90 / 0;
        }
        return map;
    }

    public final void getRevenue(boolean z) {
        hashCode = (component2 + 55) % 128;
        this.component3 = z;
        component2 = (hashCode + 5) % 128;
    }

    public final boolean getRevenue() {
        return ((Boolean) getMediationNetwork(new Object[]{this}, -1751728865, 1751728866, System.identityHashCode(this))).booleanValue();
    }

    public final Map<String, Object> getMonetizationNetwork(Map<String, Object> map) {
        AFc1gSDK aFc1gSDK = new AFc1gSDK(map, this.getMonetizationNetwork.getRevenue);
        int i2 = component2 + 45;
        hashCode = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 34 / 0;
        }
        return aFc1gSDK;
    }

    public static /* synthetic */ Object getMediationNetwork(Object[] objArr, int i2, int i3, int i4) {
        int i5 = (i3 * TTAdConstant.DOWNLOAD_URL_CODE) + (i2 * (-813));
        int i6 = ~i3;
        int i7 = ~(i6 | i2);
        int i8 = ~(i2 | i4);
        int i9 = ((i7 | i8) * (-814)) + i5;
        int i10 = ~(i6 | (~i4));
        int i11 = ~i2;
        int i12 = ~(i11 | i3);
        int i13 = (((~(i11 | i4)) | i12 | (~(i3 | i4))) * TTAdConstant.DOWNLOAD_APP_INFO_CODE) + ((i10 | i12 | i8) * TTAdConstant.DOWNLOAD_APP_INFO_CODE) + i9;
        if (i13 == 1) {
            return AFAdRevenueData(objArr);
        }
        if (i13 != 2) {
            return getRevenue(objArr);
        }
        AFf1gSDK aFf1gSDK = (AFf1gSDK) objArr[0];
        AFc1pSDK aFc1pSDK = (AFc1pSDK) objArr[1];
        aFf1gSDK.getMediationNetwork = System.currentTimeMillis();
        aFf1gSDK.getCurrencyIso4217Code = aFf1gSDK.AFAdRevenueData.getMonetizationNetwork(aFf1gSDK.getMediationNetwork(aFc1pSDK), aFf1gSDK.getMonetizationNetwork.getRevenue, new AFf1eSDK.AFa1vSDK() { // from class: com.appsflyer.internal.AFf1gSDK.5
            @Override // com.appsflyer.internal.AFf1eSDK.AFa1vSDK
            public final void getMonetizationNetwork(@NonNull String str, @NonNull String str2) {
                AFf1gSDK.this.getRevenue = new ConcurrentHashMap();
                AFf1gSDK.this.getRevenue.put("signedData", str);
                AFf1gSDK.this.getRevenue.put(InAppPurchaseMetaData.KEY_SIGNATURE, str2);
                AFf1gSDK.this.areAllFieldsValid();
                AFLogger.afInfoLog("Successfully retrieved Google LVL data.");
            }

            @Override // com.appsflyer.internal.AFf1eSDK.AFa1vSDK
            public final void getMonetizationNetwork(String str, Exception exc) {
                AFf1gSDK.this.getRevenue = new ConcurrentHashMap();
                String message = exc.getMessage();
                if (message == null) {
                    message = "unknown";
                }
                AFf1gSDK.this.areAllFieldsValid();
                AFf1gSDK.this.getRevenue.put("error", message);
                AFLogger.afErrorLog(str, exc, true, true, false);
            }
        });
        hashCode = (component2 + 21) % 128;
        return null;
    }

    public final boolean getMediationNetwork() {
        int i2 = component2 + 15;
        hashCode = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.getCurrencyIso4217Code;
        if (i3 == 0) {
            throw null;
        }
        if (z && !component4()) {
            return true;
        }
        hashCode = (component2 + 25) % 128;
        return false;
    }

    private long getMediationNetwork(AFc1pSDK aFc1pSDK) {
        StringBuilder sb = new StringBuilder();
        sb.append(AFb1iSDK.getMediationNetwork(aFc1pSDK.getMediationNetwork));
        sb.append(component3());
        long jAFAdRevenueData = AFj1cSDK.AFAdRevenueData(AFj1cSDK.getMonetizationNetwork(sb.toString()));
        int i2 = component2 + 25;
        hashCode = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 1 / 0;
        }
        return jAFAdRevenueData;
    }

    public final void getMediationNetwork(@NonNull String str) {
        getMediationNetwork(new Object[]{this, str}, -1841651980, 1841651980, System.identityHashCode(this));
    }

    @Nullable
    public final String AFAdRevenueData() {
        component2 = (hashCode + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        String str = this.component1;
        component2 = (hashCode + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        return str;
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        AFf1gSDK aFf1gSDK = (AFf1gSDK) objArr[0];
        int i2 = component2 + 77;
        hashCode = i2 % 128;
        int i3 = i2 % 2;
        boolean z = aFf1gSDK.component3;
        if (i3 != 0) {
            return Boolean.valueOf(z);
        }
        throw null;
    }

    public final void getCurrencyIso4217Code(String str) {
        component2 = (hashCode + 21) % 128;
        this.component4 = str;
        int i2 = hashCode + 87;
        component2 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Nullable
    public final String getCurrencyIso4217Code() {
        component2 = (hashCode + 89) % 128;
        String str = this.component4;
        int i2 = hashCode + 3;
        component2 = i2 % 128;
        if (i2 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static void getCurrencyIso4217Code(AFh1rSDK aFh1rSDK) {
        try {
            new AFb1sSDK(aFh1rSDK).afInfoLog();
            hashCode = (component2 + 5) % 128;
        } catch (Exception e) {
            AFLogger.afErrorLogForExcManagerOnly("native: reflection init failed", e);
        }
    }

    private static boolean getCurrencyIso4217Code(Context context) {
        hashCode = (component2 + 113) % 128;
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            return true;
        }
        int i2 = component2 + 75;
        hashCode = i2 % 128;
        if (i2 % 2 == 0) {
            if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
                return true;
            }
        } else if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
            return true;
        }
        int i3 = component2 + 105;
        hashCode = i3 % 128;
        if (i3 % 2 != 0) {
            AFa1tSDK.getRevenue();
            return !AFa1tSDK.getRevenue(context);
        }
        AFa1tSDK.getRevenue();
        AFa1tSDK.getRevenue(context);
        throw null;
    }

    public final void getCurrencyIso4217Code(AFc1pSDK aFc1pSDK) {
        getMediationNetwork(new Object[]{this, aFc1pSDK}, -344125197, 344125199, System.identityHashCode(this));
    }
}
