package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00112\u0006\u0010\u0004\u001a\u00020\u0002H\u0015¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u0012\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u0012\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0014\u0010\u0015\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0012\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b&\u0010'"}, d2 = {"Lcom/appsflyer/internal/AFf1wSDK;", "Lcom/appsflyer/internal/AFe1dSDK;", "", "Lcom/appsflyer/internal/AFi1fSDK;", "p0", "Lcom/appsflyer/internal/AFc1pSDK;", "p1", "Lcom/appsflyer/internal/AFc1dSDK;", "p2", "Lcom/appsflyer/internal/AFg1qSDK;", "p3", "Lcom/appsflyer/internal/AFc1iSDK;", "p4", "Lcom/appsflyer/internal/AFh1eSDK;", "p5", "<init>", "(Lcom/appsflyer/internal/AFi1fSDK;Lcom/appsflyer/internal/AFc1pSDK;Lcom/appsflyer/internal/AFc1dSDK;Lcom/appsflyer/internal/AFg1qSDK;Lcom/appsflyer/internal/AFc1iSDK;Lcom/appsflyer/internal/AFh1eSDK;)V", "Lcom/appsflyer/internal/AFd1nSDK;", "getCurrencyIso4217Code", "(Ljava/lang/String;)Lcom/appsflyer/internal/AFd1nSDK;", "", "getMonetizationNetwork", "()J", "Lcom/appsflyer/attribution/AppsFlyerRequestListener;", "component3", "()Lcom/appsflyer/attribution/AppsFlyerRequestListener;", "", "copydefault", "()Z", "Lcom/appsflyer/internal/AFc1iSDK;", "getRevenue", "component4", "Lcom/appsflyer/internal/AFh1eSDK;", "equals", "Lcom/appsflyer/internal/AFg1qSDK;", "toString", "Lcom/appsflyer/internal/AFc1pSDK;", "AFAdRevenueData", "copy", "Lcom/appsflyer/internal/AFi1fSDK;", "getMediationNetwork"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AFf1wSDK extends AFe1dSDK<String> {

    /* JADX INFO: renamed from: component4, reason: from kotlin metadata */
    @NotNull
    public AFh1eSDK getMonetizationNetwork;

    /* JADX INFO: renamed from: copy, reason: from kotlin metadata */
    @NotNull
    private final AFi1fSDK getMediationNetwork;

    /* JADX INFO: renamed from: copydefault, reason: from kotlin metadata */
    @NotNull
    private final AFc1iSDK getRevenue;

    /* JADX INFO: renamed from: equals, reason: from kotlin metadata */
    @NotNull
    private final AFg1qSDK getCurrencyIso4217Code;

    /* JADX INFO: renamed from: toString, reason: from kotlin metadata */
    @NotNull
    private final AFc1pSDK AFAdRevenueData;

    /* JADX WARN: Illegal instructions before constructor call */
    private AFf1wSDK(@NotNull AFi1fSDK aFi1fSDK, @NotNull AFc1pSDK aFc1pSDK, @NotNull AFc1dSDK aFc1dSDK, @NotNull AFg1qSDK aFg1qSDK, @NotNull AFc1iSDK aFc1iSDK, @NotNull AFh1eSDK aFh1eSDK) {
        aFi1fSDK.getClass();
        aFc1pSDK.getClass();
        aFc1dSDK.getClass();
        aFg1qSDK.getClass();
        aFc1iSDK.getClass();
        aFh1eSDK.getClass();
        AFe1mSDK aFe1mSDK = AFe1mSDK.PLAY_INTEGRITY_API;
        AFe1mSDK aFe1mSDK2 = AFe1mSDK.CONVERSION;
        super(aFe1mSDK, new AFe1mSDK[]{aFe1mSDK2}, aFc1dSDK, "PIA");
        this.getMediationNetwork = aFi1fSDK;
        this.AFAdRevenueData = aFc1pSDK;
        this.getCurrencyIso4217Code = aFg1qSDK;
        this.getRevenue = aFc1iSDK;
        this.getMonetizationNetwork = aFh1eSDK;
        this.getRevenue.add(aFe1mSDK2);
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    @Nullable
    public final AppsFlyerRequestListener component3() {
        return null;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean copydefault() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    @Nullable
    public final AFd1nSDK<String> getCurrencyIso4217Code(@NotNull String p0) throws JSONException {
        AFd1cSDK aFd1cSDK;
        String str;
        LinkedHashMap linkedHashMap;
        p0.getClass();
        AFh1eSDK aFh1eSDK = this.getMonetizationNetwork;
        Map<String, Object> map = aFh1eSDK.getRevenue;
        map.getClass();
        map.put(MBridgeConstans.APP_ID, this.AFAdRevenueData.getRevenue.getRevenue.getPackageName());
        map.put("sdk_version", AFc1pSDK.getCurrencyIso4217Code());
        map.put("app_version_name", this.AFAdRevenueData.n_().versionName);
        this.getCurrencyIso4217Code.getRevenue(map);
        try {
            AFi1hSDK currencyIso4217Code = this.getMediationNetwork.getCurrencyIso4217Code();
            if (currencyIso4217Code != null) {
                linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("pia_timestamp", Long.valueOf(currencyIso4217Code.getRevenue));
                linkedHashMap2.put("ttr_millis", Long.valueOf(currencyIso4217Code.AFAdRevenueData));
                String str2 = currencyIso4217Code.getMonetizationNetwork;
                if (str2 != null) {
                    linkedHashMap2.put("pia_token", str2);
                }
                String str3 = currencyIso4217Code.getCurrencyIso4217Code;
                if (str3 != null) {
                    linkedHashMap2.put("error_code", str3);
                }
                linkedHashMap.put("pia", linkedHashMap2);
            } else {
                linkedHashMap = null;
            }
            if (linkedHashMap != null) {
                aFh1eSDK.getCurrencyIso4217Code(linkedHashMap);
            }
            if (!this.getMediationNetwork.getMediationNetwork()) {
                Map<String, Object> map2 = aFh1eSDK.getRevenue;
                map2.getClass();
                AFj1dSDK.AFAdRevenueData(map2).put("pia_disabled", Boolean.TRUE);
            }
        } catch (Throwable th) {
            AFg1gSDK.e$default(AFLogger.INSTANCE, AFg1cSDK.PLAY_INTEGRITY_API, "Error while adding PIA data to payload", th, true, false, false, false, 96, null);
        }
        AFd1nSDK<String> aFd1nSDKAFAdRevenueData = ((AFe1dSDK) this).component1.AFAdRevenueData(this.getMonetizationNetwork, ((AFe1dSDK) this).component3.getCurrencyIso4217Code(), this.getRevenue);
        Map<String, Object> map3 = this.getMonetizationNetwork.getRevenue;
        map3.getClass();
        if (aFd1nSDKAFAdRevenueData != null && (aFd1cSDK = aFd1nSDKAFAdRevenueData.getCurrencyIso4217Code) != null && (str = aFd1cSDK.AFAdRevenueData) != null) {
            JSONObject jSONObject = new JSONObject(map3);
            if (jSONObject.has("pia")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("pia");
                if (jSONObject2.has("pia_token")) {
                    jSONObject2.put("pia_token", AFh1ySDK.getRevenue(jSONObject2.getString("pia_token")));
                }
            }
            AFh1ySDK.getRevenue(toString() + ": preparing data: ", jSONObject);
            AFd1pSDK aFd1pSDK = this.areAllFieldsValid;
            String string = jSONObject.toString();
            string.getClass();
            aFd1pSDK.getCurrencyIso4217Code(str, string);
        }
        return aFd1nSDKAFAdRevenueData;
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final long getMonetizationNetwork() {
        return ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
    }

    public /* synthetic */ AFf1wSDK(AFi1fSDK aFi1fSDK, AFc1pSDK aFc1pSDK, AFc1dSDK aFc1dSDK, AFg1qSDK aFg1qSDK, AFc1iSDK aFc1iSDK, AFh1eSDK aFh1eSDK, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(aFi1fSDK, aFc1pSDK, aFc1dSDK, aFg1qSDK, aFc1iSDK, (i2 & 32) != 0 ? new AFh1eSDK() : aFh1eSDK);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AFf1wSDK(@NotNull AFi1fSDK aFi1fSDK, @NotNull AFc1pSDK aFc1pSDK, @NotNull AFc1dSDK aFc1dSDK, @NotNull AFg1qSDK aFg1qSDK, @NotNull AFc1iSDK aFc1iSDK) {
        this(aFi1fSDK, aFc1pSDK, aFc1dSDK, aFg1qSDK, aFc1iSDK, null, 32, null);
        aFi1fSDK.getClass();
        aFc1pSDK.getClass();
        aFc1dSDK.getClass();
        aFg1qSDK.getClass();
        aFc1iSDK.getClass();
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final boolean getCurrencyIso4217Code() {
        return false;
    }
}
