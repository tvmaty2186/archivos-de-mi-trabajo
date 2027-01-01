package com.newleaf.app.android.victor.library.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/library/bean/NewMyListPlaylistInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "playList", "Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;", "isCreatedByMe", "", "<init>", "(Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;I)V", "getPlayList", "()Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NewMyListPlaylistInfo extends BaseBean {

    @SerializedName("is_created_by_me")
    private final int isCreatedByMe;

    @SerializedName("play_list")
    @Nullable
    private final SeriesCombineInfo playList;

    public /* synthetic */ NewMyListPlaylistInfo(SeriesCombineInfo seriesCombineInfo, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : seriesCombineInfo, (i3 & 2) != 0 ? 0 : i2);
    }

    public static /* synthetic */ NewMyListPlaylistInfo copy$default(NewMyListPlaylistInfo newMyListPlaylistInfo, SeriesCombineInfo seriesCombineInfo, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            seriesCombineInfo = newMyListPlaylistInfo.playList;
        }
        if ((i3 & 2) != 0) {
            i2 = newMyListPlaylistInfo.isCreatedByMe;
        }
        return newMyListPlaylistInfo.copy(seriesCombineInfo, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SeriesCombineInfo getPlayList() {
        return this.playList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIsCreatedByMe() {
        return this.isCreatedByMe;
    }

    @NotNull
    public final NewMyListPlaylistInfo copy(@Nullable SeriesCombineInfo playList, int isCreatedByMe) {
        return new NewMyListPlaylistInfo(playList, isCreatedByMe);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewMyListPlaylistInfo)) {
            return false;
        }
        NewMyListPlaylistInfo newMyListPlaylistInfo = (NewMyListPlaylistInfo) other;
        return Intrinsics.b(this.playList, newMyListPlaylistInfo.playList) && this.isCreatedByMe == newMyListPlaylistInfo.isCreatedByMe;
    }

    @Nullable
    public final SeriesCombineInfo getPlayList() {
        return this.playList;
    }

    public int hashCode() {
        SeriesCombineInfo seriesCombineInfo = this.playList;
        return Integer.hashCode(this.isCreatedByMe) + ((seriesCombineInfo == null ? 0 : seriesCombineInfo.hashCode()) * 31);
    }

    public final int isCreatedByMe() {
        return this.isCreatedByMe;
    }

    @NotNull
    public String toString() {
        return "NewMyListPlaylistInfo(playList=" + this.playList + ", isCreatedByMe=" + this.isCreatedByMe + ")";
    }

    public NewMyListPlaylistInfo(@Nullable SeriesCombineInfo seriesCombineInfo, int i2) {
        this.playList = seriesCombineInfo;
        this.isCreatedByMe = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NewMyListPlaylistInfo() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }
}
