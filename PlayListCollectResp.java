package com.newleaf.app.android.victor.hall.plantgrass;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/hall/plantgrass/PlayListCollectResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isFirstCollect", "", "list", "", "Lcom/newleaf/app/android/victor/hall/plantgrass/PlayListCollectItem;", "<init>", "(ZLjava/util/List;)V", "()Z", "getList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayListCollectResp extends BaseBean {

    @SerializedName("is_first_collect")
    private final boolean isFirstCollect;

    @Nullable
    private final List<PlayListCollectItem> list;

    public /* synthetic */ PlayListCollectResp(boolean z, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlayListCollectResp copy$default(PlayListCollectResp playListCollectResp, boolean z, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = playListCollectResp.isFirstCollect;
        }
        if ((i2 & 2) != 0) {
            list = playListCollectResp.list;
        }
        return playListCollectResp.copy(z, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsFirstCollect() {
        return this.isFirstCollect;
    }

    @Nullable
    public final List<PlayListCollectItem> component2() {
        return this.list;
    }

    @NotNull
    public final PlayListCollectResp copy(boolean isFirstCollect, @Nullable List<PlayListCollectItem> list) {
        return new PlayListCollectResp(isFirstCollect, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayListCollectResp)) {
            return false;
        }
        PlayListCollectResp playListCollectResp = (PlayListCollectResp) other;
        return this.isFirstCollect == playListCollectResp.isFirstCollect && Intrinsics.b(this.list, playListCollectResp.list);
    }

    @Nullable
    public final List<PlayListCollectItem> getList() {
        return this.list;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isFirstCollect) * 31;
        List<PlayListCollectItem> list = this.list;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final boolean isFirstCollect() {
        return this.isFirstCollect;
    }

    @NotNull
    public String toString() {
        return "PlayListCollectResp(isFirstCollect=" + this.isFirstCollect + ", list=" + this.list + ")";
    }

    public PlayListCollectResp(boolean z, @Nullable List<PlayListCollectItem> list) {
        this.isFirstCollect = z;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayListCollectResp() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }
}
