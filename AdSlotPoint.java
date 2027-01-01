package com.cms.ad.sdk.core;

import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/cms/ad/sdk/core/AdSlotPoint;", "", "adnName", "", "ecpm", "secondEcpm", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdnName", "()Ljava/lang/String;", "getEcpm", "getSecondEcpm", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdSlotPoint {

    @Nullable
    private final String adnName;

    @Nullable
    private final String ecpm;

    @Nullable
    private final String secondEcpm;

    public /* synthetic */ AdSlotPoint(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ AdSlotPoint copy$default(AdSlotPoint adSlotPoint, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = adSlotPoint.adnName;
        }
        if ((i2 & 2) != 0) {
            str2 = adSlotPoint.ecpm;
        }
        if ((i2 & 4) != 0) {
            str3 = adSlotPoint.secondEcpm;
        }
        return adSlotPoint.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdnName() {
        return this.adnName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEcpm() {
        return this.ecpm;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSecondEcpm() {
        return this.secondEcpm;
    }

    @NotNull
    public final AdSlotPoint copy(@Nullable String adnName, @Nullable String ecpm, @Nullable String secondEcpm) {
        return new AdSlotPoint(adnName, ecpm, secondEcpm);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdSlotPoint)) {
            return false;
        }
        AdSlotPoint adSlotPoint = (AdSlotPoint) other;
        return Intrinsics.b(this.adnName, adSlotPoint.adnName) && Intrinsics.b(this.ecpm, adSlotPoint.ecpm) && Intrinsics.b(this.secondEcpm, adSlotPoint.secondEcpm);
    }

    @Nullable
    public final String getAdnName() {
        return this.adnName;
    }

    @Nullable
    public final String getEcpm() {
        return this.ecpm;
    }

    @Nullable
    public final String getSecondEcpm() {
        return this.secondEcpm;
    }

    public int hashCode() {
        String str = this.adnName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ecpm;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.secondEcpm;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AdSlotPoint(adnName=");
        sb.append(this.adnName);
        sb.append(", ecpm=");
        sb.append(this.ecpm);
        sb.append(", secondEcpm=");
        return ij6.i(')', this.secondEcpm, sb);
    }

    public AdSlotPoint(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.adnName = str;
        this.ecpm = str2;
        this.secondEcpm = str3;
    }
}
