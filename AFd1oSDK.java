package com.appsflyer.internal;

import android.graphics.Color;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.services.core.di.ServiceProvider;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.k5c;
import defpackage.qub;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFd1oSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static String AFAdRevenueData = null;
    private static int areAllFieldsValid = 0;
    private static char[] component1 = null;
    private static int component3 = 1;
    public static String getMonetizationNetwork;
    private final AFj1fSDK component2;
    private final AFe1zSDK component4;
    private final AFc1pSDK getCurrencyIso4217Code;
    private final AFd1lSDK getMediationNetwork;
    private final AppsFlyerProperties getRevenue;

    static {
        getMediationNetwork();
        getMonetizationNetwork = "https://%sgcdsdk.%s/install_data/v5.0/";
        AFAdRevenueData = "https://%sonelink.%s/shortlink-sdk/v2";
        int i2 = areAllFieldsValid + 51;
        component3 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public AFd1oSDK(AFd1lSDK aFd1lSDK, AFc1pSDK aFc1pSDK, AppsFlyerProperties appsFlyerProperties, AFe1zSDK aFe1zSDK, AFj1fSDK aFj1fSDK) {
        this.getMediationNetwork = aFd1lSDK;
        this.getCurrencyIso4217Code = aFc1pSDK;
        this.getRevenue = appsFlyerProperties;
        this.component4 = aFe1zSDK;
        this.component2 = aFj1fSDK;
    }

    private static void a(boolean z, int[] iArr, String str, Object[] objArr) throws UnsupportedEncodingException {
        String str2 = str;
        Object obj = str2;
        if (str2 != null) {
            $11 = ($10 + 11) % 128;
            byte[] bytes = str2.getBytes("ISO-8859-1");
            $10 = ($11 + 113) % 128;
            obj = bytes;
        }
        byte[] bArr = (byte[]) obj;
        AFk1jSDK aFk1jSDK = new AFk1jSDK();
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        char[] cArr = component1;
        if (cArr != null) {
            $10 = ($11 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            for (int i6 = 0; i6 < length; i6++) {
                $10 = ($11 + 57) % 128;
                cArr2[i6] = (char) (((long) cArr[i6]) ^ 5907302357956236906L);
            }
            cArr = cArr2;
        }
        char[] cArr3 = new char[i3];
        System.arraycopy(cArr, i2, cArr3, 0, i3);
        if (bArr != null) {
            char[] cArr4 = new char[i3];
            aFk1jSDK.AFAdRevenueData = 0;
            $11 = ($10 + 95) % 128;
            char c = 0;
            while (true) {
                int i7 = aFk1jSDK.AFAdRevenueData;
                if (i7 >= i3) {
                    break;
                }
                int i8 = ($10 + 35) % 128;
                $11 = i8;
                if (bArr[i7] == 1) {
                    int i9 = i8 + 19;
                    $10 = i9 % 128;
                    if (i9 % 2 != 0) {
                        cArr4[i7] = (char) (((cArr3[i7] << 2) >>> 1) << c);
                    } else {
                        cArr4[i7] = (char) (((cArr3[i7] * 2) + 1) - c);
                    }
                } else {
                    cArr4[i7] = (char) ((cArr3[i7] * 2) - c);
                }
                c = cArr4[i7];
                aFk1jSDK.AFAdRevenueData = i7 + 1;
            }
            cArr3 = cArr4;
        }
        if (i5 > 0) {
            char[] cArr5 = new char[i3];
            System.arraycopy(cArr3, 0, cArr5, 0, i3);
            int i10 = i3 - i5;
            System.arraycopy(cArr5, 0, cArr3, i10, i5);
            System.arraycopy(cArr5, i5, cArr3, 0, i10);
        }
        if (z) {
            char[] cArr6 = new char[i3];
            aFk1jSDK.AFAdRevenueData = 0;
            while (true) {
                int i11 = aFk1jSDK.AFAdRevenueData;
                if (i11 >= i3) {
                    break;
                }
                cArr6[i11] = cArr3[(i3 - i11) - 1];
                aFk1jSDK.AFAdRevenueData = i11 + 1;
                $11 = ($10 + 67) % 128;
            }
            cArr3 = cArr6;
        }
        if (i4 > 0) {
            int i12 = $10 + 13;
            $11 = i12 % 128;
            if (i12 % 2 == 0) {
                aFk1jSDK.AFAdRevenueData = 1;
            } else {
                aFk1jSDK.AFAdRevenueData = 0;
            }
            while (true) {
                int i13 = aFk1jSDK.AFAdRevenueData;
                if (i13 >= i3) {
                    break;
                }
                $11 = ($10 + 93) % 128;
                cArr3[i13] = (char) (cArr3[i13] - iArr[2]);
                aFk1jSDK.AFAdRevenueData = i13 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) throws UnsupportedEncodingException {
        AFd1oSDK aFd1oSDK = (AFd1oSDK) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        UUID uuid = (UUID) objArr[3];
        String str3 = (String) objArr[4];
        String string = uuid.toString();
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(AFAdRevenueData, AppsFlyerLib.getInstance().getHostPrefix(), AFa1tSDK.getRevenue().getHostName()));
        sb.append("/");
        sb.append(str);
        sb.append("?id=");
        sb.append(str2);
        String string2 = sb.toString();
        Map<String, Object> mapAFAdRevenueData = aFd1oSDK.AFAdRevenueData();
        String strValueOf = String.valueOf(mapAFAdRevenueData.get("build_number"));
        HashMap map = new HashMap();
        map.put("Af-UUID", uuid.toString());
        map.put("Af-Meta-Sdk-Ver", strValueOf);
        map.put("Af-Meta-Counter", String.valueOf(mapAFAdRevenueData.get("counter")));
        map.put("Af-Meta-Model", String.valueOf(mapAFAdRevenueData.get("model")));
        map.put("Af-Meta-Platform", String.valueOf(mapAFAdRevenueData.get("platformextension")));
        map.put("Af-Meta-System-Version", String.valueOf(mapAFAdRevenueData.get(ServiceProvider.NAMED_SDK)));
        Object[] objArr2 = new Object[1];
        a(false, new int[]{0, 12, 0, 9}, "\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001", objArr2);
        map.put(((String) objArr2[0]).intern(), getRevenue(str3, string, "GET", string, str, str2, strValueOf));
        AFd1nSDK aFd1nSDK = (AFd1nSDK) getMediationNetwork(new Object[]{aFd1oSDK, new AFd1cSDK(string2, null, "GET", map, false), new AFd1dSDK()}, 278489626, -278489625, System.identityHashCode(aFd1oSDK));
        int i2 = areAllFieldsValid + 35;
        component3 = i2 % 128;
        if (i2 % 2 != 0) {
            return aFd1nSDK;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x010f  */
    @Nullable
    public final AFd1nSDK<String> AFAdRevenueData(AFh1rSDK aFh1rSDK, String str, AFc1iSDK aFc1iSDK) {
        String monetizationNetwork;
        String monetizationNetwork2;
        try {
            Object[] objArr = {aFh1rSDK, str, aFc1iSDK};
            Map map = AFa1kSDK.e;
            Object method = map.get(-1609157430);
            if (method == null) {
                method = ((Class) AFa1kSDK.getMediationNetwork(197 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), TextUtils.lastIndexOf("", '0', 0, 0) + 38)).getMethod("getMonetizationNetwork", AFh1rSDK.class, String.class, AFc1iSDK.class);
                map.put(-1609157430, method);
            }
            byte[] bArr = (byte[]) ((Method) method).invoke(null, objArr);
            areAllFieldsValid = (component3 + 87) % 128;
            AFj1fSDK aFj1fSDK = this.component2;
            aFh1rSDK.getClass();
            boolean mediationNetwork = aFh1rSDK.getMediationNetwork();
            boolean z = aFh1rSDK instanceof AFh1lSDK;
            boolean z2 = aFh1rSDK instanceof AFh1jSDK;
            boolean z3 = aFh1rSDK instanceof AFh1kSDK;
            boolean z4 = aFh1rSDK instanceof AFi1zSDK;
            boolean z5 = aFh1rSDK instanceof AFh1gSDK;
            boolean z6 = aFh1rSDK instanceof AFg1wSDK;
            if (!(aFh1rSDK instanceof AFh1eSDK)) {
                if (z3) {
                    monetizationNetwork = aFj1fSDK.getMediationNetwork.getMonetizationNetwork(AFj1fSDK.getRevenue);
                } else {
                    int i2 = component3;
                    int i3 = (i2 + 29) % 128;
                    areAllFieldsValid = i3;
                    if (z2) {
                        monetizationNetwork = aFj1fSDK.getMediationNetwork.getMonetizationNetwork(AFj1fSDK.getRevenue);
                    } else if (z) {
                        monetizationNetwork = aFj1fSDK.getMediationNetwork.getMonetizationNetwork(AFj1fSDK.getCurrencyIso4217Code);
                    } else if (z4) {
                        monetizationNetwork = aFj1fSDK.getMediationNetwork.getMonetizationNetwork(AFj1fSDK.component2);
                    } else if (z5) {
                        areAllFieldsValid = (i2 + 59) % 128;
                        monetizationNetwork2 = aFj1fSDK.getMediationNetwork.getMonetizationNetwork("https://%ssdk-services.%s/validate-android-signature");
                    } else if (z6) {
                        int i4 = i3 + 35;
                        component3 = i4 % 128;
                        if (i4 % 2 == 0) {
                            int i5 = 54 / 0;
                            monetizationNetwork = aFj1fSDK.getMediationNetwork.getMonetizationNetwork(AFj1fSDK.component3);
                        } else {
                            monetizationNetwork = aFj1fSDK.getMediationNetwork.getMonetizationNetwork(AFj1fSDK.component3);
                        }
                    } else if (mediationNetwork) {
                        monetizationNetwork = aFh1rSDK.component2 < 2 ? aFj1fSDK.getMediationNetwork.getMonetizationNetwork(AFj1fSDK.getMonetizationNetwork) : aFj1fSDK.getMediationNetwork.getMonetizationNetwork(AFj1fSDK.component1);
                    } else {
                        monetizationNetwork = aFj1fSDK.getMediationNetwork.getMonetizationNetwork(AFj1fSDK.areAllFieldsValid);
                    }
                }
                return (AFd1nSDK) getMediationNetwork(new Object[]{this, new AFd1cSDK(monetizationNetwork2, bArr, "POST", Collections.EMPTY_MAP, aFh1rSDK.getRevenue()), new AFd1eSDK()}, 278489626, -278489625, System.identityHashCode(this));
            }
            int i6 = areAllFieldsValid + 37;
            component3 = i6 % 128;
            if (i6 % 2 == 0) {
                aFj1fSDK.getMediationNetwork.getMonetizationNetwork("https://%spia.%s/api/v1.0/pia-android-event?app_id=");
                throw null;
            }
            monetizationNetwork = aFj1fSDK.getMediationNetwork.getMonetizationNetwork("https://%spia.%s/api/v1.0/pia-android-event?app_id=");
            monetizationNetwork2 = aFj1fSDK.getMediationNetwork(AFj1fSDK.getCurrencyIso4217Code(aFj1fSDK.getRevenue(monetizationNetwork), z), z6);
            return (AFd1nSDK) getMediationNetwork(new Object[]{this, new AFd1cSDK(monetizationNetwork2, bArr, "POST", Collections.EMPTY_MAP, aFh1rSDK.getRevenue()), new AFd1eSDK()}, 278489626, -278489625, System.identityHashCode(this));
        } catch (Throwable th) {
            try {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            } catch (Throwable th2) {
                AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "AFFinalizer: reflection init failed.", th2, false, false);
                return null;
            }
        }
    }

    @Nullable
    public final AFd1mSDK getCurrencyIso4217Code(Map<String, Object> map, String str) {
        areAllFieldsValid = (component3 + 67) % 128;
        try {
            try {
                Object[] objArr = {map, str};
                Map map2 = AFa1kSDK.e;
                Object method = map2.get(-1143370329);
                if (method == null) {
                    method = ((Class) AFa1kSDK.getMediationNetwork(196 - Color.red(0), (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), 37 - (ViewConfiguration.getMaximumFlingVelocity() >> 16))).getMethod("getMonetizationNetwork", Map.class, String.class);
                    map2.put(-1143370329, method);
                }
                byte[] bArr = (byte[]) ((Method) method).invoke(null, objArr);
                if (bArr == null) {
                    AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "AFFinalizer: failed to create bytes.", new IllegalArgumentException("Failed to create bytes from proxyData, bytes are null"), false, false);
                    return null;
                }
                areAllFieldsValid = (component3 + 105) % 128;
                return new AFd1mSDK(this.getCurrencyIso4217Code, bArr);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        } catch (Throwable th2) {
            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "AFFinalizer: reflection init failed.", th2, false, false);
            return null;
        }
    }

    @Nullable
    public final AFd1nSDK<String> getMonetizationNetwork(Map<String, Object> map, String str, @Nullable String str2) {
        String monetizationNetwork;
        try {
            Object[] objArr = {map, str};
            Map map2 = AFa1kSDK.e;
            Object method = map2.get(-1143370329);
            if (method == null) {
                method = ((Class) AFa1kSDK.getMediationNetwork((ViewConfiguration.getLongPressTimeout() >> 16) + 196, (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 38 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)))).getMethod("getMonetizationNetwork", Map.class, String.class);
                map2.put(-1143370329, method);
            }
            byte[] bArr = (byte[]) ((Method) method).invoke(null, objArr);
            component3 = (areAllFieldsValid + 39) % 128;
            AFj1fSDK aFj1fSDK = this.component2;
            if (str2 == null || str2.length() == 0 || new Regex("4.?(\\d+)?.?(\\d+)").matches(str2) || new Regex("3.?(\\d+)?.?(\\d+)").matches(str2)) {
                int i2 = areAllFieldsValid + 1;
                component3 = i2 % 128;
                if (i2 % 2 == 0) {
                    aFj1fSDK.getMediationNetwork.getMonetizationNetwork("https://%sviap.%s/api/v1/android/validate_purchase?app_id=");
                    throw null;
                }
                monetizationNetwork = aFj1fSDK.getMediationNetwork.getMonetizationNetwork("https://%sviap.%s/api/v1/android/validate_purchase?app_id=");
            } else {
                monetizationNetwork = aFj1fSDK.getMediationNetwork.getMonetizationNetwork("https://%sviap.%s/api/v1/android/validate_purchase_v2?app_id=");
            }
            return (AFd1nSDK) getMediationNetwork(new Object[]{this, new AFd1cSDK(aFj1fSDK.getMediationNetwork(aFj1fSDK.getRevenue(monetizationNetwork), false), bArr, "POST", Collections.EMPTY_MAP, true), new AFd1eSDK()}, 278489626, -278489625, System.identityHashCode(this));
        } catch (Throwable th) {
            try {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            } catch (Throwable th2) {
                AFLogger.INSTANCE.e(AFg1cSDK.ENGAGEMENT, "AFFinalizer: reflection init failed.", th2, false, false);
                return null;
            }
        }
    }

    public final AFd1nSDK<String> getRevenue(@NonNull String str, @NonNull Map<String, String> map, @Nullable String str2, @NonNull UUID uuid, @NonNull String str3) throws UnsupportedEncodingException {
        String string = uuid.toString();
        HashMap mapM = k5c.m("ttl", "-1", "uuid", string);
        mapM.put("data", map);
        mapM.put("meta", AFAdRevenueData());
        if (str2 != null) {
            areAllFieldsValid = (component3 + 107) % 128;
            mapM.put("brand_domain", str2);
            component3 = (areAllFieldsValid + 77) % 128;
        }
        String string2 = AFg1lSDK.getCurrencyIso4217Code(mapM).toString();
        HashMap map2 = new HashMap();
        Object[] objArr = new Object[1];
        a(false, new int[]{0, 12, 0, 9}, "\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001", objArr);
        map2.put(((String) objArr[0]).intern(), getRevenue(str3, string, "POST", string2));
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(AFAdRevenueData, AppsFlyerLib.getInstance().getHostPrefix(), AFa1tSDK.getRevenue().getHostName()));
        sb.append("/");
        sb.append(str);
        return getMonetizationNetwork(new AFd1cSDK(sb.toString(), string2.getBytes(Charset.defaultCharset()), "POST", map2, false), (AFe1ySDK) new AFd1eSDK(), true);
    }

    public final AFd1nSDK<Map<String, Object>> getCurrencyIso4217Code(String str, String str2) {
        AFd1nSDK<Map<String, Object>> aFd1nSDK = (AFd1nSDK) getMediationNetwork(new Object[]{this, AFd1fSDK.getMonetizationNetwork(this.getCurrencyIso4217Code.getRevenue.getRevenue.getPackageName(), AFb1iSDK.getMediationNetwork(this.getCurrencyIso4217Code.getMediationNetwork), str, str2), new AFd1iSDK()}, 278489626, -278489625, System.identityHashCode(this));
        int i2 = areAllFieldsValid + 43;
        component3 = i2 % 128;
        if (i2 % 2 != 0) {
            return aFd1nSDK;
        }
        throw null;
    }

    public final AFd1nSDK<Map<String, String>> getCurrencyIso4217Code(@NonNull String str, @NonNull String str2, @NonNull UUID uuid, @NonNull String str3) {
        return (AFd1nSDK) getMediationNetwork(new Object[]{this, str, str2, uuid, str3}, -2120902181, 2120902181, System.identityHashCode(this));
    }

    @NonNull
    public final AFd1nSDK<AFi1wSDK> getRevenue(boolean z, boolean z2, @NonNull String str, int i2) {
        String str2;
        String str3;
        AFe1zSDK aFe1zSDK = this.component4;
        str.getClass();
        if (z) {
            str2 = AFe1zSDK.getMonetizationNetwork;
            areAllFieldsValid = (component3 + 101) % 128;
        } else {
            str2 = AFe1zSDK.getRevenue;
        }
        String str4 = "";
        if (!z2) {
            str3 = "";
        } else {
            int i3 = areAllFieldsValid + 57;
            component3 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 43 / 0;
            }
            str3 = "stg";
        }
        if (AFe1zSDK.getCurrencyIso4217Code()) {
            component3 = (areAllFieldsValid + 37) % 128;
            str4 = (String) aFe1zSDK.getCurrencyIso4217Code.getValue();
        }
        AFd1cSDK aFd1cSDK = new AFd1cSDK(String.format(str2, Arrays.copyOf(new Object[]{str4, str3, aFe1zSDK.getMonetizationNetwork(), str}, 4)), "GET");
        aFd1cSDK.component4 = 1500;
        return (AFd1nSDK) getMediationNetwork(new Object[]{this, aFd1cSDK, new AFd1bSDK()}, 278489626, -278489625, System.identityHashCode(this));
    }

    public final AFd1nSDK<String> getRevenue(AFh1mSDK aFh1mSDK) {
        AFd1nSDK<String> aFd1nSDK = (AFd1nSDK) getMediationNetwork(new Object[]{this, new AFd1cSDK(aFh1mSDK.component1, aFh1mSDK.AFAdRevenueData(), "POST", Collections.EMPTY_MAP, true), new AFd1eSDK()}, 278489626, -278489625, System.identityHashCode(this));
        int i2 = component3 + 109;
        areAllFieldsValid = i2 % 128;
        if (i2 % 2 == 0) {
            return aFd1nSDK;
        }
        throw null;
    }

    @Nullable
    public final AFd1nSDK<String> getRevenue(Map<String, Object> map, String str) {
        try {
            Object[] objArr = {map, str};
            Map map2 = AFa1kSDK.e;
            Object method = map2.get(-1143370329);
            if (method == null) {
                method = ((Class) AFa1kSDK.getMediationNetwork(TextUtils.indexOf("", "", 0, 0) + 196, (char) KeyEvent.normalizeMetaState(0), 37 - TextUtils.indexOf("", "", 0, 0))).getMethod("getMonetizationNetwork", Map.class, String.class);
                map2.put(-1143370329, method);
            }
            byte[] bArr = (byte[]) ((Method) method).invoke(null, objArr);
            areAllFieldsValid = (component3 + 103) % 128;
            AFj1fSDK aFj1fSDK = this.component2;
            AFd1nSDK<String> aFd1nSDK = (AFd1nSDK) getMediationNetwork(new Object[]{this, new AFd1cSDK(aFj1fSDK.getRevenue(aFj1fSDK.getMediationNetwork.getMonetizationNetwork("https://%svalidate-and-log.%s/api/v4.0/android/subscription/validateAndLog?app_id=")), bArr, "POST", Collections.EMPTY_MAP, true), new AFd1eSDK()}, 278489626, -278489625, System.identityHashCode(this));
            areAllFieldsValid = (component3 + 81) % 128;
            return aFd1nSDK;
        } catch (Throwable th) {
            try {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            } catch (Throwable th2) {
                AFLogger.INSTANCE.e(AFg1cSDK.PURCHASE_VALIDATION, "AFFinalizer: reflection init failed.", th2, false, false);
                return null;
            }
        }
    }

    private static String getRevenue(String str, String str2, String... strArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
        arrayList.add(1, "v2");
        String strJoin = TextUtils.join("\u2063", (String[]) arrayList.toArray(new String[0]));
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append("v2");
        String currencyIso4217Code = AFj1cSDK.getCurrencyIso4217Code(strJoin, sb.toString());
        int i2 = areAllFieldsValid + 103;
        component3 = i2 % 128;
        if (i2 % 2 != 0) {
            return currencyIso4217Code;
        }
        throw null;
    }

    private boolean getRevenue() {
        int i2 = component3 + 43;
        areAllFieldsValid = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerProperties appsFlyerProperties = this.getRevenue;
        if (i3 == 0 ? !appsFlyerProperties.getBoolean(AppsFlyerProperties.HTTP_CACHE, true) : !appsFlyerProperties.getBoolean(AppsFlyerProperties.HTTP_CACHE, false)) {
            return true;
        }
        areAllFieldsValid = (component3 + 91) % 128;
        return false;
    }

    @Nullable
    public final AFd1nSDK<String> getRevenue(Map<String, Object> map, String str, @Nullable String str2) {
        return (AFd1nSDK) getMediationNetwork(new Object[]{this, map, str, str2}, 197630860, -197630858, System.identityHashCode(this));
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFd1oSDK aFd1oSDK = (AFd1oSDK) objArr[0];
        AFd1cSDK aFd1cSDK = (AFd1cSDK) objArr[1];
        AFe1ySDK aFe1ySDK = (AFe1ySDK) objArr[2];
        int i2 = areAllFieldsValid + 47;
        component3 = i2 % 128;
        if (i2 % 2 != 0) {
            AFd1nSDK monetizationNetwork = aFd1oSDK.getMonetizationNetwork(aFd1cSDK, aFe1ySDK, aFd1oSDK.getRevenue());
            areAllFieldsValid = (component3 + 35) % 128;
            return monetizationNetwork;
        }
        aFd1oSDK.getMonetizationNetwork(aFd1cSDK, aFe1ySDK, aFd1oSDK.getRevenue());
        throw null;
    }

    private <T> AFd1nSDK<T> getMonetizationNetwork(AFd1cSDK aFd1cSDK, AFe1ySDK<T> aFe1ySDK, boolean z) {
        aFd1cSDK.getRevenue = z;
        AFd1lSDK aFd1lSDK = this.getMediationNetwork;
        AFd1nSDK<T> aFd1nSDK = new AFd1nSDK<>(aFd1cSDK, aFd1lSDK.getRevenue, aFd1lSDK.AFAdRevenueData, aFe1ySDK);
        component3 = (areAllFieldsValid + 7) % 128;
        return aFd1nSDK;
    }

    private <T> AFd1nSDK<T> getMonetizationNetwork(AFd1cSDK aFd1cSDK, AFe1ySDK<T> aFe1ySDK) {
        return (AFd1nSDK) getMediationNetwork(new Object[]{this, aFd1cSDK, aFe1ySDK}, 278489626, -278489625, System.identityHashCode(this));
    }

    @Nullable
    public final AFd1nSDK<String> getMediationNetwork(Map<String, Object> map, String str) {
        int i2 = areAllFieldsValid + 1;
        component3 = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                try {
                    Object[] objArr = {map, str};
                    Map map2 = AFa1kSDK.e;
                    Object method = map2.get(-1143370329);
                    if (method == null) {
                        method = ((Class) AFa1kSDK.getMediationNetwork(196 - View.combineMeasuredStates(0, 0), (char) View.resolveSize(0, 0), 36 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)))).getMethod("getMonetizationNetwork", Map.class, String.class);
                        map2.put(-1143370329, method);
                    }
                    byte[] bArr = (byte[]) ((Method) method).invoke(null, objArr);
                    areAllFieldsValid = (component3 + 75) % 128;
                    AFj1fSDK aFj1fSDK = this.component2;
                    return (AFd1nSDK) getMediationNetwork(new Object[]{this, new AFd1cSDK(aFj1fSDK.getRevenue(aFj1fSDK.getMediationNetwork.getMonetizationNetwork("https://%svalidate-and-log.%s/api/v4.0/android/one_time_purchase/validateAndLog?app_id=")), bArr, "POST", Collections.EMPTY_MAP, true), new AFd1eSDK()}, 278489626, -278489625, System.identityHashCode(this));
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            try {
                Object[] objArr2 = {map, str};
                Map map3 = AFa1kSDK.e;
                Object method2 = map3.get(-1143370329);
                if (method2 == null) {
                    method2 = ((Class) AFa1kSDK.getMediationNetwork(Gravity.getAbsoluteGravity(0, 0) + 196, (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 37 - TextUtils.getOffsetAfter("", 0))).getMethod("getMonetizationNetwork", Map.class, String.class);
                    map3.put(-1143370329, method2);
                }
                throw null;
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th2;
            }
        } catch (Throwable th3) {
            AFLogger.INSTANCE.e(AFg1cSDK.PURCHASE_VALIDATION, "AFFinalizer: reflection init failed.", th3, false, false);
            return null;
        }
        AFLogger.INSTANCE.e(AFg1cSDK.PURCHASE_VALIDATION, "AFFinalizer: reflection init failed.", th3, false, false);
        return null;
    }

    public static /* synthetic */ Object getMediationNetwork(Object[] objArr, int i2, int i3, int i4) {
        int i5 = ~i2;
        int i6 = (((~(i5 | i3)) | (~(i5 | i4))) * (-283)) + (i3 * (-282)) + (i2 * 284);
        int i7 = ~i3;
        int i8 = ((~(i7 | i5 | i4)) * 283) + ((~(i2 | i7)) * 283) + i6;
        if (i8 != 1) {
            return i8 != 2 ? getMediationNetwork(objArr) : AFAdRevenueData(objArr);
        }
        return getMonetizationNetwork(objArr);
    }

    public final AFd1nSDK<String> getMediationNetwork(@NonNull String str) {
        AFd1cSDK aFd1cSDK = new AFd1cSDK(str, null, "GET", Collections.EMPTY_MAP, false);
        aFd1cSDK.component4 = 10000;
        aFd1cSDK.getMonetizationNetwork = false;
        AFd1nSDK<String> aFd1nSDK = (AFd1nSDK) getMediationNetwork(new Object[]{this, aFd1cSDK, new AFd1eSDK()}, 278489626, -278489625, System.identityHashCode(this));
        component3 = (areAllFieldsValid + 111) % 128;
        return aFd1nSDK;
    }

    @NonNull
    public final AFd1nSDK<AFa1mSDK> getMediationNetwork(AFa1pSDK aFa1pSDK) {
        AFd1nSDK<AFa1mSDK> aFd1nSDK = (AFd1nSDK) getMediationNetwork(new Object[]{this, new AFd1cSDK(aFa1pSDK.component1, AFg1lSDK.getCurrencyIso4217Code((Map<String, ?>) aFa1pSDK.getRevenue).toString().getBytes(Charset.defaultCharset()), "POST", Collections.EMPTY_MAP, aFa1pSDK.getRevenue()), new AFa1rSDK()}, 278489626, -278489625, System.identityHashCode(this));
        int i2 = areAllFieldsValid + 53;
        component3 = i2 % 128;
        if (i2 % 2 != 0) {
            return aFd1nSDK;
        }
        throw null;
    }

    public static void getMediationNetwork() {
        component1 = new char[]{5699, 5684, 5634, 5632, 5645, 5632, 5662, 5657, 5633, 5689, 5689, 5667, 5648, 5783, 5780, 5789, 5783};
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:21:0x00af  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ed  */
    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        int i2;
        String monetizationNetwork;
        AFd1oSDK aFd1oSDK = (AFd1oSDK) objArr[0];
        Map map = (Map) objArr[1];
        String str = (String) objArr[2];
        String str2 = (String) objArr[3];
        component3 = (areAllFieldsValid + 95) % 128;
        try {
            Object[] objArr2 = {map, str};
            Map map2 = AFa1kSDK.e;
            Object method = map2.get(-1143370329);
            if (method == null) {
                method = ((Class) AFa1kSDK.getMediationNetwork(196 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 37)).getMethod("getMonetizationNetwork", Map.class, String.class);
                map2.put(-1143370329, method);
            }
            byte[] bArr = (byte[]) ((Method) method).invoke(null, objArr2);
            AFj1fSDK aFj1fSDK = aFd1oSDK.component2;
            if (str2 != null && str2.length() != 0) {
                areAllFieldsValid = (component3 + 115) % 128;
                if (!new Regex("4.?(\\d+)?.?(\\d+)").matches(str2) && !new Regex("3.?(\\d+)?.?(\\d+)").matches(str2)) {
                    monetizationNetwork = aFj1fSDK.getMediationNetwork.getMonetizationNetwork("https://%sars.%s/api/v2/android/validate_subscription_v2?app_id=");
                } else {
                    i2 = areAllFieldsValid + 105;
                    component3 = i2 % 128;
                    if (i2 % 2 != 0) {
                        monetizationNetwork = aFj1fSDK.getMediationNetwork.getMonetizationNetwork("https://%sars.%s/api/v2/android/validate_subscription?app_id=");
                    } else {
                        aFj1fSDK.getMediationNetwork.getMonetizationNetwork("https://%sars.%s/api/v2/android/validate_subscription?app_id=");
                        throw null;
                    }
                }
            } else {
                i2 = areAllFieldsValid + 105;
                component3 = i2 % 128;
                if (i2 % 2 != 0) {
                    monetizationNetwork = aFj1fSDK.getMediationNetwork.getMonetizationNetwork("https://%sars.%s/api/v2/android/validate_subscription?app_id=");
                } else {
                    aFj1fSDK.getMediationNetwork.getMonetizationNetwork("https://%sars.%s/api/v2/android/validate_subscription?app_id=");
                    throw null;
                }
            }
            AFd1nSDK aFd1nSDK = (AFd1nSDK) getMediationNetwork(new Object[]{aFd1oSDK, new AFd1cSDK(aFj1fSDK.getMediationNetwork(aFj1fSDK.getRevenue(monetizationNetwork), false), bArr, "POST", Collections.EMPTY_MAP, true), new AFd1eSDK()}, 278489626, -278489625, System.identityHashCode(aFd1oSDK));
            int i3 = component3 + 87;
            areAllFieldsValid = i3 % 128;
            if (i3 % 2 == 0) {
                return aFd1nSDK;
            }
            throw null;
        } catch (Throwable th) {
            try {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            } catch (Throwable th2) {
                AFLogger.INSTANCE.e(AFg1cSDK.PURCHASE_VALIDATION, "AFFinalizer: reflection init failed.", th2, false, false);
                return null;
            }
        }
    }

    private Map<String, Object> AFAdRevenueData() throws UnsupportedEncodingException {
        HashMap mapL = qub.l("build_number", "6.17.1");
        mapL.put("counter", Integer.valueOf(this.getCurrencyIso4217Code.getMediationNetwork.AFAdRevenueData("appsFlyerCount", 0)));
        mapL.put("model", Build.MODEL);
        Object[] objArr = new Object[1];
        a(true, new int[]{12, 5, 148, 3}, "\u0001\u0001\u0000\u0000\u0000", objArr);
        mapL.put(((String) objArr[0]).intern(), Build.BRAND);
        mapL.put(ServiceProvider.NAMED_SDK, Integer.toString(Build.VERSION.SDK_INT));
        mapL.put("app_version_name", this.getCurrencyIso4217Code.n_().versionName);
        mapL.put(MBridgeConstans.APP_ID, this.getCurrencyIso4217Code.getRevenue.getRevenue.getPackageName());
        mapL.put("platformextension", new AFa1vSDK().getRevenue());
        int i2 = areAllFieldsValid + 19;
        component3 = i2 % 128;
        if (i2 % 2 != 0) {
            return mapL;
        }
        throw null;
    }
}
