package com.cms.ad.sdk.core;

import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.UserInfo;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\n\u0010\u0016\u001a\u00020\u0005H\u0096\u0080\u0004J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J?\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/cms/ad/sdk/core/LoadSuccessInfo;", "", "userInfo", "Lcom/cms/ad/sdk/api/UserInfo;", "sdkType", "", "adType", "Lcom/cms/ad/sdk/api/Const$AdType;", CampaignEx.JSON_KEY_CAMPAIGN_UNITID, "sdkAdValue", "", "<init>", "(Lcom/cms/ad/sdk/api/UserInfo;Ljava/lang/String;Lcom/cms/ad/sdk/api/Const$AdType;Ljava/lang/String;D)V", "getUserInfo", "()Lcom/cms/ad/sdk/api/UserInfo;", "getSdkType", "()Ljava/lang/String;", "getAdType", "()Lcom/cms/ad/sdk/api/Const$AdType;", "getUnitId", "getSdkAdValue", "()D", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoadSuccessInfo {

    @NotNull
    private final Const.AdType adType;
    private final double sdkAdValue;

    @Nullable
    private final String sdkType;

    @NotNull
    private final String unitId;

    @Nullable
    private final UserInfo userInfo;

    public LoadSuccessInfo(@Nullable UserInfo userInfo, @Nullable String str, @NotNull Const.AdType adType, @NotNull String str2, double d) {
        adType.getClass();
        str2.getClass();
        this.userInfo = userInfo;
        this.sdkType = str;
        this.adType = adType;
        this.unitId = str2;
        this.sdkAdValue = d;
    }

    public static /* synthetic */ LoadSuccessInfo copy$default(LoadSuccessInfo loadSuccessInfo, UserInfo userInfo, String str, Const.AdType adType, String str2, double d, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            userInfo = loadSuccessInfo.userInfo;
        }
        if ((i2 & 2) != 0) {
            str = loadSuccessInfo.sdkType;
        }
        if ((i2 & 4) != 0) {
            adType = loadSuccessInfo.adType;
        }
        if ((i2 & 8) != 0) {
            str2 = loadSuccessInfo.unitId;
        }
        if ((i2 & 16) != 0) {
            d = loadSuccessInfo.sdkAdValue;
        }
        double d2 = d;
        return loadSuccessInfo.copy(userInfo, str, adType, str2, d2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSdkType() {
        return this.sdkType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Const.AdType getAdType() {
        return this.adType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUnitId() {
        return this.unitId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getSdkAdValue() {
        return this.sdkAdValue;
    }

    @NotNull
    public final LoadSuccessInfo copy(@Nullable UserInfo userInfo, @Nullable String sdkType, @NotNull Const.AdType adType, @NotNull String unitId, double sdkAdValue) {
        adType.getClass();
        unitId.getClass();
        return new LoadSuccessInfo(userInfo, sdkType, adType, unitId, sdkAdValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadSuccessInfo)) {
            return false;
        }
        LoadSuccessInfo loadSuccessInfo = (LoadSuccessInfo) other;
        return Intrinsics.b(this.userInfo, loadSuccessInfo.userInfo) && Intrinsics.b(this.sdkType, loadSuccessInfo.sdkType) && this.adType == loadSuccessInfo.adType && Intrinsics.b(this.unitId, loadSuccessInfo.unitId) && Double.compare(this.sdkAdValue, loadSuccessInfo.sdkAdValue) == 0;
    }

    @NotNull
    public final Const.AdType getAdType() {
        return this.adType;
    }

    public final double getSdkAdValue() {
        return this.sdkAdValue;
    }

    @Nullable
    public final String getSdkType() {
        return this.sdkType;
    }

    @NotNull
    public final String getUnitId() {
        return this.unitId;
    }

    @Nullable
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        UserInfo userInfo = this.userInfo;
        int iHashCode = (userInfo == null ? 0 : userInfo.hashCode()) * 31;
        String str = this.sdkType;
        return Double.hashCode(this.sdkAdValue) + y02.d((this.adType.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31, 31, this.unitId);
    }

    @NotNull
    public String toString() {
        return "(userInfo=" + this.userInfo + ", sdkType=" + this.sdkType + ", adType=" + this.adType + ", unitId='" + this.unitId + "', sdkAdValue='" + this.sdkAdValue + "')";
    }
}
