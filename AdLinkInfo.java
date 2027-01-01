package com.cms.ad.sdk.request;

import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.ad.AdConfig;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.SubSlot;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0014\u001a\u00020\tJ\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\tJ\u0006\u0010\u001a\u001a\u00020\tJ\u0006\u0010\u001b\u001a\u00020\rJ\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dJ\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010\f\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/cms/ad/sdk/request/AdLinkInfo;", "", "adConfig", "Lcom/cms/ad/sdk/core/ad/AdConfig;", "<init>", "(Lcom/cms/ad/sdk/core/ad/AdConfig;)V", "getAdConfig", "()Lcom/cms/ad/sdk/core/ad/AdConfig;", "TAG", "", "getTAG", "()Ljava/lang/String;", "isShareUnitRequest", "", "subSlotState", "Lcom/cms/ad/sdk/request/SubSlotState;", "getSubSlotState", "()Lcom/cms/ad/sdk/request/SubSlotState;", "setSubSlotState", "(Lcom/cms/ad/sdk/request/SubSlotState;)V", "getSubSlotId", "getSubSlotAdType", "Lcom/cms/ad/sdk/api/Const$AdType;", "setLinkId", "", "linkId", "getLinkId", "comparePriceOpen", "getSortAdByWeight", "", "Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", "getRequestType", "Lcom/cms/ad/sdk/api/Const$RequestType;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdLinkInfo {

    @NotNull
    private final String TAG;

    @NotNull
    private final AdConfig adConfig;
    private boolean isShareUnitRequest;

    @Nullable
    private SubSlotState subSlotState;

    public AdLinkInfo(@NotNull AdConfig adConfig) {
        adConfig.getClass();
        this.adConfig = adConfig;
        this.TAG = "AdLinkInfo";
    }

    public final boolean comparePriceOpen() {
        SubSlot subSlot;
        SubSlotState subSlotState = getSubSlotState();
        return (subSlotState == null || (subSlot = subSlotState.getSubSlot()) == null || subSlot.getComparePrice() != 1) ? false : true;
    }

    @NotNull
    public final AdConfig getAdConfig() {
        return this.adConfig;
    }

    @NotNull
    public final String getLinkId() {
        String linkId;
        SubSlotState subSlotState = getSubSlotState();
        return (subSlotState == null || (linkId = subSlotState.getLinkId()) == null) ? "" : linkId;
    }

    @NotNull
    public final Const.RequestType getRequestType() {
        return this.adConfig.getRequestType();
    }

    @Nullable
    public final List<UnitConfig> getSortAdByWeight() {
        SubSlot subSlot;
        SubSlotState subSlotState = getSubSlotState();
        if (subSlotState == null || (subSlot = subSlotState.getSubSlot()) == null) {
            return null;
        }
        return subSlot.getSortAdUnitList();
    }

    @NotNull
    public final Const.AdType getSubSlotAdType() {
        return this.adConfig.getSubSlotType();
    }

    @NotNull
    public final String getSubSlotId() {
        return this.adConfig.getSubSlotId();
    }

    @Nullable
    public final SubSlotState getSubSlotState() {
        AdServiceConfig adServiceConfig;
        if (this.subSlotState == null && (adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig()) != null) {
            SubSlot subSlot = adServiceConfig.getSubSlot(this.adConfig.getSubSlotId());
            this.subSlotState = subSlot != null ? new SubSlotState(adServiceConfig, subSlot) : null;
        }
        return this.subSlotState;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    public final void isShareUnitRequest(boolean isShareUnitRequest) {
        this.isShareUnitRequest = isShareUnitRequest;
    }

    public final void setLinkId(@NotNull String linkId) {
        linkId.getClass();
        SubSlotState subSlotState = getSubSlotState();
        if (subSlotState != null) {
            subSlotState.setLinkId(linkId);
        }
    }

    public final void setSubSlotState(@Nullable SubSlotState subSlotState) {
        this.subSlotState = subSlotState;
    }

    /* JADX INFO: renamed from: isShareUnitRequest, reason: from getter */
    public final boolean getIsShareUnitRequest() {
        return this.isShareUnitRequest;
    }
}
