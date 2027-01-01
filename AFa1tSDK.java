package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.billingclient.api.BillingClient;
import com.appsflyer.AFAdRevenueData;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AFLogger;
import com.appsflyer.AFPurchaseDetails;
import com.appsflyer.AppsFlyerConsent;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerInAppPurchaseValidationCallback;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFe1lSDK.AnonymousClass5;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.platform_extension.PluginInfo;
import com.google.android.gms.common.GoogleApiAvailability;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.dv9;
import j$.util.DesugarTimeZone;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFa1tSDK extends AppsFlyerLib {
    private static int $10 = 0;
    private static int $11 = 1;
    public static final String AFAdRevenueData;
    private static int AFInAppEventParameterName = 0;
    private static int AFInAppEventType = 0;
    private static int AFKeystoreWrapper = 0;
    private static byte[] AFLogger = null;
    private static AFa1tSDK component1 = null;
    private static int d = 0;
    public static final String getMediationNetwork;
    static AppsFlyerInAppPurchaseValidatorListener getRevenue = null;
    private static short[] registerClient = null;
    private static int unregisterClient = 1;
    Application component4;
    private boolean copy;
    private SharedPreferences copydefault;
    private AFf1mSDK equals;
    private Map<Long, String> hashCode;
    public volatile AppsFlyerConversionListener getMonetizationNetwork = null;
    private long component2 = -1;
    long getCurrencyIso4217Code = -1;
    private long areAllFieldsValid = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
    boolean component3 = false;

    @NonNull
    private final AFc1eSDK toString = new AFc1eSDK();

    /* JADX INFO: renamed from: com.appsflyer.internal.AFa1tSDK$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] getMonetizationNetwork;

        static {
            int[] iArr = new int[AppsFlyerProperties.EmailsCryptType.values().length];
            getMonetizationNetwork = iArr;
            try {
                iArr[AppsFlyerProperties.EmailsCryptType.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                getMonetizationNetwork[AppsFlyerProperties.EmailsCryptType.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        component2();
        AFAdRevenueData = "352";
        getMediationNetwork = "6.17";
        getRevenue = null;
        component1 = new AFa1tSDK();
        unregisterClient = (d + 39) % 128;
    }

    public AFa1tSDK() {
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afDebugLog().getRevenue();
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afDebugLog().getMediationNetwork();
        AFe1lSDK aFe1lSDKEquals = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).equals();
        aFe1lSDKEquals.getMonetizationNetwork.add(new AFa1ySDK());
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        String str = (String) objArr[1];
        ((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).copydefault().AFAdRevenueData("setInstallId", new String[0]);
        if (!aFa1tSDK.copy) {
            unregisterClient = (d + 61) % 128;
            AFLogger.INSTANCE.d(AFg1cSDK.GENERAL, "AppsFlyerLib.init() method should be called first");
            return null;
        }
        if (((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).getMonetizationNetwork().getCurrencyIso4217Code("APPSFLYER_ALLOW_CUSTOM_INSTALL_ID")) {
            if (str != null) {
                AFb1iSDK.getRevenue(str, ((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).component1());
                return null;
            }
            d = (unregisterClient + 23) % 128;
            AFLogger.INSTANCE.d(AFg1cSDK.GENERAL, "AppsFlyer installId can't be null");
            return null;
        }
        int i2 = d + 59;
        unregisterClient = i2 % 128;
        if (i2 % 2 != 0) {
            AFLogger.INSTANCE.d(AFg1cSDK.GENERAL, "APPSFLYER_ALLOW_CUSTOM_INSTALL_ID Manifest flag should be set to true first");
            return null;
        }
        AFLogger.INSTANCE.d(AFg1cSDK.GENERAL, "APPSFLYER_ALLOW_CUSTOM_INSTALL_ID Manifest flag should be set to true first");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00df  */
    private static void a(byte b, short s, int i2, int i3, int i4, Object[] objArr) {
        int i5;
        boolean z;
        int i6;
        AFk1lSDK aFk1lSDK = new AFk1lSDK();
        StringBuilder sb = new StringBuilder();
        int i7 = i2 + ((int) (((long) AFInAppEventType) ^ (-604219206472243550L)));
        boolean z2 = i7 == -1;
        if (z2) {
            $11 = ($10 + 71) % 128;
            byte[] bArr = AFLogger;
            if (bArr != null) {
                int length = bArr.length;
                byte[] bArr2 = new byte[length];
                for (int i8 = 0; i8 < length; i8++) {
                    $10 = ($11 + 93) % 128;
                    bArr2[i8] = (byte) (((long) bArr[i8]) ^ (-604219206472243550L));
                }
                bArr = bArr2;
            }
            if (bArr != null) {
                int i9 = $10 + 91;
                $11 = i9 % 128;
                i7 = (byte) (((byte) (((long) (i9 % 2 == 0 ? AFLogger[i3 << ((int) (((long) AFKeystoreWrapper) & (-604219206472243550L)))] : AFLogger[((int) (((long) AFKeystoreWrapper) ^ (-604219206472243550L))) + i3])) ^ (-604219206472243550L))) + ((int) (((long) AFInAppEventType) ^ (-604219206472243550L))));
            } else {
                i7 = (short) (((short) (((long) registerClient[((int) (((long) AFKeystoreWrapper) ^ (-604219206472243550L))) + i3]) ^ (-604219206472243550L))) + ((int) (((long) AFInAppEventType) ^ (-604219206472243550L))));
            }
        }
        if (i7 > 0) {
            int i10 = ((i3 + i7) - 2) + ((int) (((long) AFKeystoreWrapper) ^ (-604219206472243550L)));
            if (z2) {
                int i11 = $11 + 3;
                $10 = i11 % 128;
                if (i11 % 2 != 0) {
                    i5 = 0;
                } else {
                    i5 = 1;
                }
            } else {
                i5 = 0;
            }
            aFk1lSDK.AFAdRevenueData = i10 + i5;
            char c = (char) (i4 + ((int) (((long) AFInAppEventParameterName) ^ (-604219206472243550L))));
            aFk1lSDK.getCurrencyIso4217Code = c;
            sb.append(c);
            aFk1lSDK.getRevenue = aFk1lSDK.getCurrencyIso4217Code;
            byte[] bArr3 = AFLogger;
            if (bArr3 != null) {
                int length2 = bArr3.length;
                byte[] bArr4 = new byte[length2];
                for (int i12 = 0; i12 < length2; i12++) {
                    bArr4[i12] = (byte) (((long) bArr3[i12]) ^ (-604219206472243550L));
                }
                bArr3 = bArr4;
            }
            if (bArr3 != null) {
                int i13 = $10 + 35;
                $11 = i13 % 128;
                if (i13 % 2 == 0) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            aFk1lSDK.getMediationNetwork = 1;
            while (aFk1lSDK.getMediationNetwork < i7) {
                if (z) {
                    int i14 = $11 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
                    $10 = i14 % 128;
                    int i15 = i14 % 2;
                    int i16 = aFk1lSDK.AFAdRevenueData;
                    if (i15 != 0) {
                        byte[] bArr5 = AFLogger;
                        aFk1lSDK.AFAdRevenueData = i16 >> 1;
                        i6 = aFk1lSDK.getRevenue * (((byte) (((byte) (((long) bArr5[i16]) * (-604219206472243550L))) * s)) ^ b);
                    } else {
                        byte[] bArr6 = AFLogger;
                        aFk1lSDK.AFAdRevenueData = i16 - 1;
                        i6 = aFk1lSDK.getRevenue + (((byte) (((byte) (((long) bArr6[i16]) ^ (-604219206472243550L))) + s)) ^ b);
                    }
                    aFk1lSDK.getCurrencyIso4217Code = (char) i6;
                } else {
                    short[] sArr = registerClient;
                    int i17 = aFk1lSDK.AFAdRevenueData;
                    aFk1lSDK.AFAdRevenueData = i17 - 1;
                    aFk1lSDK.getCurrencyIso4217Code = (char) (aFk1lSDK.getRevenue + (((short) (((short) (((long) sArr[i17]) ^ (-604219206472243550L))) + s)) ^ b));
                }
                sb.append(aFk1lSDK.getCurrencyIso4217Code);
                aFk1lSDK.getRevenue = aFk1lSDK.getCurrencyIso4217Code;
                aFk1lSDK.getMediationNetwork++;
            }
        }
        objArr[0] = sb.toString();
    }

    private static /* synthetic */ Object areAllFieldsValid(Object[] objArr) {
        Context context = (Context) objArr[0];
        PackageInfo packageInfo = (PackageInfo) objArr[1];
        int i2 = unregisterClient + 7;
        d = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                int i3 = packageInfo.applicationInfo.flags;
                throw null;
            }
            if ((packageInfo.applicationInfo.flags & 32768) != 0) {
                if (Build.VERSION.SDK_INT >= 31) {
                    if (context.getResources().getIdentifier("appsflyer_data_extraction_rules", "xml", context.getPackageName()) == 0) {
                        AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "'allowBackup' is set to true; appsflyer_data_extraction_rules.xml is NOT detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <data-extraction-rules> both in <device-transfer> and <cloud-backup>.\nIf Appsflyer's Purchase Connector is in use then you also must add to <device-transfer> and <cloud-backup> the following excludes: <exclude domain=\"sharedpref\" path=\"appsflyer-purchase-data\"/> AND <exclude domain=\"database\" path=\"afpurchases.db\"/>", true);
                        return null;
                    }
                    unregisterClient = (d + 35) % 128;
                    AFLogger.INSTANCE.i(AFg1cSDK.GENERAL, "appsflyer_data_extraction_rules.xml detected, using AppsFlyer data extraction rules for AppsFlyer SDK data", true);
                    return null;
                }
                if (context.getResources().getIdentifier("appsflyer_backup_rules", "xml", context.getPackageName()) != 0) {
                    AFLogger.INSTANCE.i(AFg1cSDK.GENERAL, "appsflyer_backup_rules.xml detected, using AppsFlyer defined backup rules for AppsFlyer SDK data", true);
                    return null;
                }
                AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "'allowBackup' is set to true; appsflyer_backup_rules.xml is NOT detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <full-backup-content> rules.\nIf Appsflyer's Purchase Connector is in use then you also must add the following to your rules: <exclude domain=\"sharedpref\" path=\"appsflyer-purchase-data\"/> AND <exclude domain=\"database\" path=\"afpurchases.db\"/>", true);
            }
            return null;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "Exception while checking BackupRules: ", th);
            return null;
        }
    }

    @SuppressLint({"DiscouragedApi"})
    private static void c_(Context context, PackageInfo packageInfo) {
        getMediationNetwork(new Object[]{context, packageInfo}, 595451131, -595451120, (int) System.currentTimeMillis());
    }

    private static /* synthetic */ Object component2(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        String[] strArr = (String[]) objArr[1];
        d = (unregisterClient + 1) % 128;
        List<String> listAsList = Arrays.asList(strArr);
        List<List<String>> list = ((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).i().getMediationNetwork;
        if (!list.contains(listAsList)) {
            int i2 = unregisterClient + 67;
            d = i2 % 128;
            if (i2 % 2 != 0) {
                list.add(listAsList);
                throw null;
            }
            list.add(listAsList);
        }
        return null;
    }

    private static /* synthetic */ Object component3(Object[] objArr) {
        final AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        try {
            final AFi1fSDK aFi1fSDKV = ((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).v();
            if (aFi1fSDKV == null) {
                int i2 = unregisterClient + 15;
                d = i2 % 128;
                if (i2 % 2 != 0) {
                    throw null;
                }
            } else if (aFi1fSDKV.getRevenue()) {
                aFi1fSDKV.getCurrencyIso4217Code(new AFi1cSDK() { // from class: com.appsflyer.internal.a
                    @Override // com.appsflyer.internal.AFi1cSDK
                    public final void onRequestFinished() {
                        this.a.getMonetizationNetwork(aFi1fSDKV);
                    }
                });
                int i3 = d + 109;
                unregisterClient = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
            } else if (!aFi1fSDKV.getMediationNetwork()) {
                aFa1tSDK.getCurrencyIso4217Code(aFi1fSDKV);
            }
            return null;
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("Error at attempt to request PIA token", th);
            AFLogger.afRDLog("Get PIA token failed with exception:".concat(String.valueOf(th)));
            return null;
        }
    }

    private static /* synthetic */ Object component4(Object[] objArr) {
        AFc1eSDK aFc1eSDK;
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        Context context = (Context) objArr[1];
        int i2 = unregisterClient;
        int i3 = i2 + 59;
        d = i3 % 128;
        if (i3 % 2 != 0) {
            aFc1eSDK = aFa1tSDK.toString;
            int i4 = 99 / 0;
            if (context == null) {
                return null;
            }
        } else {
            aFc1eSDK = aFa1tSDK.toString;
            if (context == null) {
                return null;
            }
        }
        AFc1iSDK aFc1iSDK = aFc1eSDK.getRevenue;
        if (context == null) {
            return null;
        }
        d = (i2 + 101) % 128;
        aFc1iSDK.getRevenue = context.getApplicationContext();
        return null;
    }

    private static /* synthetic */ Object copy(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        unregisterClient = (d + 77) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).copydefault().AFAdRevenueData("setCollectAndroidID", String.valueOf(zBooleanValue));
        AFAdRevenueData(AppsFlyerProperties.COLLECT_ANDROID_ID, Boolean.toString(zBooleanValue));
        AFAdRevenueData(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, Boolean.toString(zBooleanValue));
        int i2 = d + 23;
        unregisterClient = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object copydefault(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        int i2 = 1;
        String str = (String) objArr[1];
        AFh1rSDK currencyIso4217Code = new AFh1jSDK().getCurrencyIso4217Code(((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).getMonetizationNetwork().getMediationNetwork.AFAdRevenueData("appsFlyerCount", 0));
        currencyIso4217Code.component4 = str;
        if (str != null) {
            int i3 = unregisterClient + 109;
            d = i3 % 128;
            if (i3 % 2 == 0 ? str.length() > 5 : str.length() > 3) {
                if (((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).registerClient().getMonetizationNetwork(currencyIso4217Code)) {
                    int i4 = unregisterClient + 87;
                    d = i4 % 128;
                    int i5 = i4 % 2;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    if (i5 != 0) {
                        AFj1dSDK.getCurrencyIso4217Code(((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).getCurrencyIso4217Code(), new e(i2, aFa1tSDK, currencyIso4217Code), 5L, timeUnit);
                        throw null;
                    }
                    AFj1dSDK.getCurrencyIso4217Code(((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).getCurrencyIso4217Code(), new e(i2, aFa1tSDK, currencyIso4217Code), 5L, timeUnit);
                }
            }
        }
        d = (unregisterClient + 61) % 128;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    public static synchronized SharedPreferences d_(Context context) {
        AFa1tSDK revenue;
        SharedPreferences sharedPreferences;
        try {
            unregisterClient = (d + 67) % 128;
            if (getRevenue().copydefault == null) {
                int i2 = d + 79;
                unregisterClient = i2 % 128;
                StrictMode.ThreadPolicy threadPolicy = i2 % 2;
                try {
                    if (threadPolicy == 0) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        revenue = getRevenue();
                        sharedPreferences = context.getApplicationContext().getSharedPreferences("appsflyer-data", 1);
                        threadPolicy = threadPolicyAllowThreadDiskReads;
                    } else {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                        revenue = getRevenue();
                        sharedPreferences = context.getApplicationContext().getSharedPreferences("appsflyer-data", 0);
                        threadPolicy = threadPolicyAllowThreadDiskReads2;
                    }
                    revenue.copydefault = sharedPreferences;
                    StrictMode.setThreadPolicy(threadPolicy);
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicy);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return getRevenue().copydefault;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x007d  */
    public /* synthetic */ void e_(Context context, Intent intent) {
        boolean z;
        int i2 = d + 67;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).i();
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).component1();
            throw null;
        }
        getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
        AFa1oSDK aFa1oSDKI = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).i();
        AFc1qSDK aFc1qSDKComponent1 = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).component1();
        Uri data = (intent == null || !"android.intent.action.VIEW".equals(intent.getAction())) ? null : intent.getData();
        if (data != null) {
            unregisterClient = (d + 9) % 128;
            if (data.toString().isEmpty()) {
                z = false;
            } else {
                int i3 = unregisterClient + 25;
                d = i3 % 128;
                if (i3 % 2 != 0) {
                    z = false;
                } else {
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (aFc1qSDKComponent1.getMonetizationNetwork("ddl_sent", false) && !z) {
            unregisterClient = (d + 97) % 128;
            aFa1oSDKI.getRevenue("No direct deep link", null);
            return;
        }
        aFa1oSDKI.f_(AFa1jSDK.getCurrencyIso4217Code(aFa1oSDKI.areAllFieldsValid.afErrorLogForExcManagerOnly()), intent, context);
        int i4 = unregisterClient + 113;
        d = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void equals() {
        int i2 = d + 49;
        unregisterClient = i2 % 128;
        if (i2 % 2 != 0) {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventType().getCurrencyIso4217Code();
            getMediationNetwork(new Object[]{this}, -62521362, 62521374, System.identityHashCode(this));
        } else {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventType().getCurrencyIso4217Code();
            getMediationNetwork(new Object[]{this}, -62521362, 62521374, System.identityHashCode(this));
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:83:0x02ae A[PHI: r11
      0x02ae: PHI (r11v28 com.appsflyer.PurchaseHandler) = (r11v27 com.appsflyer.PurchaseHandler), (r11v33 com.appsflyer.PurchaseHandler) binds: [B:82:0x02ac, B:79:0x0284] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01f3, code lost:
    
        if (r10 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x020d, code lost:
    
        if (r10 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x020f, code lost:
    
        com.appsflyer.internal.AFa1tSDK.d = (com.appsflyer.internal.AFa1tSDK.unregisterClient + 89) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0217, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0218, code lost:
    
        getMediationNetwork(new java.lang.Object[]{r11, r10}, 1660171219, -1660171210, java.lang.System.identityHashCode(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x023b, code lost:
    
        return com.appsflyer.internal.AFb1iSDK.getMediationNetwork(((com.appsflyer.internal.AFc1dSDK) getMediationNetwork(new java.lang.Object[]{r11}, 2094756742, -2094756729, java.lang.System.identityHashCode(r11))).getMonetizationNetwork().getMediationNetwork);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object getMediationNetwork(java.lang.Object[] r10, int r11, int r12, int r13) {
        /*
            Method dump skipped, instruction units count: 996
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1tSDK.getMediationNetwork(java.lang.Object[], int, int, int):java.lang.Object");
    }

    private void getRevenue(Map<String, Object> map) {
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            return;
        }
        d = (unregisterClient + 51) % 128;
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false) || map.get("advertiserId") == null) {
            return;
        }
        d = (unregisterClient + 95) % 128;
        try {
            if (AFk1ySDK.getMonetizationNetwork(((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afErrorLog().getRevenue) && map.remove("android_id") != null) {
                AFLogger.afInfoLog("validateGaidAndIMEI :: removing: android_id");
            }
            if (!AFk1ySDK.getMonetizationNetwork(((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().AFAdRevenueData()) || map.remove("imei") == null) {
                return;
            }
            unregisterClient = (d + 71) % 128;
            AFLogger.afInfoLog("validateGaidAndIMEI :: removing: imei");
        } catch (Exception e) {
            AFLogger.afErrorLog("failed to remove IMEI or AndroidID key from params; ", e);
        }
    }

    private static /* synthetic */ Object hashCode(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        int i2 = unregisterClient + 93;
        d = i2 % 128;
        if (i2 % 2 == 0 ? aFa1tSDK.component2 > 0 : aFa1tSDK.component2 > 1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - aFa1tSDK.component2;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS Z", Locale.US);
            String mediationNetwork = getMediationNetwork(simpleDateFormat, aFa1tSDK.component2);
            String mediationNetwork2 = getMediationNetwork(simpleDateFormat, aFa1tSDK.getCurrencyIso4217Code);
            if (jCurrentTimeMillis < aFa1tSDK.areAllFieldsValid && !aFa1tSDK.isStopped()) {
                long j = aFa1tSDK.areAllFieldsValid;
                StringBuilder sbO = dv9.o("Last Launch attempt: ", mediationNetwork, ";\nLast successful Launch event: ", mediationNetwork2, ";\nThis launch is blocked: ");
                sbO.append(jCurrentTimeMillis);
                sbO.append(" ms < ");
                sbO.append(j);
                sbO.append(" ms");
                AFLogger.afInfoLog(sbO.toString());
                return Boolean.TRUE;
            }
            if (!aFa1tSDK.isStopped()) {
                d = (unregisterClient + 105) % 128;
                StringBuilder sbO2 = dv9.o("Last Launch attempt: ", mediationNetwork, ";\nLast successful Launch event: ", mediationNetwork2, ";\nSending launch (+");
                sbO2.append(jCurrentTimeMillis);
                sbO2.append(" ms)");
                AFLogger.afInfoLog(sbO2.toString());
            }
        } else if (!aFa1tSDK.isStopped()) {
            int i3 = unregisterClient + 31;
            d = i3 % 128;
            if (i3 % 2 != 0) {
                AFLogger.afInfoLog("Sending first launch for this session!");
                throw null;
            }
            AFLogger.afInfoLog("Sending first launch for this session!");
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    private static /* synthetic */ Object toString(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i2 = d + 65;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 49 / 0;
            if (map != null) {
                ((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).copydefault().AFAdRevenueData("setAdditionalData", map.toString());
                AppsFlyerProperties.getInstance().setCustomData(new JSONObject(map).toString());
            }
        } else if (map != null) {
            ((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).copydefault().AFAdRevenueData("setAdditionalData", map.toString());
            AppsFlyerProperties.getInstance().setCustomData(new JSONObject(map).toString());
        }
        d = (unregisterClient + 19) % 128;
        return null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void addPushNotificationDeepLinkPath(String... strArr) {
        getMediationNetwork(new Object[]{this, strArr}, -1378401158, 1378401168, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void anonymizeUser(boolean z) {
        d = (unregisterClient + 61) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("anonymizeUser", String.valueOf(z));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, z);
        unregisterClient = (d + 25) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void appendParametersToDeepLinkingURL(String str, Map<String, String> map) {
        unregisterClient = (d + 11) % 128;
        AFa1oSDK aFa1oSDKI = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).i();
        aFa1oSDKI.AFAdRevenueData = str;
        aFa1oSDKI.getRevenue = map;
        d = (unregisterClient + 55) % 128;
    }

    public final void b_(Context context, Intent intent) {
        getMediationNetwork(new Object[]{this, context, intent}, -1552721099, 1552721099, System.identityHashCode(this));
    }

    public final void component1() {
        unregisterClient = (d + 105) % 128;
        if (AFe1bSDK.component3()) {
            unregisterClient = (d + 75) % 128;
            return;
        }
        AFc1dSDK aFc1dSDK = (AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this));
        AFe1lSDK aFe1lSDKEquals = aFc1dSDK.equals();
        aFe1lSDKEquals.getRevenue.execute(aFe1lSDKEquals.new AnonymousClass5(new AFe1bSDK(aFc1dSDK)));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void disableAppSetId() {
        unregisterClient = (d + 35) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afErrorLog().component4 = true;
        unregisterClient = (d + 69) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableFacebookDeferredApplinks(boolean z) {
        unregisterClient = (d + 67) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).w().getCurrencyIso4217Code(z);
        d = (unregisterClient + 39) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableTCFDataCollection(boolean z) {
        int i2 = d + 57;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            AFAdRevenueData(AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION, Boolean.toString(z));
            int i3 = 51 / 0;
        } else {
            AFAdRevenueData(AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION, Boolean.toString(z));
        }
        d = (unregisterClient + 29) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Nullable
    public final String getAppsFlyerUID(@NonNull Context context) {
        return (String) getMediationNetwork(new Object[]{this, context}, 1377152573, -1377152557, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAttributionId(Context context) {
        unregisterClient = (d + 75) % 128;
        getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
        String strAFAdRevenueData = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).getMonetizationNetwork().AFAdRevenueData(context);
        int i2 = d + 75;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 63 / 0;
        }
        return strAFAdRevenueData;
    }

    public final void getCurrencyIso4217Code(AFh1rSDK aFh1rSDK) {
        long j;
        int i2 = unregisterClient + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            Context context = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFLogger().getRevenue;
            throw null;
        }
        Context context2 = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFLogger().getRevenue;
        boolean z = true;
        if (context2 == null) {
            AFLogger.INSTANCE.d(AFg1cSDK.ATTRIBUTION, "sendWithEvent - got null context. skipping event/launch.", true);
            return;
        }
        String currencyIso4217Code = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().getCurrencyIso4217Code();
        AppsFlyerRequestListener appsFlyerRequestListener = aFh1rSDK.getMediationNetwork;
        if (currencyIso4217Code == null || currencyIso4217Code.length() == 0) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK = AFg1cSDK.GENERAL;
            aFLogger.i(aFg1cSDK, "AppsFlyer dev key is missing!!! Please use  AppsFlyerLib.getInstance().setAppsFlyerKey(...) to set it. ", true);
            aFLogger.i(aFg1cSDK, "AppsFlyer will not track this event.", true);
            if (appsFlyerRequestListener != null) {
                appsFlyerRequestListener.onError(41, "No dev key");
                unregisterClient = (d + 53) % 128;
                return;
            }
            return;
        }
        AFc1qSDK currencyIso4217Code2 = getCurrencyIso4217Code(context2);
        AppsFlyerProperties.getInstance().saveProperties(currencyIso4217Code2);
        if (!((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().getRevenue()) {
            AFLogger.INSTANCE.i(AFg1cSDK.GENERAL, "sendWithEvent from activity: ".concat(context2.getClass().getName()), true);
        }
        boolean mediationNetwork = aFh1rSDK.getMediationNetwork();
        Map<String, ?> monetizationNetwork = getMonetizationNetwork(aFh1rSDK);
        if (((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().getRevenue()) {
            AFLogger.INSTANCE.i(AFg1cSDK.GENERAL, "AppsFlyerLib.sendWithEvent");
        }
        int currencyIso4217Code3 = getCurrencyIso4217Code(currencyIso4217Code2, false);
        getRevenue(monetizationNetwork);
        AFa1uSDK aFa1uSDK = new AFa1uSDK(getMonetizationNetwork(), aFh1rSDK.getCurrencyIso4217Code(monetizationNetwork).getCurrencyIso4217Code(currencyIso4217Code3), getMonetizationNetwork().w().getMonetizationNetwork());
        if (mediationNetwork) {
            unregisterClient = (d + 69) % 128;
            boolean z2 = false;
            for (AFj1qSDK aFj1qSDK : areAllFieldsValid()) {
                if (aFj1qSDK.component2 == AFj1qSDK.AFa1ySDK.STARTED) {
                    AFLogger aFLogger2 = AFLogger.INSTANCE;
                    AFg1cSDK aFg1cSDK2 = AFg1cSDK.REFERRER;
                    StringBuilder sb = new StringBuilder("Failed to get ");
                    sb.append(aFj1qSDK.areAllFieldsValid);
                    sb.append(" referrer, wait ...");
                    aFLogger2.d(aFg1cSDK2, sb.toString());
                    z2 = true;
                }
            }
            if (((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).w().AFAdRevenueData()) {
                AFLogger.INSTANCE.d(AFg1cSDK.REFERRER, "fetching Facebook deferred AppLink data, wait ...");
                z2 = true;
            }
            if (!((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().getMediationNetwork()) {
                z = z2;
            }
        } else {
            z = false;
        }
        ScheduledExecutorService currencyIso4217Code4 = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).getCurrencyIso4217Code();
        if (z) {
            d = (unregisterClient + 3) % 128;
            j = 500;
        } else {
            j = 0;
        }
        AFj1dSDK.getCurrencyIso4217Code(currencyIso4217Code4, aFa1uSDK, j, TimeUnit.MILLISECONDS);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostName() {
        return (String) getMediationNetwork(new Object[]{this}, 847967097, -847967080, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostPrefix() {
        int i2 = d + 97;
        unregisterClient = i2 % 128;
        if (i2 % 2 != 0) {
            return ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFKeystoreWrapper().getMediationNetwork();
        }
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFKeystoreWrapper().getMediationNetwork();
        throw null;
    }

    @NonNull
    public final Map<String, Object> getMonetizationNetwork(AFh1rSDK aFh1rSDK) {
        boolean z;
        Context context = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFLogger().getRevenue;
        AFc1qSDK currencyIso4217Code = getCurrencyIso4217Code(context);
        AFg1qSDK aFg1qSDKComponent2 = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).component2();
        boolean revenue = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().getRevenue();
        boolean mediationNetwork = aFh1rSDK.getMediationNetwork();
        Map<String, Object> map = aFh1rSDK.getRevenue;
        long time = new Date().getTime();
        Object[] objArr = new Object[1];
        a((byte) (67 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), (short) (TextUtils.getOffsetAfter("", 0) + 83), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 11, 1565123946 - View.resolveSizeAndState(0, 0, 0), 1858031032 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr);
        map.put(((String) objArr[0]).intern(), Long.toString(time));
        try {
            if (revenue) {
                d = (unregisterClient + 39) % 128;
                AFLogger.INSTANCE.i(AFg1cSDK.GENERAL, "AppsFlyer SDK Reporting has been stopped", true);
            } else {
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1cSDK aFg1cSDK = AFg1cSDK.GENERAL;
                StringBuilder sb = new StringBuilder("******* sendTrackingWithEvent: ");
                sb.append(mediationNetwork ? "Launch" : aFh1rSDK.component3);
                aFLogger.i(aFg1cSDK, sb.toString(), true);
            }
            getMediationNetwork(new Object[]{context}, -195097355, 195097363, (int) System.currentTimeMillis());
            int currencyIso4217Code2 = getCurrencyIso4217Code(currencyIso4217Code, mediationNetwork);
            if (aFh1rSDK.component3 != null) {
                d = (unregisterClient + 29) % 128;
                z = true;
            } else {
                z = false;
            }
            int iIntValue = ((Integer) getMediationNetwork(new Object[]{currencyIso4217Code, Boolean.valueOf(z)}, -1121211784, 1121211791, (int) System.currentTimeMillis())).intValue();
            if (mediationNetwork && currencyIso4217Code2 == 1) {
                d = (unregisterClient + 79) % 128;
                AppsFlyerProperties.getInstance().getMediationNetwork = true;
            }
            aFg1qSDKComponent2.getMonetizationNetwork(map, currencyIso4217Code2, iIntValue);
            return map;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "Error while preparing to send event", th, true, true, true);
            return map;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getOutOfStore(Context context) {
        d = (unregisterClient + 29) % 128;
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        if (string != null) {
            return string;
        }
        String strAFAdRevenueData = AFAdRevenueData(context, "AF_STORE");
        if (strAFAdRevenueData != null) {
            unregisterClient = (d + 59) % 128;
            return strAFAdRevenueData;
        }
        AFLogger.afInfoLog("No out-of-store value set");
        return null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getSdkVersion() {
        unregisterClient = (d + 29) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("getSdkVersion", new String[0]);
        String strComponent4 = AFc1pSDK.component4();
        unregisterClient = (d + 113) % 128;
        return strComponent4;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final AppsFlyerLib init(@NonNull String str, AppsFlyerConversionListener appsFlyerConversionListener, @NonNull Context context) {
        String str2;
        final int i2 = 1;
        if (!this.copy) {
            this.copy = true;
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().getCurrencyIso4217Code(str);
            if (context != null) {
                getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
                Application applicationN_ = AFj1iSDK.N_(context);
                if (applicationN_ != null) {
                    int i3 = unregisterClient + 85;
                    d = i3 % 128;
                    if (i3 % 2 != 0) {
                        this.component4 = applicationN_;
                        throw null;
                    }
                    this.component4 = applicationN_;
                    final int i4 = 0;
                    ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFAdRevenueData().execute(new Runnable(this) { // from class: com.appsflyer.internal.b
                        public final /* synthetic */ AFa1tSDK b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = i4;
                            AFa1tSDK aFa1tSDK = this.b;
                            switch (i5) {
                                case 0:
                                    aFa1tSDK.equals();
                                    break;
                                default:
                                    aFa1tSDK.copydefault();
                                    break;
                            }
                        }
                    });
                    ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).areAllFieldsValid().getRevenue = System.currentTimeMillis();
                    AFe1lSDK aFe1lSDKEquals = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).equals();
                    aFe1lSDKEquals.getRevenue.execute(aFe1lSDKEquals.new AnonymousClass5(new AFe1eSDK(getMonetizationNetwork())));
                    AFi1tSDK aFi1tSDKUnregisterClient = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).unregisterClient();
                    aFi1tSDKUnregisterClient.getMonetizationNetwork = Build.VERSION.SDK_INT >= 31 ? new AFi1sSDK(aFi1tSDKUnregisterClient.getMediationNetwork) : new AFi1qSDK(aFi1tSDKUnregisterClient.getMediationNetwork);
                    ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afRDLog().getMediationNetwork(new c(this));
                    ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).component3().getRevenue(getCurrencyIso4217Code());
                    AFj1sSDK aFj1sSDKRegisterClient = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).registerClient();
                    Runnable runnable = new Runnable(this) { // from class: com.appsflyer.internal.b
                        public final /* synthetic */ AFa1tSDK b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = i2;
                            AFa1tSDK aFa1tSDK = this.b;
                            switch (i5) {
                                case 0:
                                    aFa1tSDK.equals();
                                    break;
                                default:
                                    aFa1tSDK.copydefault();
                                    break;
                            }
                        }
                    };
                    AFi1aSDK revenue = aFj1sSDKRegisterClient.getRevenue(runnable);
                    Runnable runnableAFAdRevenueData = aFj1sSDKRegisterClient.AFAdRevenueData(revenue, runnable);
                    aFj1sSDKRegisterClient.AFAdRevenueData(revenue);
                    aFj1sSDKRegisterClient.AFAdRevenueData(new AFj1oSDK(aFj1sSDKRegisterClient.getCurrencyIso4217Code.getMonetizationNetwork(), runnableAFAdRevenueData));
                    aFj1sSDKRegisterClient.AFAdRevenueData(new AFj1vSDK(runnableAFAdRevenueData, aFj1sSDKRegisterClient.getCurrencyIso4217Code, new AFj1wSDK()));
                    aFj1sSDKRegisterClient.AFAdRevenueData(new AFj1tSDK(runnableAFAdRevenueData, aFj1sSDKRegisterClient.getCurrencyIso4217Code));
                    aFj1sSDKRegisterClient.AFAdRevenueData(new AFj1uSDK(aFj1sSDKRegisterClient.getCurrencyIso4217Code.AFAdRevenueData(), aFj1sSDKRegisterClient.getCurrencyIso4217Code.getMonetizationNetwork(), runnableAFAdRevenueData));
                    aFj1sSDKRegisterClient.getCurrencyIso4217Code(runnableAFAdRevenueData);
                    if (!aFj1sSDKRegisterClient.AFAdRevenueData()) {
                        Context context2 = aFj1sSDKRegisterClient.getCurrencyIso4217Code.AFLogger().getRevenue;
                        AFc1dSDK aFc1dSDK = aFj1sSDKRegisterClient.getCurrencyIso4217Code;
                        List<ResolveInfo> listQueryIntentContentProviders = context2.getPackageManager().queryIntentContentProviders(new Intent("com.appsflyer.referrer.INSTALL_PROVIDER"), 0);
                        if (listQueryIntentContentProviders != null && !listQueryIntentContentProviders.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            Iterator<ResolveInfo> it = listQueryIntentContentProviders.iterator();
                            while (it.hasNext()) {
                                ProviderInfo providerInfo = it.next().providerInfo;
                                if (providerInfo != null) {
                                    arrayList.add(new AFj1rSDK(providerInfo, runnableAFAdRevenueData, aFc1dSDK));
                                } else {
                                    AFLogger.INSTANCE.w(AFg1cSDK.PREINSTALL, "com.appsflyer.referrer.INSTALL_PROVIDER Action is set for non ContentProvider component");
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                aFj1sSDKRegisterClient.AFAdRevenueData.addAll(arrayList);
                                AFLogger aFLogger = AFLogger.INSTANCE;
                                AFg1cSDK aFg1cSDK = AFg1cSDK.PREINSTALL;
                                StringBuilder sb = new StringBuilder("Detected ");
                                sb.append(arrayList.size());
                                sb.append(" valid preinstall provider(s)");
                                aFLogger.d(aFg1cSDK, sb.toString());
                            }
                        }
                    }
                    AFj1qSDK[] currencyIso4217Code = aFj1sSDKRegisterClient.getCurrencyIso4217Code();
                    int length = currencyIso4217Code.length;
                    while (i4 < length) {
                        d = (unregisterClient + 55) % 128;
                        currencyIso4217Code[i4].AFAdRevenueData(aFj1sSDKRegisterClient.getCurrencyIso4217Code.AFLogger().getRevenue);
                        i4++;
                    }
                    AFf1gSDK aFf1gSDKAFInAppEventParameterName = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName();
                    AFf1gSDK.getMediationNetwork(new Object[]{aFf1gSDKAFInAppEventParameterName, ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).getMonetizationNetwork()}, -344125197, 344125199, System.identityHashCode(aFf1gSDKAFInAppEventParameterName));
                    if (((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afWarnLog().getMonetizationNetwork()) {
                        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afWarnLog().getRevenue();
                    }
                }
            } else {
                AFLogger.INSTANCE.w(AFg1cSDK.REFERRER, "context is null, Google Install Referrer will be not initialized");
            }
            AFd1pSDK aFd1pSDKCopydefault = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault();
            if (appsFlyerConversionListener == null) {
                unregisterClient = (d + 61) % 128;
                str2 = "null";
            } else {
                str2 = "conversionDataListener";
            }
            aFd1pSDKCopydefault.AFAdRevenueData("init", str, str2);
            AFLogger.INSTANCE.force(AFg1cSDK.GENERAL, "Initializing AppsFlyer SDK: (v6.17.1." + AFAdRevenueData + ")");
            this.getMonetizationNetwork = appsFlyerConversionListener;
            return this;
        }
        return this;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final boolean isPreInstalledApp(Context context) {
        int i2 = unregisterClient + 73;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).getMonetizationNetwork().getMediationNetwork(context);
            throw null;
        }
        getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
        boolean mediationNetwork = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).getMonetizationNetwork().getMediationNetwork(context);
        int i3 = d + 35;
        unregisterClient = i3 % 128;
        if (i3 % 2 != 0) {
            return mediationNetwork;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final boolean isStopped() {
        return ((Boolean) getMediationNetwork(new Object[]{this}, -1560585849, 1560585867, System.identityHashCode(this))).booleanValue();
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logAdRevenue(@NonNull AFAdRevenueData aFAdRevenueData, @Nullable Map<String, Object> map) {
        if (!this.copy) {
            getMonetizationNetwork("logAdRevenue");
            return;
        }
        if (!aFAdRevenueData.areAllFieldsValid()) {
            AFLogger.INSTANCE.w(AFg1cSDK.AD_REVENUE, "Invalid ad revenue parameters provided");
            return;
        }
        if (((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().getRevenue()) {
            AFLogger.INSTANCE.w(AFg1cSDK.AD_REVENUE, "SDK is stopped");
        } else if (AFk1ySDK.getMonetizationNetwork(((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().getCurrencyIso4217Code())) {
            unregisterClient = (d + 15) % 128;
            copy();
        } else {
            getMediationNetwork(new Object[]{this, new AFh1lSDK(aFAdRevenueData, map)}, -1455645766, 1455645787, System.identityHashCode(this));
            unregisterClient = (d + 97) % 128;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(@NonNull Context context, String str, Map<String, Object> map, AppsFlyerRequestListener appsFlyerRequestListener) {
        HashMap map2 = map == null ? null : new HashMap(map);
        getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
        AFh1fSDK aFh1fSDK = new AFh1fSDK();
        aFh1fSDK.component3 = str;
        aFh1fSDK.getMediationNetwork = appsFlyerRequestListener;
        if (map2 != null && map2.containsKey(AFInAppEventParameterName.TOUCH_OBJ)) {
            HashMap map3 = new HashMap();
            Object obj = map2.get(AFInAppEventParameterName.TOUCH_OBJ);
            if (obj instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) obj;
                HashMap map4 = new HashMap();
                map4.put("x", Float.valueOf(motionEvent.getX()));
                map4.put("y", Float.valueOf(motionEvent.getY()));
                map3.put("loc", map4);
                map3.put("pf", Float.valueOf(motionEvent.getPressure()));
                map3.put("rad", Float.valueOf(motionEvent.getTouchMajor() / 2.0f));
            } else {
                map3.put("error", "Parsing failed due to invalid input in 'af_touch_obj'.");
                AFLogger.INSTANCE.w(AFg1cSDK.PREDICT, "Parsing failed due to invalid input in 'af_touch_obj'.", true);
            }
            Map<String, ?> mapSingletonMap = Collections.singletonMap("tch_data", map3);
            map2.remove(AFInAppEventParameterName.TOUCH_OBJ);
            aFh1fSDK.getCurrencyIso4217Code(mapSingletonMap);
        }
        aFh1fSDK.getCurrencyIso4217Code = map2;
        AFd1pSDK aFd1pSDKCopydefault = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault();
        Map map5 = aFh1fSDK.getCurrencyIso4217Code;
        if (map5 == null) {
            map5 = new HashMap();
        }
        aFd1pSDKCopydefault.AFAdRevenueData("logEvent", str, new JSONObject(map5).toString());
        if (str == null) {
            AFAdRevenueData(context, AFh1xSDK.logEvent);
        }
        getMediationNetwork(aFh1fSDK, AFAdRevenueData(context));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logLocation(Context context, double d2, double d3) {
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("logLocation", String.valueOf(d2), String.valueOf(d3));
        HashMap map = new HashMap();
        map.put(AFInAppEventParameterName.LONGITUDE, Double.toString(d3));
        map.put(AFInAppEventParameterName.LATITUDE, Double.toString(d2));
        AFAdRevenueData(context, AFInAppEventType.LOCATION_COORDINATES, map);
        d = (unregisterClient + 107) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logSession(Context context) {
        unregisterClient = (d + 109) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("logSession", new String[0]);
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().getCurrencyIso4217Code();
        AFAdRevenueData(context, AFh1xSDK.logSession);
        AFAdRevenueData(context, null, null);
        unregisterClient = (d + 49) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void onPause(Context context) {
        d = (unregisterClient + 97) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afInfoLog().getMonetizationNetwork();
        d = (unregisterClient + 61) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0053  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void performOnAppAttribution(@NonNull Context context, @NonNull URI uri) {
        int i2 = d + 63;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 41 / 0;
            if (uri != null) {
                if (!uri.toString().isEmpty()) {
                    if (context == null) {
                        getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
                        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).i().g_(AFa1jSDK.getCurrencyIso4217Code(((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afErrorLogForExcManagerOnly()), Uri.parse(uri.toString()));
                        return;
                    }
                    AFa1oSDK aFa1oSDKI = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).i();
                    StringBuilder sb = new StringBuilder("Context is \"");
                    sb.append(context);
                    sb.append("\"");
                    aFa1oSDKI.getRevenue(sb.toString(), DeepLinkResult.Error.NETWORK);
                    return;
                }
            }
        } else if (uri != null) {
            if (!uri.toString().isEmpty()) {
                if (context == null) {
                    getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
                    ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).i().g_(AFa1jSDK.getCurrencyIso4217Code(((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afErrorLogForExcManagerOnly()), Uri.parse(uri.toString()));
                    return;
                }
                AFa1oSDK aFa1oSDKI2 = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).i();
                StringBuilder sb2 = new StringBuilder("Context is \"");
                sb2.append(context);
                sb2.append("\"");
                aFa1oSDKI2.getRevenue(sb2.toString(), DeepLinkResult.Error.NETWORK);
                return;
            }
        }
        AFa1oSDK aFa1oSDKI3 = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).i();
        StringBuilder sb3 = new StringBuilder("Link is \"");
        sb3.append(uri);
        sb3.append("\"");
        aFa1oSDKI3.getRevenue(sb3.toString(), DeepLinkResult.Error.NETWORK);
        int i4 = unregisterClient + 53;
        d = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        ((com.appsflyer.internal.AFc1dSDK) getMediationNetwork(new java.lang.Object[]{r6}, 2094756742, -2094756729, java.lang.System.identityHashCode(r6))).i().getRevenue("performOnDeepLinking was called with null intent", com.appsflyer.deeplink.DeepLinkResult.Error.DEVELOPER_ERROR);
        r6 = 31 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0042, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0043, code lost:
    
        ((com.appsflyer.internal.AFc1dSDK) getMediationNetwork(new java.lang.Object[]{r6}, 2094756742, -2094756729, java.lang.System.identityHashCode(r6))).i().getRevenue("performOnDeepLinking was called with null intent", com.appsflyer.deeplink.DeepLinkResult.Error.DEVELOPER_ERROR);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
    
        if (r8 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005d, code lost:
    
        com.appsflyer.internal.AFa1tSDK.unregisterClient = (r0 + 89) % 128;
        ((com.appsflyer.internal.AFc1dSDK) getMediationNetwork(new java.lang.Object[]{r6}, 2094756742, -2094756729, java.lang.System.identityHashCode(r6))).i().getRevenue("performOnDeepLinking was called with null context", com.appsflyer.deeplink.DeepLinkResult.Error.DEVELOPER_ERROR);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007d, code lost:
    
        r8 = r8.getApplicationContext();
        getMediationNetwork(new java.lang.Object[]{r6, r8}, 1660171219, -1660171210, java.lang.System.identityHashCode(r6));
        ((com.appsflyer.internal.AFc1dSDK) getMediationNetwork(new java.lang.Object[]{r6}, 2094756742, -2094756729, java.lang.System.identityHashCode(r6))).AFAdRevenueData().execute(new defpackage.shb(r6, 8, r8, r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ae, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (r7 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
    
        if (r7 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        r0 = r0 + 49;
        com.appsflyer.internal.AFa1tSDK.unregisterClient = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if ((r0 % 2) != 0) goto L12;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void performOnDeepLinking(@androidx.annotation.NonNull android.content.Intent r7, @androidx.annotation.NonNull android.content.Context r8) {
        /*
            r6 = this;
            int r0 = com.appsflyer.internal.AFa1tSDK.d
            int r1 = r0 + 85
            int r2 = r1 % 128
            com.appsflyer.internal.AFa1tSDK.unregisterClient = r2
            int r1 = r1 % 2
            r2 = -2094756729(0xffffffff83248c87, float:-4.8356586E-37)
            r3 = 2094756742(0x7cdb7386, float:9.115649E36)
            if (r1 != 0) goto L19
            r1 = 38
            int r1 = r1 / 0
            if (r7 != 0) goto L5b
            goto L1b
        L19:
            if (r7 != 0) goto L5b
        L1b:
            int r0 = r0 + 49
            int r7 = r0 % 128
            com.appsflyer.internal.AFa1tSDK.unregisterClient = r7
            int r0 = r0 % 2
            java.lang.String r7 = "performOnDeepLinking was called with null intent"
            if (r0 != 0) goto L43
            java.lang.Object[] r8 = new java.lang.Object[]{r6}
            int r6 = java.lang.System.identityHashCode(r6)
            java.lang.Object r6 = getMediationNetwork(r8, r3, r2, r6)
            com.appsflyer.internal.AFc1dSDK r6 = (com.appsflyer.internal.AFc1dSDK) r6
            com.appsflyer.internal.AFa1oSDK r6 = r6.i()
            com.appsflyer.deeplink.DeepLinkResult$Error r8 = com.appsflyer.deeplink.DeepLinkResult.Error.DEVELOPER_ERROR
            r6.getRevenue(r7, r8)
            r6 = 31
            int r6 = r6 / 0
            return
        L43:
            java.lang.Object[] r8 = new java.lang.Object[]{r6}
            int r6 = java.lang.System.identityHashCode(r6)
            java.lang.Object r6 = getMediationNetwork(r8, r3, r2, r6)
            com.appsflyer.internal.AFc1dSDK r6 = (com.appsflyer.internal.AFc1dSDK) r6
            com.appsflyer.internal.AFa1oSDK r6 = r6.i()
            com.appsflyer.deeplink.DeepLinkResult$Error r8 = com.appsflyer.deeplink.DeepLinkResult.Error.DEVELOPER_ERROR
            r6.getRevenue(r7, r8)
            return
        L5b:
            if (r8 != 0) goto L7d
            int r0 = r0 + 89
            int r0 = r0 % 128
            com.appsflyer.internal.AFa1tSDK.unregisterClient = r0
            java.lang.Object[] r7 = new java.lang.Object[]{r6}
            int r6 = java.lang.System.identityHashCode(r6)
            java.lang.Object r6 = getMediationNetwork(r7, r3, r2, r6)
            com.appsflyer.internal.AFc1dSDK r6 = (com.appsflyer.internal.AFc1dSDK) r6
            com.appsflyer.internal.AFa1oSDK r6 = r6.i()
            java.lang.String r7 = "performOnDeepLinking was called with null context"
            com.appsflyer.deeplink.DeepLinkResult$Error r8 = com.appsflyer.deeplink.DeepLinkResult.Error.DEVELOPER_ERROR
            r6.getRevenue(r7, r8)
            return
        L7d:
            android.content.Context r8 = r8.getApplicationContext()
            java.lang.Object[] r0 = new java.lang.Object[]{r6, r8}
            int r1 = java.lang.System.identityHashCode(r6)
            r4 = 1660171219(0x62f433d3, float:2.25237E21)
            r5 = -1660171210(0xffffffff9d0bcc36, float:-1.8502071E-21)
            getMediationNetwork(r0, r4, r5, r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r6}
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.Object r0 = getMediationNetwork(r0, r3, r2, r1)
            com.appsflyer.internal.AFc1dSDK r0 = (com.appsflyer.internal.AFc1dSDK) r0
            java.util.concurrent.ExecutorService r0 = r0.AFAdRevenueData()
            shb r1 = new shb
            r2 = 8
            r1.<init>(r6, r2, r8, r7)
            r0.execute(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1tSDK.performOnDeepLinking(android.content.Intent, android.content.Context):void");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerConversionListener(Context context, AppsFlyerConversionListener appsFlyerConversionListener) {
        d = (unregisterClient + 91) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("registerConversionListener", new String[0]);
        getRevenue(appsFlyerConversionListener);
        d = (unregisterClient + 67) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerValidatorListener(Context context, AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener) {
        d = (unregisterClient + 57) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("registerValidatorListener", new String[0]);
        AFLogger.afDebugLog("registerValidatorListener called");
        if (appsFlyerInAppPurchaseValidatorListener != null) {
            getRevenue = appsFlyerInAppPurchaseValidatorListener;
            int i2 = unregisterClient + 57;
            d = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            return;
        }
        int i3 = d + 81;
        unregisterClient = i3 % 128;
        if (i3 % 2 != 0) {
            AFLogger.afDebugLog("registerValidatorListener null listener");
        } else {
            AFLogger.afDebugLog("registerValidatorListener null listener");
            int i4 = 55 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendInAppPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        getMediationNetwork(new Object[]{this, context, map, purchaseValidationCallback}, -970221308, 970221322, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        unregisterClient = (d + 87) % 128;
        getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
        PurchaseHandler purchaseHandlerComponent4 = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).component4();
        if (purchaseHandlerComponent4.getCurrencyIso4217Code(map, purchaseValidationCallback, BillingClient.FeatureType.SUBSCRIPTIONS)) {
            AFe1hSDK aFe1hSDK = new AFe1hSDK(map, purchaseValidationCallback, purchaseHandlerComponent4.getCurrencyIso4217Code);
            AFe1lSDK aFe1lSDK = purchaseHandlerComponent4.AFAdRevenueData;
            aFe1lSDK.getRevenue.execute(aFe1lSDK.new AnonymousClass5(aFe1hSDK));
        }
        unregisterClient = (d + 43) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0063  */
    /* JADX WARN: Code duplicated, block: B:13:0x0083  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b5  */
    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPushNotificationData(@Nullable Activity activity) {
        int i2;
        long jLongValue;
        int i3 = d;
        unregisterClient = (i3 + 27) % 128;
        int i4 = 2;
        if (activity != null) {
            int i5 = i3 + 25;
            unregisterClient = i5 % 128;
            if (i5 % 2 == 0) {
                activity.getIntent();
                throw null;
            }
            if (activity.getIntent() != null) {
                AFd1pSDK aFd1pSDKCopydefault = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault();
                String localClassName = activity.getLocalClassName();
                StringBuilder sb = new StringBuilder("activity_intent_");
                sb.append(activity.getIntent().toString());
                aFd1pSDKCopydefault.AFAdRevenueData("sendPushNotificationData", localClassName, sb.toString());
            } else if (activity != null) {
                ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("sendPushNotificationData", activity.getLocalClassName(), "activity_intent_null");
            } else {
                ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("sendPushNotificationData", "activity_null");
            }
        } else if (activity != null) {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("sendPushNotificationData", activity.getLocalClassName(), "activity_intent_null");
        } else {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("sendPushNotificationData", "activity_null");
        }
        AFc1kSDK aFc1kSDKAfErrorLog = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afErrorLog();
        String mediationNetwork = getMediationNetwork(activity);
        aFc1kSDKAfErrorLog.AFAdRevenueData = mediationNetwork;
        if (mediationNetwork != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.hashCode == null) {
                AFLogger.afInfoLog("pushes: initializing pushes history..");
                this.hashCode = new ConcurrentHashMap();
                i2 = 2;
                jLongValue = jCurrentTimeMillis;
            } else {
                try {
                    long j = AppsFlyerProperties.getInstance().getLong("pushPayloadMaxAging", 1800000L);
                    Iterator<Long> it = this.hashCode.keySet().iterator();
                    jLongValue = jCurrentTimeMillis;
                    while (it.hasNext()) {
                        try {
                            Long next = it.next();
                            i2 = i4;
                            try {
                                JSONObject jSONObject = new JSONObject(aFc1kSDKAfErrorLog.AFAdRevenueData);
                                JSONObject jSONObject2 = new JSONObject(this.hashCode.get(next));
                                Iterator<Long> it2 = it;
                                if (jSONObject.opt("pid").equals(jSONObject2.opt("pid")) && jSONObject.opt("c").equals(jSONObject2.opt("c"))) {
                                    StringBuilder sb2 = new StringBuilder("PushNotificationMeasurement: A previous payload with same PID and campaign was already acknowledged! (old: ");
                                    sb2.append(jSONObject2);
                                    sb2.append(", new: ");
                                    sb2.append(jSONObject);
                                    sb2.append(")");
                                    AFLogger.afInfoLog(sb2.toString());
                                    aFc1kSDKAfErrorLog.AFAdRevenueData = null;
                                    return;
                                }
                                if (jCurrentTimeMillis - next.longValue() > j) {
                                    int i6 = d + 97;
                                    unregisterClient = i6 % 128;
                                    int i7 = i6 % 2;
                                    Map<Long, String> map = this.hashCode;
                                    if (i7 == 0) {
                                        map.remove(next);
                                        throw null;
                                    }
                                    map.remove(next);
                                }
                                if (next.longValue() <= jLongValue) {
                                    jLongValue = next.longValue();
                                }
                                i4 = i2;
                                it = it2;
                            } catch (Throwable th) {
                                th = th;
                                AFLogger.afErrorLog("Error while handling push notification measurement: ".concat(th.getClass().getSimpleName()), th);
                                if (this.hashCode.size() == AppsFlyerProperties.getInstance().getInt("pushPayloadHistorySize", i2)) {
                                    StringBuilder sb3 = new StringBuilder("pushes: removing oldest overflowing push (oldest push:");
                                    sb3.append(jLongValue);
                                    sb3.append(")");
                                    AFLogger.afInfoLog(sb3.toString());
                                    this.hashCode.remove(Long.valueOf(jLongValue));
                                }
                                this.hashCode.put(Long.valueOf(jCurrentTimeMillis), aFc1kSDKAfErrorLog.AFAdRevenueData);
                                start(activity);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i2 = i4;
                        }
                    }
                    i2 = i4;
                } catch (Throwable th3) {
                    th = th3;
                    i2 = 2;
                    jLongValue = jCurrentTimeMillis;
                }
            }
            if (this.hashCode.size() == AppsFlyerProperties.getInstance().getInt("pushPayloadHistorySize", i2)) {
                StringBuilder sb4 = new StringBuilder("pushes: removing oldest overflowing push (oldest push:");
                sb4.append(jLongValue);
                sb4.append(")");
                AFLogger.afInfoLog(sb4.toString());
                this.hashCode.remove(Long.valueOf(jLongValue));
            }
            this.hashCode.put(Long.valueOf(jCurrentTimeMillis), aFc1kSDKAfErrorLog.AFAdRevenueData);
            start(activity);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAdditionalData(Map<String, Object> map) {
        getMediationNetwork(new Object[]{this, map}, -1617966878, 1617966902, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAndroidIdData(String str) {
        d = (unregisterClient + 77) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("setAndroidIdData", str);
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afErrorLog().getRevenue = str;
        int i2 = d + 75;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppId(String str) {
        int i2 = unregisterClient + 81;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            AFd1pSDK aFd1pSDKCopydefault = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault();
            String[] strArr = new String[0];
            strArr[1] = str;
            aFd1pSDKCopydefault.AFAdRevenueData("setAppId", strArr);
        } else {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("setAppId", str);
        }
        AFAdRevenueData(AppsFlyerProperties.APP_ID, str);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0066  */
    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppInviteOneLink(String str) {
        int i2 = unregisterClient + 89;
        d = i2 % 128;
        if (i2 % 2 == 0) {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("setAppInviteOneLink", str);
            AFLogger.afInfoLog("setAppInviteOneLink = ".concat(String.valueOf(str)));
            if (str != null) {
                unregisterClient = (d + 101) % 128;
                if (!str.equals(AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID))) {
                }
            }
            AFAdRevenueData(AppsFlyerProperties.ONELINK_ID, str);
            unregisterClient = (d + 47) % 128;
        }
        AFd1pSDK aFd1pSDKCopydefault = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault();
        String[] strArr = new String[1];
        strArr[1] = str;
        aFd1pSDKCopydefault.AFAdRevenueData("setAppInviteOneLink", strArr);
        AFLogger.afInfoLog("setAppInviteOneLink = ".concat(String.valueOf(str)));
        if (str != null) {
            unregisterClient = (d + 101) % 128;
            if (!str.equals(AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID))) {
            }
        }
        AFAdRevenueData(AppsFlyerProperties.ONELINK_ID, str);
        unregisterClient = (d + 47) % 128;
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_DOMAIN);
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_VERSION);
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_SCHEME);
        AFAdRevenueData(AppsFlyerProperties.ONELINK_ID, str);
        unregisterClient = (d + 47) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectAndroidID(boolean z) {
        getMediationNetwork(new Object[]{this, Boolean.valueOf(z)}, 614179738, -614179718, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectIMEI(boolean z) {
        d = (unregisterClient + 95) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("setCollectIMEI", String.valueOf(z));
        AFAdRevenueData(AppsFlyerProperties.COLLECT_IMEI, Boolean.toString(z));
        AFAdRevenueData(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, Boolean.toString(z));
        int i2 = unregisterClient + 33;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setCollectOaid(boolean z) {
        getMediationNetwork(new Object[]{this, Boolean.valueOf(z)}, 1557207003, -1557207002, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setConsentData(@NonNull AppsFlyerConsent appsFlyerConsent) {
        int i2 = unregisterClient + 109;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            Objects.requireNonNull(appsFlyerConsent);
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afErrorLog().areAllFieldsValid = appsFlyerConsent;
            throw null;
        }
        Objects.requireNonNull(appsFlyerConsent);
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afErrorLog().areAllFieldsValid = appsFlyerConsent;
        d = (unregisterClient + 1) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCurrencyCode(String str) {
        int i2 = d + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            AFd1pSDK aFd1pSDKCopydefault = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault();
            String[] strArr = new String[1];
            strArr[1] = str;
            aFd1pSDKCopydefault.AFAdRevenueData("setCurrencyCode", strArr);
        } else {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("setCurrencyCode", str);
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.CURRENCY_CODE, str);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerIdAndLogSession(String str, @NonNull Context context) {
        if (context != null) {
            if (getMediationNetwork()) {
                setCustomerUserId(str);
                StringBuilder sb = new StringBuilder("CustomerUserId set: ");
                sb.append(str);
                sb.append(" - Initializing AppsFlyer Tacking");
                AFLogger.afInfoLog(sb.toString(), true);
                String referrer = AppsFlyerProperties.getInstance().getReferrer(((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).component1());
                AFAdRevenueData(context, AFh1xSDK.setCustomerIdAndLogSession);
                ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().getCurrencyIso4217Code();
                if (referrer == null) {
                    d = (unregisterClient + 41) % 128;
                    referrer = "";
                }
                if (context instanceof Activity) {
                    ((Activity) context).getIntent();
                    unregisterClient = (d + 41) % 128;
                }
                getCurrencyIso4217Code(context, referrer);
                return;
            }
            setCustomerUserId(str);
            AFLogger.afInfoLog("waitForCustomerUserId is false; setting CustomerUserID: ".concat(String.valueOf(str)), true);
        }
        d = (unregisterClient + 101) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerUserId(String str) {
        d = (unregisterClient + 95) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("setCustomerUserId", str);
        AFLogger.afInfoLog("setCustomerUserId = ".concat(String.valueOf(str)));
        AFAdRevenueData(AppsFlyerProperties.APP_USER_ID, str);
        getCurrencyIso4217Code(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false);
        unregisterClient = (d + 113) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDebugLog(boolean z) {
        AFLogger.LogLevel logLevel;
        if (z) {
            logLevel = AFLogger.LogLevel.DEBUG;
            unregisterClient = (d + 73) % 128;
        } else {
            logLevel = AFLogger.LogLevel.NONE;
            d = (unregisterClient + 93) % 128;
        }
        setLogLevel(logLevel);
        int i2 = unregisterClient + 111;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 59 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableAdvertisingIdentifiers(boolean z) {
        boolean z2;
        AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(z)));
        if (z) {
            z2 = false;
        } else {
            d = (unregisterClient + 17) % 128;
            z2 = true;
        }
        AFb1jSDK.getCurrencyIso4217Code = Boolean.valueOf(z2);
        AFc1dSDK aFc1dSDK = (AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this));
        aFc1dSDK.afErrorLog().component2 = z;
        if (z) {
            int i2 = d + 19;
            unregisterClient = i2 % 128;
            if (i2 % 2 != 0) {
                aFc1dSDK.afErrorLog().component3 = null;
                return;
            } else {
                aFc1dSDK.afErrorLog().component3 = null;
                throw null;
            }
        }
        AFe1lSDK aFe1lSDKEquals = aFc1dSDK.equals();
        aFe1lSDKEquals.getRevenue.execute(aFe1lSDKEquals.new AnonymousClass5(new AFe1eSDK(getMonetizationNetwork())));
        int i3 = d + 91;
        unregisterClient = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableNetworkData(boolean z) {
        d = (unregisterClient + 25) % 128;
        AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z)));
        getCurrencyIso4217Code(AppsFlyerProperties.DISABLE_NETWORK_DATA, z);
        d = (unregisterClient + 69) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setExtension(String str) {
        int i2 = d + 95;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("setExtension", str);
        } else {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("setExtension", str);
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EXTENSION, str);
        int i3 = unregisterClient + 29;
        d = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setHost(@Nullable String str, @NonNull String str2) {
        String strTrim;
        if (AFk1ySDK.getMediationNetwork(str2)) {
            AFLogger.afWarnLog("hostname was empty or null - call for setHost is skipped");
            return;
        }
        if (str != null) {
            strTrim = str.trim();
            unregisterClient = (d + 61) % 128;
        } else {
            d = (unregisterClient + 89) % 128;
            strTrim = "";
        }
        AFe1zSDK.getMediationNetwork(new AFe1vSDK(strTrim, str2.trim()));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setImeiData(String str) {
        int i2 = unregisterClient + 9;
        d = i2 % 128;
        if (i2 % 2 == 0) {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("setImeiData", str);
            AFf1gSDK aFf1gSDKAFInAppEventParameterName = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName();
            AFf1gSDK.getMediationNetwork(new Object[]{aFf1gSDKAFInAppEventParameterName, str}, -1841651980, 1841651980, System.identityHashCode(aFf1gSDKAFInAppEventParameterName));
        } else {
            AFd1pSDK aFd1pSDKCopydefault = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault();
            String[] strArr = new String[1];
            strArr[1] = str;
            aFd1pSDKCopydefault.AFAdRevenueData("setImeiData", strArr);
            AFf1gSDK aFf1gSDKAFInAppEventParameterName2 = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName();
            AFf1gSDK.getMediationNetwork(new Object[]{aFf1gSDKAFInAppEventParameterName2, str}, -1841651980, 1841651980, System.identityHashCode(aFf1gSDKAFInAppEventParameterName2));
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setInstallId(@NonNull String str) {
        getMediationNetwork(new Object[]{this, str}, -1615724459, 1615724462, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setIsUpdate(boolean z) {
        unregisterClient = (d + 43) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("setIsUpdate", String.valueOf(z));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.IS_UPDATE, z);
        int i2 = unregisterClient + 31;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setLogLevel(@NonNull AFLogger.LogLevel logLevel) {
        int i2 = d + 33;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            logLevel.getLevel();
            AFLogger.LogLevel.NONE.getLevel();
            throw null;
        }
        boolean z = logLevel.getLevel() > AFLogger.LogLevel.NONE.getLevel();
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("log", String.valueOf(z));
        AppsFlyerProperties.getInstance().set("logLevel", logLevel.getLevel());
        if (z) {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afDebugLog().component2();
            return;
        }
        int i3 = d + 79;
        unregisterClient = i3 % 128;
        if (i3 % 2 != 0) {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afDebugLog().getMediationNetwork();
        } else {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afDebugLog().getMediationNetwork();
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setMinTimeBetweenSessions(int i2) {
        unregisterClient = (d + 85) % 128;
        this.areAllFieldsValid = TimeUnit.SECONDS.toMillis(i2);
        d = (unregisterClient + 51) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOaidData(String str) {
        unregisterClient = (d + 37) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("setOaidData", str);
        AFb1jSDK.getMonetizationNetwork = str;
        int i2 = unregisterClient + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 62 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOneLinkCustomDomain(String... strArr) {
        d = (unregisterClient + 51) % 128;
        AFLogger.afDebugLog("setOneLinkCustomDomain " + Arrays.toString(strArr));
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).i().component3 = strArr;
        d = (unregisterClient + 49) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOutOfStore(String str) {
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.getDefault());
            AppsFlyerProperties.getInstance().set(AppsFlyerProperties.AF_STORE_FROM_API, lowerCase);
            AFLogger.afInfoLog("Store API set with value: ".concat(String.valueOf(lowerCase)), true);
            unregisterClient = (d + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            return;
        }
        AFLogger.afWarnLog("Cannot set setOutOfStore with null", true);
        int i2 = unregisterClient + 99;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPartnerData(@NonNull String str, Map<String, Object> map) {
        String strConcat;
        d = (unregisterClient + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        AFc1kSDK aFc1kSDKAfErrorLog = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afErrorLog();
        if (aFc1kSDKAfErrorLog.getMonetizationNetwork == null) {
            aFc1kSDKAfErrorLog.getMonetizationNetwork = new AFb1qSDK();
        }
        AFb1qSDK aFb1qSDK = aFc1kSDKAfErrorLog.getMonetizationNetwork;
        if (str == null || str.isEmpty()) {
            AFLogger.afWarnLog("Partner ID is missing or `null`");
            return;
        }
        if (map == null || map.isEmpty()) {
            if (aFb1qSDK.getRevenue.remove(str) == null) {
                int i2 = d + 77;
                unregisterClient = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
                strConcat = "Partner data is missing or `null`";
            } else {
                strConcat = "Cleared partner data for ".concat(str);
            }
            AFLogger.afWarnLog(strConcat);
            int i3 = unregisterClient + 89;
            d = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            return;
        }
        StringBuilder sb = new StringBuilder("Setting partner data for ");
        sb.append(str);
        sb.append(": ");
        sb.append(map);
        AFLogger.afDebugLog(sb.toString());
        int length = new JSONObject(map).toString().length();
        if (length > 1000) {
            AFLogger.afWarnLog("Partner data 1000 characters limit exceeded");
            HashMap map2 = new HashMap();
            map2.put("error", "limit exceeded: ".concat(String.valueOf(length)));
            aFb1qSDK.getMediationNetwork.put(str, map2);
            return;
        }
        aFb1qSDK.getRevenue.put(str, map);
        aFb1qSDK.getMediationNetwork.remove(str);
        int i4 = d + 97;
        unregisterClient = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPhoneNumber(String str) {
        int i2 = d + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afErrorLog().getCurrencyIso4217Code = AFj1cSDK.getMediationNetwork(str);
            throw null;
        }
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afErrorLog().getCurrencyIso4217Code = AFj1cSDK.getMediationNetwork(str);
        int i3 = d + 33;
        unregisterClient = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPluginInfo(@NonNull PluginInfo pluginInfo) {
        unregisterClient = (d + 65) % 128;
        Objects.requireNonNull(pluginInfo);
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).d().getCurrencyIso4217Code(pluginInfo);
        d = (unregisterClient + 43) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    /* JADX WARN: Code duplicated, block: B:14:0x0033 A[Catch: JSONException -> 0x0012, TRY_ENTER, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0012, blocks: (B:4:0x000e, B:10:0x001e, B:14:0x0033, B:16:0x0038, B:20:0x003d), top: B:32:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:20:0x003d A[Catch: JSONException -> 0x0012, TRY_ENTER, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0012, blocks: (B:4:0x000e, B:10:0x001e, B:14:0x0033, B:16:0x0038, B:20:0x003d), top: B:32:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    @Override // com.appsflyer.AppsFlyerLib
    public final void setPreinstallAttribution(String str, String str2, String str3) {
        int i2;
        AFLogger.afDebugLog("setPreinstallAttribution API called");
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("pid", str);
                if (str2 != null) {
                    d = (unregisterClient + 99) % 128;
                    jSONObject.put("c", str2);
                }
                if (str3 != null) {
                    i2 = unregisterClient + 103;
                    d = i2 % 128;
                    if (i2 % 2 != 0) {
                        jSONObject.put("af_siteid", str3);
                        int i3 = 31 / 0;
                    } else {
                        jSONObject.put("af_siteid", str3);
                    }
                }
            } catch (JSONException e) {
                AFLogger.afErrorLog(e.getMessage(), e);
            }
        } else {
            if (str2 != null) {
                d = (unregisterClient + 99) % 128;
                jSONObject.put("c", str2);
            }
            if (str3 != null) {
                i2 = unregisterClient + 103;
                d = i2 % 128;
                if (i2 % 2 != 0) {
                    jSONObject.put("af_siteid", str3);
                    int i4 = 31 / 0;
                } else {
                    jSONObject.put("af_siteid", str3);
                }
            }
        }
        if (!jSONObject.has("pid")) {
            AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
            return;
        }
        int i5 = unregisterClient + 27;
        d = i5 % 128;
        if (i5 % 2 == 0) {
            AFAdRevenueData("preInstallName", jSONObject.toString());
        } else {
            AFAdRevenueData("preInstallName", jSONObject.toString());
            int i6 = 11 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setResolveDeepLinkURLs(String... strArr) {
        unregisterClient = (d + 79) % 128;
        AFLogger.afDebugLog("setResolveDeepLinkURLs " + Arrays.toString(strArr));
        AFa1oSDK aFa1oSDKI = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).i();
        aFa1oSDKI.component2.clear();
        aFa1oSDKI.component2.addAll(Arrays.asList(strArr));
        d = (unregisterClient + 99) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilter(@NonNull String... strArr) {
        int i2 = d + 115;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            setSharingFilterForPartners(strArr);
            int i3 = 25 / 0;
        } else {
            setSharingFilterForPartners(strArr);
        }
        int i4 = unregisterClient + 1;
        d = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilterForAllPartners() {
        d = (unregisterClient + 115) % 128;
        setSharingFilterForPartners("all");
        int i2 = unregisterClient + 47;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setSharingFilterForPartners(String... strArr) {
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afErrorLog().getMediationNetwork = new AFb1uSDK(strArr);
        int i2 = d + 65;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 56 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(AppsFlyerProperties.EmailsCryptType emailsCryptType, String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length + 1);
        arrayList.add(emailsCryptType.toString());
        arrayList.addAll(Arrays.asList(strArr));
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("setUserEmails", (String[]) arrayList.toArray(new String[strArr.length + 1]));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EMAIL_CRYPT_TYPE, emailsCryptType.getValue());
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        String str = null;
        for (String str2 : strArr) {
            d = (unregisterClient + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            if (AnonymousClass3.getMonetizationNetwork[emailsCryptType.ordinal()] != 2) {
                arrayList2.add(AFj1cSDK.getMediationNetwork(str2));
                unregisterClient = (d + 43) % 128;
                str = "sha256_el_arr";
            } else {
                arrayList2.add(str2);
                str = "plain_el_arr";
            }
        }
        map.put(str, arrayList2);
        AppsFlyerProperties.getInstance().setUserEmails(new JSONObject(map).toString());
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(@NonNull Context context, String str, final AppsFlyerRequestListener appsFlyerRequestListener) {
        if (((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afInfoLog().getCurrencyIso4217Code()) {
            return;
        }
        if (!this.copy) {
            getMonetizationNetwork("start");
            if (str == null) {
                int i2 = d + 7;
                unregisterClient = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
                if (appsFlyerRequestListener != null) {
                    appsFlyerRequestListener.onError(41, "No dev key");
                    return;
                }
                return;
            }
        }
        getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
        final AFh1vSDK aFh1vSDKAreAllFieldsValid = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).areAllFieldsValid();
        aFh1vSDKAreAllFieldsValid.getMonetizationNetwork(AFh1tSDK.getRevenue(context));
        if (this.component4 == null) {
            int i3 = d + 95;
            unregisterClient = i3 % 128;
            if (i3 % 2 == 0) {
                AFj1iSDK.N_(context);
                throw null;
            }
            Application applicationN_ = AFj1iSDK.N_(context);
            if (applicationN_ == null) {
                return;
            } else {
                this.component4 = applicationN_;
            }
        }
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("start", str);
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1cSDK aFg1cSDK = AFg1cSDK.GENERAL;
        String str2 = AFAdRevenueData;
        aFLogger.i(aFg1cSDK, "Starting AppsFlyer: (v6.17.1." + str2 + ")");
        StringBuilder sb = new StringBuilder("Build Number: ");
        sb.append(str2);
        aFLogger.i(aFg1cSDK, sb.toString());
        AppsFlyerProperties.getInstance().loadProperties(((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).component1());
        if (!TextUtils.isEmpty(str)) {
            d = (unregisterClient + 45) % 128;
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().getCurrencyIso4217Code(str);
        } else if (TextUtils.isEmpty(((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().getCurrencyIso4217Code())) {
            copy();
            if (appsFlyerRequestListener != null) {
                appsFlyerRequestListener.onError(41, "No dev key");
                return;
            }
            return;
        }
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).component3().getRevenue(getCurrencyIso4217Code());
        component1();
        getMediationNetwork(new Object[]{this.component4.getBaseContext(), this.toString.getMonetizationNetwork().n_()}, 595451131, -595451120, (int) System.currentTimeMillis());
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).w().getCurrencyIso4217Code();
        this.toString.afInfoLog().getMediationNetwork(context, new AFb1bSDK.AFa1zSDK() { // from class: com.appsflyer.internal.AFa1tSDK.1
            @Override // com.appsflyer.internal.AFb1bSDK.AFa1zSDK
            public final void getMediationNetwork(@NonNull AFh1qSDK aFh1qSDK) {
                Intent intent;
                aFh1vSDKAreAllFieldsValid.getCurrencyIso4217Code();
                AFa1tSDK aFa1tSDK = AFa1tSDK.this;
                AFc1dSDK aFc1dSDK = (AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK));
                aFc1dSDK.component3().getRevenue(AFa1tSDK.this.getCurrencyIso4217Code());
                AFa1tSDK.this.component1();
                int iAFAdRevenueData = aFc1dSDK.getMonetizationNetwork().getMediationNetwork.AFAdRevenueData("appsFlyerCount", 0);
                AFLogger.afInfoLog("onBecameForeground");
                if (iAFAdRevenueData < 2) {
                    AFa1tSDK aFa1tSDK2 = AFa1tSDK.this;
                    ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK2}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK2))).copy().getCurrencyIso4217Code();
                }
                AFh1iSDK aFh1iSDK = new AFh1iSDK();
                AFa1tSDK aFa1tSDK3 = AFa1tSDK.this;
                ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK3}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK3))).i().f_(AFa1jSDK.getMediationNetwork(aFh1iSDK), aFh1qSDK.getMonetizationNetwork, aFc1dSDK.AFLogger().getRevenue);
                AFh1uSDK aFh1uSDKAfVerboseLog = aFc1dSDK.afVerboseLog();
                if (aFh1uSDKAfVerboseLog != null && (intent = aFh1qSDK.getMonetizationNetwork) != null) {
                    AFa1tSDK aFa1tSDK4 = AFa1tSDK.this;
                    aFh1uSDKAfVerboseLog.t_(intent, ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK4}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK4))).i());
                }
                AFa1tSDK aFa1tSDK5 = AFa1tSDK.this;
                aFh1iSDK.getMediationNetwork = appsFlyerRequestListener;
                aFa1tSDK5.getMediationNetwork(aFh1iSDK, aFh1qSDK);
                AFa1tSDK aFa1tSDK6 = AFa1tSDK.this;
                ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK6}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK6))).getRevenue().AFAdRevenueData();
                AFa1tSDK aFa1tSDK7 = AFa1tSDK.this;
                ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK7}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK7))).getRevenue().getCurrencyIso4217Code.AFAdRevenueData("didSendRevenueTriggerOnLastBackground", false);
            }

            @Override // com.appsflyer.internal.AFb1bSDK.AFa1zSDK
            public final void getRevenue() {
                AFa1tSDK aFa1tSDK = AFa1tSDK.this;
                Context context2 = ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).AFLogger().getRevenue;
                AFLogger.afInfoLog("onBecameBackground");
                AFh1vSDK aFh1vSDK = aFh1vSDKAreAllFieldsValid;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = aFh1vSDK.areAllFieldsValid;
                if (j != 0) {
                    long j2 = jCurrentTimeMillis - j;
                    if (j2 > 0 && j2 < 1000) {
                        j2 = 1000;
                    }
                    long j3 = j2 / 1000;
                    aFh1vSDK.copy = j3;
                    aFh1vSDK.getCurrencyIso4217Code.getRevenue("prev_session_dur", j3);
                } else {
                    AFLogger.afInfoLog("Metrics: fg ts is missing");
                }
                AFLogger.afInfoLog("callStatsBackground background call");
                AFa1tSDK aFa1tSDK2 = AFa1tSDK.this;
                ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK2}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK2))).afRDLog().getMonetizationNetwork();
                AFa1tSDK aFa1tSDK3 = AFa1tSDK.this;
                AFd1pSDK aFd1pSDKCopydefault = ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK3}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK3))).copydefault();
                if (aFd1pSDKCopydefault.component3()) {
                    aFd1pSDKCopydefault.getRevenue();
                    if (context2 != null && !AppsFlyerLib.getInstance().isStopped()) {
                        aFd1pSDKCopydefault.q_(context2.getPackageName(), context2.getPackageManager());
                    }
                    aFd1pSDKCopydefault.AFAdRevenueData();
                } else {
                    AFLogger.afDebugLog("RD status is OFF");
                }
                AFa1tSDK aFa1tSDK4 = AFa1tSDK.this;
                ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK4}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK4))).copy().getRevenue();
                AFa1tSDK aFa1tSDK5 = AFa1tSDK.this;
                ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK5}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK5))).afErrorLogForExcManagerOnly().getCurrencyIso4217Code();
                AFa1tSDK aFa1tSDK6 = AFa1tSDK.this;
                ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK6}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK6))).getRevenue().AFAdRevenueData();
                AFa1tSDK aFa1tSDK7 = AFa1tSDK.this;
                AFh1uSDK aFh1uSDKAfVerboseLog = ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK7}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK7))).afVerboseLog();
                if (aFh1uSDKAfVerboseLog != null) {
                    aFh1uSDKAfVerboseLog.getMediationNetwork();
                }
            }
        });
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void stop(boolean z, Context context) {
        getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
        AFc1dSDK aFc1dSDK = (AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this));
        aFc1dSDK.AFInAppEventParameterName().getRevenue(z);
        aFc1dSDK.AFAdRevenueData().submit(new f(aFc1dSDK, 1));
        if (z) {
            int i2 = unregisterClient + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            d = i2 % 128;
            int i3 = i2 % 2;
            aFc1dSDK.component1().AFAdRevenueData("is_stop_tracking_used", true);
        }
        int i4 = unregisterClient + 113;
        d = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(@NonNull DeepLinkListener deepLinkListener, long j) {
        unregisterClient = (d + 23) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).i().getMonetizationNetwork = deepLinkListener;
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).i().component4 = j;
        int i2 = d + 27;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void unregisterConversionListener() {
        int i2 = unregisterClient + 21;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("unregisterConversionListener", new String[0]);
        } else {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault().AFAdRevenueData("unregisterConversionListener", new String[0]);
        }
        this.getMonetizationNetwork = null;
        unregisterClient = (d + 115) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void updateServerUninstallToken(Context context, String str) {
        getMediationNetwork(new Object[]{this, context, str}, -123240691, 123240713, System.identityHashCode(this));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0065 A[PHI: r0 r3 r10
      0x0065: PHI (r0v16 com.appsflyer.internal.AFd1pSDK) = (r0v6 com.appsflyer.internal.AFd1pSDK), (r0v20 com.appsflyer.internal.AFd1pSDK) binds: [B:8:0x0060, B:5:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r3v7 char) = (r3v0 char), (r3v8 char) binds: [B:8:0x0060, B:5:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r10v5 java.lang.String[]) = (r10v2 java.lang.String[]), (r10v8 java.lang.String[]) binds: [B:8:0x0060, B:5:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:9:0x0062 A[PHI: r0 r3 r10
      0x0062: PHI (r0v7 com.appsflyer.internal.AFd1pSDK) = (r0v6 com.appsflyer.internal.AFd1pSDK), (r0v20 com.appsflyer.internal.AFd1pSDK) binds: [B:8:0x0060, B:5:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x0062: PHI (r3v1 char) = (r3v0 char), (r3v8 char) binds: [B:8:0x0060, B:5:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x0062: PHI (r10v3 java.lang.String[]) = (r10v2 java.lang.String[]), (r10v8 java.lang.String[]) binds: [B:8:0x0060, B:5:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.appsflyer.AppsFlyerLib
    public final void validateAndLogInAppPurchase(Context context, String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        AFd1pSDK aFd1pSDKCopydefault;
        String[] strArr;
        String string;
        int i2 = d + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        unregisterClient = i2 % 128;
        char c = 5;
        if (i2 % 2 == 0) {
            aFd1pSDKCopydefault = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault();
            strArr = new String[Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE];
            strArr[1] = str;
            strArr[1] = str2;
            strArr[5] = str3;
            strArr[4] = str4;
            strArr[5] = str5;
            c = 2;
            if (map == null) {
                string = "";
            } else {
                string = map.toString();
            }
        } else {
            aFd1pSDKCopydefault = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).copydefault();
            strArr = new String[6];
            strArr[0] = str;
            strArr[1] = str2;
            strArr[2] = str3;
            strArr[3] = str4;
            strArr[4] = str5;
            if (map == null) {
                string = "";
            } else {
                string = map.toString();
            }
        }
        strArr[c] = string;
        aFd1pSDKCopydefault.AFAdRevenueData("validateAndTrackInAppPurchase", strArr);
        if (!((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().getRevenue()) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK = AFg1cSDK.PURCHASE_VALIDATION;
            StringBuilder sbO = dv9.o("Validate in app called with parameters: ", str3, " ", str4, " ");
            sbO.append(str5);
            aFLogger.i(aFg1cSDK, sbO.toString());
        }
        if (str != null && str4 != null && str2 != null && str5 != null && str3 != null) {
            new Thread(new com.appsflyer.internal.AFa1ySDK(context.getApplicationContext(), getMonetizationNetwork().AFInAppEventParameterName().getCurrencyIso4217Code(), str, str2, str3, str4, str5, map)).start();
            return;
        }
        AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener = getRevenue;
        if (appsFlyerInAppPurchaseValidatorListener != null) {
            int i3 = unregisterClient + 27;
            d = i3 % 128;
            if (i3 % 2 == 0) {
                appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure("Please provide purchase parameters");
            } else {
                appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure("Please provide purchase parameters");
                throw null;
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void waitForCustomerUserId(boolean z) {
        int i2 = unregisterClient + 11;
        d = i2 % 128;
        int i3 = i2 % 2;
        AFLogger.afInfoLog("initAfterCustomerUserID: ".concat(String.valueOf(z)), true);
        getCurrencyIso4217Code(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, z);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class AFa1ySDK implements AFe1qSDK {
        public AFa1ySDK() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit AFAdRevenueData() {
            AFa1tSDK.this.getCurrencyIso4217Code(new AFh1kSDK());
            return Unit.a;
        }

        private boolean getMonetizationNetwork() {
            return AFa1tSDK.this.getMonetizationNetwork != null;
        }

        @Override // com.appsflyer.internal.AFe1qSDK
        public final void getCurrencyIso4217Code(AFe1sSDK<?> aFe1sSDK, AFe1rSDK aFe1rSDK) {
            JSONObject revenue;
            AFf1aSDK mediationNetwork;
            if (!(aFe1sSDK instanceof AFf1rSDK)) {
                if (!(aFe1sSDK instanceof AFg1rSDK) || aFe1rSDK == AFe1rSDK.SUCCESS) {
                    return;
                }
                AFg1pSDK aFg1pSDK = new AFg1pSDK(AFa1tSDK.this.getMonetizationNetwork());
                AFa1tSDK aFa1tSDK = AFa1tSDK.this;
                AFe1lSDK aFe1lSDKEquals = ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).equals();
                aFe1lSDKEquals.getRevenue.execute(aFe1lSDKEquals.new AnonymousClass5(aFg1pSDK));
                return;
            }
            AFf1rSDK aFf1rSDK = (AFf1rSDK) aFe1sSDK;
            boolean z = aFe1sSDK instanceof AFf1uSDK;
            if (z && getMonetizationNetwork()) {
                AFf1uSDK aFf1uSDK = (AFf1uSDK) aFe1sSDK;
                if (aFf1uSDK.getMediationNetwork == AFe1rSDK.SUCCESS || aFf1uSDK.getMonetizationNetwork == 1) {
                    AFg1rSDK aFg1rSDK = new AFg1rSDK(aFf1uSDK, AFa1tSDK.this.getMonetizationNetwork().component1());
                    AFa1tSDK aFa1tSDK2 = AFa1tSDK.this;
                    AFe1lSDK aFe1lSDKEquals2 = ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK2}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK2))).equals();
                    aFe1lSDKEquals2.getRevenue.execute(aFe1lSDKEquals2.new AnonymousClass5(aFg1rSDK));
                }
            }
            AFa1tSDK aFa1tSDK3 = AFa1tSDK.this;
            AFh1uSDK aFh1uSDKAfVerboseLog = ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK3}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK3))).afVerboseLog();
            int i2 = 0;
            if (aFh1uSDKAfVerboseLog != null && z) {
                aFh1uSDKAfVerboseLog.getRevenue((AFf1uSDK) aFe1sSDK, new d(this, i2));
            }
            if (aFe1rSDK == AFe1rSDK.SUCCESS) {
                AFa1tSDK aFa1tSDK4 = AFa1tSDK.this;
                aFa1tSDK4.getCurrencyIso4217Code(aFa1tSDK4.component4).getCurrencyIso4217Code("sentSuccessfully", "true");
                if (!(aFe1sSDK instanceof AFf1tSDK) && (mediationNetwork = new AFg1ySDK(AFa1tSDK.this.component4).getMediationNetwork()) != null && mediationNetwork.getRevenue) {
                    String str = mediationNetwork.getCurrencyIso4217Code;
                    AFLogger.INSTANCE.d(AFg1cSDK.UNINSTALL, "Resending Uninstall token to AF servers: ".concat(String.valueOf(str)));
                    AFa1tSDK revenue2 = AFa1tSDK.getRevenue();
                    AFc1dSDK aFc1dSDK = (AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{revenue2}, 2094756742, -2094756729, System.identityHashCode(revenue2));
                    AFf1tSDK aFf1tSDK = new AFf1tSDK(str, aFc1dSDK);
                    AFe1lSDK aFe1lSDKEquals3 = aFc1dSDK.equals();
                    aFe1lSDKEquals3.getRevenue.execute(aFe1lSDKEquals3.new AnonymousClass5(aFf1tSDK));
                }
                ResponseNetwork responseNetwork = ((AFe1dSDK) aFf1rSDK).component2;
                if (responseNetwork != null && (revenue = AFa1qSDK.getRevenue((String) responseNetwork.getBody())) != null) {
                    AFa1tSDK.this.component3 = revenue.optBoolean("send_background", false);
                }
                if (z) {
                    AFa1tSDK.this.getCurrencyIso4217Code = System.currentTimeMillis();
                }
            }
        }

        @Override // com.appsflyer.internal.AFe1qSDK
        public final void getMediationNetwork(AFe1sSDK<?> aFe1sSDK) {
            if (aFe1sSDK instanceof AFf1uSDK) {
                AFa1tSDK aFa1tSDK = AFa1tSDK.this;
                ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).areAllFieldsValid().getCurrencyIso4217Code(((AFf1rSDK) aFe1sSDK).component4.component2);
            }
        }

        @Override // com.appsflyer.internal.AFe1qSDK
        public final void getMonetizationNetwork(AFe1sSDK<?> aFe1sSDK) {
        }
    }

    private void component4() {
        getMediationNetwork(new Object[]{this}, -62521362, 62521374, System.identityHashCode(this));
    }

    private static /* synthetic */ Object component1(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        int i2 = unregisterClient;
        int i3 = i2 + 89;
        d = i3 % 128;
        int i4 = i3 % 2;
        AFc1eSDK aFc1eSDK = aFa1tSDK.toString;
        if (i4 != 0) {
            throw null;
        }
        d = (i2 + 83) % 128;
        return aFc1eSDK;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(@NonNull DeepLinkListener deepLinkListener) {
        int i2 = d + 11;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            subscribeForDeepLink(deepLinkListener, 3000L);
            int i3 = 66 / 0;
        } else {
            subscribeForDeepLink(deepLinkListener, 3000L);
        }
    }

    public static void component2() {
        AFKeystoreWrapper = -1653146572;
        AFInAppEventType = 1069606581;
        AFInAppEventParameterName = -1367321589;
        AFLogger = new byte[]{76, 89, -2, 82, 91, -59, 81, -58, -90, -54, 86, -94};
    }

    private static void component2(Context context) {
        getMediationNetwork(new Object[]{context}, -195097355, 195097363, (int) System.currentTimeMillis());
    }

    private static /* synthetic */ Object equals(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        d = (unregisterClient + 19) % 128;
        boolean revenue = ((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).AFInAppEventParameterName().getRevenue();
        int i2 = d + 31;
        unregisterClient = i2 % 128;
        if (i2 % 2 != 0) {
            return Boolean.valueOf(revenue);
        }
        throw null;
    }

    private static void copy() {
        int i2 = d + 77;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            AFLogger.INSTANCE.w(AFg1cSDK.SDK_LIFECYCLE, "ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
            int i3 = 10 / 0;
        } else {
            AFLogger.INSTANCE.w(AFg1cSDK.SDK_LIFECYCLE, "ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
        }
    }

    private boolean component3() {
        return ((Boolean) getMediationNetwork(new Object[]{this}, -536448513, 536448536, System.identityHashCode(this))).booleanValue();
    }

    @NonNull
    private AFj1qSDK[] areAllFieldsValid() {
        AFj1qSDK[] currencyIso4217Code;
        int i2 = d + 111;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            currencyIso4217Code = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).registerClient().getCurrencyIso4217Code();
            int i3 = 62 / 0;
        } else {
            currencyIso4217Code = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).registerClient().getCurrencyIso4217Code();
        }
        d = (unregisterClient + 37) % 128;
        return currencyIso4217Code;
    }

    public static AFa1tSDK getRevenue() {
        int i2 = unregisterClient + 11;
        d = i2 % 128;
        if (i2 % 2 == 0) {
            return component1;
        }
        throw null;
    }

    private void getRevenue(AppsFlyerConversionListener appsFlyerConversionListener) {
        int i2 = d + 63;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 40 / 0;
            if (appsFlyerConversionListener == null) {
                return;
            }
        } else if (appsFlyerConversionListener == null) {
            return;
        }
        this.getMonetizationNetwork = appsFlyerConversionListener;
        d = (unregisterClient + 5) % 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getRevenue(AFf1nSDK aFf1nSDK) {
        int i2 = unregisterClient + 61;
        d = i2 % 128;
        if (i2 % 2 == 0) {
            AFc1dSDK aFc1dSDK = (AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this));
            if (aFf1nSDK == AFf1nSDK.SUCCESS) {
                aFc1dSDK.afRDLog().getCurrencyIso4217Code();
            }
            if (!aFc1dSDK.copydefault().getMediationNetwork()) {
                unregisterClient = (d + 31) % 128;
                aFc1dSDK.afDebugLog().AFAdRevenueData();
                return;
            } else {
                aFc1dSDK.afDebugLog().getRevenue();
                return;
            }
        }
        AFf1nSDK aFf1nSDK2 = AFf1nSDK.SUCCESS;
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(String... strArr) {
        getMediationNetwork(new Object[]{this, strArr}, -680096745, 680096764, System.identityHashCode(this));
    }

    private static String AFAdRevenueData(String str) {
        unregisterClient = (d + 83) % 128;
        String string = AppsFlyerProperties.getInstance().getString(str);
        int i2 = d + 25;
        unregisterClient = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public static String AFAdRevenueData() {
        unregisterClient = (d + 39) % 128;
        String strAFAdRevenueData = AFAdRevenueData(AppsFlyerProperties.APP_USER_ID);
        int i2 = unregisterClient + 41;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 74 / 0;
        }
        return strAFAdRevenueData;
    }

    private void AFAdRevenueData(Context context, AFh1xSDK aFh1xSDK) {
        unregisterClient = (d + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
        AFh1vSDK aFh1vSDKAreAllFieldsValid = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).areAllFieldsValid();
        AFh1tSDK revenue = AFh1tSDK.getRevenue(context);
        if (aFh1vSDKAreAllFieldsValid.getMediationNetwork()) {
            aFh1vSDKAreAllFieldsValid.getMonetizationNetwork.put("api_name", aFh1xSDK.toString());
            aFh1vSDKAreAllFieldsValid.getMonetizationNetwork(revenue);
            unregisterClient = (d + 101) % 128;
        }
        aFh1vSDKAreAllFieldsValid.getCurrencyIso4217Code();
        int i2 = d + 47;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        Context context = (Context) objArr[0];
        try {
            List listAsList = Arrays.asList(context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions);
            if (!listAsList.contains("android.permission.INTERNET")) {
                unregisterClient = (d + 95) % 128;
                AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "Permission android.permission.INTERNET is missing in the AndroidManifest.xml");
                d = (unregisterClient + 69) % 128;
            }
            if (!listAsList.contains("android.permission.ACCESS_NETWORK_STATE")) {
                AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml");
            }
            if (Build.VERSION.SDK_INT > 32) {
                d = (unregisterClient + 99) % 128;
                if (!listAsList.contains("com.google.android.gms.permission.AD_ID")) {
                    AFLogger.INSTANCE.w(AFg1cSDK.GENERAL, "Permission com.google.android.gms.permission.AD_ID is missing in the AndroidManifest.xml");
                }
            }
            return null;
        } catch (Exception e) {
            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "Exception while validation permissions. ", e);
            return null;
        }
    }

    @Nullable
    private AFh1qSDK AFAdRevenueData(Context context) {
        unregisterClient = (d + 45) % 128;
        if (!(context instanceof Activity)) {
            return null;
        }
        AFh1qSDK aFh1qSDK = new AFh1qSDK((Activity) context, getMonetizationNetwork().e());
        unregisterClient = (d + 111) % 128;
        return aFh1qSDK;
    }

    private void AFAdRevenueData(Context context, String str, Map<String, Object> map) {
        AFh1fSDK aFh1fSDK = new AFh1fSDK();
        aFh1fSDK.component3 = str;
        aFh1fSDK.getCurrencyIso4217Code = map;
        getMediationNetwork(aFh1fSDK, AFAdRevenueData(context));
        int i2 = d + 115;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public static boolean getRevenue(Context context) {
        d = (unregisterClient + 5) % 128;
        try {
            if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0) {
                return true;
            }
        } catch (Throwable th) {
            AFLogger.afErrorLog("WARNING:  Google play services is unavailable. ", th);
        }
        try {
            context.getPackageManager().getPackageInfo("com.google.android.gms", 0);
            d = (unregisterClient + 51) % 128;
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, "WARNING:  Google Play Services is unavailable. ", e);
            return false;
        }
    }

    @Nullable
    private String AFAdRevenueData(Context context, String str) {
        if (context == null) {
            int i2 = (d + 69) % 128;
            unregisterClient = i2;
            int i3 = i2 + 103;
            d = i3 % 128;
            if (i3 % 2 == 0) {
                return null;
            }
            throw null;
        }
        getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
        return ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).getMonetizationNetwork().AFAdRevenueData(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void copydefault() {
        getCurrencyIso4217Code(new AFh1kSDK());
        int i2 = unregisterClient + 103;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static void getRevenue(String str) {
        try {
            if (new JSONObject(str).has("pid")) {
                d = (unregisterClient + 113) % 128;
                AFAdRevenueData("preInstallName", str);
                int i2 = unregisterClient + 81;
                d = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 28 / 0;
                    return;
                }
                return;
            }
            AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
            unregisterClient = (d + 93) % 128;
        } catch (JSONException e) {
            AFLogger.afErrorLog("Error parsing JSON for preinstall", e);
        }
    }

    private static void AFAdRevenueData(String str, String str2) {
        d = (unregisterClient + 59) % 128;
        AppsFlyerProperties.getInstance().set(str, str2);
        unregisterClient = (d + 1) % 128;
    }

    private void AFAdRevenueData(AFh1rSDK aFh1rSDK) {
        getMediationNetwork(new Object[]{this, aFh1rSDK}, -1455645766, 1455645787, System.identityHashCode(this));
    }

    public static String getRevenue(AFc1qSDK aFc1qSDK, String str) {
        int i2 = unregisterClient + 97;
        d = i2 % 128;
        if (i2 % 2 == 0) {
            String monetizationNetwork = aFc1qSDK.getMonetizationNetwork("CACHED_CHANNEL", (String) null);
            if (monetizationNetwork != null) {
                int i3 = unregisterClient + 57;
                d = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 72 / 0;
                }
                return monetizationNetwork;
            }
            aFc1qSDK.getCurrencyIso4217Code("CACHED_CHANNEL", str);
            return str;
        }
        aFc1qSDK.getMonetizationNetwork("CACHED_CHANNEL", (String) null);
        throw null;
    }

    private static int getRevenue(AFc1qSDK aFc1qSDK, boolean z) {
        return ((Integer) getMediationNetwork(new Object[]{aFc1qSDK, Boolean.valueOf(z)}, -1121211784, 1121211791, (int) System.currentTimeMillis())).intValue();
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map) {
        d = (unregisterClient + 71) % 128;
        logEvent(context, str, map, null);
        d = (unregisterClient + 45) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void validateAndLogInAppPurchase(@NonNull AFPurchaseDetails aFPurchaseDetails, @Nullable Map<String, String> map, @Nullable AppsFlyerInAppPurchaseValidationCallback appsFlyerInAppPurchaseValidationCallback) {
        AFe1lSDK aFe1lSDKEquals = this.toString.equals();
        aFe1lSDKEquals.getRevenue.execute(aFe1lSDKEquals.new AnonymousClass5(new AFe1fSDK(this.toString, AppsFlyerProperties.getInstance(), aFPurchaseDetails, map, appsFlyerInAppPurchaseValidationCallback)));
        unregisterClient = (d + 19) % 128;
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        AFi1fSDK aFi1fSDK = (AFi1fSDK) objArr[1];
        int i2 = d + 41;
        unregisterClient = i2 % 128;
        int i3 = i2 % 2;
        aFa1tSDK.getCurrencyIso4217Code(aFi1fSDK);
        if (i3 != 0) {
            return null;
        }
        int i4 = 40 / 0;
        return null;
    }

    public final void getMonetizationNetwork(Context context, String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        AFLogger.afDebugLog("received a new (extra) referrer: ".concat(String.valueOf(str)));
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String monetizationNetwork = getCurrencyIso4217Code(context).getMonetizationNetwork("extraReferrers", (String) null);
            if (monetizationNetwork == null) {
                jSONObject = new JSONObject();
                jSONArray2 = new JSONArray();
            } else {
                JSONObject jSONObject2 = new JSONObject(monetizationNetwork);
                if (jSONObject2.has(str)) {
                    jSONArray = new JSONArray((String) jSONObject2.get(str));
                    d = (unregisterClient + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
                } else {
                    jSONArray = new JSONArray();
                    unregisterClient = (d + 25) % 128;
                }
                jSONArray2 = jSONArray;
                jSONObject = jSONObject2;
            }
            if (jSONArray2.length() < 5) {
                int i2 = d + 43;
                unregisterClient = i2 % 128;
                if (i2 % 2 == 0) {
                    jSONArray2.put(jCurrentTimeMillis);
                    int i3 = 73 / 0;
                } else {
                    jSONArray2.put(jCurrentTimeMillis);
                }
            }
            if (jSONObject.length() >= 4) {
                d = (unregisterClient + 49) % 128;
                getMediationNetwork(jSONObject);
            }
            jSONObject.put(str, jSONArray2.toString());
            getCurrencyIso4217Code(context).getCurrencyIso4217Code("extraReferrers", jSONObject.toString());
            d = (unregisterClient + 53) % 128;
        } catch (JSONException e) {
            AFLogger.afErrorLogForExcManagerOnly("error at addReferrer", e);
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("Couldn't save referrer - ");
            sb.append(str);
            sb.append(": ");
            AFLogger.afErrorLog(sb.toString(), th);
        }
    }

    private static void getMonetizationNetwork(String str) {
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1cSDK aFg1cSDK = AFg1cSDK.SDK_LIFECYCLE;
        StringBuilder sb = new StringBuilder("ERROR: AppsFlyer SDK is not initialized! The API call '");
        sb.append(str);
        sb.append("()' must be called after the 'init(String, AppsFlyerConversionListener)' API method, which should be called on the Application's onCreate.");
        aFLogger.w(aFg1cSDK, sb.toString());
        int i2 = unregisterClient + 1;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getMonetizationNetwork(AFi1fSDK aFi1fSDK) {
        getMediationNetwork(new Object[]{this, aFi1fSDK}, -1225547844, 1225547850, System.identityHashCode(this));
    }

    public final void getMonetizationNetwork(@NonNull Context context) {
        getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
    }

    public final AFc1dSDK getMonetizationNetwork() {
        return (AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(@NonNull Context context, String str) {
        int i2 = unregisterClient + 71;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            start(context, str, null);
            int i3 = 71 / 0;
        } else {
            start(context, str, null);
        }
        int i4 = d + 69;
        unregisterClient = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(@NonNull Context context) {
        d = (unregisterClient + 79) % 128;
        start(context, null);
        int i2 = unregisterClient + 25;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        Context context = (Context) objArr[1];
        AFj1jSDK aFj1jSDK = new AFj1jSDK((Intent) objArr[2]);
        if (aFj1jSDK.getCurrencyIso4217Code("appsflyer_preinstall") != null) {
            int i2 = d + 25;
            unregisterClient = i2 % 128;
            if (i2 % 2 == 0) {
                getRevenue(aFj1jSDK.getCurrencyIso4217Code("appsflyer_preinstall"));
                int i3 = 74 / 0;
            } else {
                getRevenue(aFj1jSDK.getCurrencyIso4217Code("appsflyer_preinstall"));
            }
        }
        AFLogger.afInfoLog("****** onReceive called *******");
        AppsFlyerProperties.getInstance();
        String currencyIso4217Code = aFj1jSDK.getCurrencyIso4217Code("referrer");
        AFLogger.afInfoLog("Play store referrer: ".concat(String.valueOf(currencyIso4217Code)));
        if (currencyIso4217Code == null) {
            return null;
        }
        aFa1tSDK.getCurrencyIso4217Code(context).getCurrencyIso4217Code("referrer", currencyIso4217Code);
        AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
        appsFlyerProperties.set("AF_REFERRER", currencyIso4217Code);
        appsFlyerProperties.getMonetizationNetwork = currencyIso4217Code;
        if (!AppsFlyerProperties.getInstance().getMonetizationNetwork()) {
            return null;
        }
        d = (unregisterClient + 7) % 128;
        AFLogger.afInfoLog("onReceive: isLaunchCalled");
        aFa1tSDK.AFAdRevenueData(context, AFh1xSDK.onReceive);
        getMediationNetwork(new Object[]{aFa1tSDK, currencyIso4217Code}, 584622119, -584622104, System.identityHashCode(aFa1tSDK));
        return null;
    }

    private static void getCurrencyIso4217Code(String str, boolean z) {
        unregisterClient = (d + 67) % 128;
        AppsFlyerProperties.getInstance().set(str, z);
        unregisterClient = (d + 21) % 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getCurrencyIso4217Code(boolean z) {
        d = (unregisterClient + 27) % 128;
        if (z) {
            ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afDebugLog().getCurrencyIso4217Code();
            return;
        }
        ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).afDebugLog().getMonetizationNetwork();
        int i2 = d + 11;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private void getCurrencyIso4217Code(AFi1fSDK aFi1fSDK) {
        AFf1wSDK aFf1wSDK = new AFf1wSDK(aFi1fSDK, getMonetizationNetwork().getMonetizationNetwork(), getMonetizationNetwork(), getMonetizationNetwork().component2(), getMonetizationNetwork().AFLogger());
        AFe1lSDK aFe1lSDKEquals = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).equals();
        aFe1lSDKEquals.getRevenue.execute(aFe1lSDKEquals.new AnonymousClass5(aFf1wSDK));
        unregisterClient = (d + 31) % 128;
    }

    private void getCurrencyIso4217Code(Context context, String str) {
        AFh1iSDK aFh1iSDK = new AFh1iSDK();
        getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
        aFh1iSDK.component3 = null;
        aFh1iSDK.getCurrencyIso4217Code = null;
        aFh1iSDK.component4 = str;
        aFh1iSDK.getMonetizationNetwork = null;
        getMediationNetwork(new Object[]{this, aFh1iSDK}, -1455645766, 1455645787, System.identityHashCode(this));
        int i2 = d + 47;
        unregisterClient = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public final synchronized AFf1mSDK getCurrencyIso4217Code() {
        try {
            int i2 = d;
            int i3 = i2 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            unregisterClient = i3 % 128;
            int i4 = i3 % 2;
            AFf1mSDK aFf1mSDK = this.equals;
            try {
                if (i4 == 0) {
                    throw null;
                }
                if (aFf1mSDK == null) {
                    int i5 = i2 + 91;
                    unregisterClient = i5 % 128;
                    if (i5 % 2 != 0) {
                        this.equals = new c(this);
                    } else {
                        this.equals = new c(this);
                        throw null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.equals;
    }

    @Deprecated
    public static Map<String, Object> getCurrencyIso4217Code(Map<String, Object> map) {
        unregisterClient = (d + 107) % 128;
        if (map.containsKey("meta")) {
            d = (unregisterClient + 39) % 128;
            Map<String, Object> map2 = (Map) map.get("meta");
            unregisterClient = (d + 67) % 128;
            return map2;
        }
        HashMap map3 = new HashMap();
        map.put("meta", map3);
        return map3;
    }

    public final AFc1qSDK getCurrencyIso4217Code(Context context) {
        d = (unregisterClient + 113) % 128;
        getMediationNetwork(new Object[]{this, context}, 1660171219, -1660171210, System.identityHashCode(this));
        AFc1qSDK aFc1qSDKComponent1 = ((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).component1();
        d = (unregisterClient + 67) % 128;
        return aFc1qSDKComponent1;
    }

    public static int getCurrencyIso4217Code(AFc1qSDK aFc1qSDK, boolean z) {
        unregisterClient = (d + 7) % 128;
        int iIntValue = ((Integer) getMediationNetwork(new Object[]{aFc1qSDK, "appsFlyerCount", Boolean.valueOf(z)}, -1820164419, 1820164423, (int) System.currentTimeMillis())).intValue();
        unregisterClient = (d + 115) % 128;
        return iIntValue;
    }

    private static int getCurrencyIso4217Code(AFc1qSDK aFc1qSDK, String str, boolean z) {
        return ((Integer) getMediationNetwork(new Object[]{aFc1qSDK, str, Boolean.valueOf(z)}, -1820164419, 1820164423, (int) System.currentTimeMillis())).intValue();
    }

    private void getCurrencyIso4217Code(String str) {
        getMediationNetwork(new Object[]{this, str}, 584622119, -584622104, System.identityHashCode(this));
    }

    private static void getCurrencyIso4217Code(@NonNull AFh1rSDK aFh1rSDK, @Nullable AFh1qSDK aFh1qSDK) {
        getMediationNetwork(new Object[]{aFh1rSDK, aFh1qSDK}, 1469250201, -1469250196, (int) System.currentTimeMillis());
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d4 A[LOOP:4: B:22:0x006f->B:40:0x00d4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0044 A[EDGE_INSN: B:58:0x0044->B:55:0x0044 BREAK  A[LOOP:3: B:15:0x0045->B:61:0x0045], SYNTHETIC] */
    private static void getMediationNetwork(JSONObject jSONObject) {
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        while (true) {
            if (!itKeys.hasNext()) {
                break;
            }
            try {
                JSONArray jSONArray = new JSONArray((String) jSONObject.get(itKeys.next()));
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(Long.valueOf(jSONArray.getLong(i2)));
                }
            } catch (JSONException e) {
                AFLogger.afErrorLogForExcManagerOnly("error at timeStampArr", e);
            }
        }
        Collections.sort(arrayList);
        Iterator<String> itKeys2 = jSONObject.keys();
        loop2: while (true) {
            str = null;
            while (true) {
                if (!itKeys2.hasNext()) {
                    break loop2;
                }
                unregisterClient = (d + 43) % 128;
                if (str != null) {
                    break loop2;
                }
                String next = itKeys2.next();
                try {
                    JSONArray jSONArray2 = new JSONArray((String) jSONObject.get(next));
                    d = (unregisterClient + 67) % 128;
                    int i3 = 0;
                    while (i3 < jSONArray2.length()) {
                        if (jSONArray2.getLong(i3) == ((Long) arrayList.get(0)).longValue()) {
                            break;
                        }
                        int i4 = d + 19;
                        unregisterClient = i4 % 128;
                        if (i4 % 2 != 0) {
                            if (jSONArray2.getLong(i3) == ((Long) arrayList.get(1)).longValue()) {
                                break;
                            }
                            if (jSONArray2.getLong(i3) == ((Long) arrayList.get(arrayList.size() - 1)).longValue()) {
                                break;
                                break;
                            } else {
                                i3++;
                                str = next;
                            }
                        } else {
                            if (jSONArray2.getLong(i3) == ((Long) arrayList.get(0)).longValue()) {
                                break;
                            }
                            if (jSONArray2.getLong(i3) == ((Long) arrayList.get(arrayList.size() - 1)).longValue()) {
                                break;
                            }
                            i3++;
                            str = next;
                        }
                    }
                } catch (JSONException e2) {
                    AFLogger.afErrorLogForExcManagerOnly("error at manageExtraReferrers", e2);
                }
            }
        }
        if (str != null) {
            d = (unregisterClient + 55) % 128;
            jSONObject.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void getMediationNetwork(AFc1dSDK aFc1dSDK) {
        int i2 = d + 13;
        unregisterClient = i2 % 128;
        int i3 = i2 % 2;
        aFc1dSDK.AFInAppEventType().AFAdRevenueData();
        if (i3 == 0) {
            int i4 = 17 / 0;
        }
        d = (unregisterClient + 65) % 128;
    }

    public final boolean getMediationNetwork() {
        int i2 = unregisterClient + 77;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            getMediationNetwork(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID);
            throw null;
        }
        if (!getMediationNetwork(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID) || AFAdRevenueData() != null) {
            return false;
        }
        int i3 = d + 47;
        unregisterClient = i3 % 128;
        if (i3 % 2 != 0) {
            return true;
        }
        throw null;
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        unregisterClient = (d + 3) % 128;
        ((AFc1dSDK) getMediationNetwork(new Object[]{aFa1tSDK}, 2094756742, -2094756729, System.identityHashCode(aFa1tSDK))).copydefault().AFAdRevenueData("setCollectOaid", String.valueOf(zBooleanValue));
        AFAdRevenueData(AppsFlyerProperties.COLLECT_OAID, Boolean.toString(zBooleanValue));
        int i2 = d + 23;
        unregisterClient = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final void getMediationNetwork(@NonNull AFh1rSDK aFh1rSDK, @Nullable AFh1qSDK aFh1qSDK) {
        getMediationNetwork(new Object[]{aFh1rSDK, aFh1qSDK}, 1469250201, -1469250196, (int) System.currentTimeMillis());
        if (((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).AFInAppEventParameterName().getCurrencyIso4217Code() == null) {
            AFLogger.afWarnLog("[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey.");
            AppsFlyerRequestListener appsFlyerRequestListener = aFh1rSDK.getMediationNetwork;
            if (appsFlyerRequestListener != null) {
                d = (unregisterClient + 87) % 128;
                appsFlyerRequestListener.onError(41, "No dev key");
                return;
            }
            return;
        }
        String referrer = AppsFlyerProperties.getInstance().getReferrer(((AFc1dSDK) getMediationNetwork(new Object[]{this}, 2094756742, -2094756729, System.identityHashCode(this))).component1());
        if (referrer == null) {
            referrer = "";
        } else {
            d = (unregisterClient + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        }
        aFh1rSDK.component4 = referrer;
        getMediationNetwork(new Object[]{this, aFh1rSDK}, -1455645766, 1455645787, System.identityHashCode(this));
    }

    public static String getMediationNetwork(SimpleDateFormat simpleDateFormat, long j) {
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(new Date(j));
        int i2 = d + 27;
        unregisterClient = i2 % 128;
        if (i2 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getMediationNetwork(AFh1rSDK aFh1rSDK) {
        d = (unregisterClient + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        getCurrencyIso4217Code(aFh1rSDK);
        unregisterClient = (d + 23) % 128;
    }

    private static String getMediationNetwork(Activity activity) {
        Intent intent;
        String str = null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            unregisterClient = (d + 79) % 128;
            try {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    String string = extras.getString("af");
                    if (string != null) {
                        int i2 = unregisterClient + 7;
                        d = i2 % 128;
                        try {
                            if (i2 % 2 == 0) {
                                AFLogger.INSTANCE.w(AFg1cSDK.ENGAGEMENT, "Push Notification received af payload = ".concat(string));
                                extras.remove("af");
                                activity.setIntent(intent.putExtras(extras));
                            } else {
                                AFLogger.INSTANCE.w(AFg1cSDK.ENGAGEMENT, "Push Notification received af payload = ".concat(string));
                                extras.remove("af");
                                activity.setIntent(intent.putExtras(extras));
                                throw null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            str = string;
                            AFLogger.INSTANCE.e(AFg1cSDK.ENGAGEMENT, th.getMessage(), th);
                            return str;
                        }
                    }
                    str = string;
                }
                unregisterClient = (d + 45) % 128;
                return str;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return str;
    }

    private static boolean getMediationNetwork(String str) {
        return ((Boolean) getMediationNetwork(new Object[]{str}, 1233339107, -1233339105, (int) System.currentTimeMillis())).booleanValue();
    }
}
