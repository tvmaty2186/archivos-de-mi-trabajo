package com.appsflyer.internal;

import android.content.Intent;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.appsflyer.migration.internal.MigrationDataProvider;
import defpackage.t76;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFh1pSDK implements AFh1uSDK {

    @Nullable
    private Long AFAdRevenueData;
    private boolean areAllFieldsValid;
    private boolean component4;

    @Nullable
    private Long getCurrencyIso4217Code;

    @NotNull
    private final AFc1pSDK getMediationNetwork;

    @NotNull
    private final AFj1sSDK getMonetizationNetwork;

    @Nullable
    private JSONObject getRevenue;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public /* synthetic */ class AFa1tSDK {
        public static final /* synthetic */ int[] getCurrencyIso4217Code;

        static {
            int[] iArr = new int[AFe1mSDK.values().length];
            try {
                iArr[AFe1mSDK.LAUNCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AFe1mSDK.ATTR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            getCurrencyIso4217Code = iArr;
        }
    }

    public AFh1pSDK(@NotNull AFc1pSDK aFc1pSDK, @NotNull AFj1sSDK aFj1sSDK) {
        aFc1pSDK.getClass();
        aFj1sSDK.getClass();
        this.getMediationNetwork = aFc1pSDK;
        this.getMonetizationNetwork = aFj1sSDK;
    }

    private final void AFAdRevenueData(Map<String, Object> map, AFe1mSDK aFe1mSDK) {
        Long l;
        int i2 = AFa1tSDK.getCurrencyIso4217Code[aFe1mSDK.ordinal()];
        if (i2 != 1) {
            l = i2 != 2 ? null : this.AFAdRevenueData;
        } else {
            l = this.getCurrencyIso4217Code;
        }
        if (l != null) {
            long jLongValue = l.longValue();
            Map<String, Object> currencyIso4217Code = com.appsflyer.internal.AFa1tSDK.getCurrencyIso4217Code(map);
            currencyIso4217Code.getClass();
            currencyIso4217Code.put("migration", t76.c(new Pair("delay", Long.valueOf(jLongValue))));
        }
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final void getCurrencyIso4217Code(@NotNull AFh1rSDK aFh1rSDK) {
        aFh1rSDK.getClass();
        JSONObject attributionData = MigrationDataProvider.getAttributionData();
        if (attributionData != null) {
            AFAdRevenueData("attr", aFh1rSDK, attributionData);
            this.areAllFieldsValid = true;
        }
        MigrationDataProvider.clear();
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final void getMediationNetwork(@NotNull AFh1rSDK aFh1rSDK) {
        aFh1rSDK.getClass();
        JSONObject jSONObject = this.getRevenue;
        if (jSONObject != null) {
            jSONObject.getClass();
            AFAdRevenueData("attr", aFh1rSDK, jSONObject);
        } else {
            JSONObject jSONObjectAFAdRevenueData = AFAdRevenueData();
            if (jSONObjectAFAdRevenueData != null) {
                AFAdRevenueData("attr", aFh1rSDK, jSONObjectAFAdRevenueData);
            }
        }
        MigrationDataProvider.clear();
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final boolean getMonetizationNetwork() {
        return this.areAllFieldsValid;
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final void getRevenue(@NotNull AFf1uSDK aFf1uSDK, @NotNull Function0<Unit> function0) {
        JSONObject jSONObjectAFAdRevenueData;
        aFf1uSDK.getClass();
        function0.getClass();
        if (this.getMediationNetwork.getMediationNetwork.AFAdRevenueData("appsFlyerCount", 0) == 1 && aFf1uSDK.getCurrencyIso4217Code == AFe1mSDK.CONVERSION && this.getMonetizationNetwork.getMediationNetwork() && !getMonetizationNetwork() && (jSONObjectAFAdRevenueData = AFAdRevenueData()) != null) {
            this.getRevenue = jSONObjectAFAdRevenueData;
            function0.invoke();
        }
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final void t_(@NotNull Intent intent, @NotNull AFa1oSDK aFa1oSDK) throws Throwable {
        intent.getClass();
        aFa1oSDK.getClass();
        if (MigrationDataProvider.waitForDeepLinkingData(0L) != null) {
            this.component4 = true;
            return;
        }
        Uri data = intent.getData();
        if (data == null) {
            return;
        }
        try {
            Object[] objArr = {data, aFa1oSDK};
            Map map = AFa1kSDK.e;
            Object declaredConstructor = map.get(-1523018365);
            if (declaredConstructor == null) {
                declaredConstructor = ((Class) AFa1kSDK.getMediationNetwork((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) TextUtils.indexOf("", ""), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 37)).getDeclaredConstructor(Uri.class, AFa1oSDK.class);
                map.put(-1523018365, declaredConstructor);
            }
            Object objNewInstance = ((Constructor) declaredConstructor).newInstance(objArr);
            Object method = map.get(1191605722);
            if (method == null) {
                method = ((Class) AFa1kSDK.getMediationNetwork(ViewConfiguration.getPressedStateDuration() >> 16, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ViewConfiguration.getWindowTouchSlop() >> 8) + 37)).getMethod("getRevenue", null);
                map.put(1191605722, method);
            }
            Object objInvoke = ((Method) method).invoke(objNewInstance, null);
            Object method2 = map.get(-344076554);
            if (method2 == null) {
                method2 = ((Class) AFa1kSDK.getMediationNetwork((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 37, (char) (44102 - TextUtils.indexOf("", "", 0, 0)), 50 - TextUtils.indexOf("", "", 0))).getMethod("AFAdRevenueData", null);
                map.put(-344076554, method2);
            }
            this.component4 = !((Boolean) ((Method) method2).invoke(objInvoke, null)).booleanValue();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final void getMediationNetwork() {
        this.component4 = false;
        MigrationDataProvider.clear();
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final boolean getRevenue() {
        return this.component4;
    }

    private final void AFAdRevenueData(String str, AFh1rSDK aFh1rSDK, JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put(str, jSONObject);
        HashMap map2 = new HashMap();
        map2.put("branch", map);
        HashMap map3 = new HashMap();
        map3.put("external", map2);
        aFh1rSDK.getCurrencyIso4217Code(map3);
        Map<String, Object> map4 = aFh1rSDK.getRevenue;
        map4.getClass();
        AFe1mSDK monetizationNetwork = aFh1rSDK.getMonetizationNetwork();
        monetizationNetwork.getClass();
        AFAdRevenueData(map4, monetizationNetwork);
    }

    private final JSONObject AFAdRevenueData() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObjectWaitForAttributionData = MigrationDataProvider.waitForAttributionData(3000L);
        if (jSONObjectWaitForAttributionData != null) {
            this.AFAdRevenueData = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        }
        return jSONObjectWaitForAttributionData;
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final void AFAdRevenueData(@NotNull AFh1rSDK aFh1rSDK) {
        aFh1rSDK.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObjectWaitForDeepLinkingData = MigrationDataProvider.waitForDeepLinkingData(3000L);
        if (jSONObjectWaitForDeepLinkingData != null) {
            this.getCurrencyIso4217Code = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
            AFAdRevenueData("dl", aFh1rSDK, jSONObjectWaitForDeepLinkingData);
        }
        MigrationDataProvider.clear();
    }
}
