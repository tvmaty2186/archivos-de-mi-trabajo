package com.appsflyer.internal;

import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.protos.Sdk;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFd1kSDK implements AFd1pSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static final int AFAdRevenueData;
    private static char[] component2 = null;
    private static int copy = 0;
    private static int equals = 1;
    private static char toString;
    private final AFc1dSDK areAllFieldsValid;
    private List<String> getCurrencyIso4217Code = new ArrayList();
    private boolean getRevenue = true;

    @NonNull
    private final Map<String, Object> getMonetizationNetwork = new HashMap();
    private SecureRandom component4 = new SecureRandom();
    private boolean component1 = true ^ AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DPM, false);
    private int getMediationNetwork = 0;
    private boolean component3 = false;

    static {
        component2();
        AFAdRevenueData = 98166;
        int i2 = copy + 35;
        equals = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public AFd1kSDK(AFc1dSDK aFc1dSDK) {
        this.areAllFieldsValid = aFc1dSDK;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039 A[Catch: all -> 0x0035, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:9:0x0019, B:19:0x0039, B:22:0x0047), top: B:34:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0047 A[Catch: all -> 0x0035, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:9:0x0019, B:19:0x0039, B:22:0x0047), top: B:34:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0055 A[Catch: all -> 0x0069, TRY_ENTER, TryCatch #1 {all -> 0x0069, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x0010, B:11:0x0025, B:13:0x002b, B:15:0x0034, B:20:0x0041, B:25:0x0055, B:26:0x005f), top: B:36:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005f A[Catch: all -> 0x0069, TRY_LEAVE, TryCatch #1 {all -> 0x0069, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x0010, B:11:0x0025, B:13:0x002b, B:15:0x0034, B:20:0x0041, B:25:0x0055, B:26:0x005f), top: B:36:0x0001 }] */
    private synchronized void AFAdRevenueData(String str, String str2, String str3, String str4) {
        int i2;
        Map<String, Object> map;
        try {
            this.getMonetizationNetwork.put("sdk_version", str);
            if (str2 != null && str2.length() > 0) {
                this.getMonetizationNetwork.put("devkey", str2);
            }
            if (str3 != null) {
                int i3 = copy + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
                equals = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                if (str3.length() > 0) {
                    this.getMonetizationNetwork.put("originalAppsFlyerId", str3);
                }
                if (str4 != null) {
                    equals = (copy + 35) % 128;
                    if (str4.length() > 0) {
                        int i4 = equals + 99;
                        copy = i4 % 128;
                        i2 = i4 % 2;
                        map = this.getMonetizationNetwork;
                        if (i2 != 0) {
                            map.put("uid", str4);
                            int i5 = 18 / 0;
                        } else {
                            map.put("uid", str4);
                        }
                    }
                }
            } else if (str4 != null) {
                equals = (copy + 35) % 128;
                if (str4.length() > 0) {
                    int i6 = equals + 99;
                    copy = i6 % 128;
                    i2 = i6 % 2;
                    map = this.getMonetizationNetwork;
                    if (i2 != 0) {
                        map.put("uid", str4);
                        int i7 = 18 / 0;
                    } else {
                        map.put("uid", str4);
                    }
                }
            }
            throw th;
        } catch (Throwable unused) {
        }
    }

    private void AFInAppEventParameterName() {
        getMediationNetwork(new Object[]{this}, -1277369717, 1277369718, System.identityHashCode(this));
    }

    private boolean AFKeystoreWrapper() {
        equals = (copy + 49) % 128;
        boolean monetizationNetwork = this.areAllFieldsValid.component1().getMonetizationNetwork("participantInProxy", false);
        int i2 = copy + 73;
        equals = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 47 / 0;
        }
        return monetizationNetwork;
    }

    private static void a(byte b, String str, int i2, Object[] objArr) {
        char[] charArray;
        int i3;
        if (str != null) {
            int i4 = $11 + 77;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                charArray = str.toCharArray();
                int i5 = 67 / 0;
            } else {
                charArray = str.toCharArray();
            }
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        AFk1nSDK aFk1nSDK = new AFk1nSDK();
        char[] cArr2 = component2;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i6 = 0;
            while (i6 < length) {
                int i7 = $11 + 67;
                $10 = i7 % 128;
                if (i7 % 2 != 0) {
                    cArr3[i6] = (char) (((long) cArr2[i6]) * 5186377248126908738L);
                    i6 >>= 1;
                } else {
                    cArr3[i6] = (char) (((long) cArr2[i6]) ^ 5186377248126908738L);
                    i6++;
                }
            }
            cArr2 = cArr3;
        }
        char c = (char) (5186377248126908738L ^ ((long) toString));
        char[] cArr4 = new char[i2];
        if (i2 % 2 != 0) {
            i3 = i2 - 1;
            cArr4[i3] = (char) (cArr[i3] - b);
        } else {
            i3 = i2;
        }
        if (i3 > 1) {
            aFk1nSDK.getRevenue = 0;
            $10 = ($11 + 37) % 128;
            while (true) {
                int i8 = aFk1nSDK.getRevenue;
                if (i8 >= i3) {
                    break;
                }
                char c2 = cArr[i8];
                aFk1nSDK.getCurrencyIso4217Code = c2;
                char c3 = cArr[i8 + 1];
                aFk1nSDK.AFAdRevenueData = c3;
                if (c2 == c3) {
                    $11 = ($10 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
                    cArr4[i8] = (char) (c2 - b);
                    cArr4[i8 + 1] = (char) (c3 - b);
                } else {
                    int i9 = c2 / c;
                    aFk1nSDK.getMediationNetwork = i9;
                    int i10 = c2 % c;
                    aFk1nSDK.component3 = i10;
                    int i11 = c3 / c;
                    aFk1nSDK.getMonetizationNetwork = i11;
                    int i12 = c3 % c;
                    aFk1nSDK.component1 = i12;
                    if (i10 == i12) {
                        int i13 = ((i9 + c) - 1) % c;
                        aFk1nSDK.getMediationNetwork = i13;
                        int i14 = ((i11 + c) - 1) % c;
                        aFk1nSDK.getMonetizationNetwork = i14;
                        cArr4[i8] = cArr2[(i13 * c) + i10];
                        cArr4[i8 + 1] = cArr2[(i14 * c) + i12];
                    } else if (i9 == i11) {
                        $10 = ($11 + 29) % 128;
                        int i15 = ((i10 + c) - 1) % c;
                        aFk1nSDK.component3 = i15;
                        int i16 = ((i12 + c) - 1) % c;
                        aFk1nSDK.component1 = i16;
                        cArr4[i8] = cArr2[(i9 * c) + i15];
                        cArr4[i8 + 1] = cArr2[(i11 * c) + i16];
                    } else {
                        cArr4[i8] = cArr2[(i9 * c) + i12];
                        cArr4[i8 + 1] = cArr2[(i11 * c) + i10];
                    }
                }
                aFk1nSDK.getRevenue = i8 + 2;
            }
        }
        int i17 = 0;
        while (i17 < i2) {
            int i18 = $10 + 51;
            $11 = i18 % 128;
            if (i18 % 2 == 0) {
                cArr4[i17] = (char) (cArr4[i17] ^ 32379);
                i17 += 75;
            } else {
                cArr4[i17] = (char) (cArr4[i17] ^ 13722);
                i17++;
            }
        }
        objArr[0] = new String(cArr4);
    }

    private synchronized void areAllFieldsValid() {
        int i2 = equals;
        copy = (i2 + 99) % 128;
        if (this.component3) {
            int i3 = i2 + 89;
            copy = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 / 0;
                return;
            }
            return;
        }
        this.component3 = true;
        try {
            getMonetizationNetwork("r_debugging_on", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
            return;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.PROXY, "Error while starting remote debugger", th, true, true, true);
            return;
        }
        throw th;
    }

    private static String component1() {
        int i2 = (copy + 37) % 128;
        equals = i2;
        int i3 = i2 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        copy = i3 % 128;
        if (i3 % 2 == 0) {
            return "6.17.1";
        }
        throw null;
    }

    public static void component2() {
        component2 = new char[]{47424, 36028, 36010, 47430, 36026, 47427, 47425, 36022, 36025};
        toString = (char) 47425;
    }

    private float component4() {
        return ((Float) getMediationNetwork(new Object[]{this}, -927065911, 927065911, System.identityHashCode(this))).floatValue();
    }

    private synchronized void copy() {
        this.getCurrencyIso4217Code = new ArrayList();
        this.getMediationNetwork = 0;
        copy = (equals + 21) % 128;
    }

    @NonNull
    private synchronized Map<String, Object> copydefault() {
        int i2 = equals + 33;
        copy = i2 % 128;
        int i3 = i2 % 2;
        Map<String, Object> map = this.getMonetizationNetwork;
        if (i3 != 0) {
            map.put("data", this.getCurrencyIso4217Code);
            copy();
            throw null;
        }
        map.put("data", this.getCurrencyIso4217Code);
        copy();
        return this.getMonetizationNetwork;
    }

    private boolean equals() {
        int i2 = copy;
        int i3 = i2 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        equals = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.component1;
        if (i4 == 0) {
            throw null;
        }
        if (z && (this.getRevenue || this.component3)) {
            return true;
        }
        equals = (i2 + 85) % 128;
        return false;
    }

    private synchronized boolean getCurrencyIso4217Code(@Nullable AFi1xSDK aFi1xSDK, @Nullable AFi1xSDK aFi1xSDK2) {
        try {
            if (aFi1xSDK == null) {
                int i2 = equals + 11;
                copy = i2 % 128;
                if (i2 % 2 != 0) {
                    getMediationNetwork(new Object[]{this}, -1277369717, 1277369718, System.identityHashCode(this));
                    return false;
                }
                getMediationNetwork(new Object[]{this}, -1277369717, 1277369718, System.identityHashCode(this));
                return false;
            }
            if (!aFi1xSDK.getMonetizationNetwork()) {
                return false;
            }
            if (this.areAllFieldsValid.getMonetizationNetwork().getMediationNetwork.AFAdRevenueData("appsFlyerCount", 0) <= aFi1xSDK.getMediationNetwork) {
                int i3 = equals + 5;
                copy = i3 % 128;
                if (i3 % 2 == 0) {
                    if (!AFAdRevenueData(aFi1xSDK, aFi1xSDK2)) {
                        equals = (copy + 71) % 128;
                        return false;
                    }
                    if (!getCurrencyIso4217Code(aFi1xSDK.AFAdRevenueData)) {
                        return false;
                    }
                    if (getRevenue(aFi1xSDK.getMonetizationNetwork)) {
                        return true;
                    }
                    equals = (copy + 89) % 128;
                    return false;
                }
            } else {
                equals = (copy + 57) % 128;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a A[Catch: all -> 0x0027, PHI: r1
      0x004a: PHI (r1v4 com.appsflyer.AppsFlyerProperties) = (r1v3 com.appsflyer.AppsFlyerProperties), (r1v5 com.appsflyer.AppsFlyerProperties) binds: [B:16:0x0039, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0027, blocks: (B:4:0x0003, B:6:0x0010, B:19:0x004a, B:21:0x00ab, B:22:0x00c1, B:12:0x0026, B:15:0x002a, B:8:0x0021), top: B:33:0x0003, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x003b A[EXC_TOP_SPLITTER, PHI: r3
      0x003b: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v11 java.lang.String) binds: [B:16:0x0039, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    private synchronized void getMediationNetwork(String str, AFf1gSDK aFf1gSDK, AFc1kSDK aFc1kSDK) {
        AppsFlyerProperties appsFlyerProperties;
        String string;
        try {
            int i2 = copy + 85;
            equals = i2 % 128;
            if (i2 % 2 == 0) {
                appsFlyerProperties = AppsFlyerProperties.getInstance();
                string = appsFlyerProperties.getString("remote_debug_static_data");
                this.getMonetizationNetwork.clear();
                int i3 = 38 / 0;
                if (string != null) {
                    try {
                        this.getMonetizationNetwork.putAll(AFg1lSDK.getMediationNetwork(new JSONObject(string)));
                    } catch (Throwable unused) {
                    }
                } else {
                    getRevenue(this.areAllFieldsValid.getMonetizationNetwork().component3(), aFf1gSDK.AFAdRevenueData(), aFc1kSDK.getRevenue);
                    StringBuilder sb = new StringBuilder("6.17.1.");
                    sb.append(AFa1tSDK.AFAdRevenueData);
                    AFAdRevenueData(sb.toString(), this.areAllFieldsValid.AFInAppEventParameterName().getCurrencyIso4217Code(), appsFlyerProperties.getString("KSAppsFlyerId"), AFb1iSDK.getMediationNetwork(this.areAllFieldsValid.getMonetizationNetwork().getMediationNetwork));
                    try {
                        int i4 = this.areAllFieldsValid.getMonetizationNetwork().n_().versionCode;
                        getRevenue(str, String.valueOf(i4), appsFlyerProperties.getString(AppsFlyerProperties.CHANNEL), appsFlyerProperties.getString("preInstallName"));
                    } catch (Throwable unused2) {
                    }
                    appsFlyerProperties.set("remote_debug_static_data", new JSONObject(this.getMonetizationNetwork).toString());
                    equals = (copy + 35) % 128;
                }
            } else {
                appsFlyerProperties = AppsFlyerProperties.getInstance();
                string = appsFlyerProperties.getString("remote_debug_static_data");
                this.getMonetizationNetwork.clear();
                if (string != null) {
                    this.getMonetizationNetwork.putAll(AFg1lSDK.getMediationNetwork(new JSONObject(string)));
                } else {
                    getRevenue(this.areAllFieldsValid.getMonetizationNetwork().component3(), aFf1gSDK.AFAdRevenueData(), aFc1kSDK.getRevenue);
                    StringBuilder sb2 = new StringBuilder("6.17.1.");
                    sb2.append(AFa1tSDK.AFAdRevenueData);
                    AFAdRevenueData(sb2.toString(), this.areAllFieldsValid.AFInAppEventParameterName().getCurrencyIso4217Code(), appsFlyerProperties.getString("KSAppsFlyerId"), AFb1iSDK.getMediationNetwork(this.areAllFieldsValid.getMonetizationNetwork().getMediationNetwork));
                    int i5 = this.areAllFieldsValid.getMonetizationNetwork().n_().versionCode;
                    getRevenue(str, String.valueOf(i5), appsFlyerProperties.getString(AppsFlyerProperties.CHANNEL), appsFlyerProperties.getString("preInstallName"));
                    appsFlyerProperties.set("remote_debug_static_data", new JSONObject(this.getMonetizationNetwork).toString());
                    equals = (copy + 35) % 128;
                }
            }
            this.getMonetizationNetwork.put("launch_counter", String.valueOf(this.areAllFieldsValid.getMonetizationNetwork().getMediationNetwork.AFAdRevenueData("appsFlyerCount", 0)));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0023 A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #2 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x000e, B:16:0x0023, B:26:0x00a6, B:11:0x0019, B:14:0x001d, B:7:0x0014), top: B:45:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0038 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:20:0x002c, B:22:0x0038, B:24:0x0099, B:28:0x00b2, B:29:0x00bc, B:30:0x00c6, B:32:0x00d7, B:23:0x006d), top: B:41:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:23:0x006d A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:20:0x002c, B:22:0x0038, B:24:0x0099, B:28:0x00b2, B:29:0x00bc, B:30:0x00c6, B:32:0x00d7, B:23:0x006d), top: B:41:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a6 A[Catch: all -> 0x001a, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x000e, B:16:0x0023, B:26:0x00a6, B:11:0x0019, B:14:0x001d, B:7:0x0014), top: B:45:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b2 A[Catch: all -> 0x00e6, TRY_ENTER, TryCatch #0 {all -> 0x00e6, blocks: (B:20:0x002c, B:22:0x0038, B:24:0x0099, B:28:0x00b2, B:29:0x00bc, B:30:0x00c6, B:32:0x00d7, B:23:0x006d), top: B:41:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00bc A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:20:0x002c, B:22:0x0038, B:24:0x0099, B:28:0x00b2, B:29:0x00bc, B:30:0x00c6, B:32:0x00d7, B:23:0x006d), top: B:41:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d7 A[Catch: all -> 0x00e6, TRY_LEAVE, TryCatch #0 {all -> 0x00e6, blocks: (B:20:0x002c, B:22:0x0038, B:24:0x0099, B:28:0x00b2, B:29:0x00bc, B:30:0x00c6, B:32:0x00d7, B:23:0x006d), top: B:41:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:41:0x002c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private synchronized void getMonetizationNetwork(String str, String str2, String... strArr) {
        long jCurrentTimeMillis;
        String strJoin;
        String string;
        int length;
        int i2;
        int i3;
        try {
            int i4 = copy + 39;
            equals = i4 % 128;
            boolean z = false;
            if (i4 % 2 == 0) {
                int i5 = 36 / 0;
                if (equals()) {
                    if (this.getMediationNetwork < 98304) {
                        try {
                            jCurrentTimeMillis = System.currentTimeMillis();
                            strJoin = TextUtils.join(", ", strArr);
                            if (str != null) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(jCurrentTimeMillis);
                                sb.append(" ");
                                sb.append(Thread.currentThread().getId());
                                sb.append(" _/AppsFlyer_6.17.1 [");
                                sb.append(str);
                                sb.append("] ");
                                sb.append(str2);
                                sb.append(" ");
                                sb.append(strJoin);
                                string = sb.toString();
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(jCurrentTimeMillis);
                                sb2.append(" ");
                                sb2.append(Thread.currentThread().getId());
                                sb2.append(" ");
                                sb2.append(str2);
                                sb2.append("/AppsFlyer_6.17.1 ");
                                sb2.append(strJoin);
                                string = sb2.toString();
                            }
                            length = this.getMediationNetwork + (string.length() << 1);
                            i2 = AFAdRevenueData;
                            if (length > i2) {
                                i3 = copy + 31;
                                equals = i3 % 128;
                                if (i3 % 2 == 0) {
                                    string = string.substring(1, (i2 % this.getMediationNetwork) + 5);
                                } else {
                                    string = string.substring(0, (i2 - this.getMediationNetwork) / 2);
                                    z = true;
                                }
                            }
                            this.getCurrencyIso4217Code.add(string);
                            this.getMediationNetwork += string.length() << 1;
                            if (z) {
                                this.getCurrencyIso4217Code.add("+~+~ The limit has been exceeded, and no more data is available. +~+~");
                                this.getMediationNetwork += 138;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            } else if (equals()) {
                if (this.getMediationNetwork < 98304) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    strJoin = TextUtils.join(", ", strArr);
                    if (str != null) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(jCurrentTimeMillis);
                        sb3.append(" ");
                        sb3.append(Thread.currentThread().getId());
                        sb3.append(" _/AppsFlyer_6.17.1 [");
                        sb3.append(str);
                        sb3.append("] ");
                        sb3.append(str2);
                        sb3.append(" ");
                        sb3.append(strJoin);
                        string = sb3.toString();
                    } else {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(jCurrentTimeMillis);
                        sb4.append(" ");
                        sb4.append(Thread.currentThread().getId());
                        sb4.append(" ");
                        sb4.append(str2);
                        sb4.append("/AppsFlyer_6.17.1 ");
                        sb4.append(strJoin);
                        string = sb4.toString();
                    }
                    length = this.getMediationNetwork + (string.length() << 1);
                    i2 = AFAdRevenueData;
                    if (length > i2) {
                        i3 = copy + 31;
                        equals = i3 % 128;
                        if (i3 % 2 == 0) {
                            string = string.substring(1, (i2 % this.getMediationNetwork) + 5);
                        } else {
                            string = string.substring(0, (i2 - this.getMediationNetwork) / 2);
                            z = true;
                        }
                    }
                    this.getCurrencyIso4217Code.add(string);
                    this.getMediationNetwork += string.length() << 1;
                    if (z) {
                        this.getCurrencyIso4217Code.add("+~+~ The limit has been exceeded, and no more data is available. +~+~");
                        this.getMediationNetwork += 138;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void getRevenue(String str, String str2, String str3) {
        try {
            copy = (equals + 15) % 128;
            try {
                Map<String, Object> map = this.getMonetizationNetwork;
                Object[] objArr = new Object[1];
                a((byte) (102 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), "\u0005\u0001\u0006\b㙣", 5 - View.resolveSize(0, 0), objArr);
                map.put(((String) objArr[0]).intern(), Build.BRAND);
                this.getMonetizationNetwork.put("model", Build.MODEL);
                this.getMonetizationNetwork.put("platform", "Android");
                this.getMonetizationNetwork.put("platform_version", Build.VERSION.RELEASE);
                if (str != null && str.length() > 0) {
                    this.getMonetizationNetwork.put("advertiserId", str);
                    equals = (copy + 31) % 128;
                }
                if (str2 != null) {
                    int i2 = equals + 57;
                    copy = i2 % 128;
                    if (i2 % 2 != 0) {
                        throw null;
                    }
                    if (str2.length() > 0) {
                        this.getMonetizationNetwork.put("imei", str2);
                    }
                }
                if (str3 != null && str3.length() > 0) {
                    copy = (equals + 31) % 128;
                    this.getMonetizationNetwork.put("android_id", str3);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final boolean component3() {
        int i2 = copy + 49;
        int i3 = i2 % 128;
        equals = i3;
        int i4 = i2 % 2;
        boolean z = this.component3;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 91;
        copy = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void q_(String str, PackageManager packageManager) {
        getMediationNetwork(new Object[]{this, str, packageManager}, -523090624, 523090626, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void AFAdRevenueData(String str, String... strArr) {
        int i2 = copy + 87;
        equals = i2 % 128;
        if (i2 % 2 != 0) {
            getMonetizationNetwork("public_api_call", str, strArr);
            copy = (equals + 107) % 128;
        } else {
            getMonetizationNetwork("public_api_call", str, strArr);
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final synchronized void AFAdRevenueData() {
        List<String> list;
        try {
            int i2 = copy + 111;
            equals = i2 % 128;
            int i3 = i2 % 2;
            Map<String, Object> map = this.getMonetizationNetwork;
            if (i3 == 0) {
                map.clear();
                list = this.getCurrencyIso4217Code;
            } else {
                map.clear();
                list = this.getCurrencyIso4217Code;
            }
            list.clear();
            this.getMediationNetwork = 0;
            equals = (copy + 13) % 128;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        boolean currencyIso4217Code;
        AFd1kSDK aFd1kSDK = (AFd1kSDK) objArr[0];
        AFi1xSDK aFi1xSDK = (AFi1xSDK) objArr[1];
        AFi1xSDK aFi1xSDK2 = (AFi1xSDK) objArr[2];
        int i2 = copy + 51;
        equals = i2 % 128;
        if (i2 % 2 != 0) {
            if (aFi1xSDK.equals(aFi1xSDK2)) {
                currencyIso4217Code = aFd1kSDK.AFKeystoreWrapper();
            } else {
                currencyIso4217Code = aFd1kSDK.getCurrencyIso4217Code(aFi1xSDK.getCurrencyIso4217Code);
                aFd1kSDK.getMonetizationNetwork(currencyIso4217Code);
            }
            copy = (equals + 89) % 128;
            return Boolean.valueOf(currencyIso4217Code);
        }
        aFi1xSDK.equals(aFi1xSDK2);
        throw null;
    }

    private boolean AFAdRevenueData(@NonNull AFi1xSDK aFi1xSDK, @Nullable AFi1xSDK aFi1xSDK2) {
        return ((Boolean) getMediationNetwork(new Object[]{this, aFi1xSDK, aFi1xSDK2}, -281250751, 281250754, System.identityHashCode(this))).booleanValue();
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void getCurrencyIso4217Code() {
        int i2 = equals + 31;
        int i3 = i2 % 128;
        copy = i3;
        int i4 = i2 % 2;
        this.component1 = false;
        equals = (i3 + 81) % 128;
    }

    private static String[] getCurrencyIso4217Code(String str, StackTraceElement[] stackTraceElementArr) {
        equals = (copy + 93) % 128;
        if (stackTraceElementArr == null) {
            return new String[]{str};
        }
        int i2 = 1;
        String[] strArr = new String[stackTraceElementArr.length + 1];
        strArr[0] = str;
        while (i2 < stackTraceElementArr.length) {
            strArr[i2] = stackTraceElementArr[i2].toString();
            i2++;
            equals = (copy + 113) % 128;
        }
        return strArr;
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void getCurrencyIso4217Code(String str, String str2) {
        int i2 = equals + 93;
        copy = i2 % 128;
        if (i2 % 2 != 0) {
            String[] strArr = new String[1];
            strArr[1] = str2;
            getMonetizationNetwork("server_request", str, strArr);
        } else {
            getMonetizationNetwork("server_request", str, str2);
        }
        int i3 = equals + 57;
        copy = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private boolean getCurrencyIso4217Code(String str) {
        if (AFk1ySDK.getMediationNetwork(str)) {
            int i2 = (equals + 73) % 128;
            copy = i2;
            equals = (i2 + 45) % 128;
            return true;
        }
        return str.equals(this.areAllFieldsValid.getMonetizationNetwork().n_().versionName);
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFd1kSDK aFd1kSDK = (AFd1kSDK) objArr[0];
        String str = (String) objArr[1];
        int i2 = equals + 3;
        copy = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                AFd1mSDK currencyIso4217Code = aFd1kSDK.areAllFieldsValid.getMediationNetwork().getCurrencyIso4217Code(aFd1kSDK.getMediationNetwork(str), aFd1kSDK.areAllFieldsValid.AFInAppEventParameterName().getCurrencyIso4217Code());
                if (currencyIso4217Code == null) {
                    AFLogger.afErrorLogForExcManagerOnly("could not send null proxy data", new NullPointerException("request was null"));
                    return null;
                }
                aFd1kSDK.areAllFieldsValid.AFAdRevenueData().execute(new f(currencyIso4217Code, 2));
                int i3 = copy + 7;
                equals = i3 % 128;
                if (i3 % 2 != 0) {
                    return null;
                }
                throw null;
            }
            aFd1kSDK.areAllFieldsValid.getMediationNetwork().getCurrencyIso4217Code(aFd1kSDK.getMediationNetwork(str), aFd1kSDK.areAllFieldsValid.AFInAppEventParameterName().getCurrencyIso4217Code());
            throw null;
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("could not send proxy data", th);
            return null;
        }
    }

    private boolean getCurrencyIso4217Code(float f) {
        int i2 = equals + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        int i3 = i2 % 128;
        copy = i3;
        if (i2 % 2 == 0 ? f >= 1.0d : f >= 1.0d) {
            int i4 = i3 + 7;
            equals = i4 % 128;
            return i4 % 2 != 0;
        }
        if (f > 0.0d) {
            return ((Float) getMediationNetwork(new Object[]{this}, -927065911, 927065911, System.identityHashCode(this))).floatValue() <= f;
        }
        equals = (i3 + 31) % 128;
        return false;
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void getRevenue(String str, String str2) {
        int i2 = equals + 93;
        copy = i2 % 128;
        if (i2 % 2 != 0) {
            String[] strArr = new String[0];
            strArr[1] = str2;
            getMonetizationNetwork((String) null, str, strArr);
        } else {
            getMonetizationNetwork((String) null, str, str2);
        }
        equals = (copy + 29) % 128;
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final synchronized void getRevenue() {
        if (!this.component3 && !this.getRevenue) {
            copy = (equals + 5) % 128;
            return;
        }
        this.component3 = false;
        this.getRevenue = false;
        try {
            getMonetizationNetwork("r_debugging_off", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
            copy = (equals + 113) % 128;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.PROXY, "Error while stopping remote debugger", th, true, true, true);
        }
    }

    private synchronized void getRevenue(String str, String str2, String str3, String str4) {
        try {
            int i2 = copy + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            equals = i2 % 128;
            try {
                if (i2 % 2 != 0) {
                    if (str != null && str.length() > 0) {
                        this.getMonetizationNetwork.put(MBridgeConstans.APP_ID, str);
                    }
                    if (str2 != null) {
                        int i3 = equals + 53;
                        copy = i3 % 128;
                        if (i3 % 2 == 0) {
                            if (str2.length() > 0) {
                                this.getMonetizationNetwork.put("app_version", str2);
                            }
                        } else {
                            str2.length();
                            throw null;
                        }
                    }
                    if (str3 != null && str3.length() > 0) {
                        equals = (copy + 81) % 128;
                        this.getMonetizationNetwork.put(AppsFlyerProperties.CHANNEL, str3);
                    }
                    if (str4 != null) {
                        equals = (copy + 71) % 128;
                        if (str4.length() > 0) {
                            this.getMonetizationNetwork.put("preInstall", str4);
                        }
                    }
                    equals = (copy + 57) % 128;
                } else {
                    throw null;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static boolean getRevenue(String str) {
        copy = (equals + 53) % 128;
        if (AFk1ySDK.getMediationNetwork(str)) {
            equals = (copy + 57) % 128;
            return true;
        }
        new AFd1sSDK();
        boolean mediationNetwork = AFd1sSDK.getMediationNetwork(component1(), str);
        int i2 = copy + 1;
        equals = i2 % 128;
        if (i2 % 2 != 0) {
            return mediationNetwork;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final boolean getMediationNetwork() {
        int i2 = equals + 83;
        copy = i2 % 128;
        int i3 = i2 % 2;
        AFc1dSDK aFc1dSDK = this.areAllFieldsValid;
        if (i3 == 0) {
            boolean currencyIso4217Code = getCurrencyIso4217Code(getMonetizationNetwork(aFc1dSDK.component3().getRevenue.getMonetizationNetwork), getMonetizationNetwork(this.areAllFieldsValid.component3().getRevenue.getMediationNetwork));
            if (currencyIso4217Code) {
                int i4 = equals + 65;
                copy = i4 % 128;
                if (i4 % 2 == 0) {
                    areAllFieldsValid();
                    return currencyIso4217Code;
                }
                areAllFieldsValid();
                throw null;
            }
            getMonetizationNetwork();
            getRevenue();
            return currencyIso4217Code;
        }
        getCurrencyIso4217Code(getMonetizationNetwork(aFc1dSDK.component3().getRevenue.getMonetizationNetwork), getMonetizationNetwork(this.areAllFieldsValid.component3().getRevenue.getMediationNetwork));
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final synchronized void getMonetizationNetwork() {
        try {
            int i2 = equals + 103;
            copy = i2 % 128;
            if (i2 % 2 != 0) {
                this.getRevenue = true;
            } else {
                this.getRevenue = false;
            }
            AFAdRevenueData();
            copy();
            int i3 = equals + 85;
            copy = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFd1kSDK aFd1kSDK = (AFd1kSDK) objArr[0];
        int i2 = equals + 23;
        copy = i2 % 128;
        int i3 = i2 % 2;
        float fNextFloat = aFd1kSDK.component4.nextFloat();
        if (i3 != 0) {
            int i4 = 7 / 0;
        }
        equals = (copy + 53) % 128;
        return Float.valueOf(fNextFloat);
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void getMonetizationNetwork(String str, int i2, String str2) {
        int i3 = copy + 11;
        equals = i3 % 128;
        if (i3 % 2 != 0) {
            getMonetizationNetwork("server_response", str, String.valueOf(i2), str2);
            return;
        }
        String[] strArr = new String[4];
        strArr[0] = String.valueOf(i2);
        strArr[1] = str2;
        getMonetizationNetwork("server_response", str, strArr);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    @Nullable
    private static AFi1xSDK getMonetizationNetwork(@Nullable AFi1wSDK aFi1wSDK) {
        AFh1cSDK aFh1cSDK;
        int i2 = copy + 43;
        int i3 = i2 % 128;
        equals = i3;
        if (i2 % 2 == 0) {
            int i4 = 70 / 0;
            if (aFi1wSDK != null) {
                aFh1cSDK = aFi1wSDK.getMonetizationNetwork;
                if (aFh1cSDK != null) {
                    return aFh1cSDK.getMediationNetwork;
                }
            }
        } else if (aFi1wSDK != null) {
            aFh1cSDK = aFi1wSDK.getMonetizationNetwork;
            if (aFh1cSDK != null) {
                return aFh1cSDK.getMediationNetwork;
            }
        }
        int i5 = i3 + 15;
        copy = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 28 / 0;
        }
        return null;
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void getMediationNetwork(Throwable th) {
        String message;
        int i2 = copy + 19;
        equals = i2 % 128;
        if (i2 % 2 != 0) {
            Throwable cause = th.getCause();
            String simpleName = th.getClass().getSimpleName();
            if (cause == null) {
                message = th.getMessage();
                copy = (equals + 45) % 128;
            } else {
                message = cause.getMessage();
            }
            getMonetizationNetwork("exception", simpleName, getCurrencyIso4217Code(message, cause == null ? th.getStackTrace() : cause.getStackTrace()));
            return;
        }
        th.getCause();
        throw null;
    }

    private void getMonetizationNetwork(boolean z) {
        equals = (copy + 17) % 128;
        this.areAllFieldsValid.component1().AFAdRevenueData("participantInProxy", z);
        int i2 = equals + 39;
        copy = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private Map<String, Object> getMediationNetwork(String str) {
        equals = (copy + 91) % 128;
        getMediationNetwork(str, this.areAllFieldsValid.AFInAppEventParameterName(), this.areAllFieldsValid.afErrorLog());
        Map<String, Object> mapCopydefault = copydefault();
        int i2 = copy + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        equals = i2 % 128;
        if (i2 % 2 != 0) {
            return mapCopydefault;
        }
        throw null;
    }

    public static /* synthetic */ Object getMediationNetwork(Object[] objArr, int i2, int i3, int i4) {
        int i5 = (i3 * 949) + (i2 * (-947));
        int i6 = ~i2;
        int i7 = ~i3;
        int i8 = ((i2 | i7) * 948) + ((~((~i4) | i6 | i7)) * (-948)) + (((~(i7 | i4)) | i6) * (-948)) + i5;
        if (i8 != 1) {
            if (i8 != 2) {
                return i8 != 3 ? getMonetizationNetwork(objArr) : AFAdRevenueData(objArr);
            }
            return getRevenue(objArr);
        }
        AFd1kSDK aFd1kSDK = (AFd1kSDK) objArr[0];
        copy = (equals + 23) % 128;
        aFd1kSDK.areAllFieldsValid.component1().getMediationNetwork("participantInProxy");
        copy = (equals + 45) % 128;
        return null;
    }
}
