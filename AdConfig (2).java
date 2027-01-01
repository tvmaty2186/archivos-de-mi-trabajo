package com.cms.ad.sdk.core.ad;

import com.cms.ad.sdk.api.Const;
import com.newleaf.app.android.victor.config.ModuleConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/cms/ad/sdk/core/ad/AdConfig;", "", "subSlotId", "", "subSlotType", "Lcom/cms/ad/sdk/api/Const$AdType;", "<init>", "(Ljava/lang/String;Lcom/cms/ad/sdk/api/Const$AdType;)V", "getSubSlotId", "()Ljava/lang/String;", "setSubSlotId", "(Ljava/lang/String;)V", "getSubSlotType", "()Lcom/cms/ad/sdk/api/Const$AdType;", "setSubSlotType", "(Lcom/cms/ad/sdk/api/Const$AdType;)V", ModuleConfig.REQUEST_TYPE, "Lcom/cms/ad/sdk/api/Const$RequestType;", "getRequestType", "()Lcom/cms/ad/sdk/api/Const$RequestType;", "setRequestType", "(Lcom/cms/ad/sdk/api/Const$RequestType;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdConfig {

    @NotNull
    private Const.RequestType requestType;

    @NotNull
    private String subSlotId;

    @NotNull
    private Const.AdType subSlotType;

    public AdConfig(@NotNull String str, @NotNull Const.AdType adType) {
        str.getClass();
        adType.getClass();
        this.subSlotId = str;
        this.subSlotType = adType;
        this.requestType = Const.RequestType.SUPPLEMENT;
    }

    public static /* synthetic */ AdConfig copy$default(AdConfig adConfig, String str, Const.AdType adType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = adConfig.subSlotId;
        }
        if ((i2 & 2) != 0) {
            adType = adConfig.subSlotType;
        }
        return adConfig.copy(str, adType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubSlotId() {
        return this.subSlotId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Const.AdType getSubSlotType() {
        return this.subSlotType;
    }

    @NotNull
    public final AdConfig copy(@NotNull String subSlotId, @NotNull Const.AdType subSlotType) {
        subSlotId.getClass();
        subSlotType.getClass();
        return new AdConfig(subSlotId, subSlotType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdConfig)) {
            return false;
        }
        AdConfig adConfig = (AdConfig) other;
        return Intrinsics.b(this.subSlotId, adConfig.subSlotId) && this.subSlotType == adConfig.subSlotType;
    }

    @NotNull
    public final Const.RequestType getRequestType() {
        return this.requestType;
    }

    @NotNull
    public final String getSubSlotId() {
        return this.subSlotId;
    }

    @NotNull
    public final Const.AdType getSubSlotType() {
        return this.subSlotType;
    }

    public int hashCode() {
        return this.subSlotType.hashCode() + (this.subSlotId.hashCode() * 31);
    }

    public final void setRequestType(@NotNull Const.RequestType requestType) {
        requestType.getClass();
        this.requestType = requestType;
    }

    public final void setSubSlotId(@NotNull String str) {
        str.getClass();
        this.subSlotId = str;
    }

    public final void setSubSlotType(@NotNull Const.AdType adType) {
        adType.getClass();
        this.subSlotType = adType;
    }

    @NotNull
    public String toString() {
        return "AdConfig(subSlotId=" + this.subSlotId + ", subSlotType=" + this.subSlotType + ')';
    }
}
