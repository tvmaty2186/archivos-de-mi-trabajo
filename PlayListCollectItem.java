package com.newleaf.app.android.victor.hall.plantgrass;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/hall/plantgrass/PlayListCollectItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "playListId", "", "collectCount", "", "isCollect", "", "<init>", "(Ljava/lang/String;JI)V", "getPlayListId", "()Ljava/lang/String;", "getCollectCount", "()J", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayListCollectItem extends BaseBean {

    @SerializedName("collect_count")
    private final long collectCount;

    @SerializedName("is_collect")
    private final int isCollect;

    @SerializedName("playlist_id")
    @Nullable
    private final String playListId;

    public /* synthetic */ PlayListCollectItem(String str, long j, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? 0L : j, (i3 & 4) != 0 ? 0 : i2);
    }

    public static /* synthetic */ PlayListCollectItem copy$default(PlayListCollectItem playListCollectItem, String str, long j, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = playListCollectItem.playListId;
        }
        if ((i3 & 2) != 0) {
            j = playListCollectItem.collectCount;
        }
        if ((i3 & 4) != 0) {
            i2 = playListCollectItem.isCollect;
        }
        return playListCollectItem.copy(str, j, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlayListId() {
        return this.playListId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCollectCount() {
        return this.collectCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIsCollect() {
        return this.isCollect;
    }

    @NotNull
    public final PlayListCollectItem copy(@Nullable String playListId, long collectCount, int isCollect) {
        return new PlayListCollectItem(playListId, collectCount, isCollect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayListCollectItem)) {
            return false;
        }
        PlayListCollectItem playListCollectItem = (PlayListCollectItem) other;
        return Intrinsics.b(this.playListId, playListCollectItem.playListId) && this.collectCount == playListCollectItem.collectCount && this.isCollect == playListCollectItem.isCollect;
    }

    public final long getCollectCount() {
        return this.collectCount;
    }

    @Nullable
    public final String getPlayListId() {
        return this.playListId;
    }

    public int hashCode() {
        String str = this.playListId;
        return Integer.hashCode(this.isCollect) + y02.c((str == null ? 0 : str.hashCode()) * 31, 31, this.collectCount);
    }

    public final int isCollect() {
        return this.isCollect;
    }

    @NotNull
    public String toString() {
        String str = this.playListId;
        long j = this.collectCount;
        int i2 = this.isCollect;
        StringBuilder sb = new StringBuilder("PlayListCollectItem(playListId=");
        sb.append(str);
        sb.append(", collectCount=");
        sb.append(j);
        return v10.i(sb, ", isCollect=", i2, ")");
    }

    public PlayListCollectItem(@Nullable String str, long j, int i2) {
        this.playListId = str;
        this.collectCount = j;
        this.isCollect = i2;
    }

    public PlayListCollectItem() {
        this(null, 0L, 0, 7, null);
    }
}
