package com.newleaf.app.android.victor.webReward;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.llb;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001(BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013JR\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b#\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b&\u0010\u0013¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/WatchAdsParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "type", RequestParameters.SUBRESOURCE_LOCATION, "", "eventId", "bonus", "adPlayTime", "adType", "<init>", "(IILjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "()Ljava/lang/Integer;", "component6", "copy", "(IILjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/webReward/WatchAdsParams;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getType", "getLocation", "Ljava/lang/String;", "getEventId", "getBonus", "Ljava/lang/Integer;", "getAdPlayTime", "getAdType", "Companion", "llb", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WatchAdsParams extends BaseBean {

    @NotNull
    public static final llb Companion = new llb();
    public static final int TYPE_ADMOB_INTERSTITIAL_REWARD = 1;
    public static final int TYPE_ADMOB_REWARD = 0;

    @Nullable
    private final Integer adPlayTime;

    @Nullable
    private final Integer adType;
    private final int bonus;

    @Nullable
    private final String eventId;
    private final int location;
    private final int type;

    public WatchAdsParams(int i2, int i3, @Nullable String str, int i4, @Nullable Integer num, @Nullable Integer num2) {
        this.type = i2;
        this.location = i3;
        this.eventId = str;
        this.bonus = i4;
        this.adPlayTime = num;
        this.adType = num2;
    }

    public static /* synthetic */ WatchAdsParams copy$default(WatchAdsParams watchAdsParams, int i2, int i3, String str, int i4, Integer num, Integer num2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = watchAdsParams.type;
        }
        if ((i5 & 2) != 0) {
            i3 = watchAdsParams.location;
        }
        if ((i5 & 4) != 0) {
            str = watchAdsParams.eventId;
        }
        if ((i5 & 8) != 0) {
            i4 = watchAdsParams.bonus;
        }
        if ((i5 & 16) != 0) {
            num = watchAdsParams.adPlayTime;
        }
        if ((i5 & 32) != 0) {
            num2 = watchAdsParams.adType;
        }
        Integer num3 = num;
        Integer num4 = num2;
        return watchAdsParams.copy(i2, i3, str, i4, num3, num4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLocation() {
        return this.location;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEventId() {
        return this.eventId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getAdPlayTime() {
        return this.adPlayTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getAdType() {
        return this.adType;
    }

    @NotNull
    public final WatchAdsParams copy(int type, int location, @Nullable String eventId, int bonus, @Nullable Integer adPlayTime, @Nullable Integer adType) {
        return new WatchAdsParams(type, location, eventId, bonus, adPlayTime, adType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchAdsParams)) {
            return false;
        }
        WatchAdsParams watchAdsParams = (WatchAdsParams) other;
        return this.type == watchAdsParams.type && this.location == watchAdsParams.location && Intrinsics.b(this.eventId, watchAdsParams.eventId) && this.bonus == watchAdsParams.bonus && Intrinsics.b(this.adPlayTime, watchAdsParams.adPlayTime) && Intrinsics.b(this.adType, watchAdsParams.adType);
    }

    @Nullable
    public final Integer getAdPlayTime() {
        return this.adPlayTime;
    }

    @Nullable
    public final Integer getAdType() {
        return this.adType;
    }

    public final int getBonus() {
        return this.bonus;
    }

    @Nullable
    public final String getEventId() {
        return this.eventId;
    }

    public final int getLocation() {
        return this.location;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iD = ij6.d(this.location, Integer.hashCode(this.type) * 31, 31);
        String str = this.eventId;
        int iD2 = ij6.d(this.bonus, (iD + (str == null ? 0 : str.hashCode())) * 31, 31);
        Integer num = this.adPlayTime;
        int iHashCode = (iD2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.adType;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.type;
        int i3 = this.location;
        String str = this.eventId;
        int i4 = this.bonus;
        Integer num = this.adPlayTime;
        Integer num2 = this.adType;
        StringBuilder sbM = jl5.m(i2, i3, "WatchAdsParams(type=", ", location=", ", eventId=");
        yz0.l(i4, str, ", bonus=", ", adPlayTime=", sbM);
        sbM.append(num);
        sbM.append(", adType=");
        sbM.append(num2);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ WatchAdsParams(int i2, int i3, String str, int i4, Integer num, Integer num2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, str, i4, (i5 & 16) != 0 ? null : num, (i5 & 32) != 0 ? null : num2);
    }
}
