package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/RankTag;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "name", "", "rankingPeriod", "", "hasRank", "bsId", "<init>", "(Ljava/lang/String;III)V", "getName", "()Ljava/lang/String;", "getRankingPeriod", "()I", "getHasRank", "getBsId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RankTag extends BaseBean {

    @SerializedName("bs_id")
    private final int bsId;

    @SerializedName("has_rank")
    private final int hasRank;

    @Nullable
    private final String name;

    @SerializedName("ranking_period")
    private final int rankingPeriod;

    public /* synthetic */ RankTag(String str, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
    }

    public static /* synthetic */ RankTag copy$default(RankTag rankTag, String str, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = rankTag.name;
        }
        if ((i5 & 2) != 0) {
            i2 = rankTag.rankingPeriod;
        }
        if ((i5 & 4) != 0) {
            i3 = rankTag.hasRank;
        }
        if ((i5 & 8) != 0) {
            i4 = rankTag.bsId;
        }
        return rankTag.copy(str, i2, i3, i4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRankingPeriod() {
        return this.rankingPeriod;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHasRank() {
        return this.hasRank;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getBsId() {
        return this.bsId;
    }

    @NotNull
    public final RankTag copy(@Nullable String name, int rankingPeriod, int hasRank, int bsId) {
        return new RankTag(name, rankingPeriod, hasRank, bsId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RankTag)) {
            return false;
        }
        RankTag rankTag = (RankTag) other;
        return Intrinsics.b(this.name, rankTag.name) && this.rankingPeriod == rankTag.rankingPeriod && this.hasRank == rankTag.hasRank && this.bsId == rankTag.bsId;
    }

    public final int getBsId() {
        return this.bsId;
    }

    public final int getHasRank() {
        return this.hasRank;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final int getRankingPeriod() {
        return this.rankingPeriod;
    }

    public int hashCode() {
        String str = this.name;
        return Integer.hashCode(this.bsId) + ij6.d(this.hasRank, ij6.d(this.rankingPeriod, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        String str = this.name;
        return js1.h(this.hasRank, this.bsId, ", bsId=", ")", v10.l(this.rankingPeriod, "RankTag(name=", str, ", rankingPeriod=", ", hasRank="));
    }

    public RankTag(@Nullable String str, int i2, int i3, int i4) {
        this.name = str;
        this.rankingPeriod = i2;
        this.hasRank = i3;
        this.bsId = i4;
    }
}
