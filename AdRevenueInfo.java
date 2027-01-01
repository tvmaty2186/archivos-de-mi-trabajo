package com.cms.ad.sdk.report;

import com.appsflyer.AdRevenueScheme;
import com.appsflyer.AppsFlyerProperties;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.util.NumberExtensionsKt;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.ij6;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0018\u001a\u00020\u0003J\u0006\u0010\u0019\u001a\u00020\u0005J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÂ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010¨\u0006)"}, d2 = {"Lcom/cms/ad/sdk/report/AdRevenueInfo;", "", "mediationNetwork", "", "revenue", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "adType", "Lcom/cms/ad/sdk/api/Const$AdType;", AppsFlyerProperties.CURRENCY_CODE, "adnetworkId", "adnetworkName", AdRevenueScheme.COUNTRY, "<init>", "(Ljava/lang/String;DLjava/lang/String;Lcom/cms/ad/sdk/api/Const$AdType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMediationNetwork", "()Ljava/lang/String;", "getAdUnitId", "getAdType", "()Lcom/cms/ad/sdk/api/Const$AdType;", "getCurrencyCode", "getAdnetworkId", "getAdnetworkName", "getCountry", "getValue", "getValueDouble", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdRevenueInfo {

    @NotNull
    private final Const.AdType adType;

    @NotNull
    private final String adUnitId;

    @NotNull
    private final String adnetworkId;

    @NotNull
    private final String adnetworkName;

    @NotNull
    private final String country;

    @NotNull
    private final String currencyCode;

    @NotNull
    private final String mediationNetwork;
    private final double revenue;

    public AdRevenueInfo(@NotNull String str, double d, @NotNull String str2, @NotNull Const.AdType adType, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        str.getClass();
        str2.getClass();
        adType.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.mediationNetwork = str;
        this.revenue = d;
        this.adUnitId = str2;
        this.adType = adType;
        this.currencyCode = str3;
        this.adnetworkId = str4;
        this.adnetworkName = str5;
        this.country = str6;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final double getRevenue() {
        return this.revenue;
    }

    public static /* synthetic */ AdRevenueInfo copy$default(AdRevenueInfo adRevenueInfo, String str, double d, String str2, Const.AdType adType, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = adRevenueInfo.mediationNetwork;
        }
        if ((i2 & 2) != 0) {
            d = adRevenueInfo.revenue;
        }
        if ((i2 & 4) != 0) {
            str2 = adRevenueInfo.adUnitId;
        }
        if ((i2 & 8) != 0) {
            adType = adRevenueInfo.adType;
        }
        if ((i2 & 16) != 0) {
            str3 = adRevenueInfo.currencyCode;
        }
        if ((i2 & 32) != 0) {
            str4 = adRevenueInfo.adnetworkId;
        }
        if ((i2 & 64) != 0) {
            str5 = adRevenueInfo.adnetworkName;
        }
        if ((i2 & 128) != 0) {
            str6 = adRevenueInfo.country;
        }
        String str7 = str5;
        String str8 = str6;
        return adRevenueInfo.copy(str, d, str2, adType, str3, str4, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMediationNetwork() {
        return this.mediationNetwork;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Const.AdType getAdType() {
        return this.adType;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAdnetworkId() {
        return this.adnetworkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAdnetworkName() {
        return this.adnetworkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final AdRevenueInfo copy(@NotNull String mediationNetwork, double revenue, @NotNull String adUnitId, @NotNull Const.AdType adType, @NotNull String currencyCode, @NotNull String adnetworkId, @NotNull String adnetworkName, @NotNull String country) {
        mediationNetwork.getClass();
        adUnitId.getClass();
        adType.getClass();
        currencyCode.getClass();
        adnetworkId.getClass();
        adnetworkName.getClass();
        country.getClass();
        return new AdRevenueInfo(mediationNetwork, revenue, adUnitId, adType, currencyCode, adnetworkId, adnetworkName, country);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdRevenueInfo)) {
            return false;
        }
        AdRevenueInfo adRevenueInfo = (AdRevenueInfo) other;
        return Intrinsics.b(this.mediationNetwork, adRevenueInfo.mediationNetwork) && Double.compare(this.revenue, adRevenueInfo.revenue) == 0 && Intrinsics.b(this.adUnitId, adRevenueInfo.adUnitId) && this.adType == adRevenueInfo.adType && Intrinsics.b(this.currencyCode, adRevenueInfo.currencyCode) && Intrinsics.b(this.adnetworkId, adRevenueInfo.adnetworkId) && Intrinsics.b(this.adnetworkName, adRevenueInfo.adnetworkName) && Intrinsics.b(this.country, adRevenueInfo.country);
    }

    @NotNull
    public final Const.AdType getAdType() {
        return this.adType;
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    public final String getAdnetworkId() {
        return this.adnetworkId;
    }

    @NotNull
    public final String getAdnetworkName() {
        return this.adnetworkName;
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    @NotNull
    public final String getMediationNetwork() {
        return this.mediationNetwork;
    }

    @NotNull
    public final String getValue() {
        return NumberExtensionsKt.toPlainString(this.revenue);
    }

    public final double getValueDouble() {
        return this.revenue;
    }

    public int hashCode() {
        return this.country.hashCode() + y02.d(y02.d(y02.d((this.adType.hashCode() + y02.d((Double.hashCode(this.revenue) + (this.mediationNetwork.hashCode() * 31)) * 31, 31, this.adUnitId)) * 31, 31, this.currencyCode), 31, this.adnetworkId), 31, this.adnetworkName);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AdRevenueInfo(mediationNetwork=");
        sb.append(this.mediationNetwork);
        sb.append(", revenue=");
        sb.append(this.revenue);
        sb.append(", adUnitId=");
        sb.append(this.adUnitId);
        sb.append(", adType=");
        sb.append(this.adType);
        sb.append(", currencyCode=");
        sb.append(this.currencyCode);
        sb.append(", adnetworkId=");
        sb.append(this.adnetworkId);
        sb.append(", adnetworkName=");
        sb.append(this.adnetworkName);
        sb.append(", country=");
        return ij6.i(')', this.country, sb);
    }
}
