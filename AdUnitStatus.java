package com.cms.ad.sdk.cache;

import androidx.core.app.NotificationCompat;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.jl5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0014\u001a\u00020\u0015J\n\u0010\u0016\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J-\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/cms/ad/sdk/cache/AdUnitStatus;", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", NotificationCompat.CATEGORY_STATUS, "Lcom/cms/ad/sdk/cache/AdUnitLoadStatus;", "subSlots", "", "<init>", "(Ljava/lang/String;Lcom/cms/ad/sdk/cache/AdUnitLoadStatus;Ljava/util/List;)V", "getAdUnitId", "()Ljava/lang/String;", "getStatus", "()Lcom/cms/ad/sdk/cache/AdUnitLoadStatus;", "setStatus", "(Lcom/cms/ad/sdk/cache/AdUnitLoadStatus;)V", "getSubSlots", "()Ljava/util/List;", "setSubSlots", "(Ljava/util/List;)V", "isSharedUnitId", "", "toString", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdUnitStatus {

    @NotNull
    private final String adUnitId;

    @NotNull
    private AdUnitLoadStatus status;

    @NotNull
    private List<String> subSlots;

    public AdUnitStatus(@NotNull String str, @NotNull AdUnitLoadStatus adUnitLoadStatus, @NotNull List<String> list) {
        str.getClass();
        adUnitLoadStatus.getClass();
        list.getClass();
        this.adUnitId = str;
        this.status = adUnitLoadStatus;
        this.subSlots = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdUnitStatus copy$default(AdUnitStatus adUnitStatus, String str, AdUnitLoadStatus adUnitLoadStatus, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = adUnitStatus.adUnitId;
        }
        if ((i2 & 2) != 0) {
            adUnitLoadStatus = adUnitStatus.status;
        }
        if ((i2 & 4) != 0) {
            list = adUnitStatus.subSlots;
        }
        return adUnitStatus.copy(str, adUnitLoadStatus, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AdUnitLoadStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final List<String> component3() {
        return this.subSlots;
    }

    @NotNull
    public final AdUnitStatus copy(@NotNull String adUnitId, @NotNull AdUnitLoadStatus status, @NotNull List<String> subSlots) {
        adUnitId.getClass();
        status.getClass();
        subSlots.getClass();
        return new AdUnitStatus(adUnitId, status, subSlots);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdUnitStatus)) {
            return false;
        }
        AdUnitStatus adUnitStatus = (AdUnitStatus) other;
        return Intrinsics.b(this.adUnitId, adUnitStatus.adUnitId) && Intrinsics.b(this.status, adUnitStatus.status) && Intrinsics.b(this.subSlots, adUnitStatus.subSlots);
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    public final AdUnitLoadStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final List<String> getSubSlots() {
        return this.subSlots;
    }

    public int hashCode() {
        return this.subSlots.hashCode() + ((this.status.hashCode() + (this.adUnitId.hashCode() * 31)) * 31);
    }

    public final boolean isSharedUnitId() {
        return this.subSlots.size() > 1;
    }

    public final void setStatus(@NotNull AdUnitLoadStatus adUnitLoadStatus) {
        adUnitLoadStatus.getClass();
        this.status = adUnitLoadStatus;
    }

    public final void setSubSlots(@NotNull List<String> list) {
        list.getClass();
        this.subSlots = list;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("(adUnitId='");
        sb.append(this.adUnitId);
        sb.append("', status=");
        sb.append(this.status);
        sb.append(", subSlots=");
        return jl5.k(sb, this.subSlots, ')');
    }

    public /* synthetic */ AdUnitStatus(String str, AdUnitLoadStatus adUnitLoadStatus, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? AdUnitLoadStatus.Idle.INSTANCE : adUnitLoadStatus, (i2 & 4) != 0 ? new ArrayList() : list);
    }
}
