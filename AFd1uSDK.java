package com.appsflyer.internal;

import android.graphics.ImageFormat;
import android.os.Build;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.appsflyer.AFLogger;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.services.core.di.ServiceProvider;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.qub;
import defpackage.shb;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFd1uSDK implements AFd1vSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static char[] copydefault = {32080, 22994, 13431, 4330, 61214};
    private static long equals = -2444012841050086557L;
    private static int hashCode = 1;
    private static int toString;

    @NotNull
    private AFc1dSDK AFAdRevenueData;

    @NotNull
    private final Lazy areAllFieldsValid;

    @Nullable
    private AFd1vSDK.AFa1ySDK component1;

    @NotNull
    private final String component2;

    @NotNull
    private final Lazy component3;

    @NotNull
    private final Lazy component4;

    @NotNull
    private final Lazy getCurrencyIso4217Code;

    @NotNull
    private final Lazy getMediationNetwork;

    @NotNull
    private final Lazy getMonetizationNetwork;

    @NotNull
    private final Lazy getRevenue;

    public AFd1uSDK(@NotNull AFc1dSDK aFc1dSDK) {
        aFc1dSDK.getClass();
        this.AFAdRevenueData = aFc1dSDK;
        this.getMediationNetwork = kotlin.a.b(new Function0<AFf1oSDK>() { // from class: com.appsflyer.internal.AFd1uSDK.5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
            public final AFf1oSDK invoke() {
                AFf1oSDK aFf1oSDKComponent3 = AFd1uSDK.getRevenue(AFd1uSDK.this).component3();
                aFf1oSDKComponent3.getClass();
                return aFf1oSDKComponent3;
            }
        });
        this.getMonetizationNetwork = kotlin.a.b(new Function0<AFc1pSDK>() { // from class: com.appsflyer.internal.AFd1uSDK.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final AFc1pSDK invoke() {
                AFc1pSDK monetizationNetwork = AFd1uSDK.getRevenue(AFd1uSDK.this).getMonetizationNetwork();
                monetizationNetwork.getClass();
                return monetizationNetwork;
            }
        });
        this.getCurrencyIso4217Code = kotlin.a.b(new Function0<AFc1qSDK>() { // from class: com.appsflyer.internal.AFd1uSDK.4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final AFc1qSDK invoke() {
                AFc1qSDK aFc1qSDKComponent1 = AFd1uSDK.getRevenue(AFd1uSDK.this).component1();
                aFc1qSDKComponent1.getClass();
                return aFc1qSDKComponent1;
            }
        });
        this.getRevenue = kotlin.a.b(new Function0<AFf1gSDK>() { // from class: com.appsflyer.internal.AFd1uSDK.10
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
            public final AFf1gSDK invoke() {
                AFf1gSDK aFf1gSDKAFInAppEventParameterName = AFd1uSDK.getRevenue(AFd1uSDK.this).AFInAppEventParameterName();
                aFf1gSDKAFInAppEventParameterName.getClass();
                return aFf1gSDKAFInAppEventParameterName;
            }
        });
        this.component3 = kotlin.a.b(new Function0<ExecutorService>() { // from class: com.appsflyer.internal.AFd1uSDK.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
            public final ExecutorService invoke() {
                ExecutorService executorServiceAFAdRevenueData = AFd1uSDK.getRevenue(AFd1uSDK.this).AFAdRevenueData();
                executorServiceAFAdRevenueData.getClass();
                return executorServiceAFAdRevenueData;
            }
        });
        this.component2 = "6.17.1";
        this.component4 = kotlin.a.b(new Function0<AFc1bSDK>() { // from class: com.appsflyer.internal.AFd1uSDK.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final AFc1bSDK invoke() {
                AFc1iSDK aFc1iSDKAFLogger = AFd1uSDK.getRevenue(AFd1uSDK.this).AFLogger();
                aFc1iSDKAFLogger.getClass();
                return new AFc1bSDK(aFc1iSDKAFLogger);
            }
        });
        this.areAllFieldsValid = kotlin.a.b(new Function0<AFd1ySDK>() { // from class: com.appsflyer.internal.AFd1uSDK.6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
            public final AFd1ySDK invoke() {
                return new AFd1ySDK(AFd1uSDK.this.AFAdRevenueData());
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005c, code lost:
    
        if (r3 == (-1)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0060, code lost:
    
        if (r3 >= r9) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0067, code lost:
    
        return getMonetizationNetwork(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
    
        r13 = com.appsflyer.internal.AFd1uSDK.toString + 103;
        com.appsflyer.internal.AFd1uSDK.hashCode = r13 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0072, code lost:
    
        if ((r13 % 2) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0038, code lost:
    
        if (r14.getMediationNetwork < (r9 / 1000)) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0057, code lost:
    
        if (r14.getMediationNetwork < (r9 / 1000)) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0059, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean AFAdRevenueData(com.appsflyer.internal.AFh1dSDK r14) {
        /*
            r13 = this;
            int r0 = com.appsflyer.internal.AFd1uSDK.hashCode
            int r0 = r0 + 35
            int r1 = r0 % 128
            com.appsflyer.internal.AFd1uSDK.toString = r1
            int r0 = r0 % 2
            r1 = 1000(0x3e8, double:4.94E-321)
            java.lang.String r3 = "af_send_exc_to_server_window"
            r4 = -1535825084(0xffffffffa4752b44, float:-5.3162554E-17)
            r5 = 1535825088(0x5b8ad4c0, float:7.815494E16)
            r6 = 0
            r7 = -1
            if (r0 == 0) goto L3b
            long r9 = java.lang.System.currentTimeMillis()
            java.lang.Object[] r0 = new java.lang.Object[]{r13}
            int r11 = java.lang.System.identityHashCode(r13)
            java.lang.Object r0 = getMonetizationNetwork(r0, r5, r4, r11)
            com.appsflyer.internal.AFc1qSDK r0 = (com.appsflyer.internal.AFc1qSDK) r0
            long r3 = r0.getCurrencyIso4217Code(r3, r7)
            long r11 = r14.getMediationNetwork
            long r0 = r9 / r1
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            r1 = 12
            int r1 = r1 / r6
            if (r0 >= 0) goto L5a
            goto L59
        L3b:
            long r9 = java.lang.System.currentTimeMillis()
            java.lang.Object[] r0 = new java.lang.Object[]{r13}
            int r11 = java.lang.System.identityHashCode(r13)
            java.lang.Object r0 = getMonetizationNetwork(r0, r5, r4, r11)
            com.appsflyer.internal.AFc1qSDK r0 = (com.appsflyer.internal.AFc1qSDK) r0
            long r3 = r0.getCurrencyIso4217Code(r3, r7)
            long r11 = r14.getMediationNetwork
            long r0 = r9 / r1
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r0 >= 0) goto L5a
        L59:
            return r6
        L5a:
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 == 0) goto L68
            int r0 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r0 >= 0) goto L63
            goto L68
        L63:
            boolean r13 = r13.getMonetizationNetwork(r14)
            return r13
        L68:
            int r13 = com.appsflyer.internal.AFd1uSDK.toString
            int r13 = r13 + 103
            int r14 = r13 % 128
            com.appsflyer.internal.AFd1uSDK.hashCode = r14
            int r13 = r13 % 2
            if (r13 == 0) goto L75
            return r6
        L75:
            r13 = 0
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1uSDK.AFAdRevenueData(com.appsflyer.internal.AFh1dSDK):boolean");
    }

    private static void a(int i2, int i3, char c, Object[] objArr) {
        AFk1hSDK aFk1hSDK = new AFk1hSDK();
        long[] jArr = new long[i2];
        aFk1hSDK.getRevenue = 0;
        while (true) {
            int i4 = aFk1hSDK.getRevenue;
            if (i4 >= i2) {
                break;
            }
            $10 = ($11 + 3) % 128;
            jArr[i4] = (((long) ((char) (((long) copydefault[i3 + i4]) ^ (-3988621642596923407L)))) ^ (((long) i4) * ((-3988621642596923407L) ^ equals))) ^ ((long) c);
            aFk1hSDK.getRevenue = i4 + 1;
        }
        char[] cArr = new char[i2];
        aFk1hSDK.getRevenue = 0;
        while (true) {
            int i5 = aFk1hSDK.getRevenue;
            if (i5 >= i2) {
                break;
            }
            cArr[i5] = (char) jArr[i5];
            aFk1hSDK.getRevenue = i5 + 1;
        }
        String str = new String(cArr);
        int i6 = $11 + 69;
        $10 = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
        objArr[0] = str;
    }

    private final AFc1qSDK areAllFieldsValid() {
        return (AFc1qSDK) getMonetizationNetwork(new Object[]{this}, 1535825088, -1535825084, System.identityHashCode(this));
    }

    private final ExecutorService component1() {
        int i2 = hashCode + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        toString = i2 % 128;
        int i3 = i2 % 2;
        ExecutorService executorService = (ExecutorService) this.component3.getValue();
        if (i3 != 0) {
            int i4 = 19 / 0;
        }
        return executorService;
    }

    private final AFf1gSDK component2() {
        int i2 = toString + 107;
        hashCode = i2 % 128;
        int i3 = i2 % 2;
        AFf1gSDK aFf1gSDK = (AFf1gSDK) this.getRevenue.getValue();
        if (i3 == 0) {
            throw null;
        }
        int i4 = toString + 73;
        hashCode = i4 % 128;
        if (i4 % 2 != 0) {
            return aFf1gSDK;
        }
        throw null;
    }

    @NotNull
    private AFd1xSDK component3() {
        hashCode = (toString + 35) % 128;
        AFd1xSDK aFd1xSDK = (AFd1xSDK) this.areAllFieldsValid.getValue();
        hashCode = (toString + 37) % 128;
        return aFd1xSDK;
    }

    private final AFh1dSDK component4() {
        AFi1wSDK aFi1wSDK = getRevenue().getRevenue.getMonetizationNetwork;
        if (aFi1wSDK != null) {
            int i2 = (toString + 41) % 128;
            hashCode = i2;
            AFh1cSDK aFh1cSDK = aFi1wSDK.getMonetizationNetwork;
            if (aFh1cSDK != null) {
                int i3 = i2 + 49;
                toString = i3 % 128;
                int i4 = i3 % 2;
                AFh1dSDK aFh1dSDK = aFh1cSDK.getMonetizationNetwork;
                if (i4 == 0) {
                    return aFh1dSDK;
                }
                throw null;
            }
        }
        return null;
    }

    private final void copy() {
        getMonetizationNetwork(new Object[]{this}, 1429511838, -1429511836, System.identityHashCode(this));
    }

    private final synchronized void copydefault() {
        boolean zAFAdRevenueData;
        try {
            AFh1dSDK aFh1dSDKComponent4 = component4();
            if (aFh1dSDKComponent4 != null) {
                int i2 = (hashCode + 91) % 128;
                toString = i2;
                if (aFh1dSDKComponent4.getCurrencyIso4217Code == -1) {
                    int i3 = i2 + 113;
                    hashCode = i3 % 128;
                    if (i3 % 2 == 0) {
                        ((AFc1qSDK) getMonetizationNetwork(new Object[]{this}, 1535825088, -1535825084, System.identityHashCode(this))).getMediationNetwork("af_send_exc_to_server_window");
                        throw null;
                    }
                    ((AFc1qSDK) getMonetizationNetwork(new Object[]{this}, 1535825088, -1535825084, System.identityHashCode(this))).getMediationNetwork("af_send_exc_to_server_window");
                } else if (((AFc1qSDK) getMonetizationNetwork(new Object[]{this}, 1535825088, -1535825084, System.identityHashCode(this))).getCurrencyIso4217Code("af_send_exc_to_server_window", -1L) == -1) {
                    hashCode = (toString + 81) % 128;
                    getMediationNetwork(aFh1dSDKComponent4);
                    hashCode = (toString + 91) % 128;
                }
                zAFAdRevenueData = AFAdRevenueData(aFh1dSDKComponent4);
            } else {
                hashCode = (toString + 67) % 128;
                zAFAdRevenueData = false;
            }
            AFd1vSDK.AFa1ySDK aFa1ySDK = this.component1;
            if (aFa1ySDK != null) {
                aFa1ySDK.onConfigurationChanged(zAFAdRevenueData);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x010c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0138  */
    /* JADX WARN: Code duplicated, block: B:66:0x0141  */
    /* JADX WARN: Code duplicated, block: B:92:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0198 A[Catch: all -> 0x001a, TryCatch #2 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0009, B:15:0x001f, B:17:0x0030, B:19:0x003b, B:22:0x0063, B:25:0x008b, B:27:0x0092, B:29:0x0099, B:31:0x00a8, B:33:0x00b4, B:35:0x00c1, B:37:0x00d3, B:39:0x00d9, B:41:0x00df, B:43:0x00e5, B:45:0x00f3, B:47:0x00f9, B:49:0x0107, B:51:0x010d, B:53:0x011b, B:55:0x0126, B:57:0x012c, B:59:0x0132, B:65:0x013c, B:67:0x0142, B:69:0x0148, B:71:0x014c, B:73:0x015a, B:75:0x0160, B:77:0x0164, B:79:0x016f, B:84:0x0178, B:85:0x0179, B:91:0x0188, B:98:0x0207, B:100:0x020b, B:102:0x0211, B:103:0x0215, B:93:0x0198, B:95:0x01b6, B:96:0x01d2, B:88:0x0180, B:97:0x01ed, B:11:0x0019, B:81:0x0175, B:9:0x0017, B:61:0x0137), top: B:113:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01b6 A[Catch: all -> 0x001a, TryCatch #2 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0009, B:15:0x001f, B:17:0x0030, B:19:0x003b, B:22:0x0063, B:25:0x008b, B:27:0x0092, B:29:0x0099, B:31:0x00a8, B:33:0x00b4, B:35:0x00c1, B:37:0x00d3, B:39:0x00d9, B:41:0x00df, B:43:0x00e5, B:45:0x00f3, B:47:0x00f9, B:49:0x0107, B:51:0x010d, B:53:0x011b, B:55:0x0126, B:57:0x012c, B:59:0x0132, B:65:0x013c, B:67:0x0142, B:69:0x0148, B:71:0x014c, B:73:0x015a, B:75:0x0160, B:77:0x0164, B:79:0x016f, B:84:0x0178, B:85:0x0179, B:91:0x0188, B:98:0x0207, B:100:0x020b, B:102:0x0211, B:103:0x0215, B:93:0x0198, B:95:0x01b6, B:96:0x01d2, B:88:0x0180, B:97:0x01ed, B:11:0x0019, B:81:0x0175, B:9:0x0017, B:61:0x0137), top: B:113:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01d2 A[Catch: all -> 0x001a, TryCatch #2 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0009, B:15:0x001f, B:17:0x0030, B:19:0x003b, B:22:0x0063, B:25:0x008b, B:27:0x0092, B:29:0x0099, B:31:0x00a8, B:33:0x00b4, B:35:0x00c1, B:37:0x00d3, B:39:0x00d9, B:41:0x00df, B:43:0x00e5, B:45:0x00f3, B:47:0x00f9, B:49:0x0107, B:51:0x010d, B:53:0x011b, B:55:0x0126, B:57:0x012c, B:59:0x0132, B:65:0x013c, B:67:0x0142, B:69:0x0148, B:71:0x014c, B:73:0x015a, B:75:0x0160, B:77:0x0164, B:79:0x016f, B:84:0x0178, B:85:0x0179, B:91:0x0188, B:98:0x0207, B:100:0x020b, B:102:0x0211, B:103:0x0215, B:93:0x0198, B:95:0x01b6, B:96:0x01d2, B:88:0x0180, B:97:0x01ed, B:11:0x0019, B:81:0x0175, B:9:0x0017, B:61:0x0137), top: B:113:0x0001, inners: #0, #1 }] */
    private final synchronized void equals() {
        long j;
        Integer numValueOf;
        Pair<Integer, Integer> currencyIso4217Code;
        String str;
        String str2;
        int i2;
        int iIntValue;
        int iIntValue2;
        Integer intOrNull;
        String strA;
        String strA2;
        Integer intOrNull2;
        try {
            AFh1dSDK aFh1dSDKComponent4 = component4();
            Pair<Integer, Integer> mediationNetwork = null;
            try {
                if (aFh1dSDKComponent4 != null) {
                    int i3 = toString + 73;
                    hashCode = i3 % 128;
                    int i4 = i3 % 2;
                    j = aFh1dSDKComponent4.getMediationNetwork;
                    if (i4 == 0) {
                        throw null;
                    }
                } else {
                    j = -1;
                }
                if (j < System.currentTimeMillis() / 1000) {
                    int i5 = toString + 63;
                    hashCode = i5 % 128;
                    if (i5 % 2 == 0) {
                        AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "TTL is already passed", false, 2, null);
                        ((AFc1qSDK) getMonetizationNetwork(new Object[]{this}, 1535825088, -1535825084, System.identityHashCode(this))).getMediationNetwork("af_send_exc_to_server_window");
                        AFAdRevenueData().getRevenue();
                        return;
                    } else {
                        AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "TTL is already passed", false, 4, null);
                        ((AFc1qSDK) getMonetizationNetwork(new Object[]{this}, 1535825088, -1535825084, System.identityHashCode(this))).getMediationNetwork("af_send_exc_to_server_window");
                        AFAdRevenueData().getRevenue();
                        return;
                    }
                }
                AFh1dSDK aFh1dSDKComponent5 = component4();
                if (aFh1dSDKComponent5 == null || !getMonetizationNetwork(aFh1dSDKComponent5)) {
                    ((AFc1qSDK) getMonetizationNetwork(new Object[]{this}, 1535825088, -1535825084, System.identityHashCode(this))).getMediationNetwork("af_send_exc_to_server_window");
                    AFAdRevenueData().getRevenue();
                } else {
                    hashCode = (toString + 59) % 128;
                    AFh1dSDK aFh1dSDKComponent6 = component4();
                    if (aFh1dSDKComponent6 != null) {
                        toString = (hashCode + 95) % 128;
                        String str3 = aFh1dSDKComponent6.getMonetizationNetwork;
                        if (str3 != null) {
                            MatchResult matchResultMatchEntire = new Regex("(\\d+).(\\d+).(\\d+).*").matchEntire(str3);
                            if (matchResultMatchEntire != null) {
                                hashCode = (toString + 11) % 128;
                                MatchGroup matchGroupB = matchResultMatchEntire.b().b(1);
                                int iIntValue3 = ((matchGroupB == null || (strA2 = matchGroupB.getA()) == null || (intOrNull2 = StringsKt.toIntOrNull(strA2)) == null) ? 0 : intOrNull2.intValue()) * 1000000;
                                MatchGroup matchGroupB2 = matchResultMatchEntire.b().b(2);
                                if (matchGroupB2 == null || (strA = matchGroupB2.getA()) == null) {
                                    iIntValue = 0;
                                } else {
                                    toString = (hashCode + 107) % 128;
                                    Integer intOrNull3 = StringsKt.toIntOrNull(strA);
                                    if (intOrNull3 != null) {
                                        iIntValue = intOrNull3.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                }
                                int i6 = (iIntValue * 1000) + iIntValue3;
                                MatchGroup matchGroupB3 = matchResultMatchEntire.b().b(3);
                                if (matchGroupB3 != null) {
                                    int i7 = hashCode + 47;
                                    toString = i7 % 128;
                                    if (i7 % 2 != 0) {
                                        throw null;
                                    }
                                    String strA3 = matchGroupB3.getA();
                                    if (strA3 == null || (intOrNull = StringsKt.toIntOrNull(strA3)) == null) {
                                        iIntValue2 = 0;
                                    } else {
                                        iIntValue2 = intOrNull.intValue();
                                    }
                                } else {
                                    iIntValue2 = 0;
                                }
                                i2 = i6 + iIntValue2;
                            } else {
                                i2 = -1;
                            }
                            numValueOf = Integer.valueOf(i2);
                        } else {
                            numValueOf = null;
                        }
                    } else {
                        numValueOf = null;
                    }
                    AFh1dSDK aFh1dSDKComponent7 = component4();
                    if (aFh1dSDKComponent7 == null || (str2 = aFh1dSDKComponent7.getMonetizationNetwork) == null) {
                        currencyIso4217Code = null;
                    } else {
                        hashCode = (toString + 39) % 128;
                        currencyIso4217Code = AFd1rSDK.getCurrencyIso4217Code(str2);
                    }
                    AFh1dSDK aFh1dSDKComponent8 = component4();
                    if (aFh1dSDKComponent8 != null && (str = aFh1dSDKComponent8.getMonetizationNetwork) != null) {
                        int i8 = hashCode + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
                        toString = i8 % 128;
                        if (i8 % 2 != 0) {
                            mediationNetwork = AFd1rSDK.getMediationNetwork(str);
                            int i9 = 37 / 0;
                        } else {
                            mediationNetwork = AFd1rSDK.getMediationNetwork(str);
                        }
                    }
                    if (numValueOf != null && numValueOf.intValue() == -1) {
                        if (currencyIso4217Code != null) {
                            AFAdRevenueData().getRevenue(currencyIso4217Code.getFirst().intValue(), currencyIso4217Code.getSecond().intValue());
                        } else if (mediationNetwork != null) {
                            AFAdRevenueData().getRevenue(mediationNetwork.getFirst().intValue(), mediationNetwork.getSecond().intValue());
                        } else {
                            ((AFc1qSDK) getMonetizationNetwork(new Object[]{this}, 1535825088, -1535825084, System.identityHashCode(this))).getMediationNetwork("af_send_exc_to_server_window");
                            AFAdRevenueData().getRevenue();
                        }
                    } else if (currencyIso4217Code == null) {
                        AFAdRevenueData().getRevenue(this.component2);
                    } else if (currencyIso4217Code != null) {
                        AFAdRevenueData().getRevenue(currencyIso4217Code.getFirst().intValue(), currencyIso4217Code.getSecond().intValue());
                    } else if (mediationNetwork != null) {
                        AFAdRevenueData().getRevenue(mediationNetwork.getFirst().intValue(), mediationNetwork.getSecond().intValue());
                    } else {
                        ((AFc1qSDK) getMonetizationNetwork(new Object[]{this}, 1535825088, -1535825084, System.identityHashCode(this))).getMediationNetwork("af_send_exc_to_server_window");
                        AFAdRevenueData().getRevenue();
                    }
                }
                AFd1vSDK.AFa1ySDK aFa1ySDK = this.component1;
                if (aFa1ySDK != null) {
                    AFh1dSDK aFh1dSDKComponent9 = component4();
                    aFa1ySDK.onConfigurationChanged(aFh1dSDKComponent9 != null ? AFAdRevenueData(aFh1dSDKComponent9) : false);
                }
            } catch (Throwable th) {
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private final Map<String, String> getCurrencyIso4217Code(AFh1dSDK aFh1dSDK) {
        Object[] objArr = new Object[1];
        a(ImageFormat.getBitsPerPixel(0) + 6, ViewConfiguration.getMaximumFlingVelocity() >> 16, (char) (KeyEvent.normalizeMetaState(0) + 15043), objArr);
        Map<String, String> mapH = kotlin.collections.b.h(new Pair(((String) objArr[0]).intern(), Build.BRAND), new Pair("model", Build.MODEL), new Pair(MBridgeConstans.APP_ID, getMediationNetwork().getRevenue.getRevenue.getPackageName()), new Pair("p_ex", new AFa1vSDK().getRevenue()), new Pair("api", String.valueOf(Build.VERSION.SDK_INT)), new Pair(ServiceProvider.NAMED_SDK, this.component2), new Pair("uid", AFb1iSDK.getMediationNetwork(getMediationNetwork().getMediationNetwork)), new Pair("exc_config", aFh1dSDK.getMonetizationNetwork()));
        int i2 = hashCode + 85;
        toString = i2 % 128;
        if (i2 % 2 == 0) {
            return mapH;
        }
        throw null;
    }

    private final void getMediationNetwork(AFh1dSDK aFh1dSDK) {
        hashCode = (toString + 71) % 128;
        int i2 = aFh1dSDK.AFAdRevenueData;
        long millis = TimeUnit.DAYS.toMillis(aFh1dSDK.getCurrencyIso4217Code) + System.currentTimeMillis();
        AFc1qSDK aFc1qSDK = (AFc1qSDK) getMonetizationNetwork(new Object[]{this}, 1535825088, -1535825084, System.identityHashCode(this));
        aFc1qSDK.getRevenue("af_send_exc_to_server_window", millis);
        aFc1qSDK.getCurrencyIso4217Code("af_send_exc_min", i2);
        hashCode = (toString + 25) % 128;
    }

    public static /* synthetic */ Object getMonetizationNetwork(Object[] objArr, int i2, int i3, int i4) {
        int i5 = ((~i3) * (-783)) + (i3 * (-782)) + (i2 * 784);
        int i6 = ~i2;
        int i7 = ~i4;
        int i8 = ((i6 | (~(i3 | i7))) * 783) + ((~(i6 | i7 | i3)) * (-783)) + i5;
        if (i8 == 1) {
            return AFAdRevenueData(objArr);
        }
        if (i8 == 2) {
            return getRevenue(objArr);
        }
        if (i8 != 3) {
            return i8 != 4 ? getMediationNetwork(objArr) : getCurrencyIso4217Code(objArr);
        }
        return getMonetizationNetwork(objArr);
    }

    private final boolean getRevenue(AFh1dSDK aFh1dSDK) {
        int iAFAdRevenueData;
        int i2 = toString + 23;
        hashCode = i2 % 128;
        if (i2 % 2 == 0) {
            System.currentTimeMillis();
            ((AFc1qSDK) getMonetizationNetwork(new Object[]{this}, 1535825088, -1535825084, System.identityHashCode(this))).getCurrencyIso4217Code("af_send_exc_to_server_window", -1L);
            long j = aFh1dSDK.getMediationNetwork;
            throw null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long currencyIso4217Code = ((AFc1qSDK) getMonetizationNetwork(new Object[]{this}, 1535825088, -1535825084, System.identityHashCode(this))).getCurrencyIso4217Code("af_send_exc_to_server_window", -1L);
        if (aFh1dSDK.getMediationNetwork < jCurrentTimeMillis / 1000) {
            toString = (hashCode + 55) % 128;
            return false;
        }
        if (currencyIso4217Code != -1) {
            int i3 = toString + 39;
            hashCode = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (currencyIso4217Code >= jCurrentTimeMillis && (iAFAdRevenueData = ((AFc1qSDK) getMonetizationNetwork(new Object[]{this}, 1535825088, -1535825084, System.identityHashCode(this))).AFAdRevenueData("af_send_exc_min", -1)) != -1 && AFAdRevenueData().AFAdRevenueData() >= iAFAdRevenueData) {
                return getMonetizationNetwork(aFh1dSDK);
            }
            return false;
        }
        return false;
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFd1uSDK aFd1uSDK = (AFd1uSDK) objArr[0];
        int i2 = toString + 51;
        hashCode = i2 % 128;
        if (i2 % 2 != 0) {
            aFd1uSDK.getClass();
            getMonetizationNetwork(new Object[]{aFd1uSDK}, 1429511838, -1429511836, System.identityHashCode(aFd1uSDK));
            return null;
        }
        aFd1uSDK.getClass();
        getMonetizationNetwork(new Object[]{aFd1uSDK}, 1429511838, -1429511836, System.identityHashCode(aFd1uSDK));
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public final void getMediationNetwork(@Nullable AFd1vSDK.AFa1ySDK aFa1ySDK) {
        toString = (hashCode + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        this.component1 = aFa1ySDK;
        component1().execute(new i(this, 0));
        int i2 = toString + 101;
        hashCode = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final AFc1pSDK getMediationNetwork() {
        hashCode = (toString + 71) % 128;
        AFc1pSDK aFc1pSDK = (AFc1pSDK) this.getMonetizationNetwork.getValue();
        int i2 = toString + 51;
        hashCode = i2 % 128;
        if (i2 % 2 != 0) {
            return aFc1pSDK;
        }
        throw null;
    }

    private final boolean getMonetizationNetwork(AFh1dSDK aFh1dSDK) {
        new AFd1sSDK();
        String str = this.component2;
        String str2 = aFh1dSDK.getMonetizationNetwork;
        str2.getClass();
        boolean mediationNetwork = AFd1sSDK.getMediationNetwork(str, str2);
        int i2 = hashCode + 103;
        toString = i2 % 128;
        if (i2 % 2 == 0) {
            return mediationNetwork;
        }
        throw null;
    }

    private static Object getMediationNetwork(Object[] objArr) {
        Map map = (Map) objArr[0];
        List list = (List) objArr[1];
        toString = (hashCode + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        Map mapH = kotlin.collections.b.h(new Pair("deviceInfo", map), new Pair("excs", AFd1tSDK.getCurrencyIso4217Code(list)));
        int i2 = toString + 35;
        hashCode = i2 % 128;
        if (i2 % 2 != 0) {
            return mapH;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMonetizationNetwork(AFd1uSDK aFd1uSDK) {
        getMonetizationNetwork(new Object[]{aFd1uSDK}, 1447743161, -1447743158, (int) System.currentTimeMillis());
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public final void getMonetizationNetwork() {
        getMonetizationNetwork(new Object[]{this}, 1248643548, -1248643547, System.identityHashCode(this));
    }

    private final void getMediationNetwork(String str, String str2) {
        hashCode = (toString + 115) % 128;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        component3().getRevenue(bytes, qub.n("Authorization", AFj1cSDK.getCurrencyIso4217Code(str, str2)), 2000);
        int i2 = toString + 49;
        hashCode = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public final void AFAdRevenueData(@NotNull Throwable th, @NotNull String str) {
        int i2 = hashCode + 81;
        toString = i2 % 128;
        int i3 = 9;
        if (i2 % 2 != 0) {
            th.getClass();
            str.getClass();
            component1().execute(new shb(this, str, i3, th));
            int i4 = 6 / 0;
        } else {
            th.getClass();
            str.getClass();
            component1().execute(new shb(this, str, i3, th));
        }
        hashCode = (toString + 11) % 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFAdRevenueData(AFd1uSDK aFd1uSDK) {
        toString = (hashCode + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        aFd1uSDK.getClass();
        aFd1uSDK.equals();
        hashCode = (toString + 41) % 128;
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        AFd1uSDK aFd1uSDK = (AFd1uSDK) objArr[0];
        int i2 = hashCode + 99;
        toString = i2 % 128;
        int i3 = 2;
        if (i2 % 2 != 0) {
            aFd1uSDK.component1().execute(new i(aFd1uSDK, i3));
            int i4 = 51 / 0;
        } else {
            aFd1uSDK.component1().execute(new i(aFd1uSDK, i3));
        }
        int i5 = hashCode + 91;
        toString = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @NotNull
    public final AFc1aSDK AFAdRevenueData() {
        hashCode = (toString + 21) % 128;
        AFc1aSDK aFc1aSDK = (AFc1aSDK) this.component4.getValue();
        int i2 = toString + 23;
        hashCode = i2 % 128;
        if (i2 % 2 != 0) {
            return aFc1aSDK;
        }
        throw null;
    }

    private final AFf1oSDK getRevenue() {
        toString = (hashCode + 75) % 128;
        AFf1oSDK aFf1oSDK = (AFf1oSDK) this.getMediationNetwork.getValue();
        toString = (hashCode + 109) % 128;
        return aFf1oSDK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRevenue(AFd1uSDK aFd1uSDK, Throwable th, String str) {
        toString = (hashCode + 27) % 128;
        aFd1uSDK.getClass();
        th.getClass();
        str.getClass();
        AFh1dSDK aFh1dSDKComponent4 = aFd1uSDK.component4();
        if (aFh1dSDKComponent4 != null) {
            int i2 = hashCode + 95;
            toString = i2 % 128;
            if (i2 % 2 != 0) {
                if (aFd1uSDK.AFAdRevenueData(aFh1dSDKComponent4)) {
                    return;
                }
            } else if (!aFd1uSDK.AFAdRevenueData(aFh1dSDKComponent4)) {
                return;
            }
            aFd1uSDK.AFAdRevenueData().AFAdRevenueData(th, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrencyIso4217Code(AFd1uSDK aFd1uSDK) {
        int i2 = toString + 27;
        hashCode = i2 % 128;
        if (i2 % 2 != 0) {
            aFd1uSDK.getClass();
            aFd1uSDK.copydefault();
        } else {
            aFd1uSDK.getClass();
            aFd1uSDK.copydefault();
            throw null;
        }
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFd1uSDK aFd1uSDK = (AFd1uSDK) objArr[0];
        toString = (hashCode + 45) % 128;
        AFh1dSDK aFh1dSDKComponent4 = aFd1uSDK.component4();
        if (aFh1dSDKComponent4 != null) {
            if (aFd1uSDK.getRevenue(aFh1dSDKComponent4)) {
                String currencyIso4217Code = aFd1uSDK.component2().getCurrencyIso4217Code();
                if (currencyIso4217Code != null) {
                    String string = new JSONObject((Map) getMonetizationNetwork(new Object[]{aFd1uSDK.getCurrencyIso4217Code(aFh1dSDKComponent4), aFd1uSDK.AFAdRevenueData().getCurrencyIso4217Code()}, 1947201630, -1947201630, (int) System.currentTimeMillis())).toString();
                    string.getClass();
                    aFd1uSDK.getMediationNetwork(string, currencyIso4217Code);
                }
                return null;
            }
            AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "skipping", false, 4, null);
            return null;
        }
        int i2 = hashCode + 37;
        toString = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public final void getCurrencyIso4217Code() {
        int i2 = hashCode + 43;
        toString = i2 % 128;
        if (i2 % 2 == 0) {
            component1().execute(new i(this, 1));
        } else {
            component1().execute(new i(this, 1));
            throw null;
        }
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        AFd1uSDK aFd1uSDK = (AFd1uSDK) objArr[0];
        int i2 = hashCode + 57;
        toString = i2 % 128;
        int i3 = i2 % 2;
        AFc1qSDK aFc1qSDK = (AFc1qSDK) aFd1uSDK.getCurrencyIso4217Code.getValue();
        if (i3 != 0) {
            throw null;
        }
        int i4 = hashCode + 19;
        toString = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 57 / 0;
        }
        return aFc1qSDK;
    }

    private static Map<String, Object> getCurrencyIso4217Code(Map<String, ? extends Object> map, List<AFc1cSDK> list) {
        return (Map) getMonetizationNetwork(new Object[]{map, list}, 1947201630, -1947201630, (int) System.currentTimeMillis());
    }

    public static final /* synthetic */ AFc1dSDK getRevenue(AFd1uSDK aFd1uSDK) {
        int i2 = (toString + 33) % 128;
        hashCode = i2;
        AFc1dSDK aFc1dSDK = aFd1uSDK.AFAdRevenueData;
        toString = (i2 + 103) % 128;
        return aFc1dSDK;
    }
}
