package com.cms.ad.sdk.api;

import com.appsflyer.AdRevenueScheme;
import com.cms.ad.sdk.report.ReportManager;
import defpackage.ij6;
import defpackage.y02;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000 82\u00020\u0001:\u00018B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010#\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0002\b%J\u0015\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0003H\u0000¢\u0006\u0002\b(J\r\u0010)\u001a\u00020\u0003H\u0000¢\u0006\u0002\b*J\u0006\u0010+\u001a\u00020\u0003J\n\u0010,\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÂ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J=\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u000207HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u001aR\u0010\u0010!\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/cms/ad/sdk/api/ResponseInfo;", "", "adapterClassName", "", "responseId", "ecpm", "adapterResponseInfo", "Lcom/cms/ad/sdk/api/AdapterResponseInfo;", AdRevenueScheme.COUNTRY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cms/ad/sdk/api/AdapterResponseInfo;Ljava/lang/String;)V", "getAdapterClassName", "()Ljava/lang/String;", "getResponseId", "getAdapterResponseInfo", "()Lcom/cms/ad/sdk/api/AdapterResponseInfo;", "getCountry", "adValueType", "Lcom/cms/ad/sdk/api/Const$AdValueType;", "getAdValueType", "()Lcom/cms/ad/sdk/api/Const$AdValueType;", "setAdValueType", "(Lcom/cms/ad/sdk/api/Const$AdValueType;)V", "adValuePrecisionType", "getAdValuePrecisionType", "setAdValuePrecisionType", "(Ljava/lang/String;)V", "adValueCurrencyCode", "getAdValueCurrencyCode", "setAdValueCurrencyCode", "ecpmShow", "getEcpmShow", "setEcpmShow", "ecpmOverride", "adSourceNameOverride", "overrideEcpm", "", "overrideEcpm$cms_ad_sdk_release", "overrideAdSourceName", "adSourceName", "overrideAdSourceName$cms_ad_sdk_release", "getReportAdSourceName", "getReportAdSourceName$cms_ad_sdk_release", "getAdValue", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ResponseInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private String adSourceNameOverride;

    @NotNull
    private String adValueCurrencyCode;

    @NotNull
    private String adValuePrecisionType;

    @NotNull
    private Const.AdValueType adValueType;

    @NotNull
    private final String adapterClassName;

    @Nullable
    private final AdapterResponseInfo adapterResponseInfo;

    @NotNull
    private final String country;

    @NotNull
    private final String ecpm;

    @Nullable
    private String ecpmOverride;

    @NotNull
    private String ecpmShow;

    @NotNull
    private final String responseId;

    public ResponseInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable AdapterResponseInfo adapterResponseInfo, @NotNull String str4) {
        ij6.w(str, str2, str3, str4);
        this.adapterClassName = str;
        this.responseId = str2;
        this.ecpm = str3;
        this.adapterResponseInfo = adapterResponseInfo;
        this.country = str4;
        this.adValueType = Const.AdValueType.SHOW_PRE;
        this.adValuePrecisionType = "";
        this.adValueCurrencyCode = "";
        this.ecpmShow = "";
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getEcpm() {
        return this.ecpm;
    }

    public static /* synthetic */ ResponseInfo copy$default(ResponseInfo responseInfo, String str, String str2, String str3, AdapterResponseInfo adapterResponseInfo, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = responseInfo.adapterClassName;
        }
        if ((i2 & 2) != 0) {
            str2 = responseInfo.responseId;
        }
        if ((i2 & 4) != 0) {
            str3 = responseInfo.ecpm;
        }
        if ((i2 & 8) != 0) {
            adapterResponseInfo = responseInfo.adapterResponseInfo;
        }
        if ((i2 & 16) != 0) {
            str4 = responseInfo.country;
        }
        String str5 = str4;
        String str6 = str3;
        return responseInfo.copy(str, str2, str6, adapterResponseInfo, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdapterClassName() {
        return this.adapterClassName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResponseId() {
        return this.responseId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AdapterResponseInfo getAdapterResponseInfo() {
        return this.adapterResponseInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final ResponseInfo copy(@NotNull String adapterClassName, @NotNull String responseId, @NotNull String ecpm, @Nullable AdapterResponseInfo adapterResponseInfo, @NotNull String country) {
        adapterClassName.getClass();
        responseId.getClass();
        ecpm.getClass();
        country.getClass();
        return new ResponseInfo(adapterClassName, responseId, ecpm, adapterResponseInfo, country);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponseInfo)) {
            return false;
        }
        ResponseInfo responseInfo = (ResponseInfo) other;
        return Intrinsics.b(this.adapterClassName, responseInfo.adapterClassName) && Intrinsics.b(this.responseId, responseInfo.responseId) && Intrinsics.b(this.ecpm, responseInfo.ecpm) && Intrinsics.b(this.adapterResponseInfo, responseInfo.adapterResponseInfo) && Intrinsics.b(this.country, responseInfo.country);
    }

    @NotNull
    public final String getAdValue() {
        if (this.adValueType != Const.AdValueType.SHOW_PRE) {
            return this.ecpmShow;
        }
        String str = this.ecpmOverride;
        return str == null ? this.ecpm : str;
    }

    @NotNull
    public final String getAdValueCurrencyCode() {
        return this.adValueCurrencyCode;
    }

    @NotNull
    public final String getAdValuePrecisionType() {
        return this.adValuePrecisionType;
    }

    @NotNull
    public final Const.AdValueType getAdValueType() {
        return this.adValueType;
    }

    @NotNull
    public final String getAdapterClassName() {
        return this.adapterClassName;
    }

    @Nullable
    public final AdapterResponseInfo getAdapterResponseInfo() {
        return this.adapterResponseInfo;
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final String getEcpmShow() {
        return this.ecpmShow;
    }

    @NotNull
    public final String getReportAdSourceName$cms_ad_sdk_release() {
        String str = this.adSourceNameOverride;
        if (str != null) {
            return str;
        }
        AdapterResponseInfo adapterResponseInfo = this.adapterResponseInfo;
        String adSourceName = adapterResponseInfo != null ? adapterResponseInfo.getAdSourceName() : null;
        return adSourceName == null ? "" : adSourceName;
    }

    @NotNull
    public final String getResponseId() {
        return this.responseId;
    }

    public int hashCode() {
        int iD = y02.d(y02.d(this.adapterClassName.hashCode() * 31, 31, this.responseId), 31, this.ecpm);
        AdapterResponseInfo adapterResponseInfo = this.adapterResponseInfo;
        return this.country.hashCode() + ((iD + (adapterResponseInfo == null ? 0 : adapterResponseInfo.hashCode())) * 31);
    }

    public final void overrideAdSourceName$cms_ad_sdk_release(@NotNull String adSourceName) {
        adSourceName.getClass();
        this.adSourceNameOverride = adSourceName;
    }

    public final void overrideEcpm$cms_ad_sdk_release(@NotNull String ecpm) {
        ecpm.getClass();
        this.ecpmOverride = ecpm;
    }

    public final void setAdValueCurrencyCode(@NotNull String str) {
        str.getClass();
        this.adValueCurrencyCode = str;
    }

    public final void setAdValuePrecisionType(@NotNull String str) {
        str.getClass();
        this.adValuePrecisionType = str;
    }

    public final void setAdValueType(@NotNull Const.AdValueType adValueType) {
        adValueType.getClass();
        this.adValueType = adValueType;
    }

    public final void setEcpmShow(@NotNull String str) {
        str.getClass();
        this.ecpmShow = str;
    }

    @NotNull
    public String toString() {
        return "ResponseInfo(adapterClassName='" + this.adapterClassName + "', responseId='" + this.responseId + "', adapterResponseInfo=" + this.adapterResponseInfo + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/cms/ad/sdk/api/ResponseInfo$Companion;", "", "<init>", "()V", "fillPointMap", "", "responseInfoMap", "", "", "responseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void fillPointMap(@NotNull Map<String, Object> responseInfoMap, @NotNull ResponseInfo responseInfo) {
            responseInfoMap.getClass();
            responseInfo.getClass();
            responseInfoMap.put(ReportManager.KEY_AD_ECPM, responseInfo.getAdValue());
            responseInfoMap.put(ReportManager.KEY_AD_VALUE_TYPE, Integer.valueOf(responseInfo.getAdValueType().getValue()));
            responseInfoMap.put(ReportManager.KEY_AD_VALUE_PRECISION_TYPE, responseInfo.getAdValuePrecisionType());
            responseInfoMap.put(ReportManager.KEY_AD_VALUE_CURRENCY_CODE, responseInfo.getAdValueCurrencyCode());
            AdapterResponseInfo adapterResponseInfo = responseInfo.getAdapterResponseInfo();
            if (adapterResponseInfo != null) {
                String adSourceId = adapterResponseInfo.getAdSourceId();
                if (adSourceId == null) {
                    adSourceId = "";
                }
                responseInfoMap.put(ReportManager.KEY_AD_NETWORK_ID, adSourceId);
                String adSourceName = adapterResponseInfo.getAdSourceName();
                responseInfoMap.put(ReportManager.KEY_AD_NETWORK_NAME, adSourceName != null ? adSourceName : "");
            }
            String str = responseInfo.adSourceNameOverride;
            if (str != null) {
                responseInfoMap.put(ReportManager.KEY_AD_SOURCE_NAME, str);
            }
        }

        private Companion() {
        }
    }
}
