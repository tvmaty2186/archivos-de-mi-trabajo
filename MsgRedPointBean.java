package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.qub;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010#\u001a\u00020\u0003J\u0006\u0010$\u001a\u00020\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u0089\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0014\u00102\u001a\u00020\u00052\b\u00103\u001a\u0004\u0018\u000104HÖ\u0083\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00106\u001a\u000207HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015¨\u00068"}, d2 = {"Lcom/newleaf/app/android/victor/bean/MsgRedPointBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "feedBackReplyCount", "", "earnRewardsRedPoint", "", "dailyRemainBonus", "unclaimedBonus", "unclaimedRedpoint", "hasVipCheckIn", "vipTaskPoints", "hasInterAd", "myFollowedActorPoint", "remind", "", "Lcom/newleaf/app/android/victor/bean/MsgCenterChannelBean;", "myListCatchup", "myListPreorder", "<init>", "(IZIIZZIIZLjava/util/List;II)V", "getFeedBackReplyCount", "()I", "getEarnRewardsRedPoint", "()Z", "getDailyRemainBonus", "getUnclaimedBonus", "getUnclaimedRedpoint", "getHasVipCheckIn", "getVipTaskPoints", "getHasInterAd", "getMyFollowedActorPoint", "getRemind", "()Ljava/util/List;", "getMyListCatchup", "getMyListPreorder", "getMsgCenterCount", "getSystemMsgCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MsgRedPointBean extends BaseBean {
    private final int dailyRemainBonus;
    private final boolean earnRewardsRedPoint;
    private final int feedBackReplyCount;
    private final int hasInterAd;

    @SerializedName("has_vip_checkin")
    private final boolean hasVipCheckIn;
    private final boolean myFollowedActorPoint;

    @SerializedName("mylist_catchup")
    private final int myListCatchup;

    @SerializedName("mylist_preorder")
    private final int myListPreorder;

    @Nullable
    private final List<MsgCenterChannelBean> remind;
    private final int unclaimedBonus;
    private final boolean unclaimedRedpoint;

    @SerializedName("vip_task_points")
    private final int vipTaskPoints;

    public /* synthetic */ MsgRedPointBean(int i2, boolean z, int i3, int i4, boolean z2, boolean z3, int i5, int i6, boolean z4, List list, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, z, i3, i4, z2, z3, i5, i6, z4, (i9 & 512) != 0 ? null : list, (i9 & 1024) != 0 ? 0 : i7, (i9 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0 : i8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MsgRedPointBean copy$default(MsgRedPointBean msgRedPointBean, int i2, boolean z, int i3, int i4, boolean z2, boolean z3, int i5, int i6, boolean z4, List list, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i2 = msgRedPointBean.feedBackReplyCount;
        }
        if ((i9 & 2) != 0) {
            z = msgRedPointBean.earnRewardsRedPoint;
        }
        if ((i9 & 4) != 0) {
            i3 = msgRedPointBean.dailyRemainBonus;
        }
        if ((i9 & 8) != 0) {
            i4 = msgRedPointBean.unclaimedBonus;
        }
        if ((i9 & 16) != 0) {
            z2 = msgRedPointBean.unclaimedRedpoint;
        }
        if ((i9 & 32) != 0) {
            z3 = msgRedPointBean.hasVipCheckIn;
        }
        if ((i9 & 64) != 0) {
            i5 = msgRedPointBean.vipTaskPoints;
        }
        if ((i9 & 128) != 0) {
            i6 = msgRedPointBean.hasInterAd;
        }
        if ((i9 & 256) != 0) {
            z4 = msgRedPointBean.myFollowedActorPoint;
        }
        if ((i9 & 512) != 0) {
            list = msgRedPointBean.remind;
        }
        if ((i9 & 1024) != 0) {
            i7 = msgRedPointBean.myListCatchup;
        }
        if ((i9 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
            i8 = msgRedPointBean.myListPreorder;
        }
        int i10 = i7;
        int i11 = i8;
        boolean z5 = z4;
        List list2 = list;
        int i12 = i5;
        int i13 = i6;
        boolean z6 = z2;
        boolean z7 = z3;
        return msgRedPointBean.copy(i2, z, i3, i4, z6, z7, i12, i13, z5, list2, i10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFeedBackReplyCount() {
        return this.feedBackReplyCount;
    }

    @Nullable
    public final List<MsgCenterChannelBean> component10() {
        return this.remind;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getMyListCatchup() {
        return this.myListCatchup;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getMyListPreorder() {
        return this.myListPreorder;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEarnRewardsRedPoint() {
        return this.earnRewardsRedPoint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDailyRemainBonus() {
        return this.dailyRemainBonus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getUnclaimedBonus() {
        return this.unclaimedBonus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getUnclaimedRedpoint() {
        return this.unclaimedRedpoint;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHasVipCheckIn() {
        return this.hasVipCheckIn;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getVipTaskPoints() {
        return this.vipTaskPoints;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getHasInterAd() {
        return this.hasInterAd;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getMyFollowedActorPoint() {
        return this.myFollowedActorPoint;
    }

    @NotNull
    public final MsgRedPointBean copy(int feedBackReplyCount, boolean earnRewardsRedPoint, int dailyRemainBonus, int unclaimedBonus, boolean unclaimedRedpoint, boolean hasVipCheckIn, int vipTaskPoints, int hasInterAd, boolean myFollowedActorPoint, @Nullable List<MsgCenterChannelBean> remind, int myListCatchup, int myListPreorder) {
        return new MsgRedPointBean(feedBackReplyCount, earnRewardsRedPoint, dailyRemainBonus, unclaimedBonus, unclaimedRedpoint, hasVipCheckIn, vipTaskPoints, hasInterAd, myFollowedActorPoint, remind, myListCatchup, myListPreorder);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MsgRedPointBean)) {
            return false;
        }
        MsgRedPointBean msgRedPointBean = (MsgRedPointBean) other;
        return this.feedBackReplyCount == msgRedPointBean.feedBackReplyCount && this.earnRewardsRedPoint == msgRedPointBean.earnRewardsRedPoint && this.dailyRemainBonus == msgRedPointBean.dailyRemainBonus && this.unclaimedBonus == msgRedPointBean.unclaimedBonus && this.unclaimedRedpoint == msgRedPointBean.unclaimedRedpoint && this.hasVipCheckIn == msgRedPointBean.hasVipCheckIn && this.vipTaskPoints == msgRedPointBean.vipTaskPoints && this.hasInterAd == msgRedPointBean.hasInterAd && this.myFollowedActorPoint == msgRedPointBean.myFollowedActorPoint && Intrinsics.b(this.remind, msgRedPointBean.remind) && this.myListCatchup == msgRedPointBean.myListCatchup && this.myListPreorder == msgRedPointBean.myListPreorder;
    }

    public final int getDailyRemainBonus() {
        return this.dailyRemainBonus;
    }

    public final boolean getEarnRewardsRedPoint() {
        return this.earnRewardsRedPoint;
    }

    public final int getFeedBackReplyCount() {
        return this.feedBackReplyCount;
    }

    public final int getHasInterAd() {
        return this.hasInterAd;
    }

    public final boolean getHasVipCheckIn() {
        return this.hasVipCheckIn;
    }

    public final int getMsgCenterCount() {
        List<MsgCenterChannelBean> list = this.remind;
        int unreadCount = 0;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                unreadCount += ((MsgCenterChannelBean) it.next()).getUnreadCount();
            }
        }
        return unreadCount;
    }

    public final boolean getMyFollowedActorPoint() {
        return this.myFollowedActorPoint;
    }

    public final int getMyListCatchup() {
        return this.myListCatchup;
    }

    public final int getMyListPreorder() {
        return this.myListPreorder;
    }

    @Nullable
    public final List<MsgCenterChannelBean> getRemind() {
        return this.remind;
    }

    public final int getSystemMsgCount() {
        Object next;
        List<MsgCenterChannelBean> list = this.remind;
        if (list == null) {
            return 0;
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((MsgCenterChannelBean) next).getTabType() != 2);
        MsgCenterChannelBean msgCenterChannelBean = (MsgCenterChannelBean) next;
        if (msgCenterChannelBean != null) {
            return msgCenterChannelBean.getUnreadCount();
        }
        return 0;
    }

    public final int getUnclaimedBonus() {
        return this.unclaimedBonus;
    }

    public final boolean getUnclaimedRedpoint() {
        return this.unclaimedRedpoint;
    }

    public final int getVipTaskPoints() {
        return this.vipTaskPoints;
    }

    public int hashCode() {
        int iA = qub.a(ij6.d(this.hasInterAd, ij6.d(this.vipTaskPoints, qub.a(qub.a(ij6.d(this.unclaimedBonus, ij6.d(this.dailyRemainBonus, qub.a(Integer.hashCode(this.feedBackReplyCount) * 31, 31, this.earnRewardsRedPoint), 31), 31), 31, this.unclaimedRedpoint), 31, this.hasVipCheckIn), 31), 31), 31, this.myFollowedActorPoint);
        List<MsgCenterChannelBean> list = this.remind;
        return Integer.hashCode(this.myListPreorder) + ij6.d(this.myListCatchup, (iA + (list == null ? 0 : list.hashCode())) * 31, 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.feedBackReplyCount;
        boolean z = this.earnRewardsRedPoint;
        int i3 = this.dailyRemainBonus;
        int i4 = this.unclaimedBonus;
        boolean z2 = this.unclaimedRedpoint;
        boolean z3 = this.hasVipCheckIn;
        int i5 = this.vipTaskPoints;
        int i6 = this.hasInterAd;
        boolean z4 = this.myFollowedActorPoint;
        List<MsgCenterChannelBean> list = this.remind;
        int i7 = this.myListCatchup;
        int i8 = this.myListPreorder;
        StringBuilder sb = new StringBuilder("MsgRedPointBean(feedBackReplyCount=");
        sb.append(i2);
        sb.append(", earnRewardsRedPoint=");
        sb.append(z);
        sb.append(", dailyRemainBonus=");
        dv9.r(i3, i4, ", unclaimedBonus=", ", unclaimedRedpoint=", sb);
        sb.append(z2);
        sb.append(", hasVipCheckIn=");
        sb.append(z3);
        sb.append(", vipTaskPoints=");
        dv9.r(i5, i6, ", hasInterAd=", ", myFollowedActorPoint=", sb);
        sb.append(z4);
        sb.append(", remind=");
        sb.append(list);
        sb.append(", myListCatchup=");
        return js1.h(i7, i8, ", myListPreorder=", ")", sb);
    }

    public MsgRedPointBean(int i2, boolean z, int i3, int i4, boolean z2, boolean z3, int i5, int i6, boolean z4, @Nullable List<MsgCenterChannelBean> list, int i7, int i8) {
        this.feedBackReplyCount = i2;
        this.earnRewardsRedPoint = z;
        this.dailyRemainBonus = i3;
        this.unclaimedBonus = i4;
        this.unclaimedRedpoint = z2;
        this.hasVipCheckIn = z3;
        this.vipTaskPoints = i5;
        this.hasInterAd = i6;
        this.myFollowedActorPoint = z4;
        this.remind = list;
        this.myListCatchup = i7;
        this.myListPreorder = i8;
    }
}
