package io.adjoe.sdk.internal;

import io.adjoe.core.net.jf;
import io.adjoe.core.net.x4;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.custom.AppDetails;
import io.adjoe.sdk.custom.PlaytimeAdvancePlusConfig;
import io.adjoe.sdk.custom.PlaytimeCPAConfig;
import io.adjoe.sdk.custom.PlaytimeInAppPurchaseRewardConfig;
import io.adjoe.sdk.custom.PlaytimeStreakInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class h {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v31, types: [java.util.ArrayList] */
    public static ArrayList a(JSONObject jSONObject, Boolean bool) {
        String str;
        x4 x4Var;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject2 = jSONObject.getJSONObject("Apps");
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject3 = jSONObject2.getJSONObject(next);
            jSONObject3.optJSONObject("IntervalReward");
            String string = jSONObject3.getString("CampaignUUID");
            Date dateG = o.g(jSONObject3.optString("InstalledAt", ""));
            Date dateG2 = o.g(jSONObject3.optString("UnInstalledAt", ""));
            Date dateG3 = o.g(jSONObject3.optString("OfferExpiresAt", ""));
            Date dateG4 = o.g(jSONObject3.optString("ExpiresAt", ""));
            boolean z = dateG != null && (dateG2 == null || dateG.after(dateG2));
            if (bool.booleanValue()) {
                z = true;
            }
            if (z) {
                String strOptString = jSONObject3.optString("CampaignType");
                String string2 = jSONObject3.getString("AppTitle");
                String string3 = jSONObject3.getString("AppIconURL");
                String string4 = jSONObject3.getString("AppImageURL");
                String strOptString2 = jSONObject3.optString("AppDescription", null);
                String strOptString3 = jSONObject3.optString("AppVideoURL", null);
                JSONObject jSONObject4 = jSONObject2;
                String strOptString4 = jSONObject3.optString("ClickRedirectWebURL", null);
                boolean zOptBoolean = jSONObject3.optBoolean("InAppPurchaseEnabled", false);
                Date dateG5 = o.g(jSONObject3.optString("CampaignCreatedAt", null));
                double dOptDouble = jSONObject3.optDouble("Multiplier", 1.0d);
                String strOptString5 = jSONObject3.optString("AppCategory", null);
                String strOptString6 = jSONObject3.optString("PortraitImageURL", null);
                String strOptString7 = jSONObject3.optString("PortraitVideoURL", null);
                int iOptInt = jSONObject3.optInt("AdvanceRewardCoins", 0);
                int iOptInt2 = jSONObject3.optInt("Position", -1);
                float fOptDouble = (float) jSONObject3.optDouble("Score", -1.0d);
                int iOptInt3 = jSONObject3.optInt("CoinsCollected");
                int iOptInt4 = jSONObject3.optInt("TotalRewardCoins", 0);
                int iOptInt5 = jSONObject3.optInt("AdvanceDailyLimit");
                int iOptInt6 = jSONObject3.optInt("AdvanceTotalLimit");
                Iterator<String> it = itKeys;
                int iOptInt7 = jSONObject3.optInt("AdvancePlusCoins");
                String strOptString8 = jSONObject3.optString("AdvancePlusRewardedAction");
                String strOptString9 = jSONObject3.optString("AdvancePlusActionDescription");
                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("AdvancePlus");
                PlaytimeAdvancePlusConfig playtimeAdvancePlusConfig = jSONObjectOptJSONObject != null ? new PlaytimeAdvancePlusConfig(jSONObjectOptJSONObject, "SequentialActions", "BonusActions") : null;
                ?? arrayList2 = Collections.EMPTY_LIST;
                if ("offerwall".equals(strOptString) && (jSONArrayOptJSONArray = jSONObject3.optJSONArray("RewardConfig")) != null) {
                    arrayList2 = new ArrayList(jSONArrayOptJSONArray.length());
                    int i2 = 0;
                    while (i2 < jSONArrayOptJSONArray.length()) {
                        JSONObject jSONObject5 = jSONArrayOptJSONArray.getJSONObject(i2);
                        JSONArray jSONArray = jSONArrayOptJSONArray;
                        int i3 = jSONObject5.getInt("Level");
                        long j = jSONObject5.getLong("Seconds");
                        String str2 = strOptString;
                        long j2 = jSONObject5.getLong("Coins");
                        int i4 = i2;
                        arrayList2.add(new PlaytimePartnerApp.RewardLevel(i3, j, j2, jSONObject5.optLong("CoinsWithoutPromotion", j2), jSONObject5.optString("Currency"), jSONObject5.has("RewardedAt") ? o.g(jSONObject5.optString("RewardedAt", null)) : null));
                        i2 = i4 + 1;
                        jSONArrayOptJSONArray = jSONArray;
                        strOptString = str2;
                    }
                }
                String str3 = strOptString;
                boolean zOptBoolean2 = jSONObject3.optBoolean("IsCompleted", false);
                PlaytimePartnerApp.Promotion promotion = jSONObject3.has("Promotion") ? new PlaytimePartnerApp.Promotion(jSONObject3.optJSONObject("Promotion")) : null;
                ?? r21 = arrayList2;
                PlaytimePromoEvent playtimePromoEvent = new PlaytimePromoEvent(jSONObject3.optDouble("EventBoostFactor", 1.0d), o.g(jSONObject3.optString("EventBoostStartDate", null)), o.g(jSONObject3.optString("EventBoostStopDate", null)));
                JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("StreakInfo");
                PlaytimeStreakInfo playtimeStreakInfo = jSONObjectOptJSONObject2 != null ? new PlaytimeStreakInfo(jSONObjectOptJSONObject2) : null;
                String strOptString10 = jSONObject3.optString("PromotionTargetingType", null);
                int iOptInt8 = jSONObject3.optInt("TotalRewardCoinsWithoutPromotion", iOptInt4);
                String strOptString11 = jSONObject3.optString("CampaignStatus");
                JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("TimeRewardMultiplier");
                int iOptInt9 = jSONObject3.optInt("SecondsToNextLevel");
                TimedRewardMultiplierConfig.Companion.getClass();
                TimedRewardMultiplierConfig timedRewardMultiplierConfigA = jf.a(jSONObjectOptJSONObject3);
                boolean zOptBoolean3 = jSONObject3.optBoolean("PurchaseAmountRewardEnabled");
                JSONObject jSONObjectOptJSONObject4 = jSONObject3.optJSONObject("EventConfigs");
                PlaytimeInAppPurchaseRewardConfig playtimeInAppPurchaseRewardConfigFromJson = PlaytimeInAppPurchaseRewardConfig.INSTANCE.fromJson(jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject("InAppPurchaseReward") : null);
                PlaytimeCPAConfig playtimeCPAConfigFromJson = PlaytimeCPAConfig.INSTANCE.fromJson(jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject("CPA") : null, jSONObject3);
                Integer numValueOf = Integer.valueOf(iOptInt9);
                if (!zOptBoolean3 || playtimeInAppPurchaseRewardConfigFromJson == null) {
                    str = strOptString11;
                } else {
                    str = strOptString11;
                    if (playtimeInAppPurchaseRewardConfigFromJson.isEnabled) {
                        x4Var = new x4(timedRewardMultiplierConfigA, playtimeInAppPurchaseRewardConfigFromJson, numValueOf, playtimeCPAConfigFromJson);
                    }
                    ArrayList arrayList3 = arrayList;
                    PlaytimePartnerApp playtimePartnerApp = new PlaytimePartnerApp(string, next, string2, strOptString2, string3, string4, strOptString3, strOptString4, dateG, dateG2, dateG3, dateG4, -1, r21, x4Var, promotion, false, null, null, zOptBoolean, dateG5, dOptDouble, strOptString5, strOptString6, strOptString7, iOptInt, iOptInt3, iOptInt4, iOptInt8, iOptInt2, fOptDouble, str, zOptBoolean2, null);
                    playtimePartnerApp.M = str3;
                    playtimePartnerApp.O = iOptInt5;
                    playtimePartnerApp.P = iOptInt6;
                    playtimePartnerApp.Q = iOptInt7;
                    playtimePartnerApp.R = strOptString8;
                    playtimePartnerApp.S = strOptString9;
                    playtimePartnerApp.N = playtimePromoEvent;
                    playtimePartnerApp.T = playtimeAdvancePlusConfig;
                    playtimePartnerApp.W = playtimeStreakInfo;
                    playtimePartnerApp.a0 = strOptString10;
                    arrayList3.add(playtimePartnerApp);
                    arrayList = arrayList3;
                    jSONObject2 = jSONObject4;
                    itKeys = it;
                }
                x4Var = new x4(timedRewardMultiplierConfigA, null, numValueOf, playtimeCPAConfigFromJson);
                ArrayList arrayList4 = arrayList;
                PlaytimePartnerApp playtimePartnerApp2 = new PlaytimePartnerApp(string, next, string2, strOptString2, string3, string4, strOptString3, strOptString4, dateG, dateG2, dateG3, dateG4, -1, r21, x4Var, promotion, false, null, null, zOptBoolean, dateG5, dOptDouble, strOptString5, strOptString6, strOptString7, iOptInt, iOptInt3, iOptInt4, iOptInt8, iOptInt2, fOptDouble, str, zOptBoolean2, null);
                playtimePartnerApp2.M = str3;
                playtimePartnerApp2.O = iOptInt5;
                playtimePartnerApp2.P = iOptInt6;
                playtimePartnerApp2.Q = iOptInt7;
                playtimePartnerApp2.R = strOptString8;
                playtimePartnerApp2.S = strOptString9;
                playtimePartnerApp2.N = playtimePromoEvent;
                playtimePartnerApp2.T = playtimeAdvancePlusConfig;
                playtimePartnerApp2.W = playtimeStreakInfo;
                playtimePartnerApp2.a0 = strOptString10;
                arrayList4.add(playtimePartnerApp2);
                arrayList = arrayList4;
                jSONObject2 = jSONObject4;
                itKeys = it;
            }
        }
        return arrayList;
    }

    public static PlaytimePartnerApp b(JSONObject jSONObject) {
        x4 x4Var;
        String str;
        AppDetails appDetails;
        String strOptString = jSONObject.optString("CampaignType", null);
        String string = jSONObject.getString("CampaignUUID");
        String string2 = jSONObject.getString("AppID");
        String string3 = jSONObject.getString("Title");
        String string4 = jSONObject.getString("Description");
        String string5 = jSONObject.getString("IconImageURL");
        String string6 = jSONObject.getString("LandscapeImageURL");
        String string7 = jSONObject.isNull("VideoURL") ? null : jSONObject.getString("VideoURL");
        boolean z = jSONObject.getBoolean("IsAutoClickEnabled");
        String strOptString2 = jSONObject.optString("ClickURL", null);
        String strOptString3 = jSONObject.optString("CreativeSetUUID", null);
        boolean zOptBoolean = jSONObject.optBoolean("InAppPurchaseEnabled", false);
        Date dateG = o.g(jSONObject.optString("CreatedAt", null));
        double dOptDouble = jSONObject.optDouble("Multiplier", 1.0d);
        String strOptString4 = jSONObject.optString("AppCategory", null);
        String strOptString5 = jSONObject.optString("PortraitImageURL", null);
        String strOptString6 = jSONObject.optString("PortraitVideoURL", null);
        int iOptInt = jSONObject.optInt("Position", -1);
        float fOptDouble = (float) jSONObject.optDouble("Score", 0.0d);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("RewardConfig");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            int i2 = 0;
            while (i2 < jSONArrayOptJSONArray.length()) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                int i3 = jSONObject2.getInt("Level");
                long j = jSONObject2.getLong("Seconds");
                long j2 = jSONObject2.getLong("Coins");
                arrayList.add(new PlaytimePartnerApp.RewardLevel(i3, j, j2, jSONObject2.optLong("CoinsWithoutPromotion", j2), jSONObject2.optString("Currency"), null));
                i2++;
                fOptDouble = fOptDouble;
            }
        }
        float f = fOptDouble;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("EventConfigs");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("TimedRewardMultiplier") : null;
        TimedRewardMultiplierConfig.Companion.getClass();
        TimedRewardMultiplierConfig timedRewardMultiplierConfigA = jf.a(jSONObjectOptJSONObject2);
        boolean zOptBoolean2 = jSONObject.optBoolean("PurchaseAmountRewardEnabled");
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("InAppPurchaseRewardConfig");
        PlaytimeInAppPurchaseRewardConfig playtimeInAppPurchaseRewardConfigFromJson = PlaytimeInAppPurchaseRewardConfig.INSTANCE.fromJson(jSONObjectOptJSONObject3);
        PlaytimeCPAConfig playtimeCPAConfigFromJson = PlaytimeCPAConfig.INSTANCE.fromJson(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("CPA") : null, jSONObject);
        if (jSONObjectOptJSONObject == null && jSONObjectOptJSONObject3 == null) {
            x4Var = null;
        } else {
            x4Var = (zOptBoolean2 && playtimeInAppPurchaseRewardConfigFromJson != null && playtimeInAppPurchaseRewardConfigFromJson.isEnabled) ? new x4(timedRewardMultiplierConfigA, playtimeInAppPurchaseRewardConfigFromJson, 0, playtimeCPAConfigFromJson) : new x4(timedRewardMultiplierConfigA, null, 0, playtimeCPAConfigFromJson);
        }
        int iOptInt2 = jSONObject.optInt("AdvanceRewardCoins");
        int iOptInt3 = jSONObject.optInt("AdvanceDailyLimit");
        int iOptInt4 = jSONObject.optInt("AdvanceTotalLimit");
        int iOptInt5 = jSONObject.optInt("AdvancePlusCoins");
        String strOptString7 = jSONObject.optString("AdvancePlusRewardedAction");
        String strOptString8 = jSONObject.optString("AdvancePlusActionDescription");
        x4 x4Var2 = x4Var;
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("AdvancePlusConfig");
        PlaytimeAdvancePlusConfig playtimeAdvancePlusConfig = jSONObjectOptJSONObject4 != null ? new PlaytimeAdvancePlusConfig(jSONObjectOptJSONObject4, "SequentialEvents", "BonusEvents") : null;
        boolean zOptBoolean3 = jSONObject.optBoolean("IsInCoinStreakExperiment");
        int iOptInt6 = jSONObject.optInt("CoinStreakMaxCoinAmount");
        String strOptString9 = jSONObject.optString("S2SClickURL");
        String strOptString10 = jSONObject.optString("S2SViewURL");
        String strOptString11 = jSONObject.optString("ClickRedirectWebURL");
        PlaytimeAdvancePlusConfig playtimeAdvancePlusConfig2 = playtimeAdvancePlusConfig;
        String strOptString12 = jSONObject.optString("PromotionTargetingType", null);
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("PartnerApp");
        if (jSONObjectOptJSONObject5 != null) {
            appDetails = new AppDetails(jSONObjectOptJSONObject5);
            str = strOptString10;
        } else {
            str = strOptString10;
            appDetails = null;
        }
        String str2 = str;
        PlaytimePromoEvent playtimePromoEvent = new PlaytimePromoEvent(jSONObject.optDouble("EventBoostFactor", 1.0d), o.g(jSONObject.optString("EventBoostStartDate", null)), o.g(jSONObject.optString("EventBoostStopDate", null)));
        int iOptInt7 = jSONObject.optInt("EventSharingDurationDays", -1);
        Date dateG2 = o.g(jSONObject.optString("ExpiresAt", null));
        PlaytimePartnerApp.Promotion promotion = jSONObject.has("Promotion") ? new PlaytimePartnerApp.Promotion(jSONObject.optJSONObject("Promotion")) : null;
        int iOptInt8 = jSONObject.optInt("TotalCoinsPossible", 0);
        PlaytimePartnerApp playtimePartnerApp = new PlaytimePartnerApp(string, string2, string3, string4, string5, string6, string7, strOptString11, null, null, null, dateG2, iOptInt7, arrayList, x4Var2, promotion, z, strOptString2, strOptString3, zOptBoolean, dateG, dOptDouble, strOptString4, strOptString5, strOptString6, iOptInt2, -1, iOptInt8, jSONObject.optInt("TotalCoinsPossibleWithoutPromotion", iOptInt8), iOptInt, f, jSONObject.optString("CampaignStatus"), false, appDetails);
        playtimePartnerApp.L = str2;
        playtimePartnerApp.K = strOptString9;
        playtimePartnerApp.M = strOptString;
        playtimePartnerApp.N = playtimePromoEvent;
        playtimePartnerApp.O = iOptInt3;
        playtimePartnerApp.P = iOptInt4;
        playtimePartnerApp.Q = iOptInt5;
        playtimePartnerApp.R = strOptString7;
        playtimePartnerApp.S = strOptString8;
        playtimePartnerApp.T = playtimeAdvancePlusConfig2;
        playtimePartnerApp.U = zOptBoolean3;
        playtimePartnerApp.V = iOptInt6;
        playtimePartnerApp.a0 = strOptString12;
        return playtimePartnerApp;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0118  */
    /* JADX WARN: Code duplicated, block: B:36:0x0129  */
    /* JADX WARN: Code duplicated, block: B:39:0x0135  */
    /* JADX WARN: Code duplicated, block: B:40:0x0140  */
    /* JADX WARN: Code duplicated, block: B:43:0x014b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0178  */
    /* JADX WARN: Code duplicated, block: B:47:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:56:0x0205  */
    public static ArrayList a(JSONObject jSONObject) throws JSONException {
        String strOptString;
        String strOptString2;
        String str;
        JSONArray jSONArray;
        int i2;
        String str2;
        JSONObject jSONObjectOptJSONObject;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString6;
        String strOptString7;
        JSONObject jSONObjectOptJSONObject3;
        PlaytimePartnerApp.Promotion promotion;
        PlaytimePromoEvent playtimePromoEvent;
        PlaytimePartnerApp.Promotion promotion2;
        boolean zOptBoolean;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        PlaytimePartnerApp.Promotion promotion3;
        x4 x4Var;
        ArrayList arrayList;
        int i3;
        int i4;
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("Campaigns");
        ArrayList arrayList3 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            int i5 = 0;
            int i6 = 0;
            while (i6 < jSONArrayOptJSONArray2.length()) {
                JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray2.optJSONObject(i6);
                if (jSONObjectOptJSONObject6 == null) {
                    jSONArray = jSONArrayOptJSONArray2;
                    arrayList = arrayList3;
                    i4 = i5;
                    i3 = i6;
                } else {
                    JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject("App");
                    if (jSONObjectOptJSONObject7 != null) {
                        String strOptString8 = jSONObjectOptJSONObject7.optString("Category");
                        strOptString2 = jSONObjectOptJSONObject7.optString("ID");
                        strOptString = jSONObjectOptJSONObject7.optString("Name");
                        str = strOptString8;
                    } else {
                        strOptString = null;
                        strOptString2 = null;
                        str = null;
                    }
                    String strOptString9 = jSONObjectOptJSONObject6.optString("ClickURL");
                    String strOptString10 = jSONObjectOptJSONObject6.optString("ViewURL");
                    String strOptString11 = jSONObjectOptJSONObject6.optString("CreativeSetUUID");
                    String strOptString12 = jSONObjectOptJSONObject6.optString("Description");
                    String strOptString13 = jSONObjectOptJSONObject6.optString("ClickRedirectWebURL", null);
                    JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject6.optJSONObject("EventConfigs");
                    if (jSONObjectOptJSONObject8 != null) {
                        JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject8.optJSONObject(Playtime.TAG);
                        if (jSONObjectOptJSONObject9 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject9.optJSONArray("Events")) != null) {
                            int i7 = i5;
                            while (i7 < jSONArrayOptJSONArray.length()) {
                                JSONObject jSONObjectOptJSONObject10 = jSONArrayOptJSONArray.optJSONObject(i7);
                                if (jSONObjectOptJSONObject10 != null) {
                                    int iOptInt = jSONObjectOptJSONObject10.optInt("Level", i5);
                                    int iOptInt2 = jSONObjectOptJSONObject10.optInt("Duration", i5);
                                    int iOptInt3 = jSONObjectOptJSONObject10.optInt("Coins", i5);
                                    arrayList3.add(new PlaytimePartnerApp.RewardLevel(iOptInt, iOptInt2, iOptInt3, jSONObjectOptJSONObject10.optInt("CoinsWithoutPromotion", iOptInt3), null, null));
                                }
                                i7++;
                                i6 = i6;
                                strOptString = strOptString;
                                jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                                i5 = 0;
                            }
                        }
                        jSONArray = jSONArrayOptJSONArray2;
                        i2 = i6;
                        str2 = strOptString;
                        JSONObject jSONObjectOptJSONObject11 = jSONObjectOptJSONObject8.optJSONObject("AdvancePlus");
                        PlaytimeAdvancePlusConfig playtimeAdvancePlusConfig = jSONObjectOptJSONObject11 != null ? new PlaytimeAdvancePlusConfig(jSONObjectOptJSONObject11.optJSONObject("SequentialEvents"), jSONObjectOptJSONObject11.optJSONObject("BonusEvents")) : null;
                        int iOptInt4 = jSONObjectOptJSONObject6.optInt("TotalCoinsPossible", 0);
                        int iOptInt5 = jSONObjectOptJSONObject6.optInt("TotalCoinsPossibleWithoutPromotion", iOptInt4);
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject6.optJSONObject("ImageURLs");
                        if (jSONObjectOptJSONObject != null) {
                            strOptString3 = jSONObjectOptJSONObject.optString("Icon");
                            strOptString4 = jSONObjectOptJSONObject.optString("Landscape");
                            strOptString5 = jSONObjectOptJSONObject.optString("Portrait");
                        } else {
                            strOptString3 = null;
                            strOptString4 = null;
                            strOptString5 = null;
                        }
                        jSONObjectOptJSONObject2 = jSONObjectOptJSONObject6.optJSONObject("VideoURLs");
                        if (jSONObjectOptJSONObject2 != null) {
                            strOptString6 = jSONObjectOptJSONObject2.optString("Landscape");
                            strOptString7 = jSONObjectOptJSONObject2.optString("Portrait");
                        } else {
                            strOptString6 = null;
                            strOptString7 = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject6.optJSONObject("Promotion");
                        if (jSONObjectOptJSONObject3 != null) {
                            playtimePromoEvent = new PlaytimePromoEvent(jSONObjectOptJSONObject3.optInt("BoostFactor", 0), o.g(jSONObjectOptJSONObject3.optString("StartAt")), o.g(jSONObjectOptJSONObject3.optString("StopAt")));
                            promotion = new PlaytimePartnerApp.Promotion(jSONObjectOptJSONObject3);
                        } else {
                            promotion = null;
                            playtimePromoEvent = null;
                        }
                        int iOptInt6 = jSONObjectOptJSONObject6.optInt("EventSharingDurationDays", 0);
                        promotion2 = promotion;
                        PlaytimePromoEvent playtimePromoEvent2 = playtimePromoEvent;
                        double dOptDouble = jSONObjectOptJSONObject6.optDouble("Score", 0.0d);
                        String strOptString14 = jSONObjectOptJSONObject6.optString("Type", "unknown");
                        String strOptString15 = jSONObjectOptJSONObject6.optString("UUID");
                        int iOptInt7 = jSONObjectOptJSONObject6.optInt("Position", -1);
                        String strOptString16 = jSONObjectOptJSONObject6.optString("CampaignStatus");
                        Date dateG = o.g(jSONObjectOptJSONObject6.optString("ExpiresAt", null));
                        zOptBoolean = jSONObjectOptJSONObject6.optBoolean("CashbackEnabled");
                        PlaytimeInAppPurchaseRewardConfig playtimeInAppPurchaseRewardConfigFromJson = PlaytimeInAppPurchaseRewardConfig.INSTANCE.fromJson(jSONObjectOptJSONObject6.optJSONObject("CashbackSDKConfig"));
                        jSONObjectOptJSONObject4 = jSONObjectOptJSONObject6.optJSONObject("EventConfigs");
                        if (jSONObjectOptJSONObject4 != null) {
                            jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("CPA");
                        } else {
                            jSONObjectOptJSONObject5 = null;
                        }
                        PlaytimeCPAConfig playtimeCPAConfigFromJson = PlaytimeCPAConfig.INSTANCE.fromJson(jSONObjectOptJSONObject5, jSONObjectOptJSONObject6);
                        if (zOptBoolean || playtimeInAppPurchaseRewardConfigFromJson == null) {
                            promotion3 = promotion2;
                        } else {
                            promotion3 = promotion2;
                            if (playtimeInAppPurchaseRewardConfigFromJson.isEnabled) {
                                x4Var = new x4(null, playtimeInAppPurchaseRewardConfigFromJson, 0, playtimeCPAConfigFromJson);
                            }
                            int i8 = i2;
                            arrayList = arrayList3;
                            i3 = i8;
                            i4 = 0;
                            PlaytimePartnerApp playtimePartnerApp = new PlaytimePartnerApp(strOptString15, strOptString2, str2, strOptString12, strOptString3, strOptString4, strOptString6, strOptString13, null, null, null, dateG, iOptInt6, arrayList, x4Var, promotion3, false, strOptString9, strOptString11, false, null, 1.0d, str, strOptString5, strOptString7, 0, -1, iOptInt4, iOptInt5, iOptInt7, (float) dOptDouble, strOptString16, false, null);
                            playtimePartnerApp.K = strOptString9;
                            playtimePartnerApp.L = strOptString10;
                            playtimePartnerApp.N = playtimePromoEvent2;
                            playtimePartnerApp.T = playtimeAdvancePlusConfig;
                            playtimePartnerApp.M = strOptString14;
                            arrayList2 = arrayList2;
                            arrayList2.add(playtimePartnerApp);
                        }
                        x4Var = new x4(null, null, 0, playtimeCPAConfigFromJson);
                        int i9 = i2;
                        arrayList = arrayList3;
                        i3 = i9;
                        i4 = 0;
                        PlaytimePartnerApp playtimePartnerApp2 = new PlaytimePartnerApp(strOptString15, strOptString2, str2, strOptString12, strOptString3, strOptString4, strOptString6, strOptString13, null, null, null, dateG, iOptInt6, arrayList, x4Var, promotion3, false, strOptString9, strOptString11, false, null, 1.0d, str, strOptString5, strOptString7, 0, -1, iOptInt4, iOptInt5, iOptInt7, (float) dOptDouble, strOptString16, false, null);
                        playtimePartnerApp2.K = strOptString9;
                        playtimePartnerApp2.L = strOptString10;
                        playtimePartnerApp2.N = playtimePromoEvent2;
                        playtimePartnerApp2.T = playtimeAdvancePlusConfig;
                        playtimePartnerApp2.M = strOptString14;
                        arrayList2 = arrayList2;
                        arrayList2.add(playtimePartnerApp2);
                    } else {
                        jSONArray = jSONArrayOptJSONArray2;
                        i2 = i6;
                        str2 = strOptString;
                    }
                    int iOptInt8 = jSONObjectOptJSONObject6.optInt("TotalCoinsPossible", 0);
                    int iOptInt9 = jSONObjectOptJSONObject6.optInt("TotalCoinsPossibleWithoutPromotion", iOptInt8);
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject6.optJSONObject("ImageURLs");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString3 = jSONObjectOptJSONObject.optString("Icon");
                        strOptString4 = jSONObjectOptJSONObject.optString("Landscape");
                        strOptString5 = jSONObjectOptJSONObject.optString("Portrait");
                    } else {
                        strOptString3 = null;
                        strOptString4 = null;
                        strOptString5 = null;
                    }
                    jSONObjectOptJSONObject2 = jSONObjectOptJSONObject6.optJSONObject("VideoURLs");
                    if (jSONObjectOptJSONObject2 != null) {
                        strOptString6 = jSONObjectOptJSONObject2.optString("Landscape");
                        strOptString7 = jSONObjectOptJSONObject2.optString("Portrait");
                    } else {
                        strOptString6 = null;
                        strOptString7 = null;
                    }
                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject6.optJSONObject("Promotion");
                    if (jSONObjectOptJSONObject3 != null) {
                        playtimePromoEvent = new PlaytimePromoEvent(jSONObjectOptJSONObject3.optInt("BoostFactor", 0), o.g(jSONObjectOptJSONObject3.optString("StartAt")), o.g(jSONObjectOptJSONObject3.optString("StopAt")));
                        promotion = new PlaytimePartnerApp.Promotion(jSONObjectOptJSONObject3);
                    } else {
                        promotion = null;
                        playtimePromoEvent = null;
                    }
                    int iOptInt10 = jSONObjectOptJSONObject6.optInt("EventSharingDurationDays", 0);
                    promotion2 = promotion;
                    PlaytimePromoEvent playtimePromoEvent3 = playtimePromoEvent;
                    double dOptDouble2 = jSONObjectOptJSONObject6.optDouble("Score", 0.0d);
                    String strOptString17 = jSONObjectOptJSONObject6.optString("Type", "unknown");
                    String strOptString18 = jSONObjectOptJSONObject6.optString("UUID");
                    int iOptInt11 = jSONObjectOptJSONObject6.optInt("Position", -1);
                    String strOptString19 = jSONObjectOptJSONObject6.optString("CampaignStatus");
                    Date dateG2 = o.g(jSONObjectOptJSONObject6.optString("ExpiresAt", null));
                    zOptBoolean = jSONObjectOptJSONObject6.optBoolean("CashbackEnabled");
                    PlaytimeInAppPurchaseRewardConfig playtimeInAppPurchaseRewardConfigFromJson2 = PlaytimeInAppPurchaseRewardConfig.INSTANCE.fromJson(jSONObjectOptJSONObject6.optJSONObject("CashbackSDKConfig"));
                    jSONObjectOptJSONObject4 = jSONObjectOptJSONObject6.optJSONObject("EventConfigs");
                    if (jSONObjectOptJSONObject4 != null) {
                        jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("CPA");
                    } else {
                        jSONObjectOptJSONObject5 = null;
                    }
                    PlaytimeCPAConfig playtimeCPAConfigFromJson2 = PlaytimeCPAConfig.INSTANCE.fromJson(jSONObjectOptJSONObject5, jSONObjectOptJSONObject6);
                    if (zOptBoolean) {
                        promotion3 = promotion2;
                        x4Var = new x4(null, null, 0, playtimeCPAConfigFromJson2);
                    } else {
                        promotion3 = promotion2;
                        x4Var = new x4(null, null, 0, playtimeCPAConfigFromJson2);
                    }
                    int i10 = i2;
                    arrayList = arrayList3;
                    i3 = i10;
                    i4 = 0;
                    PlaytimePartnerApp playtimePartnerApp3 = new PlaytimePartnerApp(strOptString18, strOptString2, str2, strOptString12, strOptString3, strOptString4, strOptString6, strOptString13, null, null, null, dateG2, iOptInt10, arrayList, x4Var, promotion3, false, strOptString9, strOptString11, false, null, 1.0d, str, strOptString5, strOptString7, 0, -1, iOptInt8, iOptInt9, iOptInt11, (float) dOptDouble2, strOptString19, false, null);
                    playtimePartnerApp3.K = strOptString9;
                    playtimePartnerApp3.L = strOptString10;
                    playtimePartnerApp3.N = playtimePromoEvent3;
                    playtimePartnerApp3.T = playtimeAdvancePlusConfig;
                    playtimePartnerApp3.M = strOptString17;
                    arrayList2 = arrayList2;
                    arrayList2.add(playtimePartnerApp3);
                }
                i6 = i3 + 1;
                arrayList3 = arrayList;
                jSONArrayOptJSONArray2 = jSONArray;
                i5 = i4;
            }
        }
        return arrayList2;
    }
}
