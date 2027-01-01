package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/RankingPageFilterTag;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "type", "", "isCurrent", "", "name", "", "rankingRule", "<init>", "(IZLjava/lang/String;I)V", "getType", "()I", "()Z", "getName", "()Ljava/lang/String;", "getRankingRule", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RankingPageFilterTag extends BaseBean {

    @SerializedName("is_current")
    private final boolean isCurrent;

    @Nullable
    private final String name;

    @SerializedName("ranking_rule")
    private final int rankingRule;
    private final int type;

    public RankingPageFilterTag(int i2, boolean z, @Nullable String str, int i3) {
        this.type = i2;
        this.isCurrent = z;
        this.name = str;
        this.rankingRule = i3;
    }

    public static /* synthetic */ RankingPageFilterTag copy$default(RankingPageFilterTag rankingPageFilterTag, int i2, boolean z, String str, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = rankingPageFilterTag.type;
        }
        if ((i4 & 2) != 0) {
            z = rankingPageFilterTag.isCurrent;
        }
        if ((i4 & 4) != 0) {
            str = rankingPageFilterTag.name;
        }
        if ((i4 & 8) != 0) {
            i3 = rankingPageFilterTag.rankingRule;
        }
        return rankingPageFilterTag.copy(i2, z, str, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCurrent() {
        return this.isCurrent;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRankingRule() {
        return this.rankingRule;
    }

    @NotNull
    public final RankingPageFilterTag copy(int type, boolean isCurrent, @Nullable String name, int rankingRule) {
        return new RankingPageFilterTag(type, isCurrent, name, rankingRule);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RankingPageFilterTag)) {
            return false;
        }
        RankingPageFilterTag rankingPageFilterTag = (RankingPageFilterTag) other;
        return this.type == rankingPageFilterTag.type && this.isCurrent == rankingPageFilterTag.isCurrent && Intrinsics.b(this.name, rankingPageFilterTag.name) && this.rankingRule == rankingPageFilterTag.rankingRule;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final int getRankingRule() {
        return this.rankingRule;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iA = qub.a(Integer.hashCode(this.type) * 31, 31, this.isCurrent);
        String str = this.name;
        return Integer.hashCode(this.rankingRule) + ((iA + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final boolean isCurrent() {
        return this.isCurrent;
    }

    @NotNull
    public String toString() {
        int i2 = this.type;
        boolean z = this.isCurrent;
        String str = this.name;
        int i3 = this.rankingRule;
        StringBuilder sb = new StringBuilder("RankingPageFilterTag(type=");
        sb.append(i2);
        sb.append(", isCurrent=");
        sb.append(z);
        sb.append(", name=");
        return qub.e(i3, str, ", rankingRule=", ")", sb);
    }
}
