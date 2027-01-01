package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/bean/DeeplinkRecommendJumpInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "currentLevel1TabId", "", "currentLevel2TabId", "", "<init>", "(ILjava/lang/String;)V", "getCurrentLevel1TabId", "()I", "getCurrentLevel2TabId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeeplinkRecommendJumpInfo extends BaseBean {

    @SerializedName("current_level1_tab_id")
    private final int currentLevel1TabId;

    @SerializedName("current_level2_tab_id")
    @Nullable
    private final String currentLevel2TabId;

    public /* synthetic */ DeeplinkRecommendJumpInfo(int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ DeeplinkRecommendJumpInfo copy$default(DeeplinkRecommendJumpInfo deeplinkRecommendJumpInfo, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = deeplinkRecommendJumpInfo.currentLevel1TabId;
        }
        if ((i3 & 2) != 0) {
            str = deeplinkRecommendJumpInfo.currentLevel2TabId;
        }
        return deeplinkRecommendJumpInfo.copy(i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCurrentLevel1TabId() {
        return this.currentLevel1TabId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentLevel2TabId() {
        return this.currentLevel2TabId;
    }

    @NotNull
    public final DeeplinkRecommendJumpInfo copy(int currentLevel1TabId, @Nullable String currentLevel2TabId) {
        return new DeeplinkRecommendJumpInfo(currentLevel1TabId, currentLevel2TabId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeeplinkRecommendJumpInfo)) {
            return false;
        }
        DeeplinkRecommendJumpInfo deeplinkRecommendJumpInfo = (DeeplinkRecommendJumpInfo) other;
        return this.currentLevel1TabId == deeplinkRecommendJumpInfo.currentLevel1TabId && Intrinsics.b(this.currentLevel2TabId, deeplinkRecommendJumpInfo.currentLevel2TabId);
    }

    public final int getCurrentLevel1TabId() {
        return this.currentLevel1TabId;
    }

    @Nullable
    public final String getCurrentLevel2TabId() {
        return this.currentLevel2TabId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.currentLevel1TabId) * 31;
        String str = this.currentLevel2TabId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "DeeplinkRecommendJumpInfo(currentLevel1TabId=" + this.currentLevel1TabId + ", currentLevel2TabId=" + this.currentLevel2TabId + ")";
    }

    public DeeplinkRecommendJumpInfo(int i2, @Nullable String str) {
        this.currentLevel1TabId = i2;
        this.currentLevel2TabId = str;
    }
}
