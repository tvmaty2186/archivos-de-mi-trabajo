package com.newleaf.app.android.victor.hall.plantgrass;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/hall/plantgrass/PlantGrassSeriesDetailInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", NotificationCompat.CATEGORY_STATUS, "", "shareUrl", "", "playList", "Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;", "<init>", "(ILjava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;)V", "getStatus", "()I", "getShareUrl", "()Ljava/lang/String;", "getPlayList", "()Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlantGrassSeriesDetailInfo extends BaseBean {

    @SerializedName("play_list")
    @Nullable
    private final SeriesCombineInfo playList;

    @SerializedName("share_url")
    @Nullable
    private final String shareUrl;
    private final int status;

    public /* synthetic */ PlantGrassSeriesDetailInfo(int i2, String str, SeriesCombineInfo seriesCombineInfo, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? null : seriesCombineInfo);
    }

    public static /* synthetic */ PlantGrassSeriesDetailInfo copy$default(PlantGrassSeriesDetailInfo plantGrassSeriesDetailInfo, int i2, String str, SeriesCombineInfo seriesCombineInfo, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = plantGrassSeriesDetailInfo.status;
        }
        if ((i3 & 2) != 0) {
            str = plantGrassSeriesDetailInfo.shareUrl;
        }
        if ((i3 & 4) != 0) {
            seriesCombineInfo = plantGrassSeriesDetailInfo.playList;
        }
        return plantGrassSeriesDetailInfo.copy(i2, str, seriesCombineInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShareUrl() {
        return this.shareUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SeriesCombineInfo getPlayList() {
        return this.playList;
    }

    @NotNull
    public final PlantGrassSeriesDetailInfo copy(int status, @Nullable String shareUrl, @Nullable SeriesCombineInfo playList) {
        return new PlantGrassSeriesDetailInfo(status, shareUrl, playList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlantGrassSeriesDetailInfo)) {
            return false;
        }
        PlantGrassSeriesDetailInfo plantGrassSeriesDetailInfo = (PlantGrassSeriesDetailInfo) other;
        return this.status == plantGrassSeriesDetailInfo.status && Intrinsics.b(this.shareUrl, plantGrassSeriesDetailInfo.shareUrl) && Intrinsics.b(this.playList, plantGrassSeriesDetailInfo.playList);
    }

    @Nullable
    public final SeriesCombineInfo getPlayList() {
        return this.playList;
    }

    @Nullable
    public final String getShareUrl() {
        return this.shareUrl;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.status) * 31;
        String str = this.shareUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        SeriesCombineInfo seriesCombineInfo = this.playList;
        return iHashCode2 + (seriesCombineInfo != null ? seriesCombineInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.status;
        String str = this.shareUrl;
        SeriesCombineInfo seriesCombineInfo = this.playList;
        StringBuilder sbN = dv9.n(i2, "PlantGrassSeriesDetailInfo(status=", ", shareUrl=", str, ", playList=");
        sbN.append(seriesCombineInfo);
        sbN.append(")");
        return sbN.toString();
    }

    public PlantGrassSeriesDetailInfo(int i2, @Nullable String str, @Nullable SeriesCombineInfo seriesCombineInfo) {
        this.status = i2;
        this.shareUrl = str;
        this.playList = seriesCombineInfo;
    }

    public PlantGrassSeriesDetailInfo() {
        this(0, null, null, 7, null);
    }
}
