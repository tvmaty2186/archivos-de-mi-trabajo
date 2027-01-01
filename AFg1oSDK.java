package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import com.applovin.sdk.AppLovinEventTypes;
import com.appsflyer.AFLogger;
import com.appsflyer.AdRevenueScheme;
import com.appsflyer.AppsFlyerProperties;
import com.facebook.ads.internal.util.common.FbValidationUtils;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.services.core.di.ServiceProvider;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cd1;
import defpackage.jl5;
import defpackage.px8;
import defpackage.t76;
import defpackage.y02;
import j$.util.DesugarTimeZone;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFg1oSDK implements AFg1qSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFInAppEventType = 1;
    private static int[] AFKeystoreWrapper = {1403109179, -2123693876, -704540072, -221387102, 1773146866, 1151931505, -1512799966, -329141630, -446633343, -1133733122, 1982894510, 1826465190, 1619626268, -1408373864, -1672888582, 125888080, 1453379067, -71471993};
    private static int registerClient;

    @NotNull
    private final AFg1uSDK AFAdRevenueData;

    @NotNull
    private final Lazy AFLogger;

    @NotNull
    private final AFi1tSDK areAllFieldsValid;

    @NotNull
    private final AFh1vSDK component1;

    @NotNull
    private final AFc1qSDK component2;

    @NotNull
    private final AFg1vSDK component3;

    @NotNull
    private final AFc1pSDK component4;

    @NotNull
    private final AFc1iSDK copy;

    @NotNull
    private final AFf1gSDK copydefault;

    @NotNull
    private final AFg1xSDK equals;

    @NotNull
    private final AFj1lSDK getCurrencyIso4217Code;

    @NotNull
    private final Context getMediationNetwork;

    @NotNull
    private final AFi1lSDK getMonetizationNetwork;

    @NotNull
    private final String getRevenue;

    @NotNull
    private final AFc1kSDK hashCode;

    @NotNull
    private final Lazy toString;

    public AFg1oSDK(@NotNull String str, @NotNull Context context, @NotNull AFi1lSDK aFi1lSDK, @NotNull AFg1uSDK aFg1uSDK, @NotNull AFj1lSDK aFj1lSDK, @NotNull AFg1vSDK aFg1vSDK, @NotNull AFh1vSDK aFh1vSDK, @NotNull AFc1qSDK aFc1qSDK, @NotNull AFc1pSDK aFc1pSDK, @NotNull AFi1tSDK aFi1tSDK, @NotNull AFf1gSDK aFf1gSDK, @NotNull AFc1iSDK aFc1iSDK, @NotNull AFg1xSDK aFg1xSDK, @NotNull AFc1kSDK aFc1kSDK) {
        str.getClass();
        context.getClass();
        aFi1lSDK.getClass();
        aFg1uSDK.getClass();
        aFj1lSDK.getClass();
        aFg1vSDK.getClass();
        aFh1vSDK.getClass();
        aFc1qSDK.getClass();
        aFc1pSDK.getClass();
        aFi1tSDK.getClass();
        aFf1gSDK.getClass();
        aFc1iSDK.getClass();
        aFg1xSDK.getClass();
        aFc1kSDK.getClass();
        this.getRevenue = str;
        this.getMediationNetwork = context;
        this.getMonetizationNetwork = aFi1lSDK;
        this.AFAdRevenueData = aFg1uSDK;
        this.getCurrencyIso4217Code = aFj1lSDK;
        this.component3 = aFg1vSDK;
        this.component1 = aFh1vSDK;
        this.component2 = aFc1qSDK;
        this.component4 = aFc1pSDK;
        this.areAllFieldsValid = aFi1tSDK;
        this.copydefault = aFf1gSDK;
        this.copy = aFc1iSDK;
        this.equals = aFg1xSDK;
        this.hashCode = aFc1kSDK;
        this.toString = kotlin.a.b(new Function0<AppsFlyerProperties>() { // from class: com.appsflyer.internal.AFg1oSDK.4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
            public final AppsFlyerProperties invoke() {
                return AppsFlyerProperties.getInstance();
            }
        });
        this.AFLogger = kotlin.a.b(new Function0<SimpleDateFormat>() { // from class: com.appsflyer.internal.AFg1oSDK.1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
            public final SimpleDateFormat invoke() {
                return new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0059 A[PHI: r6
      0x0059: PHI (r6v20 long) = (r6v19 long), (r6v23 long) binds: [B:14:0x0057, B:11:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    public static /* synthetic */ Object AFAdRevenueData(Object[] objArr, int i2, int i3, int i4) {
        long j;
        int i5 = ~i2;
        int i6 = (((~(i5 | i3)) | (~(i5 | i4))) * (-283)) + (i3 * (-282)) + (i2 * 284);
        int i7 = ~i3;
        switch (((~(i7 | i5 | i4)) * 283) + ((~(i2 | i7)) * 283) + i6) {
            case 1:
                return getRevenue(objArr);
            case 2:
                AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
                Map map = (Map) objArr[1];
                registerClient = (AFInAppEventType + 63) % 128;
                map.getClass();
                map.put("is_pc", Boolean.valueOf(aFg1oSDK.getMediationNetwork.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
                registerClient = (AFInAppEventType + 91) % 128;
                return null;
            case 3:
                return getMonetizationNetwork(objArr);
            case 4:
                return AFAdRevenueData(objArr);
            case 5:
                return getCurrencyIso4217Code(objArr);
            case 6:
                return component4(objArr);
            case 7:
                return component1(objArr);
            case 8:
                AFc1qSDK aFc1qSDK = (AFc1qSDK) objArr[0];
                String str = (String) objArr[1];
                AFInAppEventType = (registerClient + 17) % 128;
                String monetizationNetwork = aFc1qSDK.getMonetizationNetwork("CACHED_CHANNEL", (String) null);
                if (monetizationNetwork == null) {
                    aFc1qSDK.getCurrencyIso4217Code("CACHED_CHANNEL", str);
                    return str;
                }
                int i8 = (registerClient + 69) % 128;
                AFInAppEventType = i8;
                registerClient = (i8 + 47) % 128;
                return monetizationNetwork;
            case 9:
                return component2(objArr);
            case 10:
                return areAllFieldsValid(objArr);
            case 11:
                AFg1oSDK aFg1oSDK2 = (AFg1oSDK) objArr[0];
                Map map2 = (Map) objArr[1];
                int i9 = AFInAppEventType + 99;
                registerClient = i9 % 128;
                if (i9 % 2 != 0) {
                    map2.getClass();
                    j = aFg1oSDK2.component1.copy;
                    if (j != 0) {
                        map2.put("prev_session_dur", Long.valueOf(j));
                        AFInAppEventType = (registerClient + 99) % 128;
                    }
                } else {
                    map2.getClass();
                    j = aFg1oSDK2.component1.copy;
                    if (j != 0) {
                        map2.put("prev_session_dur", Long.valueOf(j));
                        AFInAppEventType = (registerClient + 99) % 128;
                    }
                }
                return null;
            case 12:
                return component3(objArr);
            default:
                return getMediationNetwork(objArr);
        }
    }

    private void AFInAppEventParameterName(@NotNull Map<String, Object> map) {
        int i2 = registerClient + 33;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            map.getClass();
            map.putAll(this.equals.getMonetizationNetwork());
            throw null;
        }
        map.getClass();
        map.putAll(this.equals.getMonetizationNetwork());
        registerClient = (AFInAppEventType + 57) % 128;
    }

    private static void AFInAppEventType(@NotNull Map<String, Object> map) {
        map.getClass();
        Object currencyIso4217Code = AFa1zSDK.getCurrencyIso4217Code();
        String mediationNetwork = AFa1zSDK.getMediationNetwork();
        if (currencyIso4217Code != null && mediationNetwork != null && Integer.parseInt(mediationNetwork) > 0) {
            int i2 = AFInAppEventType + 17;
            registerClient = i2 % 128;
            if (i2 % 2 != 0) {
                map.put("reinstallCounter", mediationNetwork);
                map.put("originalAppsflyerId", currencyIso4217Code);
                throw null;
            }
            map.put("reinstallCounter", mediationNetwork);
            map.put("originalAppsflyerId", currencyIso4217Code);
        }
        AFInAppEventType = (registerClient + 69) % 128;
    }

    private void AFKeystoreWrapper(@NotNull Map<String, Object> map) {
        AFAdRevenueData(new Object[]{this, map}, -1333766542, 1333766553, System.identityHashCode(this));
    }

    private void AFLogger(@NotNull Map<String, Object> map) {
        registerClient = (AFInAppEventType + 25) % 128;
        map.getClass();
        map.put("af_preinstalled", String.valueOf(this.component4.getMediationNetwork(this.getMediationNetwork)));
        registerClient = (AFInAppEventType + 55) % 128;
    }

    private static void a(int[] iArr, int i2, Object[] objArr) {
        long j;
        int length;
        int[] iArr2;
        int i3;
        AFk1kSDK aFk1kSDK = new AFk1kSDK();
        char[] cArr = new char[4];
        char c = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = AFKeystoreWrapper;
        long j2 = -6067062242777226864L;
        if (iArr3 != null) {
            int i4 = $11 + 115;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                length = iArr3.length;
                iArr2 = new int[length];
                i3 = 1;
            } else {
                length = iArr3.length;
                iArr2 = new int[length];
                i3 = 0;
            }
            while (i3 < length) {
                iArr2[i3] = (int) (((long) iArr3[i3]) ^ (-6067062242777226864L));
                i3++;
            }
            iArr3 = iArr2;
        }
        int length2 = iArr3.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = AFKeystoreWrapper;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i5 = 0;
            while (i5 < length3) {
                int i6 = $11 + 55;
                char c2 = c;
                int i7 = i6 % 128;
                $10 = i7;
                if (i6 % 2 != 0) {
                    j = j2;
                    iArr6[i5] = (int) (((long) iArr5[i5]) * j);
                } else {
                    j = j2;
                    iArr6[i5] = (int) (((long) iArr5[i5]) ^ j);
                    i5++;
                }
                $11 = (i7 + 109) % 128;
                c = c2;
                j2 = j;
            }
            iArr5 = iArr6;
        }
        char c3 = c;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        aFk1kSDK.getMediationNetwork = 0;
        while (true) {
            int i8 = aFk1kSDK.getMediationNetwork;
            if (i8 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            int i9 = iArr[i8];
            char c4 = (char) (i9 >> 16);
            cArr[0] = c4;
            char c5 = (char) i9;
            cArr[1] = c5;
            char c6 = (char) (iArr[i8 + 1] >> 16);
            cArr[c3] = c6;
            char c7 = (char) iArr[i8 + 1];
            cArr[3] = c7;
            aFk1kSDK.getRevenue = (c4 << 16) + c5;
            aFk1kSDK.getCurrencyIso4217Code = (c6 << 16) + c7;
            AFk1kSDK.getRevenue(iArr4);
            for (int i10 = 0; i10 < 16; i10++) {
                $10 = ($11 + 89) % 128;
                int i11 = aFk1kSDK.getRevenue ^ iArr4[i10];
                aFk1kSDK.getRevenue = i11;
                int monetizationNetwork = AFk1kSDK.getMonetizationNetwork(i11) ^ aFk1kSDK.getCurrencyIso4217Code;
                int i12 = aFk1kSDK.getRevenue;
                aFk1kSDK.getRevenue = monetizationNetwork;
                aFk1kSDK.getCurrencyIso4217Code = i12;
            }
            int i13 = aFk1kSDK.getRevenue;
            int i14 = aFk1kSDK.getCurrencyIso4217Code;
            aFk1kSDK.getRevenue = i14;
            aFk1kSDK.getCurrencyIso4217Code = i13;
            int i15 = i13 ^ iArr4[16];
            aFk1kSDK.getCurrencyIso4217Code = i15;
            int i16 = i14 ^ iArr4[17];
            aFk1kSDK.getRevenue = i16;
            cArr[0] = (char) (i16 >>> 16);
            cArr[1] = (char) i16;
            cArr[c3] = (char) (i15 >>> 16);
            cArr[3] = (char) i15;
            AFk1kSDK.getRevenue(iArr4);
            int i17 = aFk1kSDK.getMediationNetwork;
            cArr2[i17 * 2] = cArr[0];
            cArr2[(i17 * 2) + 1] = cArr[1];
            cArr2[(i17 * 2) + 2] = cArr[c3];
            cArr2[(i17 * 2) + 3] = cArr[3];
            aFk1kSDK.getMediationNetwork = i17 + 2;
        }
    }

    private void afErrorLog(@NotNull Map<String, Object> map) {
        AFAdRevenueData(new Object[]{this, map}, -1408570686, 1408570695, System.identityHashCode(this));
    }

    @NotNull
    private static String areAllFieldsValid() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong() * blockSizeLong;
        long blockCountLong = statFs.getBlockCountLong() * blockSizeLong;
        double dPow = Math.pow(2.0d, 20.0d);
        String str = ((long) (availableBlocksLong / dPow)) + "/" + ((long) (blockCountLong / dPow));
        int i2 = AFInAppEventType + 47;
        registerClient = i2 % 128;
        if (i2 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private void component1(@NotNull Map<String, Object> map) {
        map.getClass();
        String string = ((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getString(AppsFlyerProperties.ONELINK_ID);
        String string2 = ((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getString(AppsFlyerProperties.ONELINK_VERSION);
        if (string != null) {
            int i2 = registerClient + 15;
            AFInAppEventType = i2 % 128;
            if (i2 % 2 == 0) {
                map.put("onelink_id", string);
                throw null;
            }
            map.put("onelink_id", string);
        }
        if (string2 != null) {
            AFInAppEventType = (registerClient + 35) % 128;
            map.put("onelink_ver", string2);
        }
    }

    private static /* synthetic */ Object component2(Object[] objArr) {
        String strAFAdRevenueData;
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        Map map = (Map) objArr[1];
        registerClient = (AFInAppEventType + 85) % 128;
        map.getClass();
        if (((AppsFlyerProperties) AFAdRevenueData(new Object[]{aFg1oSDK}, -459904011, 459904021, System.identityHashCode(aFg1oSDK))).getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true)) {
            try {
                aFg1oSDK.getMediationNetwork.getPackageManager().getApplicationInfo(FbValidationUtils.FB_PACKAGE, 0);
                strAFAdRevenueData = aFg1oSDK.component4.AFAdRevenueData(aFg1oSDK.getMediationNetwork);
            } catch (Throwable unused) {
                strAFAdRevenueData = null;
            }
            if (strAFAdRevenueData != null) {
                int i2 = AFInAppEventType + 101;
                registerClient = i2 % 128;
                if (i2 % 2 != 0) {
                    map.put("fb", strAFAdRevenueData);
                    throw null;
                }
                map.put("fb", strAFAdRevenueData);
            }
        }
        return null;
    }

    private static /* synthetic */ Object component3(Object[] objArr) {
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        Map map = (Map) objArr[1];
        map.getClass();
        String string = ((AppsFlyerProperties) AFAdRevenueData(new Object[]{aFg1oSDK}, -459904011, 459904021, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.EXTENSION);
        if (string != null) {
            int i2 = AFInAppEventType + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
            registerClient = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (string.length() != 0) {
                AFInAppEventType = (registerClient + 113) % 128;
                map.put(AppsFlyerProperties.EXTENSION, string);
            }
        }
        return null;
    }

    private static void component4(@NotNull Map<String, Object> map) {
        registerClient = (AFInAppEventType + 29) % 128;
        map.getClass();
        Object[] objArr = new Object[1];
        a(new int[]{1199176954, 1134115653, 1557058201, 1559399753}, Color.argb(0, 0, 0, 0) + 5, objArr);
        map.put(((String) objArr[0]).intern(), Build.BRAND);
        map.put("device", Build.DEVICE);
        map.put(AppLovinEventTypes.USER_VIEWED_PRODUCT, Build.PRODUCT);
        map.put(ServiceProvider.NAMED_SDK, String.valueOf(Build.VERSION.SDK_INT));
        map.put("model", Build.MODEL);
        map.put("deviceType", Build.TYPE);
        int i2 = AFInAppEventType + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 52 / 0;
        }
    }

    private final String copy() {
        File file = (File) AFAdRevenueData(new Object[]{getMonetizationNetwork("ro.appsflyer.preinstall.path")}, -891214910, 891214910, (int) System.currentTimeMillis());
        if (getCurrencyIso4217Code(file)) {
            int i2 = AFInAppEventType + 11;
            registerClient = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            file = (File) AFAdRevenueData(new Object[]{getRevenue("AF_PRE_INSTALL_PATH")}, -891214910, 891214910, (int) System.currentTimeMillis());
        }
        if (getCurrencyIso4217Code(file)) {
            file = (File) AFAdRevenueData(new Object[]{"/data/local/tmp/pre_install.appsflyer"}, -891214910, 891214910, (int) System.currentTimeMillis());
        }
        if (getCurrencyIso4217Code(file)) {
            registerClient = (AFInAppEventType + 47) % 128;
            file = (File) AFAdRevenueData(new Object[]{"/etc/pre_install.appsflyer"}, -891214910, 891214910, (int) System.currentTimeMillis());
        }
        if (!getCurrencyIso4217Code(file)) {
            String packageName = this.getMediationNetwork.getPackageName();
            packageName.getClass();
            return (String) AFAdRevenueData(new Object[]{file, packageName}, -139647192, 139647195, (int) System.currentTimeMillis());
        }
        int i3 = registerClient + 21;
        AFInAppEventType = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 21 / 0;
        }
        return null;
    }

    private final void copydefault(Map<String, Object> map) {
        int i2 = AFInAppEventType + 99;
        registerClient = i2 % 128;
        UiModeManager uiModeManager = null;
        if (i2 % 2 == 0 || Build.VERSION.SDK_INT >= 29) {
            int i3 = AFInAppEventType + 41;
            registerClient = i3 % 128;
            int i4 = i3 % 2;
            Context context = this.getMediationNetwork;
            if (i4 != 0) {
                throw null;
            }
            uiModeManager = (UiModeManager) context.getSystemService(UiModeManager.class);
        } else {
            Object systemService = this.getMediationNetwork.getSystemService("uimode");
            if (systemService instanceof UiModeManager) {
                uiModeManager = (UiModeManager) systemService;
            }
        }
        if (uiModeManager != null) {
            int i5 = AFInAppEventType + 39;
            registerClient = i5 % 128;
            if (i5 % 2 != 0) {
                if (uiModeManager.getCurrentModeType() != 2) {
                    return;
                }
            } else if (uiModeManager.getCurrentModeType() != 4) {
                return;
            }
            map.put("tv", Boolean.TRUE);
        }
    }

    private void d(@NotNull Map<String, Object> map) {
        registerClient = (AFInAppEventType + 93) % 128;
        map.getClass();
        boolean monetizationNetwork = AFg1ySDK.getMonetizationNetwork(this.getMediationNetwork);
        AFLogger.afDebugLog("didConfigureTokenRefreshService=" + monetizationNetwork);
        if (!monetizationNetwork) {
            map.put("tokenRefreshConfigured", Boolean.FALSE);
        }
        map.put("registeredUninstall", Boolean.valueOf(AFg1ySDK.getRevenue(this.component2)));
        AFInAppEventType = (registerClient + 3) % 128;
    }

    private void e(@NotNull Map<String, Object> map) {
        map.getClass();
        String currencyIso4217Code = this.copydefault.getCurrencyIso4217Code();
        if (currencyIso4217Code != null) {
            int i2 = AFInAppEventType + 17;
            registerClient = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 37 / 0;
                if (currencyIso4217Code.length() == 0) {
                    return;
                }
            } else if (currencyIso4217Code.length() == 0) {
                return;
            }
            AFInAppEventType = (registerClient + 11) % 128;
            map.put("appsflyerKey", currencyIso4217Code);
        }
    }

    private final boolean equals() {
        if (!((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            registerClient = (AFInAppEventType + 3) % 128;
            if (!((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
                AFa1tSDK.getRevenue();
                if (AFa1tSDK.getRevenue(this.getMediationNetwork)) {
                    return false;
                }
            }
        }
        int i2 = AFInAppEventType + 49;
        registerClient = i2 % 128;
        if (i2 % 2 == 0) {
            return true;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    private void getCurrencyIso4217Code(@NotNull Map<String, Object> map, int i2) {
        boolean z;
        int i3 = registerClient + 81;
        AFInAppEventType = i3 % 128;
        if (i3 % 2 == 0) {
            map.getClass();
            throw null;
        }
        map.getClass();
        String strComponent2 = this.component4.component2();
        String str = (String) AFAdRevenueData(new Object[]{this.component2, strComponent2}, -336795531, 336795539, (int) System.currentTimeMillis());
        if (str == null || str.equals(strComponent2)) {
            z = false;
        } else {
            int i4 = registerClient + 101;
            AFInAppEventType = i4 % 128;
            if (i4 % 2 == 0) {
                z = false;
            } else {
                z = true;
            }
        }
        boolean z2 = str == null && strComponent2 != null;
        if (z) {
            map.put("af_latestchannel", strComponent2);
        } else {
            registerClient = (AFInAppEventType + 111) % 128;
            if (z2) {
                map.put("af_latestchannel", strComponent2);
            }
        }
        String currencyIso4217Code = getCurrencyIso4217Code(i2);
        if (currencyIso4217Code != null) {
            Locale locale = Locale.getDefault();
            locale.getClass();
            String lowerCase = currencyIso4217Code.toLowerCase(locale);
            lowerCase.getClass();
            map.put("af_installstore", lowerCase);
        }
        String revenue = getRevenue(i2);
        if (revenue != null) {
            Locale locale2 = Locale.getDefault();
            locale2.getClass();
            String lowerCase2 = revenue.toLowerCase(locale2);
            lowerCase2.getClass();
            map.put("af_preinstall_name", lowerCase2);
        }
        String strComponent3 = component3();
        if (strComponent3 != null) {
            registerClient = (AFInAppEventType + 45) % 128;
            Locale locale3 = Locale.getDefault();
            locale3.getClass();
            String lowerCase3 = strComponent3.toLowerCase(locale3);
            lowerCase3.getClass();
            map.put("af_currentstore", lowerCase3);
        }
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        AFh1rSDK aFh1rSDK = (AFh1rSDK) objArr[1];
        registerClient = (AFInAppEventType + 49) % 128;
        aFh1rSDK.getClass();
        Map<String, Object> map = aFh1rSDK.getRevenue;
        if (aFh1rSDK.getMediationNetwork()) {
            AFInAppEventType = (registerClient + 39) % 128;
            String str = aFh1rSDK.component4;
            AFc1kSDK aFc1kSDK = aFg1oSDK.hashCode;
            aFg1oSDK.getMonetizationNetwork(aFh1rSDK, str, aFc1kSDK.getCurrencyIso4217Code, aFc1kSDK.getMonetizationNetwork);
        } else if (!(aFh1rSDK instanceof AFh1hSDK)) {
            int i2 = AFInAppEventType + 101;
            registerClient = i2 % 128;
            if (i2 % 2 != 0) {
                map.getClass();
                String str2 = aFh1rSDK.component3;
                str2.getClass();
                AFAdRevenueData(new Object[]{aFg1oSDK, map, str2}, -1921800012, 1921800016, System.identityHashCode(aFg1oSDK));
                throw null;
            }
            map.getClass();
            String str3 = aFh1rSDK.component3;
            str3.getClass();
            AFAdRevenueData(new Object[]{aFg1oSDK, map, str3}, -1921800012, 1921800016, System.identityHashCode(aFg1oSDK));
        }
        if (cd1.i(AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH, AFe1mSDK.INAPP).contains(aFh1rSDK.getMonetizationNetwork())) {
            int i3 = registerClient + 75;
            AFInAppEventType = i3 % 128;
            if (i3 % 2 == 0) {
                map.getClass();
                AFAdRevenueData(new Object[]{aFg1oSDK, map}, -1281322016, 1281322018, System.identityHashCode(aFg1oSDK));
                throw null;
            }
            map.getClass();
            AFAdRevenueData(new Object[]{aFg1oSDK, map}, -1281322016, 1281322018, System.identityHashCode(aFg1oSDK));
            AFInAppEventType = (registerClient + 43) % 128;
        }
        if (aFh1rSDK.getCurrencyIso4217Code()) {
            map.getClass();
            AFAdRevenueData(new Object[]{aFg1oSDK, map}, -276475115, 276475120, System.identityHashCode(aFg1oSDK));
        }
        map.getClass();
        aFg1oSDK.e(map);
        AFInAppEventType(map);
        aFg1oSDK.AFInAppEventParameterName(map);
        AFAdRevenueData(new Object[]{aFg1oSDK, map}, -52971221, 52971233, System.identityHashCode(aFg1oSDK));
        aFg1oSDK.getRevenue(map);
        aFg1oSDK.getCurrencyIso4217Code(map, aFh1rSDK.getMediationNetwork());
        aFg1oSDK.d(map);
        aFg1oSDK.i(map);
        getRevenue(map, aFh1rSDK);
        map.put("af_events_api", "1");
        return null;
    }

    private final void hashCode(Map<String, Object> map) {
        if (AFg1kSDK.getMediationNetwork(this.getMediationNetwork)) {
            map.put("inst_app", Boolean.TRUE);
            AFInAppEventType = (registerClient + 5) % 128;
        }
        registerClient = (AFInAppEventType + 111) % 128;
    }

    private void i(@NotNull Map<String, Object> map) {
        map.getClass();
        if (this.component2.AFAdRevenueData("is_stop_tracking_used")) {
            AFInAppEventType = (registerClient + 85) % 128;
            map.put("istu", String.valueOf(this.component2.getMonetizationNetwork("is_stop_tracking_used", false)));
        }
        AFInAppEventType = (registerClient + 97) % 128;
    }

    private void registerClient(@NotNull Map<String, Object> map) {
        AFAdRevenueData(new Object[]{this, map}, -52971221, 52971233, System.identityHashCode(this));
    }

    private final void toString(Map<String, Object> map) {
        AFAdRevenueData(new Object[]{this, map}, -709883307, 709883313, System.identityHashCode(this));
    }

    private void unregisterClient(@NotNull Map<String, Object> map) {
        AFInAppEventType = (registerClient + 31) % 128;
        map.getClass();
        AFb1mSDK aFb1mSDKL_ = AFb1jSDK.l_(this.getMediationNetwork.getContentResolver());
        if (aFb1mSDKL_ != null) {
            AFInAppEventType = (registerClient + 17) % 128;
            map.put("amazon_aid", aFb1mSDKL_.getRevenue);
            map.put("amazon_aid_limit", String.valueOf(aFb1mSDKL_.getCurrencyIso4217Code));
        }
    }

    private static void w(@NotNull Map<String, Object> map) {
        AFInAppEventType = (registerClient + 15) % 128;
        map.getClass();
        try {
            map.put(Keys.WebAuth.QUERY_LANGUAGE, Locale.getDefault().getDisplayLanguage());
        } catch (Exception e) {
            AFLogger.afErrorLog("Exception while collecting display language name. ", e);
        }
        try {
            map.put("lang_code", Locale.getDefault().getLanguage());
        } catch (Exception e2) {
            AFLogger.afErrorLog("Exception while collecting display language code. ", e2);
        }
        try {
            map.put(AdRevenueScheme.COUNTRY, Locale.getDefault().getCountry());
            int i2 = registerClient + 43;
            AFInAppEventType = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        } catch (Exception e3) {
            AFLogger.afErrorLog("Exception while collecting country name. ", e3);
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getMediationNetwork(@NotNull Map<String, Object> map, @NotNull AFe1mSDK aFe1mSDK) {
        map.getClass();
        aFe1mSDK.getClass();
        if (!copydefault().contains(aFe1mSDK)) {
            int i2 = registerClient + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            AFInAppEventType = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            return;
        }
        if (!this.hashCode.getMediationNetwork()) {
            AFb1gSDK aFb1gSDK = this.hashCode.copy;
            if (aFb1gSDK != null) {
                map.put("app_set_id", kotlin.collections.b.h(new Pair(Keys.WebAuth.QUERY_SCOPE, Integer.valueOf(aFb1gSDK.getMonetizationNetwork)), new Pair("id", aFb1gSDK.getCurrencyIso4217Code)));
                return;
            }
            return;
        }
        map.put("app_set_id", t76.c(new Pair("app_set_id_disabled", Boolean.TRUE)));
        if (this.hashCode.copy != null) {
            AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.APP_SET_ID, "App Set Id was collected, but will not be included in the payload.To prevent collection entirely, call disableAppSetId() before initializing the SDK.", false, 4, null);
        } else {
            AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.APP_SET_ID, "App Set ID collection is disabled. Skipping inclusion in the event payload.", false, 4, null);
            AFInAppEventType = (registerClient + 25) % 128;
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getMonetizationNetwork(@NotNull Map<String, Object> map) {
        Object objH;
        AFLogger aFLogger;
        AFg1cSDK aFg1cSDK;
        int i2;
        Object obj;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3 = registerClient + 31;
        AFInAppEventType = i3 % 128;
        if (i3 % 2 == 0) {
            map.getClass();
            String str2 = this.hashCode.AFAdRevenueData;
            throw null;
        }
        map.getClass();
        String str3 = this.hashCode.AFAdRevenueData;
        if (str3 != null) {
            int i4 = registerClient + 29;
            AFInAppEventType = i4 % 128;
            if (i4 % 2 == 0) {
                map.get("af_deeplink");
                throw null;
            }
            if (map.get("af_deeplink") != null) {
                AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
            } else {
                try {
                    px8 px8Var = Result.Companion;
                    JSONObject jSONObject = new JSONObject(str3);
                    jSONObject.put("isPush", "true");
                    map.put("af_deeplink", jSONObject.toString());
                    objH = Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl != null) {
                    int i5 = AFInAppEventType + 83;
                    registerClient = i5 % 128;
                    if (i5 % 2 != 0) {
                        aFLogger = AFLogger.INSTANCE;
                        aFg1cSDK = AFg1cSDK.GENERAL;
                        i2 = 25;
                        obj = null;
                        str = "Exception while trying to create JSONObject from pushPayload";
                        z = false;
                        z2 = true;
                        z3 = true;
                        z4 = true;
                    } else {
                        aFLogger = AFLogger.INSTANCE;
                        aFg1cSDK = AFg1cSDK.GENERAL;
                        i2 = 120;
                        obj = null;
                        str = "Exception while trying to create JSONObject from pushPayload";
                        z = false;
                        z2 = false;
                        z3 = false;
                        z4 = false;
                    }
                    AFg1gSDK.e$default(aFLogger, aFg1cSDK, str, thM809exceptionOrNullimpl, z, z2, z3, z4, i2, obj);
                }
                Result.m805boximpl(objH);
            }
        }
        this.hashCode.AFAdRevenueData = null;
        int i6 = AFInAppEventType + 61;
        registerClient = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    @Nullable
    private String component3() {
        int i2 = AFInAppEventType + 107;
        registerClient = i2 % 128;
        if (i2 % 2 == 0) {
            String string = ((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getString(AppsFlyerProperties.AF_STORE_FROM_API);
            if (string == null) {
                string = getRevenue("AF_STORE");
            }
            registerClient = (AFInAppEventType + 39) % 128;
            return string;
        }
        ((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getString(AppsFlyerProperties.AF_STORE_FROM_API);
        throw null;
    }

    private static /* synthetic */ Object areAllFieldsValid(Object[] objArr) {
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        int i2 = AFInAppEventType + 63;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerProperties appsFlyerProperties = (AppsFlyerProperties) aFg1oSDK.toString.getValue();
        if (i3 != 0) {
            throw null;
        }
        int i4 = AFInAppEventType + 53;
        registerClient = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
        return appsFlyerProperties;
    }

    private void areAllFieldsValid(@NotNull Map<String, ? extends Object> map) {
        map.getClass();
        AFh1vSDK aFh1vSDK = this.component1;
        HashMap map2 = new HashMap(aFh1vSDK.getMediationNetwork);
        aFh1vSDK.getMediationNetwork.clear();
        this.component1.getCurrencyIso4217Code.getMediationNetwork("gcd");
        boolean z = false;
        if (!map2.isEmpty()) {
            int i2 = AFInAppEventType;
            int i3 = i2 + 17;
            registerClient = i3 % 128;
            z = i3 % 2 == 0;
            registerClient = (i2 + 11) % 128;
        }
        if (z) {
            Map<String, Object> currencyIso4217Code = AFa1tSDK.getCurrencyIso4217Code(map);
            currencyIso4217Code.getClass();
            currencyIso4217Code.put("gcd", map2);
            AFInAppEventType = (registerClient + 79) % 128;
        }
    }

    private void component3(@NotNull Map<String, Object> map) {
        AFAdRevenueData(new Object[]{this, map}, -276475115, 276475120, System.identityHashCode(this));
    }

    private void equals(@NotNull Map<String, Object> map) {
        AFAdRevenueData(new Object[]{this, map}, -1281322016, 1281322018, System.identityHashCode(this));
    }

    private boolean component1() {
        int i2 = AFInAppEventType + 99;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        String monetizationNetwork = this.component2.getMonetizationNetwork("sentSuccessfully", (String) null);
        if (i3 != 0) {
            Boolean.parseBoolean(monetizationNetwork);
            throw null;
        }
        boolean z = Boolean.parseBoolean(monetizationNetwork);
        int i4 = AFInAppEventType + 29;
        registerClient = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    private static /* synthetic */ Object component1(Object[] objArr) {
        Map map = (Map) objArr[0];
        String str = (String) objArr[1];
        int i2 = registerClient + 7;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            map.getClass();
            int i3 = 27 / 0;
            if (str == null) {
                return null;
            }
        } else {
            map.getClass();
            if (str == null) {
                return null;
            }
        }
        AFInAppEventType = (registerClient + 23) % 128;
        map.put("phone", str);
        return null;
    }

    private final void component2(Map<String, Object> map) {
        AFInAppEventType = (registerClient + 63) % 128;
        AFg1uSDK.AFa1uSDK currencyIso4217Code = this.AFAdRevenueData.getCurrencyIso4217Code(this.getMediationNetwork);
        float f = currencyIso4217Code.AFAdRevenueData;
        String str = currencyIso4217Code.getRevenue;
        map.put("btl", String.valueOf(f));
        if (str != null) {
            registerClient = (AFInAppEventType + 115) % 128;
            map.put("btch", str);
        }
        int i2 = registerClient + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 77 / 0;
        }
    }

    private static List<AFe1mSDK> copydefault() {
        AFInAppEventType = (registerClient + 23) % 128;
        List<AFe1mSDK> listI = cd1.i(AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH, AFe1mSDK.INAPP, AFe1mSDK.MANUAL_PURCHASE_VALIDATION, AFe1mSDK.ARS_VALIDATE, AFe1mSDK.PURCHASE_VALIDATE, AFe1mSDK.ADREVENUE);
        registerClient = (AFInAppEventType + 103) % 128;
        return listI;
    }

    private static long component2() {
        registerClient = (AFInAppEventType + 83) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        AFInAppEventType = (registerClient + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return jCurrentTimeMillis;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"HardwareIds"})
    private final String component4() {
        String str;
        int i2 = AFInAppEventType + 25;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        AFc1qSDK aFc1qSDK = this.component2;
        try {
            if (i3 == 0) {
                String monetizationNetwork = aFc1qSDK.getMonetizationNetwork("androidIdCached", (String) null);
                String string = Settings.Secure.getString(this.getMediationNetwork.getContentResolver(), "android_id");
                str = monetizationNetwork;
                if (string != null) {
                    AFInAppEventType = (registerClient + 23) % 128;
                    return string;
                }
                if (str == 0) {
                    return null;
                }
                registerClient = (AFInAppEventType + 1) % 128;
                AFLogger.afDebugLog("use cached AndroidId: ".concat(str));
                return str;
            }
            aFc1qSDK.getMonetizationNetwork("androidIdCached", (String) null);
            Settings.Secure.getString(this.getMediationNetwork.getContentResolver(), "android_id");
            throw null;
        } catch (Exception e) {
            AFLogger.afErrorLog(e.getMessage(), e);
            str = i3;
        }
    }

    private static /* synthetic */ Object component4(Object[] objArr) {
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        Map map = (Map) objArr[1];
        if (!((AppsFlyerProperties) AFAdRevenueData(new Object[]{aFg1oSDK}, -459904011, 459904021, System.identityHashCode(aFg1oSDK))).isOtherSdkStringDisabled()) {
            int i2 = AFInAppEventType + 103;
            registerClient = i2 % 128;
            if (i2 % 2 == 0) {
                map.put("batteryLevel", String.valueOf(aFg1oSDK.AFAdRevenueData.getCurrencyIso4217Code(aFg1oSDK.getMediationNetwork).AFAdRevenueData));
            } else {
                map.put("batteryLevel", String.valueOf(aFg1oSDK.AFAdRevenueData.getCurrencyIso4217Code(aFg1oSDK.getMediationNetwork).AFAdRevenueData));
                throw null;
            }
        }
        int i3 = AFInAppEventType + 39;
        registerClient = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getMediationNetwork(@NotNull Map<String, Object> map) {
        map.getClass();
        AFi1pSDK aFi1pSDK = this.areAllFieldsValid.getMonetizationNetwork;
        AFi1rSDK currencyIso4217Code = aFi1pSDK != null ? aFi1pSDK.getCurrencyIso4217Code() : null;
        if (currencyIso4217Code != null) {
            registerClient = (AFInAppEventType + 45) % 128;
            map.put("network", currencyIso4217Code.getCurrencyIso4217Code);
            map.put("ivc", Boolean.valueOf(currencyIso4217Code.getRevenue()));
            if (((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.DISABLE_NETWORK_DATA, false)) {
                return;
            }
            String str = currencyIso4217Code.getRevenue;
            if (str != null) {
                AFInAppEventType = (registerClient + 35) % 128;
                map.put("operator", str);
            }
            String str2 = currencyIso4217Code.getMonetizationNetwork;
            if (str2 != null) {
                AFInAppEventType = (registerClient + 99) % 128;
                map.put("carrier", str2);
            }
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getMediationNetwork(@NotNull AFh1rSDK aFh1rSDK) {
        aFh1rSDK.getClass();
        Map<String, Object> map = aFh1rSDK.getRevenue;
        map.getClass();
        map.put("open_referrer", aFh1rSDK.getMonetizationNetwork);
        String str = aFh1rSDK.areAllFieldsValid;
        if (str != null) {
            AFInAppEventType = (registerClient + 57) % 128;
            if (StringsKt.V(str)) {
                return;
            }
            int i2 = AFInAppEventType + 69;
            registerClient = i2 % 128;
            int i3 = i2 % 2;
            String str2 = aFh1rSDK.areAllFieldsValid;
            if (i3 != 0) {
                map.put("af_web_referrer", str2);
                throw null;
            }
            map.put("af_web_referrer", str2);
        }
    }

    private final SimpleDateFormat getMediationNetwork() {
        registerClient = (AFInAppEventType + 15) % 128;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) this.AFLogger.getValue();
        AFInAppEventType = (registerClient + 29) % 128;
        return simpleDateFormat;
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        String str = (String) objArr[0];
        if (str != null) {
            int i2 = AFInAppEventType + 29;
            registerClient = i2 % 128;
            try {
                if (i2 % 2 == 0) {
                    if (StringsKt.x0(str).toString().length() > 0) {
                        File file = new File(StringsKt.x0(str).toString());
                        AFInAppEventType = (registerClient + 77) % 128;
                        return file;
                    }
                } else {
                    StringsKt.x0(str).toString().length();
                    throw null;
                }
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getMessage(), th);
            }
        }
        return null;
    }

    private void getMonetizationNetwork(@NotNull Map<String, Object> map, boolean z) {
        map.getClass();
        HashMap map2 = new HashMap();
        map2.put("cpu_abi", getMonetizationNetwork("ro.product.cpu.abi"));
        map2.put("cpu_abi2", getMonetizationNetwork("ro.product.cpu.abi2"));
        map2.put("arch", getMonetizationNetwork("os.arch"));
        map2.put("build_display_id", getMonetizationNetwork("ro.build.display.id"));
        if (z) {
            AFInAppEventType = (registerClient + 53) % 128;
            component2(map2);
            if (this.component4.getMediationNetwork.AFAdRevenueData("appsFlyerCount", 0) <= 2) {
                registerClient = (AFInAppEventType + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
                map2.putAll(this.getCurrencyIso4217Code.getMediationNetwork());
            }
        }
        map2.put("dim", this.component3.getMediationNetwork(this.getMediationNetwork));
        map.put("deviceData", map2);
        AFInAppEventType = (registerClient + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
    }

    private static File getMediationNetwork(String str) {
        return (File) AFAdRevenueData(new Object[]{str}, -891214910, 891214910, (int) System.currentTimeMillis());
    }

    private void getMediationNetwork(@NotNull Map<String, Object> map, @NotNull String str) {
        AFAdRevenueData(new Object[]{this, map, str}, -1921800012, 1921800016, System.identityHashCode(this));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0045  */
    /* JADX WARN: Code duplicated, block: B:9:0x0043  */
    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getMonetizationNetwork(@NotNull Map<String, Object> map, int i2, int i3) {
        int i4 = AFInAppEventType + 23;
        registerClient = i4 % 128;
        boolean z = false;
        if (i4 % 2 != 0) {
            map.getClass();
            map.put("counter", String.valueOf(i2));
            map.put("iaecounter", String.valueOf(i3));
            int i5 = 84 / 0;
            if (component1()) {
                AFInAppEventType = (registerClient + 71) % 128;
            } else {
                z = true;
            }
        } else {
            map.getClass();
            map.put("counter", String.valueOf(i2));
            map.put("iaecounter", String.valueOf(i3));
            if (component1()) {
                AFInAppEventType = (registerClient + 71) % 128;
            } else {
                z = true;
            }
        }
        map.put("isFirstCall", String.valueOf(z));
    }

    private void getMonetizationNetwork(@NotNull AFh1rSDK aFh1rSDK, @Nullable String str, @Nullable String str2, @Nullable AFb1qSDK aFb1qSDK) {
        aFh1rSDK.getClass();
        Map<String, Object> map = aFh1rSDK.getRevenue;
        if (aFh1rSDK.getMonetizationNetwork() == AFe1mSDK.CONVERSION) {
            int i2 = registerClient + 91;
            AFInAppEventType = i2 % 128;
            if (i2 % 2 == 0) {
                map.getClass();
                AFAdRevenueData(new Object[]{this, map}, -709883307, 709883313, System.identityHashCode(this));
                copydefault(map);
                hashCode(map);
                AFa1zSDK.getRevenue(this.copy, this.component4);
                int i3 = 35 / 0;
            } else {
                map.getClass();
                AFAdRevenueData(new Object[]{this, map}, -709883307, 709883313, System.identityHashCode(this));
                copydefault(map);
                hashCode(map);
                AFa1zSDK.getRevenue(this.copy, this.component4);
            }
        }
        map.getClass();
        copy(map);
        component1(map);
        areAllFieldsValid((Map<String, ? extends Object>) map);
        AFAdRevenueData(new Object[]{map, str2}, 1172420534, -1172420527, (int) System.currentTimeMillis());
        getMonetizationNetwork(map, str);
        AFAdRevenueData(new Object[]{this, map}, -1333766542, 1333766553, System.identityHashCode(this));
        if (aFb1qSDK != null) {
            registerClient = (AFInAppEventType + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            aFb1qSDK.getMonetizationNetwork(map);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    /* JADX WARN: Code duplicated, block: B:9:0x003f A[PHI: r4 r6
      0x003f: PHI (r4v1 long) = (r4v0 long), (r4v3 long) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x003f: PHI (r6v1 long) = (r6v0 long), (r6v6 long) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    private void copy(@NotNull Map<String, Object> map) {
        long currencyIso4217Code;
        long jCurrentTimeMillis;
        long j;
        int i2 = registerClient + 73;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            map.getClass();
            currencyIso4217Code = this.component2.getCurrencyIso4217Code("AppsFlyerTimePassedSincePrevLaunch", 1L);
            jCurrentTimeMillis = System.currentTimeMillis();
            this.component2.getRevenue("AppsFlyerTimePassedSincePrevLaunch", jCurrentTimeMillis);
            if (currencyIso4217Code > 0) {
                j = (jCurrentTimeMillis - currencyIso4217Code) / 1000;
            } else {
                j = -1;
            }
        } else {
            map.getClass();
            currencyIso4217Code = this.component2.getCurrencyIso4217Code("AppsFlyerTimePassedSincePrevLaunch", 0L);
            jCurrentTimeMillis = System.currentTimeMillis();
            this.component2.getRevenue("AppsFlyerTimePassedSincePrevLaunch", jCurrentTimeMillis);
            if (currencyIso4217Code > 0) {
                j = (jCurrentTimeMillis - currencyIso4217Code) / 1000;
            } else {
                j = -1;
            }
        }
        map.put("timepassedsincelastlaunch", String.valueOf(j));
        AFInAppEventType = (registerClient + 105) % 128;
    }

    private final void getCurrencyIso4217Code(Map<String, Object> map) {
        try {
            long jLongValue = AFAdRevenueData().longValue();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
            map.put("installDate", simpleDateFormat.format(new Date(jLongValue)));
            registerClient = (AFInAppEventType + 39) % 128;
        } catch (Exception e) {
            AFLogger.afErrorLog("Exception while collecting install date. ", e);
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getCurrencyIso4217Code(@NotNull AFh1rSDK aFh1rSDK) {
        registerClient = (AFInAppEventType + 97) % 128;
        aFh1rSDK.getClass();
        Map<String, Object> map = aFh1rSDK.getRevenue;
        map.getClass();
        getMonetizationNetwork(map, aFh1rSDK.getMediationNetwork());
        component4(map);
        w(map);
        getMediationNetwork(map);
        getRevenue(map, this.hashCode.getRevenue);
        unregisterClient(map);
        map.put("cell", kotlin.collections.b.h(new Pair("mcc", Integer.valueOf(this.getMediationNetwork.getResources().getConfiguration().mcc)), new Pair("mnc", Integer.valueOf(this.getMediationNetwork.getResources().getConfiguration().mnc))));
        map.put("sig", getCurrencyIso4217Code());
        map.put("last_boot_time", Long.valueOf(component2()));
        map.put("disk", areAllFieldsValid());
        int i2 = registerClient + 43;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 37 / 0;
        }
    }

    private void getMonetizationNetwork(@NotNull Map<String, Object> map, @Nullable String str) {
        int i2 = registerClient + 89;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            map.getClass();
            if (str != null && str.length() != 0) {
                AFInAppEventType = (registerClient + 41) % 128;
                map.put("referrer", str);
            }
            Object monetizationNetwork = this.component2.getMonetizationNetwork("extraReferrers", (String) null);
            if (monetizationNetwork != null) {
                map.put("extraReferrers", monetizationNetwork);
            }
            String referrer = ((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getReferrer(this.component2);
            if (referrer != null) {
                registerClient = (AFInAppEventType + 5) % 128;
                if (referrer.length() == 0) {
                    return;
                }
                registerClient = (AFInAppEventType + 57) % 128;
                if (map.get("referrer") == null) {
                    registerClient = (AFInAppEventType + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
                    map.put("referrer", referrer);
                    return;
                }
                return;
            }
            return;
        }
        map.getClass();
        throw null;
    }

    @SuppressLint({"PrivateApi"})
    @Nullable
    private static String getMonetizationNetwork(@Nullable String str) {
        registerClient = (AFInAppEventType + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            objInvoke.getClass();
            String str2 = (String) objInvoke;
            registerClient = (AFInAppEventType + 15) % 128;
            return str2;
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
            return null;
        }
    }

    @Nullable
    private String getCurrencyIso4217Code() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        registerClient = (AFInAppEventType + 45) % 128;
        String strM_ = AFj1iSDK.M_(this.getMediationNetwork.getApplicationContext().getPackageManager(), this.getMediationNetwork.getApplicationContext().getPackageName());
        int i2 = AFInAppEventType + 109;
        registerClient = i2 % 128;
        if (i2 % 2 == 0) {
            return strM_;
        }
        throw null;
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i2 = registerClient + 81;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 != 0) {
            map.getClass();
            AFf1gSDK aFf1gSDK = aFg1oSDK.copydefault;
            AFf1gSDK.AFAdRevenueData(map, aFg1oSDK.component4);
            registerClient = (AFInAppEventType + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
            return null;
        }
        map.getClass();
        AFf1gSDK aFf1gSDK2 = aFg1oSDK.copydefault;
        AFf1gSDK.AFAdRevenueData(map, aFg1oSDK.component4);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0063 A[EXC_TOP_SPLITTER, PHI: r6
      0x0063: PHI (r6v4 java.io.InputStreamReader) = (r6v3 java.io.InputStreamReader), (r6v6 java.io.InputStreamReader) binds: [B:21:0x0061, B:30:0x0086] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        InputStreamReader inputStreamReader;
        File file = (File) objArr[0];
        String str = (String) objArr[1];
        int i2 = registerClient + 61;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        try {
            if (file == null) {
                return null;
            }
            try {
                Properties properties = new Properties();
                inputStreamReader = new InputStreamReader(new FileInputStream(file), Charset.defaultCharset());
                try {
                    properties.load(inputStreamReader);
                    AFLogger.afInfoLog("Found PreInstall property!");
                    String property = properties.getProperty(str);
                    try {
                        inputStreamReader.close();
                    } catch (Throwable th) {
                        AFLogger.afErrorLog(th.getMessage(), th);
                    }
                    int i3 = AFInAppEventType + 23;
                    registerClient = i3 % 128;
                    if (i3 % 2 != 0) {
                        int i4 = 61 / 0;
                    }
                    return property;
                } catch (FileNotFoundException unused) {
                    AFLogger.afDebugLog("PreInstall file wasn't found: " + file.getAbsolutePath());
                    if (inputStreamReader != null) {
                        try {
                            inputStreamReader.close();
                        } catch (Throwable th2) {
                            AFLogger.afErrorLog(th2.getMessage(), th2);
                        }
                    } else {
                        AFInAppEventType = (registerClient + 95) % 128;
                    }
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    AFLogger.afErrorLog(th.getMessage(), th);
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    return null;
                }
            } catch (FileNotFoundException unused2) {
                inputStreamReader = null;
            } catch (Throwable th4) {
                th = th4;
                inputStreamReader = null;
            }
        } catch (Throwable th5) {
            if (inputStreamReader != null) {
                try {
                    inputStreamReader.close();
                } catch (Throwable th6) {
                    AFLogger.afErrorLog(th6.getMessage(), th6);
                }
            }
            throw th5;
        }
    }

    @Nullable
    private String getCurrencyIso4217Code(int i2) {
        String strComponent3 = null;
        if (this.component2.AFAdRevenueData("INSTALL_STORE")) {
            int i3 = registerClient + 45;
            AFInAppEventType = i3 % 128;
            int i4 = i3 % 2;
            AFc1qSDK aFc1qSDK = this.component2;
            if (i4 != 0) {
                return aFc1qSDK.getMonetizationNetwork("INSTALL_STORE", (String) null);
            }
            aFc1qSDK.getMonetizationNetwork("INSTALL_STORE", (String) null);
            throw null;
        }
        if (i2 <= 1) {
            int i5 = (AFInAppEventType + 13) % 128;
            registerClient = i5;
            AFInAppEventType = (i5 + 91) % 128;
            strComponent3 = component3();
        }
        this.component2.getCurrencyIso4217Code("INSTALL_STORE", strComponent3);
        return strComponent3;
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void AFAdRevenueData(@NotNull Map<String, Object> map) {
        Object obj;
        registerClient = (AFInAppEventType + 83) % 128;
        map.getClass();
        Object string = ((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getString(AppsFlyerProperties.APP_ID);
        if (string != null) {
            map.put(AppsFlyerProperties.APP_ID, string);
        }
        String string2 = ((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getString(AppsFlyerProperties.CURRENCY_CODE);
        if (string2 != null) {
            if (string2.length() != 3) {
                StringBuilder sb = new StringBuilder("WARNING: currency code should be 3 characters!!! '");
                sb.append(string2);
                sb.append("' is not a legal value.");
                AFLogger.afWarnLog(sb.toString());
            }
            map.put("currency", string2);
        }
        Object string3 = ((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getString(AppsFlyerProperties.IS_UPDATE);
        if (string3 != null) {
            map.put("isUpdate", string3);
        }
        Object string4 = ((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getString(AppsFlyerProperties.ADDITIONAL_CUSTOM_DATA);
        if (string4 != null) {
            map.put("customData", string4);
        }
        Object string5 = ((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getString(AppsFlyerProperties.APP_USER_ID);
        if (string5 != null) {
            map.put("appUserId", string5);
        }
        Object string6 = ((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getString(AppsFlyerProperties.USER_EMAILS);
        if (string6 != null) {
            map.put("user_emails", string6);
            registerClient = (AFInAppEventType + 53) % 128;
        }
        AFb1uSDK aFb1uSDK = this.hashCode.getMediationNetwork;
        if (aFb1uSDK == null || (obj = aFb1uSDK.getMediationNetwork) == null) {
            return;
        }
        map.put("sharing_filter", obj);
    }

    private void getCurrencyIso4217Code(@NotNull Map<String, Object> map, boolean z) {
        map.getClass();
        map.put("platformextension", this.getRevenue);
        if (z) {
            int i2 = AFInAppEventType + 29;
            registerClient = i2 % 128;
            int i3 = i2 % 2;
            AFi1lSDK aFi1lSDK = this.getMonetizationNetwork;
            if (i3 == 0) {
                map.put("platform_extension_v2", aFi1lSDK.getMonetizationNetwork());
            } else {
                map.put("platform_extension_v2", aFi1lSDK.getMonetizationNetwork());
                throw null;
            }
        }
        int i4 = AFInAppEventType + 109;
        registerClient = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static boolean getCurrencyIso4217Code(File file) {
        if (file == null) {
            return true;
        }
        int i2 = registerClient + 73;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            file.exists();
            throw null;
        }
        if (!file.exists()) {
            return true;
        }
        registerClient = (AFInAppEventType + 113) % 128;
        return false;
    }

    private static String getMonetizationNetwork(AFc1qSDK aFc1qSDK, String str) {
        return (String) AFAdRevenueData(new Object[]{aFc1qSDK, str}, -336795531, 336795539, (int) System.currentTimeMillis());
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getMonetizationNetwork(@NotNull AFh1rSDK aFh1rSDK) {
        AFAdRevenueData(new Object[]{this, aFh1rSDK}, -1626626655, 1626626656, System.identityHashCode(this));
    }

    private final AppsFlyerProperties getMonetizationNetwork() {
        return (AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // com.appsflyer.internal.AFg1qSDK
    public final void AFAdRevenueData(@NotNull AFh1rSDK aFh1rSDK) {
        AFh1oSDK aFh1oSDK;
        String str;
        String str2;
        int i2 = AFInAppEventType + 11;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            aFh1rSDK.getClass();
            int i3 = 75 / 0;
            if (!this.component4.areAllFieldsValid()) {
                Map<String, Object> currencyIso4217Code = AFa1tSDK.getCurrencyIso4217Code(aFh1rSDK.getRevenue);
                currencyIso4217Code.getClass();
                currencyIso4217Code.put("ad_ids_disabled", Boolean.TRUE);
            } else {
                aFh1oSDK = this.component4.getCurrencyIso4217Code.component3;
                if (aFh1oSDK == null) {
                    return;
                }
                str = aFh1oSDK.getCurrencyIso4217Code;
                if (str != null && str.length() != 0) {
                    AFInAppEventType = (registerClient + 21) % 128;
                    aFh1rSDK.getMonetizationNetwork("gaidError", aFh1oSDK.getCurrencyIso4217Code);
                }
                str2 = aFh1oSDK.getMediationNetwork;
                if (str2 != null) {
                    registerClient = (AFInAppEventType + 95) % 128;
                    if (aFh1oSDK.getRevenue != null) {
                        aFh1rSDK.getMonetizationNetwork("advertiserId", str2);
                        aFh1rSDK.getMonetizationNetwork("advertiserIdEnabled", String.valueOf(aFh1oSDK.getRevenue));
                        aFh1rSDK.getMonetizationNetwork("isGaidWithGps", String.valueOf(aFh1oSDK.getMonetizationNetwork));
                    }
                }
            }
        } else {
            aFh1rSDK.getClass();
            if (!this.component4.areAllFieldsValid()) {
                Map<String, Object> currencyIso4217Code2 = AFa1tSDK.getCurrencyIso4217Code(aFh1rSDK.getRevenue);
                currencyIso4217Code2.getClass();
                currencyIso4217Code2.put("ad_ids_disabled", Boolean.TRUE);
            } else {
                aFh1oSDK = this.component4.getCurrencyIso4217Code.component3;
                if (aFh1oSDK == null) {
                    return;
                }
                str = aFh1oSDK.getCurrencyIso4217Code;
                if (str != null) {
                    AFInAppEventType = (registerClient + 21) % 128;
                    aFh1rSDK.getMonetizationNetwork("gaidError", aFh1oSDK.getCurrencyIso4217Code);
                }
                str2 = aFh1oSDK.getMediationNetwork;
                if (str2 != null) {
                    registerClient = (AFInAppEventType + 95) % 128;
                    if (aFh1oSDK.getRevenue != null) {
                        aFh1rSDK.getMonetizationNetwork("advertiserId", str2);
                        aFh1rSDK.getMonetizationNetwork("advertiserIdEnabled", String.valueOf(aFh1oSDK.getRevenue));
                        aFh1rSDK.getMonetizationNetwork("isGaidWithGps", String.valueOf(aFh1oSDK.getMonetizationNetwork));
                    }
                }
            }
        }
        AFh1oSDK aFh1oSDK2 = this.component4.getCurrencyIso4217Code.component3;
        aFh1rSDK.getMonetizationNetwork("GAID_retry", String.valueOf(aFh1oSDK2 != null ? Intrinsics.b(aFh1oSDK2.areAllFieldsValid, Boolean.TRUE) : false));
        if (cd1.i(AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH).contains(aFh1rSDK.getMonetizationNetwork())) {
            int i4 = AFInAppEventType;
            int i5 = i4 + 99;
            registerClient = i5 % 128;
            int i6 = i5 % 2;
            AFc1kSDK aFc1kSDK = this.hashCode;
            if (i6 == 0) {
                AFd1hSDK aFd1hSDK = aFc1kSDK.component1;
                if (aFd1hSDK != null) {
                    Map<String, Object> currencyIso4217Code3 = AFa1tSDK.getCurrencyIso4217Code(aFh1rSDK.getRevenue);
                    currencyIso4217Code3.getClass();
                    currencyIso4217Code3.put("fetchAdIdLatency", Long.valueOf(aFd1hSDK.getMonetizationNetwork));
                    return;
                }
                registerClient = (i4 + 7) % 128;
                return;
            }
            AFd1hSDK aFd1hSDK2 = aFc1kSDK.component1;
            throw null;
        }
    }

    private void getRevenue(@NotNull Map<String, Object> map, @Nullable String str) {
        map.getClass();
        if (((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            int i2 = AFInAppEventType + 27;
            registerClient = i2 % 128;
            if (i2 % 2 == 0) {
                map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
                return;
            } else {
                map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
                throw null;
            }
        }
        String currencyIso4217Code = this.copydefault.getCurrencyIso4217Code(this.component2);
        if (currencyIso4217Code != null) {
            AFInAppEventType = (registerClient + 115) % 128;
            if (currencyIso4217Code.length() != 0) {
                AFInAppEventType = (registerClient + 55) % 128;
                map.put("imei", currencyIso4217Code);
            }
        }
        String strAFAdRevenueData = AFAdRevenueData(str);
        if (strAFAdRevenueData != null) {
            int i3 = AFInAppEventType + 29;
            registerClient = i3 % 128;
            int i4 = i3 % 2;
            AFc1qSDK aFc1qSDK = this.component2;
            if (i4 == 0) {
                aFc1qSDK.getCurrencyIso4217Code("androidIdCached", strAFAdRevenueData);
                map.put("android_id", strAFAdRevenueData);
            } else {
                aFc1qSDK.getCurrencyIso4217Code("androidIdCached", strAFAdRevenueData);
                map.put("android_id", strAFAdRevenueData);
                throw null;
            }
        } else {
            AFLogger.afInfoLog("Android ID was not collected.");
        }
        AFb1mSDK revenue = AFb1jSDK.getRevenue(this.getMediationNetwork);
        if (revenue != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Boolean bool = revenue.AFAdRevenueData;
            bool.getClass();
            linkedHashMap.put("isManual", bool);
            String str2 = revenue.getRevenue;
            str2.getClass();
            linkedHashMap.put("val", str2);
            Boolean bool2 = revenue.getCurrencyIso4217Code;
            if (bool2 != null) {
                linkedHashMap.put("isLat", bool2);
            }
            map.put("oaid", linkedHashMap);
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getRevenue(@NotNull Map<String, Object> map) {
        map.getClass();
        String mediationNetwork = AFb1iSDK.getMediationNetwork(this.component4.getMediationNetwork);
        if (mediationNetwork != null) {
            AFInAppEventType = (registerClient + 15) % 128;
            map.put("uid", mediationNetwork);
            if (this.component4.getMediationNetwork.getMonetizationNetwork("CUSTOM_INSTALL_ID_APPLIED", false)) {
                map.put("custom_install_id", Boolean.TRUE);
            }
            int i2 = registerClient + 59;
            AFInAppEventType = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    @NotNull
    public final Long AFAdRevenueData() {
        registerClient = (AFInAppEventType + 67) % 128;
        Long lValueOf = Long.valueOf(this.component4.n_().firstInstallTime);
        int i2 = AFInAppEventType + 61;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 67 / 0;
        }
        return lValueOf;
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        Map map = (Map) objArr[1];
        String str = (String) objArr[2];
        int i2 = AFInAppEventType + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        registerClient = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                map.getClass();
                str.getClass();
                String monetizationNetwork = aFg1oSDK.component2.getMonetizationNetwork("prev_event_name", (String) null);
                if (monetizationNetwork != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("prev_event_timestamp", aFg1oSDK.component2.getCurrencyIso4217Code("prev_event_timestamp", -1L));
                    jSONObject.put("prev_event_name", monetizationNetwork);
                    map.put("prev_event", jSONObject);
                    AFInAppEventType = (registerClient + 109) % 128;
                }
                aFg1oSDK.component2.getCurrencyIso4217Code("prev_event_name", str);
                aFg1oSDK.component2.getRevenue("prev_event_timestamp", System.currentTimeMillis());
                return null;
            }
            map.getClass();
            str.getClass();
            aFg1oSDK.component2.getMonetizationNetwork("prev_event_name", (String) null);
            throw null;
        } catch (Exception e) {
            AFLogger.afErrorLog("Error while processing previous event.", e);
            return null;
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getRevenue(@NotNull AFh1rSDK aFh1rSDK) {
        registerClient = (AFInAppEventType + 51) % 128;
        aFh1rSDK.getClass();
        Map<String, Object> map = aFh1rSDK.getRevenue;
        map.getClass();
        getCurrencyIso4217Code(map);
        Map<String, Object> map2 = aFh1rSDK.getRevenue;
        map2.getClass();
        getRevenue(map2, aFh1rSDK.component2);
        Map<String, Object> map3 = aFh1rSDK.getRevenue;
        map3.getClass();
        getCurrencyIso4217Code(map3, aFh1rSDK.component2);
        Map<String, Object> map4 = aFh1rSDK.getRevenue;
        map4.getClass();
        AFLogger(map4);
        Map<String, Object> map5 = aFh1rSDK.getRevenue;
        map5.getClass();
        AFAdRevenueData(new Object[]{this, map5}, -1408570686, 1408570695, System.identityHashCode(this));
        Map<String, Object> map6 = aFh1rSDK.getRevenue;
        map6.getClass();
        AFe1mSDK monetizationNetwork = aFh1rSDK.getMonetizationNetwork();
        monetizationNetwork.getClass();
        getMediationNetwork(map6, monetizationNetwork);
        int i2 = registerClient + 101;
        AFInAppEventType = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004d, code lost:
    
        if (r8.length() == 0) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String AFAdRevenueData(java.lang.String r8) {
        /*
            r7 = this;
            int r0 = com.appsflyer.internal.AFg1oSDK.AFInAppEventType
            int r0 = r0 + 15
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1oSDK.registerClient = r1
            int r0 = r0 % 2
            r1 = 0
            java.lang.String r2 = "collectAndroidId"
            r3 = 459904021(0x1b699415, float:1.9321156E-22)
            r4 = -459904011(0xffffffffe4966bf5, float:-2.2198326E22)
            r5 = 0
            if (r0 == 0) goto L2b
            java.lang.Object[] r0 = new java.lang.Object[]{r7}
            int r6 = java.lang.System.identityHashCode(r7)
            java.lang.Object r0 = AFAdRevenueData(r0, r4, r3, r6)
            com.appsflyer.AppsFlyerProperties r0 = (com.appsflyer.AppsFlyerProperties) r0
            boolean r0 = r0.getBoolean(r2, r1)
            if (r0 == 0) goto L63
            goto L3f
        L2b:
            java.lang.Object[] r0 = new java.lang.Object[]{r7}
            int r6 = java.lang.System.identityHashCode(r7)
            java.lang.Object r0 = AFAdRevenueData(r0, r4, r3, r6)
            com.appsflyer.AppsFlyerProperties r0 = (com.appsflyer.AppsFlyerProperties) r0
            boolean r0 = r0.getBoolean(r2, r1)
            if (r0 == 0) goto L63
        L3f:
            if (r8 == 0) goto L4f
            int r0 = com.appsflyer.internal.AFg1oSDK.AFInAppEventType
            int r0 = r0 + 73
            int r0 = r0 % 128
            com.appsflyer.internal.AFg1oSDK.registerClient = r0
            int r0 = r8.length()
            if (r0 != 0) goto L63
        L4f:
            int r8 = com.appsflyer.internal.AFg1oSDK.AFInAppEventType
            int r8 = r8 + 75
            int r8 = r8 % 128
            com.appsflyer.internal.AFg1oSDK.registerClient = r8
            boolean r8 = r7.equals()
            if (r8 == 0) goto L62
            java.lang.String r7 = r7.component4()
            return r7
        L62:
            return r5
        L63:
            if (r8 == 0) goto L66
            return r8
        L66:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1oSDK.AFAdRevenueData(java.lang.String):java.lang.String");
    }

    private final void getRevenue(Map<String, Object> map, int i2) {
        try {
            if (this.component4.n_().versionCode > this.component2.AFAdRevenueData("versionCode", 0)) {
                registerClient = (AFInAppEventType + 19) % 128;
                this.component2.getCurrencyIso4217Code("versionCode", this.component4.n_().versionCode);
                registerClient = (AFInAppEventType + 111) % 128;
            }
            map.put("app_version_code", String.valueOf(this.component4.n_().versionCode));
            map.put("app_version_name", this.component4.n_().versionName);
            map.put("targetSDKver", Integer.valueOf(this.component4.getRevenue.getRevenue.getApplicationInfo().targetSdkVersion));
            map.put("date1", getMediationNetwork().format(new Date(AFAdRevenueData().longValue())));
            map.put("date2", getMediationNetwork().format(new Date(this.component4.n_().lastUpdateTime)));
            Object[] objArr = new Object[1];
            a(new int[]{838955883, 1572681824, -657777570, 928082036, -728516784, 28330880, 808207368, 992361344}, 16 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr);
            String strIntern = ((String) objArr[0]).intern();
            SimpleDateFormat mediationNetwork = getMediationNetwork();
            mediationNetwork.getClass();
            map.put(strIntern, getRevenue(mediationNetwork, i2));
        } catch (Throwable th) {
            AFLogger.afErrorLog("Exception while collecting app version data ", th, true);
        }
    }

    private static void AFAdRevenueData(@NotNull Map<String, Object> map, @Nullable String str) {
        AFAdRevenueData(new Object[]{map, str}, 1172420534, -1172420527, (int) System.currentTimeMillis());
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final long getRevenue() {
        int i2 = registerClient + 67;
        AFInAppEventType = i2 % 128;
        int i3 = i2 % 2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i3 == 0) {
            int i4 = 92 / 0;
        }
        return jCurrentTimeMillis;
    }

    @NotNull
    private String getRevenue(@NotNull SimpleDateFormat simpleDateFormat, int i2) {
        String str;
        AFInAppEventType = (registerClient + 35) % 128;
        simpleDateFormat.getClass();
        String monetizationNetwork = this.component2.getMonetizationNetwork("appsFlyerFirstInstall", (String) null);
        if (monetizationNetwork == null) {
            if (i2 <= 1) {
                AFLogger.afDebugLog("AppsFlyer: first launch detected");
                str = simpleDateFormat.format(new Date());
            } else {
                registerClient = (AFInAppEventType + 41) % 128;
                str = "";
            }
            monetizationNetwork = str;
            this.component2.getCurrencyIso4217Code("appsFlyerFirstInstall", monetizationNetwork);
            AFInAppEventType = (registerClient + 103) % 128;
        }
        AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.GENERAL, jl5.h("AppsFlyer: first launch date: ", monetizationNetwork), false, 4, null);
        monetizationNetwork.getClass();
        return monetizationNetwork;
    }

    @Nullable
    private String getRevenue(int i2) {
        String monetizationNetwork;
        String string = ((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).getString("preInstallName");
        if (string != null) {
            int i3 = registerClient + 71;
            AFInAppEventType = i3 % 128;
            if (i3 % 2 != 0) {
                return string;
            }
            throw null;
        }
        if (this.component2.AFAdRevenueData("preInstallName")) {
            AFInAppEventType = (registerClient + 81) % 128;
            monetizationNetwork = this.component2.getMonetizationNetwork("preInstallName", (String) null);
        } else {
            if (i2 <= 1) {
                int i4 = (registerClient + 43) % 128;
                AFInAppEventType = i4;
                int i5 = i4 + 95;
                registerClient = i5 % 128;
                if (i5 % 2 == 0) {
                    String strCopy = copy();
                    if (strCopy == null) {
                        strCopy = getRevenue("AF_PRE_INSTALL_NAME");
                    }
                    string = strCopy;
                } else {
                    copy();
                    throw null;
                }
            }
            if (string != null) {
                int i6 = registerClient + 47;
                AFInAppEventType = i6 % 128;
                int i7 = i6 % 2;
                AFc1qSDK aFc1qSDK = this.component2;
                if (i7 == 0) {
                    aFc1qSDK.getCurrencyIso4217Code("preInstallName", string);
                    int i8 = 41 / 0;
                } else {
                    aFc1qSDK.getCurrencyIso4217Code("preInstallName", string);
                }
            }
            monetizationNetwork = string;
        }
        if (monetizationNetwork != null) {
            registerClient = (AFInAppEventType + 83) % 128;
            ((AppsFlyerProperties) AFAdRevenueData(new Object[]{this}, -459904011, 459904021, System.identityHashCode(this))).set("preInstallName", monetizationNetwork);
        }
        return monetizationNetwork;
    }

    private final String getRevenue(String str) {
        int i2 = registerClient + 73;
        AFInAppEventType = i2 % 128;
        int i3 = i2 % 2;
        AFc1pSDK aFc1pSDK = this.component4;
        if (i3 != 0) {
            return aFc1pSDK.AFAdRevenueData(str);
        }
        aFc1pSDK.AFAdRevenueData(str);
        throw null;
    }

    private static void getRevenue(@NotNull Map<String, Object> map, @NotNull AFh1rSDK aFh1rSDK) {
        map.getClass();
        aFh1rSDK.getClass();
        String str = aFh1rSDK.component3;
        if (str != null) {
            map.put("eventName", str);
            Map map2 = aFh1rSDK.getCurrencyIso4217Code;
            if (map2 == null) {
                map2 = new HashMap();
            }
            map.put("eventValue", new JSONObject(map2).toString());
        }
    }

    private static String getRevenue(File file, String str) {
        return (String) AFAdRevenueData(new Object[]{file, str}, -139647192, 139647195, (int) System.currentTimeMillis());
    }
}
