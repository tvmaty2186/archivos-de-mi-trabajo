package com.newleaf.app.android.victor.rewards;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import defpackage.ij6;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u001d\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fHÆ\u0003JQ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fHÆ\u0001J\u0014\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R.\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/newleaf/app/android/victor/rewards/EarnRewardResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "showGuideBar", "", "unclaimedRewards", "", "redPointNum", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "list", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/rewards/EarnRewardInfo;", "Lkotlin/collections/ArrayList;", "<init>", "(ZIILcom/newleaf/app/android/victor/bean/Account;Ljava/util/ArrayList;)V", "getShowGuideBar", "()Z", "getUnclaimedRewards", "()I", "getRedPointNum", "setRedPointNum", "(I)V", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EarnRewardResp extends BaseBean {

    @Nullable
    private final Account account;

    @Nullable
    private ArrayList<EarnRewardInfo> list;
    private int redPointNum;
    private final boolean showGuideBar;
    private final int unclaimedRewards;

    public /* synthetic */ EarnRewardResp(boolean z, int i2, int i3, Account account, ArrayList arrayList, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? false : z, (i4 & 2) != 0 ? 0 : i2, i3, account, (i4 & 16) != 0 ? null : arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EarnRewardResp copy$default(EarnRewardResp earnRewardResp, boolean z, int i2, int i3, Account account, ArrayList arrayList, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = earnRewardResp.showGuideBar;
        }
        if ((i4 & 2) != 0) {
            i2 = earnRewardResp.unclaimedRewards;
        }
        if ((i4 & 4) != 0) {
            i3 = earnRewardResp.redPointNum;
        }
        if ((i4 & 8) != 0) {
            account = earnRewardResp.account;
        }
        if ((i4 & 16) != 0) {
            arrayList = earnRewardResp.list;
        }
        ArrayList arrayList2 = arrayList;
        int i5 = i3;
        return earnRewardResp.copy(z, i2, i5, account, arrayList2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowGuideBar() {
        return this.showGuideBar;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getUnclaimedRewards() {
        return this.unclaimedRewards;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRedPointNum() {
        return this.redPointNum;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final ArrayList<EarnRewardInfo> component5() {
        return this.list;
    }

    @NotNull
    public final EarnRewardResp copy(boolean showGuideBar, int unclaimedRewards, int redPointNum, @Nullable Account account, @Nullable ArrayList<EarnRewardInfo> list) {
        return new EarnRewardResp(showGuideBar, unclaimedRewards, redPointNum, account, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EarnRewardResp)) {
            return false;
        }
        EarnRewardResp earnRewardResp = (EarnRewardResp) other;
        return this.showGuideBar == earnRewardResp.showGuideBar && this.unclaimedRewards == earnRewardResp.unclaimedRewards && this.redPointNum == earnRewardResp.redPointNum && Intrinsics.b(this.account, earnRewardResp.account) && Intrinsics.b(this.list, earnRewardResp.list);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final ArrayList<EarnRewardInfo> getList() {
        return this.list;
    }

    public final int getRedPointNum() {
        return this.redPointNum;
    }

    public final boolean getShowGuideBar() {
        return this.showGuideBar;
    }

    public final int getUnclaimedRewards() {
        return this.unclaimedRewards;
    }

    public int hashCode() {
        int iD = ij6.d(this.redPointNum, ij6.d(this.unclaimedRewards, Boolean.hashCode(this.showGuideBar) * 31, 31), 31);
        Account account = this.account;
        int iHashCode = (iD + (account == null ? 0 : account.hashCode())) * 31;
        ArrayList<EarnRewardInfo> arrayList = this.list;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final void setList(@Nullable ArrayList<EarnRewardInfo> arrayList) {
        this.list = arrayList;
    }

    public final void setRedPointNum(int i2) {
        this.redPointNum = i2;
    }

    @NotNull
    public String toString() {
        return "EarnRewardResp(showGuideBar=" + this.showGuideBar + ", unclaimedRewards=" + this.unclaimedRewards + ", redPointNum=" + this.redPointNum + ", account=" + this.account + ", list=" + this.list + ")";
    }

    public EarnRewardResp(boolean z, int i2, int i3, @Nullable Account account, @Nullable ArrayList<EarnRewardInfo> arrayList) {
        this.showGuideBar = z;
        this.unclaimedRewards = i2;
        this.redPointNum = i3;
        this.account = account;
        this.list = arrayList;
    }
}
