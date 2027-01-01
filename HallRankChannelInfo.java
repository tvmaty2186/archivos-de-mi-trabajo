package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JI\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallRankChannelInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "backImg", "", "title", "copywriting", "currentPage", "", "timeFilter", "", "Lcom/newleaf/app/android/victor/hall/bean/RankingPageFilterTag;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "getBackImg", "()Ljava/lang/String;", "setBackImg", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getCopywriting", "setCopywriting", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "getTimeFilter", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallRankChannelInfo extends BaseBean {

    @SerializedName("back_img")
    @Nullable
    private String backImg;

    @Nullable
    private String copywriting;

    @SerializedName("current_page")
    private int currentPage;

    @SerializedName("time_filter")
    @Nullable
    private final List<RankingPageFilterTag> timeFilter;

    @Nullable
    private String title;

    public /* synthetic */ HallRankChannelInfo(String str, String str2, String str3, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HallRankChannelInfo copy$default(HallRankChannelInfo hallRankChannelInfo, String str, String str2, String str3, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = hallRankChannelInfo.backImg;
        }
        if ((i3 & 2) != 0) {
            str2 = hallRankChannelInfo.title;
        }
        if ((i3 & 4) != 0) {
            str3 = hallRankChannelInfo.copywriting;
        }
        if ((i3 & 8) != 0) {
            i2 = hallRankChannelInfo.currentPage;
        }
        if ((i3 & 16) != 0) {
            list = hallRankChannelInfo.timeFilter;
        }
        List list2 = list;
        String str4 = str3;
        return hallRankChannelInfo.copy(str, str2, str4, i2, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackImg() {
        return this.backImg;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCopywriting() {
        return this.copywriting;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCurrentPage() {
        return this.currentPage;
    }

    @Nullable
    public final List<RankingPageFilterTag> component5() {
        return this.timeFilter;
    }

    @NotNull
    public final HallRankChannelInfo copy(@Nullable String backImg, @Nullable String title, @Nullable String copywriting, int currentPage, @Nullable List<RankingPageFilterTag> timeFilter) {
        return new HallRankChannelInfo(backImg, title, copywriting, currentPage, timeFilter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallRankChannelInfo)) {
            return false;
        }
        HallRankChannelInfo hallRankChannelInfo = (HallRankChannelInfo) other;
        return Intrinsics.b(this.backImg, hallRankChannelInfo.backImg) && Intrinsics.b(this.title, hallRankChannelInfo.title) && Intrinsics.b(this.copywriting, hallRankChannelInfo.copywriting) && this.currentPage == hallRankChannelInfo.currentPage && Intrinsics.b(this.timeFilter, hallRankChannelInfo.timeFilter);
    }

    @Nullable
    public final String getBackImg() {
        return this.backImg;
    }

    @Nullable
    public final String getCopywriting() {
        return this.copywriting;
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    @Nullable
    public final List<RankingPageFilterTag> getTimeFilter() {
        return this.timeFilter;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.backImg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.copywriting;
        int iD = ij6.d(this.currentPage, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        List<RankingPageFilterTag> list = this.timeFilter;
        return iD + (list != null ? list.hashCode() : 0);
    }

    public final void setBackImg(@Nullable String str) {
        this.backImg = str;
    }

    public final void setCopywriting(@Nullable String str) {
        this.copywriting = str;
    }

    public final void setCurrentPage(int i2) {
        this.currentPage = i2;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    @NotNull
    public String toString() {
        String str = this.backImg;
        String str2 = this.title;
        String str3 = this.copywriting;
        int i2 = this.currentPage;
        List<RankingPageFilterTag> list = this.timeFilter;
        StringBuilder sbO = dv9.o("HallRankChannelInfo(backImg=", str, ", title=", str2, ", copywriting=");
        yz0.l(i2, str3, ", currentPage=", ", timeFilter=", sbO);
        return dv9.m(sbO, list, ")");
    }

    public HallRankChannelInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, @Nullable List<RankingPageFilterTag> list) {
        this.backImg = str;
        this.title = str2;
        this.copywriting = str3;
        this.currentPage = i2;
        this.timeFilter = list;
    }

    public HallRankChannelInfo() {
        this(null, null, null, 0, null, 31, null);
    }
}
