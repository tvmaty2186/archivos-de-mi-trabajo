package com.cms.ad.sdk.cache;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.js1;
import defpackage.qub;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/cms/ad/sdk/cache/AdPriceSnapshot;", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "basePrice", "", "bidPrice", "strategyAd", "", "createdTime", "", "<init>", "(IDDZJ)V", "getIndex", "()I", "getBasePrice", "()D", "getBidPrice", "getStrategyAd", "()Z", "getCreatedTime", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdPriceSnapshot {
    private final double basePrice;
    private final double bidPrice;
    private final long createdTime;
    private final int index;
    private final boolean strategyAd;

    public AdPriceSnapshot(int i2, double d, double d2, boolean z, long j) {
        this.index = i2;
        this.basePrice = d;
        this.bidPrice = d2;
        this.strategyAd = z;
        this.createdTime = j;
    }

    public static /* synthetic */ AdPriceSnapshot copy$default(AdPriceSnapshot adPriceSnapshot, int i2, double d, double d2, boolean z, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = adPriceSnapshot.index;
        }
        if ((i3 & 2) != 0) {
            d = adPriceSnapshot.basePrice;
        }
        if ((i3 & 4) != 0) {
            d2 = adPriceSnapshot.bidPrice;
        }
        if ((i3 & 8) != 0) {
            z = adPriceSnapshot.strategyAd;
        }
        if ((i3 & 16) != 0) {
            j = adPriceSnapshot.createdTime;
        }
        boolean z2 = z;
        double d3 = d2;
        return adPriceSnapshot.copy(i2, d, d3, z2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getBasePrice() {
        return this.basePrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getBidPrice() {
        return this.bidPrice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getStrategyAd() {
        return this.strategyAd;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getCreatedTime() {
        return this.createdTime;
    }

    @NotNull
    public final AdPriceSnapshot copy(int index, double basePrice, double bidPrice, boolean strategyAd, long createdTime) {
        return new AdPriceSnapshot(index, basePrice, bidPrice, strategyAd, createdTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdPriceSnapshot)) {
            return false;
        }
        AdPriceSnapshot adPriceSnapshot = (AdPriceSnapshot) other;
        return this.index == adPriceSnapshot.index && Double.compare(this.basePrice, adPriceSnapshot.basePrice) == 0 && Double.compare(this.bidPrice, adPriceSnapshot.bidPrice) == 0 && this.strategyAd == adPriceSnapshot.strategyAd && this.createdTime == adPriceSnapshot.createdTime;
    }

    public final double getBasePrice() {
        return this.basePrice;
    }

    public final double getBidPrice() {
        return this.bidPrice;
    }

    public final long getCreatedTime() {
        return this.createdTime;
    }

    public final int getIndex() {
        return this.index;
    }

    public final boolean getStrategyAd() {
        return this.strategyAd;
    }

    public int hashCode() {
        return Long.hashCode(this.createdTime) + qub.a((Double.hashCode(this.bidPrice) + ((Double.hashCode(this.basePrice) + (Integer.hashCode(this.index) * 31)) * 31)) * 31, 31, this.strategyAd);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AdPriceSnapshot(index=");
        sb.append(this.index);
        sb.append(", basePrice=");
        sb.append(this.basePrice);
        sb.append(", bidPrice=");
        sb.append(this.bidPrice);
        sb.append(", strategyAd=");
        sb.append(this.strategyAd);
        sb.append(", createdTime=");
        return js1.j(sb, this.createdTime, ')');
    }
}
