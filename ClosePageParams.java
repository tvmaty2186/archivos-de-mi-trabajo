package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003JH\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006\""}, d2 = {"Lcom/newleaf/app/android/victor/webReward/ClosePageParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "needShowRewardPop", "", "gashaponFloatUrl", "", "floatWidth", "", "floatHeight", "drawId", "<init>", "(ZLjava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)V", "getNeedShowRewardPop", "()Z", "getGashaponFloatUrl", "()Ljava/lang/String;", "getFloatWidth", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getFloatHeight", "getDrawId", "component1", "component2", "component3", "component4", "component5", "copy", "(ZLjava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)Lcom/newleaf/app/android/victor/webReward/ClosePageParams;", "equals", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ClosePageParams extends BaseBean {

    @Nullable
    private final String drawId;

    @Nullable
    private final Float floatHeight;

    @Nullable
    private final Float floatWidth;

    @Nullable
    private final String gashaponFloatUrl;
    private final boolean needShowRewardPop;

    public /* synthetic */ ClosePageParams(boolean z, String str, Float f, Float f2, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : f, (i2 & 8) != 0 ? null : f2, (i2 & 16) != 0 ? null : str2);
    }

    public static /* synthetic */ ClosePageParams copy$default(ClosePageParams closePageParams, boolean z, String str, Float f, Float f2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = closePageParams.needShowRewardPop;
        }
        if ((i2 & 2) != 0) {
            str = closePageParams.gashaponFloatUrl;
        }
        if ((i2 & 4) != 0) {
            f = closePageParams.floatWidth;
        }
        if ((i2 & 8) != 0) {
            f2 = closePageParams.floatHeight;
        }
        if ((i2 & 16) != 0) {
            str2 = closePageParams.drawId;
        }
        String str3 = str2;
        Float f3 = f;
        return closePageParams.copy(z, str, f3, f2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getNeedShowRewardPop() {
        return this.needShowRewardPop;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGashaponFloatUrl() {
        return this.gashaponFloatUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getFloatWidth() {
        return this.floatWidth;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getFloatHeight() {
        return this.floatHeight;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDrawId() {
        return this.drawId;
    }

    @NotNull
    public final ClosePageParams copy(boolean needShowRewardPop, @Nullable String gashaponFloatUrl, @Nullable Float floatWidth, @Nullable Float floatHeight, @Nullable String drawId) {
        return new ClosePageParams(needShowRewardPop, gashaponFloatUrl, floatWidth, floatHeight, drawId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClosePageParams)) {
            return false;
        }
        ClosePageParams closePageParams = (ClosePageParams) other;
        return this.needShowRewardPop == closePageParams.needShowRewardPop && Intrinsics.b(this.gashaponFloatUrl, closePageParams.gashaponFloatUrl) && Intrinsics.b(this.floatWidth, closePageParams.floatWidth) && Intrinsics.b(this.floatHeight, closePageParams.floatHeight) && Intrinsics.b(this.drawId, closePageParams.drawId);
    }

    @Nullable
    public final String getDrawId() {
        return this.drawId;
    }

    @Nullable
    public final Float getFloatHeight() {
        return this.floatHeight;
    }

    @Nullable
    public final Float getFloatWidth() {
        return this.floatWidth;
    }

    @Nullable
    public final String getGashaponFloatUrl() {
        return this.gashaponFloatUrl;
    }

    public final boolean getNeedShowRewardPop() {
        return this.needShowRewardPop;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.needShowRewardPop) * 31;
        String str = this.gashaponFloatUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Float f = this.floatWidth;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.floatHeight;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str2 = this.drawId;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        boolean z = this.needShowRewardPop;
        String str = this.gashaponFloatUrl;
        Float f = this.floatWidth;
        Float f2 = this.floatHeight;
        String str2 = this.drawId;
        StringBuilder sb = new StringBuilder("ClosePageParams(needShowRewardPop=");
        sb.append(z);
        sb.append(", gashaponFloatUrl=");
        sb.append(str);
        sb.append(", floatWidth=");
        sb.append(f);
        sb.append(", floatHeight=");
        sb.append(f2);
        sb.append(", drawId=");
        return dv9.l(sb, str2, ")");
    }

    public ClosePageParams(boolean z, @Nullable String str, @Nullable Float f, @Nullable Float f2, @Nullable String str2) {
        this.needShowRewardPop = z;
        this.gashaponFloatUrl = str;
        this.floatWidth = f;
        this.floatHeight = f2;
        this.drawId = str2;
    }
}
