package com.cms.ad.sdk.strategy.metas2s;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.config.AppConstants;
import defpackage.ij6;
import defpackage.js1;
import defpackage.qub;
import defpackage.y02;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010\"\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/cms/ad/sdk/strategy/metas2s/MetaBidResult;", "", CampaignEx.JSON_KEY_CAMPAIGN_UNITID, "", "auctionId", "hasBid", "", "price", "", "currency", "adm", "expireAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZDLjava/lang/String;Ljava/lang/String;J)V", "getUnitId", "()Ljava/lang/String;", "getAuctionId", "getHasBid", "()Z", "getPrice", "()D", "getCurrency", "getAdm", "getExpireAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MetaBidResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String adm;

    @NotNull
    private final String auctionId;

    @NotNull
    private final String currency;
    private final long expireAt;
    private final boolean hasBid;
    private final double price;

    @NotNull
    private final String unitId;

    public MetaBidResult(@NotNull String str, @NotNull String str2, boolean z, double d, @NotNull String str3, @NotNull String str4, long j) {
        ij6.w(str, str2, str3, str4);
        this.unitId = str;
        this.auctionId = str2;
        this.hasBid = z;
        this.price = d;
        this.currency = str3;
        this.adm = str4;
        this.expireAt = j;
    }

    public static /* synthetic */ MetaBidResult copy$default(MetaBidResult metaBidResult, String str, String str2, boolean z, double d, String str3, String str4, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = metaBidResult.unitId;
        }
        if ((i2 & 2) != 0) {
            str2 = metaBidResult.auctionId;
        }
        if ((i2 & 4) != 0) {
            z = metaBidResult.hasBid;
        }
        if ((i2 & 8) != 0) {
            d = metaBidResult.price;
        }
        if ((i2 & 16) != 0) {
            str3 = metaBidResult.currency;
        }
        if ((i2 & 32) != 0) {
            str4 = metaBidResult.adm;
        }
        if ((i2 & 64) != 0) {
            j = metaBidResult.expireAt;
        }
        double d2 = d;
        boolean z2 = z;
        return metaBidResult.copy(str, str2, z2, d2, str3, str4, j);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUnitId() {
        return this.unitId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAuctionId() {
        return this.auctionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasBid() {
        return this.hasBid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAdm() {
        return this.adm;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getExpireAt() {
        return this.expireAt;
    }

    @NotNull
    public final MetaBidResult copy(@NotNull String unitId, @NotNull String auctionId, boolean hasBid, double price, @NotNull String currency, @NotNull String adm, long expireAt) {
        unitId.getClass();
        auctionId.getClass();
        currency.getClass();
        adm.getClass();
        return new MetaBidResult(unitId, auctionId, hasBid, price, currency, adm, expireAt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaBidResult)) {
            return false;
        }
        MetaBidResult metaBidResult = (MetaBidResult) other;
        return Intrinsics.b(this.unitId, metaBidResult.unitId) && Intrinsics.b(this.auctionId, metaBidResult.auctionId) && this.hasBid == metaBidResult.hasBid && Double.compare(this.price, metaBidResult.price) == 0 && Intrinsics.b(this.currency, metaBidResult.currency) && Intrinsics.b(this.adm, metaBidResult.adm) && this.expireAt == metaBidResult.expireAt;
    }

    @NotNull
    public final String getAdm() {
        return this.adm;
    }

    @NotNull
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    public final long getExpireAt() {
        return this.expireAt;
    }

    public final boolean getHasBid() {
        return this.hasBid;
    }

    public final double getPrice() {
        return this.price;
    }

    @NotNull
    public final String getUnitId() {
        return this.unitId;
    }

    public int hashCode() {
        return Long.hashCode(this.expireAt) + y02.d(y02.d((Double.hashCode(this.price) + qub.a(y02.d(this.unitId.hashCode() * 31, 31, this.auctionId), 31, this.hasBid)) * 31, 31, this.currency), 31, this.adm);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("MetaBidResult(unitId=");
        sb.append(this.unitId);
        sb.append(", auctionId=");
        sb.append(this.auctionId);
        sb.append(", hasBid=");
        sb.append(this.hasBid);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", currency=");
        sb.append(this.currency);
        sb.append(", adm=");
        sb.append(this.adm);
        sb.append(", expireAt=");
        return js1.j(sb, this.expireAt, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/cms/ad/sdk/strategy/metas2s/MetaBidResult$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cms/ad/sdk/strategy/metas2s/MetaBidResult;", "o", "Lorg/json/JSONObject;", "listFromResponse", "", TtmlNode.TAG_BODY, "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MetaBidResult fromJson(@NotNull JSONObject o) {
            o.getClass();
            String strOptString = o.optString("unit_id");
            strOptString.getClass();
            String strOptString2 = o.optString("auction_id");
            strOptString2.getClass();
            boolean zOptBoolean = o.optBoolean("has_bid", false);
            double dOptDouble = o.optDouble("price", 0.0d);
            String strOptString3 = o.optString("currency", AppConstants.CURRENCY_TYPE);
            strOptString3.getClass();
            String strOptString4 = o.optString("adm");
            strOptString4.getClass();
            return new MetaBidResult(strOptString, strOptString2, zOptBoolean, dOptDouble, strOptString3, strOptString4, o.optLong("expire_at", 0L));
        }

        @NotNull
        public final List<MetaBidResult> listFromResponse(@NotNull String body) {
            body.getClass();
            JSONObject jSONObjectOptJSONObject = new JSONObject(body).optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                return EmptyList.INSTANCE;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("units");
            if (jSONArrayOptJSONArray == null) {
                return EmptyList.INSTANCE;
            }
            ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject2 != null) {
                    arrayList.add(MetaBidResult.INSTANCE.fromJson(jSONObjectOptJSONObject2));
                }
            }
            return arrayList;
        }

        private Companion() {
        }
    }
}
