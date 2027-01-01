package com.cms.ad.sdk.strategy.metas2s;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;", "", "auctionId", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "bidPayload", "ecpm", "", "currency", "expiredTime", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;J)V", "getAuctionId", "()Ljava/lang/String;", "getPlacementId", "getBidPayload", "getEcpm", "()D", "getCurrency", "getExpiredTime", "()J", "hasRequiredPayload", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MetaS2sCreative {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String auctionId;

    @NotNull
    private final String bidPayload;

    @NotNull
    private final String currency;
    private final double ecpm;
    private final long expiredTime;

    @NotNull
    private final String placementId;

    public MetaS2sCreative(@NotNull String str, @NotNull String str2, @NotNull String str3, double d, @NotNull String str4, long j) {
        ij6.w(str, str2, str3, str4);
        this.auctionId = str;
        this.placementId = str2;
        this.bidPayload = str3;
        this.ecpm = d;
        this.currency = str4;
        this.expiredTime = j;
    }

    public static /* synthetic */ MetaS2sCreative copy$default(MetaS2sCreative metaS2sCreative, String str, String str2, String str3, double d, String str4, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = metaS2sCreative.auctionId;
        }
        if ((i2 & 2) != 0) {
            str2 = metaS2sCreative.placementId;
        }
        if ((i2 & 4) != 0) {
            str3 = metaS2sCreative.bidPayload;
        }
        if ((i2 & 8) != 0) {
            d = metaS2sCreative.ecpm;
        }
        if ((i2 & 16) != 0) {
            str4 = metaS2sCreative.currency;
        }
        if ((i2 & 32) != 0) {
            j = metaS2sCreative.expiredTime;
        }
        String str5 = str4;
        double d2 = d;
        String str6 = str3;
        return metaS2sCreative.copy(str, str2, str6, d2, str5, j);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlacementId() {
        return this.placementId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBidPayload() {
        return this.bidPayload;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getEcpm() {
        return this.ecpm;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getExpiredTime() {
        return this.expiredTime;
    }

    @NotNull
    public final MetaS2sCreative copy(@NotNull String auctionId, @NotNull String placementId, @NotNull String bidPayload, double ecpm, @NotNull String currency, long expiredTime) {
        auctionId.getClass();
        placementId.getClass();
        bidPayload.getClass();
        currency.getClass();
        return new MetaS2sCreative(auctionId, placementId, bidPayload, ecpm, currency, expiredTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaS2sCreative)) {
            return false;
        }
        MetaS2sCreative metaS2sCreative = (MetaS2sCreative) other;
        return Intrinsics.b(this.auctionId, metaS2sCreative.auctionId) && Intrinsics.b(this.placementId, metaS2sCreative.placementId) && Intrinsics.b(this.bidPayload, metaS2sCreative.bidPayload) && Double.compare(this.ecpm, metaS2sCreative.ecpm) == 0 && Intrinsics.b(this.currency, metaS2sCreative.currency) && this.expiredTime == metaS2sCreative.expiredTime;
    }

    @NotNull
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    public final String getBidPayload() {
        return this.bidPayload;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    public final double getEcpm() {
        return this.ecpm;
    }

    public final long getExpiredTime() {
        return this.expiredTime;
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }

    public final boolean hasRequiredPayload() {
        return this.placementId.length() > 0 && this.bidPayload.length() > 0;
    }

    public int hashCode() {
        return Long.hashCode(this.expiredTime) + y02.d((Double.hashCode(this.ecpm) + y02.d(y02.d(this.auctionId.hashCode() * 31, 31, this.placementId), 31, this.bidPayload)) * 31, 31, this.currency);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("MetaS2sCreative(auctionId=");
        sb.append(this.auctionId);
        sb.append(", placementId=");
        sb.append(this.placementId);
        sb.append(", bidPayload=");
        sb.append(this.bidPayload);
        sb.append(", ecpm=");
        sb.append(this.ecpm);
        sb.append(", currency=");
        sb.append(this.currency);
        sb.append(", expiredTime=");
        return js1.j(sb, this.expiredTime, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative$Companion;", "", "<init>", "()V", "from", "Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;", "result", "Lcom/cms/ad/sdk/strategy/metas2s/MetaBidResult;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final MetaS2sCreative from(@NotNull MetaBidResult result) {
            result.getClass();
            MetaS2sCreative metaS2sCreative = new MetaS2sCreative(result.getAuctionId(), result.getUnitId(), result.getAdm(), result.getPrice(), result.getCurrency(), result.getExpireAt());
            if (metaS2sCreative.hasRequiredPayload()) {
                return metaS2sCreative;
            }
            return null;
        }

        private Companion() {
        }
    }
}
