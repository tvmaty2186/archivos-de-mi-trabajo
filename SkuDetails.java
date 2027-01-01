package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import defpackage.zg0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class SkuDetails {
    public final String a;
    public final JSONObject b;

    public SkuDetails(@NonNull String str) throws JSONException {
        this.a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.b = jSONObject;
        if (TextUtils.isEmpty(jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID))) {
            zg0.p("SKU cannot be empty.");
            throw null;
        }
        if (TextUtils.isEmpty(jSONObject.optString("type"))) {
            zg0.p("SkuType cannot be empty.");
            throw null;
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SkuDetails) {
            return TextUtils.equals(this.a, ((SkuDetails) obj).a);
        }
        return false;
    }

    @NonNull
    public String getDescription() {
        return this.b.optString(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION);
    }

    @NonNull
    public String getFreeTrialPeriod() {
        return this.b.optString("freeTrialPeriod");
    }

    @NonNull
    public String getIconUrl() {
        return this.b.optString("iconUrl");
    }

    @NonNull
    public String getIntroductoryPrice() {
        return this.b.optString("introductoryPrice");
    }

    public long getIntroductoryPriceAmountMicros() {
        return this.b.optLong("introductoryPriceAmountMicros");
    }

    public int getIntroductoryPriceCycles() {
        return this.b.optInt("introductoryPriceCycles");
    }

    @NonNull
    public String getIntroductoryPricePeriod() {
        return this.b.optString("introductoryPricePeriod");
    }

    @NonNull
    public String getOriginalJson() {
        return this.a;
    }

    @NonNull
    public String getOriginalPrice() {
        JSONObject jSONObject = this.b;
        return jSONObject.has("original_price") ? jSONObject.optString("original_price") : getPrice();
    }

    public long getOriginalPriceAmountMicros() {
        JSONObject jSONObject = this.b;
        return jSONObject.has("original_price_micros") ? jSONObject.optLong("original_price_micros") : getPriceAmountMicros();
    }

    @NonNull
    public String getPrice() {
        return this.b.optString("price");
    }

    public long getPriceAmountMicros() {
        return this.b.optLong("price_amount_micros");
    }

    @NonNull
    public String getPriceCurrencyCode() {
        return this.b.optString("price_currency_code");
    }

    @NonNull
    public String getSku() {
        return this.b.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
    }

    @NonNull
    public String getSubscriptionPeriod() {
        return this.b.optString("subscriptionPeriod");
    }

    @NonNull
    public String getTitle() {
        return this.b.optString("title");
    }

    @NonNull
    public String getType() {
        return this.b.optString("type");
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NonNull
    public String toString() {
        return "SkuDetails: ".concat(String.valueOf(this.a));
    }

    public int zza() {
        return this.b.optInt(CampaignEx.JSON_KEY_OFFER_TYPE);
    }

    @NonNull
    public String zzb() {
        return this.b.optString("offer_id");
    }

    @NonNull
    public String zzc() {
        JSONObject jSONObject = this.b;
        String strOptString = jSONObject.optString("offerIdToken");
        return strOptString.isEmpty() ? jSONObject.optString("offer_id_token") : strOptString;
    }

    @NonNull
    public final String zzd() {
        return this.b.optString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
    }

    @NonNull
    public String zze() {
        return this.b.optString("serializedDocid");
    }
}
