package com.newleaf.app.android.victor.vip;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/vip/HaveVipInterestGroupInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "ownedInterest", "Lcom/newleaf/app/android/victor/vip/InterestInfo;", "notOwnedInterest", "<init>", "(Lcom/newleaf/app/android/victor/vip/InterestInfo;Lcom/newleaf/app/android/victor/vip/InterestInfo;)V", "getOwnedInterest", "()Lcom/newleaf/app/android/victor/vip/InterestInfo;", "setOwnedInterest", "(Lcom/newleaf/app/android/victor/vip/InterestInfo;)V", "getNotOwnedInterest", "setNotOwnedInterest", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HaveVipInterestGroupInfo extends BaseBean {

    @Nullable
    private InterestInfo notOwnedInterest;

    @Nullable
    private InterestInfo ownedInterest;

    public /* synthetic */ HaveVipInterestGroupInfo(InterestInfo interestInfo, InterestInfo interestInfo2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : interestInfo, (i2 & 2) != 0 ? null : interestInfo2);
    }

    public static /* synthetic */ HaveVipInterestGroupInfo copy$default(HaveVipInterestGroupInfo haveVipInterestGroupInfo, InterestInfo interestInfo, InterestInfo interestInfo2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            interestInfo = haveVipInterestGroupInfo.ownedInterest;
        }
        if ((i2 & 2) != 0) {
            interestInfo2 = haveVipInterestGroupInfo.notOwnedInterest;
        }
        return haveVipInterestGroupInfo.copy(interestInfo, interestInfo2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InterestInfo getOwnedInterest() {
        return this.ownedInterest;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InterestInfo getNotOwnedInterest() {
        return this.notOwnedInterest;
    }

    @NotNull
    public final HaveVipInterestGroupInfo copy(@Nullable InterestInfo ownedInterest, @Nullable InterestInfo notOwnedInterest) {
        return new HaveVipInterestGroupInfo(ownedInterest, notOwnedInterest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HaveVipInterestGroupInfo)) {
            return false;
        }
        HaveVipInterestGroupInfo haveVipInterestGroupInfo = (HaveVipInterestGroupInfo) other;
        return Intrinsics.b(this.ownedInterest, haveVipInterestGroupInfo.ownedInterest) && Intrinsics.b(this.notOwnedInterest, haveVipInterestGroupInfo.notOwnedInterest);
    }

    @Nullable
    public final InterestInfo getNotOwnedInterest() {
        return this.notOwnedInterest;
    }

    @Nullable
    public final InterestInfo getOwnedInterest() {
        return this.ownedInterest;
    }

    public int hashCode() {
        InterestInfo interestInfo = this.ownedInterest;
        int iHashCode = (interestInfo == null ? 0 : interestInfo.hashCode()) * 31;
        InterestInfo interestInfo2 = this.notOwnedInterest;
        return iHashCode + (interestInfo2 != null ? interestInfo2.hashCode() : 0);
    }

    public final void setNotOwnedInterest(@Nullable InterestInfo interestInfo) {
        this.notOwnedInterest = interestInfo;
    }

    public final void setOwnedInterest(@Nullable InterestInfo interestInfo) {
        this.ownedInterest = interestInfo;
    }

    @NotNull
    public String toString() {
        return "HaveVipInterestGroupInfo(ownedInterest=" + this.ownedInterest + ", notOwnedInterest=" + this.notOwnedInterest + ")";
    }

    public HaveVipInterestGroupInfo(@Nullable InterestInfo interestInfo, @Nullable InterestInfo interestInfo2) {
        this.ownedInterest = interestInfo;
        this.notOwnedInterest = interestInfo2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HaveVipInterestGroupInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
