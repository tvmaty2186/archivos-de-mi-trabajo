package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0006\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/AdStrategyReportInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "strategy_list_id", "", "fail_type", "", "is_hit_cache", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getStrategy_list_id", "()Ljava/lang/String;", "getFail_type", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/newleaf/app/android/victor/player/bean/AdStrategyReportInfo;", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdStrategyReportInfo extends BaseBean {

    @Nullable
    private final Integer fail_type;

    @Nullable
    private final Boolean is_hit_cache;

    @Nullable
    private final String strategy_list_id;

    public /* synthetic */ AdStrategyReportInfo(String str, Integer num, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : bool);
    }

    public static /* synthetic */ AdStrategyReportInfo copy$default(AdStrategyReportInfo adStrategyReportInfo, String str, Integer num, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = adStrategyReportInfo.strategy_list_id;
        }
        if ((i2 & 2) != 0) {
            num = adStrategyReportInfo.fail_type;
        }
        if ((i2 & 4) != 0) {
            bool = adStrategyReportInfo.is_hit_cache;
        }
        return adStrategyReportInfo.copy(str, num, bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStrategy_list_id() {
        return this.strategy_list_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getFail_type() {
        return this.fail_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIs_hit_cache() {
        return this.is_hit_cache;
    }

    @NotNull
    public final AdStrategyReportInfo copy(@Nullable String strategy_list_id, @Nullable Integer fail_type, @Nullable Boolean is_hit_cache) {
        return new AdStrategyReportInfo(strategy_list_id, fail_type, is_hit_cache);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdStrategyReportInfo)) {
            return false;
        }
        AdStrategyReportInfo adStrategyReportInfo = (AdStrategyReportInfo) other;
        return Intrinsics.b(this.strategy_list_id, adStrategyReportInfo.strategy_list_id) && Intrinsics.b(this.fail_type, adStrategyReportInfo.fail_type) && Intrinsics.b(this.is_hit_cache, adStrategyReportInfo.is_hit_cache);
    }

    @Nullable
    public final Integer getFail_type() {
        return this.fail_type;
    }

    @Nullable
    public final String getStrategy_list_id() {
        return this.strategy_list_id;
    }

    public int hashCode() {
        String str = this.strategy_list_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.fail_type;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.is_hit_cache;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @Nullable
    public final Boolean is_hit_cache() {
        return this.is_hit_cache;
    }

    @NotNull
    public String toString() {
        return "AdStrategyReportInfo(strategy_list_id=" + this.strategy_list_id + ", fail_type=" + this.fail_type + ", is_hit_cache=" + this.is_hit_cache + ")";
    }

    public AdStrategyReportInfo(@Nullable String str, @Nullable Integer num, @Nullable Boolean bool) {
        this.strategy_list_id = str;
        this.fail_type = num;
        this.is_hit_cache = bool;
    }

    public AdStrategyReportInfo() {
        this(null, null, null, 7, null);
    }
}
