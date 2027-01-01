package com.cms.ad.sdk.report;

import defpackage.do3;
import defpackage.ij6;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006$"}, d2 = {"Lcom/cms/ad/sdk/report/GamReportFields;", "", "adValue", "", "adValueCurrency", "", "adValuePrecision", "bidType", "adNetworkId", "adNetworkName", "adSourceName", "<init>", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdValue", "()D", "getAdValueCurrency", "()Ljava/lang/String;", "getAdValuePrecision", "getBidType", "getAdNetworkId", "getAdNetworkName", "getAdSourceName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GamReportFields {

    @NotNull
    private final String adNetworkId;

    @NotNull
    private final String adNetworkName;

    @NotNull
    private final String adSourceName;
    private final double adValue;

    @NotNull
    private final String adValueCurrency;

    @NotNull
    private final String adValuePrecision;

    @NotNull
    private final String bidType;

    public GamReportFields(double d, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        do3.r(str, str2, str3, str4, str5);
        str6.getClass();
        this.adValue = d;
        this.adValueCurrency = str;
        this.adValuePrecision = str2;
        this.bidType = str3;
        this.adNetworkId = str4;
        this.adNetworkName = str5;
        this.adSourceName = str6;
    }

    public static /* synthetic */ GamReportFields copy$default(GamReportFields gamReportFields, double d, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d = gamReportFields.adValue;
        }
        double d2 = d;
        if ((i2 & 2) != 0) {
            str = gamReportFields.adValueCurrency;
        }
        String str7 = str;
        if ((i2 & 4) != 0) {
            str2 = gamReportFields.adValuePrecision;
        }
        String str8 = str2;
        if ((i2 & 8) != 0) {
            str3 = gamReportFields.bidType;
        }
        String str9 = str3;
        if ((i2 & 16) != 0) {
            str4 = gamReportFields.adNetworkId;
        }
        return gamReportFields.copy(d2, str7, str8, str9, str4, (i2 & 32) != 0 ? gamReportFields.adNetworkName : str5, (i2 & 64) != 0 ? gamReportFields.adSourceName : str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getAdValue() {
        return this.adValue;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdValueCurrency() {
        return this.adValueCurrency;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAdValuePrecision() {
        return this.adValuePrecision;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBidType() {
        return this.bidType;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAdNetworkId() {
        return this.adNetworkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAdNetworkName() {
        return this.adNetworkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAdSourceName() {
        return this.adSourceName;
    }

    @NotNull
    public final GamReportFields copy(double adValue, @NotNull String adValueCurrency, @NotNull String adValuePrecision, @NotNull String bidType, @NotNull String adNetworkId, @NotNull String adNetworkName, @NotNull String adSourceName) {
        do3.r(adValueCurrency, adValuePrecision, bidType, adNetworkId, adNetworkName);
        adSourceName.getClass();
        return new GamReportFields(adValue, adValueCurrency, adValuePrecision, bidType, adNetworkId, adNetworkName, adSourceName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GamReportFields)) {
            return false;
        }
        GamReportFields gamReportFields = (GamReportFields) other;
        return Double.compare(this.adValue, gamReportFields.adValue) == 0 && Intrinsics.b(this.adValueCurrency, gamReportFields.adValueCurrency) && Intrinsics.b(this.adValuePrecision, gamReportFields.adValuePrecision) && Intrinsics.b(this.bidType, gamReportFields.bidType) && Intrinsics.b(this.adNetworkId, gamReportFields.adNetworkId) && Intrinsics.b(this.adNetworkName, gamReportFields.adNetworkName) && Intrinsics.b(this.adSourceName, gamReportFields.adSourceName);
    }

    @NotNull
    public final String getAdNetworkId() {
        return this.adNetworkId;
    }

    @NotNull
    public final String getAdNetworkName() {
        return this.adNetworkName;
    }

    @NotNull
    public final String getAdSourceName() {
        return this.adSourceName;
    }

    public final double getAdValue() {
        return this.adValue;
    }

    @NotNull
    public final String getAdValueCurrency() {
        return this.adValueCurrency;
    }

    @NotNull
    public final String getAdValuePrecision() {
        return this.adValuePrecision;
    }

    @NotNull
    public final String getBidType() {
        return this.bidType;
    }

    public int hashCode() {
        return this.adSourceName.hashCode() + y02.d(y02.d(y02.d(y02.d(y02.d(Double.hashCode(this.adValue) * 31, 31, this.adValueCurrency), 31, this.adValuePrecision), 31, this.bidType), 31, this.adNetworkId), 31, this.adNetworkName);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("GamReportFields(adValue=");
        sb.append(this.adValue);
        sb.append(", adValueCurrency=");
        sb.append(this.adValueCurrency);
        sb.append(", adValuePrecision=");
        sb.append(this.adValuePrecision);
        sb.append(", bidType=");
        sb.append(this.bidType);
        sb.append(", adNetworkId=");
        sb.append(this.adNetworkId);
        sb.append(", adNetworkName=");
        sb.append(this.adNetworkName);
        sb.append(", adSourceName=");
        return ij6.i(')', this.adSourceName, sb);
    }
}
