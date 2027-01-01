package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/ChargeListInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "", "popConfig", "Lcom/newleaf/app/android/victor/hall/bean/FestivalPopInfo;", "susConfig", "<init>", "(Ljava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/FestivalPopInfo;Lcom/newleaf/app/android/victor/hall/bean/FestivalPopInfo;)V", "getId", "()Ljava/lang/String;", "getPopConfig", "()Lcom/newleaf/app/android/victor/hall/bean/FestivalPopInfo;", "getSusConfig", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChargeListInfo extends BaseBean {

    @NotNull
    private final String id;

    @SerializedName("pop_config")
    @Nullable
    private final FestivalPopInfo popConfig;

    @SerializedName("sus_config")
    @Nullable
    private final FestivalPopInfo susConfig;

    public ChargeListInfo(@NotNull String str, @Nullable FestivalPopInfo festivalPopInfo, @Nullable FestivalPopInfo festivalPopInfo2) {
        str.getClass();
        this.id = str;
        this.popConfig = festivalPopInfo;
        this.susConfig = festivalPopInfo2;
    }

    public static /* synthetic */ ChargeListInfo copy$default(ChargeListInfo chargeListInfo, String str, FestivalPopInfo festivalPopInfo, FestivalPopInfo festivalPopInfo2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = chargeListInfo.id;
        }
        if ((i2 & 2) != 0) {
            festivalPopInfo = chargeListInfo.popConfig;
        }
        if ((i2 & 4) != 0) {
            festivalPopInfo2 = chargeListInfo.susConfig;
        }
        return chargeListInfo.copy(str, festivalPopInfo, festivalPopInfo2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FestivalPopInfo getPopConfig() {
        return this.popConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FestivalPopInfo getSusConfig() {
        return this.susConfig;
    }

    @NotNull
    public final ChargeListInfo copy(@NotNull String id, @Nullable FestivalPopInfo popConfig, @Nullable FestivalPopInfo susConfig) {
        id.getClass();
        return new ChargeListInfo(id, popConfig, susConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChargeListInfo)) {
            return false;
        }
        ChargeListInfo chargeListInfo = (ChargeListInfo) other;
        return Intrinsics.b(this.id, chargeListInfo.id) && Intrinsics.b(this.popConfig, chargeListInfo.popConfig) && Intrinsics.b(this.susConfig, chargeListInfo.susConfig);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final FestivalPopInfo getPopConfig() {
        return this.popConfig;
    }

    @Nullable
    public final FestivalPopInfo getSusConfig() {
        return this.susConfig;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        FestivalPopInfo festivalPopInfo = this.popConfig;
        int iHashCode2 = (iHashCode + (festivalPopInfo == null ? 0 : festivalPopInfo.hashCode())) * 31;
        FestivalPopInfo festivalPopInfo2 = this.susConfig;
        return iHashCode2 + (festivalPopInfo2 != null ? festivalPopInfo2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ChargeListInfo(id=" + this.id + ", popConfig=" + this.popConfig + ", susConfig=" + this.susConfig + ")";
    }
}
