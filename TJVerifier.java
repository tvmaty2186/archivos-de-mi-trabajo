package com.tapjoy;

import java.util.UUID;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/tapjoy/TJVerifier;", "", "", "time", "", "getVerifier", "(J)Ljava/lang/String;", "", "amount", "Lorg/json/JSONObject;", "getTapjoyAwardCurrencyVerifierAndTimeStampParams", "(I)Lorg/json/JSONObject;", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJVerifier {

    @NotNull
    public static final TJVerifier INSTANCE = new TJVerifier();

    public static String a(long j, int i2, String str) {
        String androidID;
        try {
            TJApiDecoded tJApiDecoded = TJApiDecoded.INSTANCE;
            String appID = tJApiDecoded.getAppID();
            TJTracking tJTracking = TJTracking.INSTANCE;
            if (tJTracking.isAdvertisingIdPresent()) {
                androidID = tJTracking.getAdvertisingID();
            } else if ((tJTracking.isLegacyIdFallbackAllowed() || !tJTracking.isGooglePlayServiceIntegrated()) && tJTracking.isAndroidIdPresent()) {
                androidID = tJTracking.getAndroidID();
            } else {
                TapjoyLog.d("Error -- no valid device identifier");
                androidID = null;
            }
            String strSHA256 = TapjoyUtil.SHA256(appID + ":" + androidID + ":" + j + ":" + tJApiDecoded.getSecretKey() + ":" + i2 + ":" + str);
            strSHA256.getClass();
            return strSHA256;
        } catch (Exception e) {
            TapjoyLog.d("Error in computing awardCurrencyVerifier -- " + e);
            return "";
        }
    }

    @NotNull
    public final JSONObject getTapjoyAwardCurrencyVerifierAndTimeStampParams(int amount) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String string = UUID.randomUUID().toString();
        string.getClass();
        jSONObject.put(TJVerifierKt.TJC_GUID, string);
        jSONObject.put("timestamp", String.valueOf(jCurrentTimeMillis));
        jSONObject.put(TJVerifierKt.TJC_VERIFIER, a(jCurrentTimeMillis, amount, string));
        return jSONObject;
    }

    @NotNull
    public final String getVerifier(long time) {
        String androidID;
        try {
            TJApiDecoded tJApiDecoded = TJApiDecoded.INSTANCE;
            String appID = tJApiDecoded.getAppID();
            TJTracking tJTracking = TJTracking.INSTANCE;
            if (tJTracking.isAdvertisingIdPresent()) {
                androidID = tJTracking.getAdvertisingID();
            } else if ((tJTracking.isLegacyIdFallbackAllowed() || !tJTracking.isGooglePlayServiceIntegrated()) && tJTracking.isAndroidIdPresent()) {
                androidID = tJTracking.getAndroidID();
            } else {
                TapjoyLog.d("Error -- no valid device identifier");
                androidID = null;
            }
            String strSHA256 = TapjoyUtil.SHA256(appID + ":" + androidID + ":" + time + ":" + tJApiDecoded.getSecretKey());
            strSHA256.getClass();
            return strSHA256;
        } catch (Exception e) {
            TapjoyLog.d("Error in computing verifier value -- " + e.getMessage());
            return "";
        }
    }
}
