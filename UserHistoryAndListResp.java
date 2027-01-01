package com.newleaf.app.android.victor.library.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import defpackage.ij6;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007HÆ\u0003Jw\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007HÆ\u0001J\u0014\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001a¨\u00062"}, d2 = {"Lcom/newleaf/app/android/victor/library/bean/UserHistoryAndListResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "moreHistory", "", "vipSubCfg", "Lcom/newleaf/app/android/victor/library/bean/VipSubCfg;", "myHistory", "", "Lcom/newleaf/app/android/victor/library/bean/LibraryBookBean;", "myList", "Lcom/newleaf/app/android/victor/library/bean/MyListResp;", "recommended", "browsingHistory", "voting_for_next_season", "Lcom/newleaf/app/android/victor/library/bean/VoteNextSeasonBean;", "test_group", "Lcom/newleaf/app/android/victor/bean/UserTestGroupInfo;", "<init>", "(ILcom/newleaf/app/android/victor/library/bean/VipSubCfg;Ljava/util/List;Lcom/newleaf/app/android/victor/library/bean/MyListResp;Ljava/util/List;ILcom/newleaf/app/android/victor/library/bean/VoteNextSeasonBean;Ljava/util/List;)V", "getMoreHistory", "()I", "setMoreHistory", "(I)V", "getVipSubCfg", "()Lcom/newleaf/app/android/victor/library/bean/VipSubCfg;", "getMyHistory", "()Ljava/util/List;", "getMyList", "()Lcom/newleaf/app/android/victor/library/bean/MyListResp;", "getRecommended", "getBrowsingHistory", "getVoting_for_next_season", "()Lcom/newleaf/app/android/victor/library/bean/VoteNextSeasonBean;", "getTest_group", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UserHistoryAndListResp extends BaseBean {

    @SerializedName("browsing_history")
    private final int browsingHistory;
    private int moreHistory;

    @Nullable
    private final List<LibraryBookBean> myHistory;

    @Nullable
    private final MyListResp myList;

    @Nullable
    private final List<LibraryBookBean> recommended;

    @Nullable
    private final List<UserTestGroupInfo> test_group;

    @SerializedName("sub_cfg")
    @Nullable
    private final VipSubCfg vipSubCfg;

    @Nullable
    private final VoteNextSeasonBean voting_for_next_season;

    public /* synthetic */ UserHistoryAndListResp(int i2, VipSubCfg vipSubCfg, List list, MyListResp myListResp, List list2, int i3, VoteNextSeasonBean voteNextSeasonBean, List list3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? null : vipSubCfg, list, myListResp, list2, i3, voteNextSeasonBean, (i4 & 128) != 0 ? null : list3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserHistoryAndListResp copy$default(UserHistoryAndListResp userHistoryAndListResp, int i2, VipSubCfg vipSubCfg, List list, MyListResp myListResp, List list2, int i3, VoteNextSeasonBean voteNextSeasonBean, List list3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = userHistoryAndListResp.moreHistory;
        }
        if ((i4 & 2) != 0) {
            vipSubCfg = userHistoryAndListResp.vipSubCfg;
        }
        if ((i4 & 4) != 0) {
            list = userHistoryAndListResp.myHistory;
        }
        if ((i4 & 8) != 0) {
            myListResp = userHistoryAndListResp.myList;
        }
        if ((i4 & 16) != 0) {
            list2 = userHistoryAndListResp.recommended;
        }
        if ((i4 & 32) != 0) {
            i3 = userHistoryAndListResp.browsingHistory;
        }
        if ((i4 & 64) != 0) {
            voteNextSeasonBean = userHistoryAndListResp.voting_for_next_season;
        }
        if ((i4 & 128) != 0) {
            list3 = userHistoryAndListResp.test_group;
        }
        VoteNextSeasonBean voteNextSeasonBean2 = voteNextSeasonBean;
        List list4 = list3;
        List list5 = list2;
        int i5 = i3;
        return userHistoryAndListResp.copy(i2, vipSubCfg, list, myListResp, list5, i5, voteNextSeasonBean2, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMoreHistory() {
        return this.moreHistory;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VipSubCfg getVipSubCfg() {
        return this.vipSubCfg;
    }

    @Nullable
    public final List<LibraryBookBean> component3() {
        return this.myHistory;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MyListResp getMyList() {
        return this.myList;
    }

    @Nullable
    public final List<LibraryBookBean> component5() {
        return this.recommended;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getBrowsingHistory() {
        return this.browsingHistory;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final VoteNextSeasonBean getVoting_for_next_season() {
        return this.voting_for_next_season;
    }

    @Nullable
    public final List<UserTestGroupInfo> component8() {
        return this.test_group;
    }

    @NotNull
    public final UserHistoryAndListResp copy(int moreHistory, @Nullable VipSubCfg vipSubCfg, @Nullable List<LibraryBookBean> myHistory, @Nullable MyListResp myList, @Nullable List<LibraryBookBean> recommended, int browsingHistory, @Nullable VoteNextSeasonBean voting_for_next_season, @Nullable List<UserTestGroupInfo> test_group) {
        return new UserHistoryAndListResp(moreHistory, vipSubCfg, myHistory, myList, recommended, browsingHistory, voting_for_next_season, test_group);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserHistoryAndListResp)) {
            return false;
        }
        UserHistoryAndListResp userHistoryAndListResp = (UserHistoryAndListResp) other;
        return this.moreHistory == userHistoryAndListResp.moreHistory && Intrinsics.b(this.vipSubCfg, userHistoryAndListResp.vipSubCfg) && Intrinsics.b(this.myHistory, userHistoryAndListResp.myHistory) && Intrinsics.b(this.myList, userHistoryAndListResp.myList) && Intrinsics.b(this.recommended, userHistoryAndListResp.recommended) && this.browsingHistory == userHistoryAndListResp.browsingHistory && Intrinsics.b(this.voting_for_next_season, userHistoryAndListResp.voting_for_next_season) && Intrinsics.b(this.test_group, userHistoryAndListResp.test_group);
    }

    public final int getBrowsingHistory() {
        return this.browsingHistory;
    }

    public final int getMoreHistory() {
        return this.moreHistory;
    }

    @Nullable
    public final List<LibraryBookBean> getMyHistory() {
        return this.myHistory;
    }

    @Nullable
    public final MyListResp getMyList() {
        return this.myList;
    }

    @Nullable
    public final List<LibraryBookBean> getRecommended() {
        return this.recommended;
    }

    @Nullable
    public final List<UserTestGroupInfo> getTest_group() {
        return this.test_group;
    }

    @Nullable
    public final VipSubCfg getVipSubCfg() {
        return this.vipSubCfg;
    }

    @Nullable
    public final VoteNextSeasonBean getVoting_for_next_season() {
        return this.voting_for_next_season;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.moreHistory) * 31;
        VipSubCfg vipSubCfg = this.vipSubCfg;
        int iHashCode2 = (iHashCode + (vipSubCfg == null ? 0 : vipSubCfg.hashCode())) * 31;
        List<LibraryBookBean> list = this.myHistory;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        MyListResp myListResp = this.myList;
        int iHashCode4 = (iHashCode3 + (myListResp == null ? 0 : myListResp.hashCode())) * 31;
        List<LibraryBookBean> list2 = this.recommended;
        int iD = ij6.d(this.browsingHistory, (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31, 31);
        VoteNextSeasonBean voteNextSeasonBean = this.voting_for_next_season;
        int iHashCode5 = (iD + (voteNextSeasonBean == null ? 0 : voteNextSeasonBean.hashCode())) * 31;
        List<UserTestGroupInfo> list3 = this.test_group;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    public final void setMoreHistory(int i2) {
        this.moreHistory = i2;
    }

    @NotNull
    public String toString() {
        return "UserHistoryAndListResp(moreHistory=" + this.moreHistory + ", vipSubCfg=" + this.vipSubCfg + ", myHistory=" + this.myHistory + ", myList=" + this.myList + ", recommended=" + this.recommended + ", browsingHistory=" + this.browsingHistory + ", voting_for_next_season=" + this.voting_for_next_season + ", test_group=" + this.test_group + ")";
    }

    public UserHistoryAndListResp(int i2, @Nullable VipSubCfg vipSubCfg, @Nullable List<LibraryBookBean> list, @Nullable MyListResp myListResp, @Nullable List<LibraryBookBean> list2, int i3, @Nullable VoteNextSeasonBean voteNextSeasonBean, @Nullable List<UserTestGroupInfo> list3) {
        this.moreHistory = i2;
        this.vipSubCfg = vipSubCfg;
        this.myHistory = list;
        this.myList = myListResp;
        this.recommended = list2;
        this.browsingHistory = i3;
        this.voting_for_next_season = voteNextSeasonBean;
        this.test_group = list3;
    }
}
