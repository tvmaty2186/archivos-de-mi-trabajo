package defpackage;

import android.adservices.common.AdData;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.adservices.customaudience.CustomAudience;
import android.adservices.customaudience.CustomAudienceManager;
import android.adservices.customaudience.JoinCustomAudienceRequest;
import android.adservices.customaudience.TrustedBiddingData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.facebook.appevents.AppEvent;
import com.facebook.j0;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class qi7 {
    public static final qi7 a = new qi7();
    public static final String b = "Fledge: ".concat(qi7.class.getSimpleName());
    public static boolean c;
    public static boolean d;
    public static CustomAudienceManager e;
    public static xa4 f;
    public static String g;

    public static final void a() {
        String string;
        if (st1.a.contains(qi7.class)) {
            return;
        }
        try {
            d = true;
            Context contextA = j0.a();
            f = new xa4(contextA);
            g = "https://www." + j0.r + "/privacy_sandbox/pa/logic";
            try {
                CustomAudienceManager customAudienceManager = CustomAudienceManager.get(contextA);
                e = customAudienceManager;
                if (customAudienceManager != null) {
                    c = true;
                }
                string = null;
            } catch (Error e2) {
                string = e2.toString();
                e2.toString();
            } catch (Exception e3) {
                string = e3.toString();
                e3.toString();
            }
            if (c) {
                return;
            }
            xa4 xa4Var = f;
            if (xa4Var == null) {
                Intrinsics.h("gpsDebugLogger");
                throw null;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gps_pa_failed_reason", string);
            Unit unit = Unit.a;
            xa4Var.a(bundle, "gps_pa_failed");
        } catch (Throwable th) {
            st1.a(qi7.class, th);
        }
    }

    public final void b(String str, AppEvent appEvent) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            if (!d) {
                a();
            }
            if (c) {
                String string = null;
                try {
                    JSONObject jsonObject = appEvent.getJsonObject();
                    if (jsonObject != null) {
                        string = jsonObject.getString("_eventName");
                    }
                } catch (JSONException unused) {
                }
                c(str, string);
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void c(String str, String str2) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            String strD = d(str, str2);
            if (strD == null) {
                return;
            }
            try {
                wa4 wa4Var = new wa4(1);
                AdData.Builder builder = new AdData.Builder();
                String str3 = g;
                if (str3 == null) {
                    Intrinsics.h("baseUri");
                    throw null;
                }
                Uri uri = Uri.parse(str3.concat("/ad"));
                uri.getClass();
                AdData adDataBuild = builder.setRenderUri(uri).setMetadata("{'isRealAd': false}").build();
                adDataBuild.getClass();
                TrustedBiddingData.Builder builder2 = new TrustedBiddingData.Builder();
                String str4 = g;
                if (str4 == null) {
                    Intrinsics.h("baseUri");
                    throw null;
                }
                Uri uri2 = Uri.parse(str4.concat("?trusted_bidding"));
                uri2.getClass();
                TrustedBiddingData trustedBiddingDataBuild = builder2.setTrustedBiddingUri(uri2).setTrustedBiddingKeys(a.b("")).build();
                trustedBiddingDataBuild.getClass();
                CustomAudience.Builder buyer = new CustomAudience.Builder().setName(strD).setBuyer(AdTechIdentifier.fromString("facebook.com"));
                StringBuilder sb = new StringBuilder();
                String str5 = g;
                if (str5 == null) {
                    Intrinsics.h("baseUri");
                    throw null;
                }
                sb.append(str5);
                sb.append("?daily&app_id=");
                sb.append(str);
                Uri uri3 = Uri.parse(sb.toString());
                uri3.getClass();
                CustomAudience.Builder dailyUpdateUri = buyer.setDailyUpdateUri(uri3);
                String str6 = g;
                if (str6 == null) {
                    Intrinsics.h("baseUri");
                    throw null;
                }
                Uri uri4 = Uri.parse(str6.concat("?bidding"));
                uri4.getClass();
                CustomAudience customAudienceBuild = dailyUpdateUri.setBiddingLogicUri(uri4).setTrustedBiddingData(trustedBiddingDataBuild).setUserBiddingSignals(AdSelectionSignals.fromString(JsonUtils.EMPTY_JSON)).setAds(a.b(adDataBuild)).build();
                customAudienceBuild.getClass();
                JoinCustomAudienceRequest joinCustomAudienceRequestBuild = new JoinCustomAudienceRequest.Builder().setCustomAudience(customAudienceBuild).build();
                joinCustomAudienceRequestBuild.getClass();
                CustomAudienceManager customAudienceManager = e;
                if (customAudienceManager != null) {
                    customAudienceManager.joinCustomAudience(joinCustomAudienceRequestBuild, Executors.newSingleThreadExecutor(), wa4Var);
                }
            } catch (Error e2) {
                e2.toString();
                xa4 xa4Var = f;
                if (xa4Var == null) {
                    Intrinsics.h("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle = new Bundle();
                bundle.putString("gps_pa_failed_reason", e2.toString());
                Unit unit = Unit.a;
                xa4Var.a(bundle, "gps_pa_failed");
            } catch (Exception e3) {
                e3.toString();
                xa4 xa4Var2 = f;
                if (xa4Var2 == null) {
                    Intrinsics.h("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("gps_pa_failed_reason", e3.toString());
                Unit unit2 = Unit.a;
                xa4Var2.a(bundle2, "gps_pa_failed");
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final String d(String str, String str2) {
        if (!st1.a.contains(this) && str != null && str2 != null) {
            try {
                if (!str2.equals("_removed_") && !StringsKt.M(str2, "gps", false)) {
                    return str + '@' + str2 + '@' + (System.currentTimeMillis() / 1000) + "@1";
                }
            } catch (Throwable th) {
                st1.a(this, th);
            }
        }
        return null;
    }
}
