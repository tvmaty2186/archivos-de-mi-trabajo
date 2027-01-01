package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/PlayRetainBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "type", "", "title", "", "books", "", "Lcom/newleaf/app/android/victor/player/bean/RecommendBook;", "exitRetainReward", "Lcom/newleaf/app/android/victor/player/bean/RetainRewardBean;", "<init>", "(ILjava/lang/String;Ljava/util/List;Lcom/newleaf/app/android/victor/player/bean/RetainRewardBean;)V", "getType", "()I", "getTitle", "()Ljava/lang/String;", "getBooks", "()Ljava/util/List;", "getExitRetainReward", "()Lcom/newleaf/app/android/victor/player/bean/RetainRewardBean;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayRetainBean extends BaseBean {

    @Nullable
    private final List<RecommendBook> books;

    @Nullable
    private final RetainRewardBean exitRetainReward;

    @Nullable
    private final String title;
    private final int type;

    public /* synthetic */ PlayRetainBean(int i2, String str, List list, RetainRewardBean retainRewardBean, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, (i3 & 4) != 0 ? null : list, (i3 & 8) != 0 ? null : retainRewardBean);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlayRetainBean copy$default(PlayRetainBean playRetainBean, int i2, String str, List list, RetainRewardBean retainRewardBean, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = playRetainBean.type;
        }
        if ((i3 & 2) != 0) {
            str = playRetainBean.title;
        }
        if ((i3 & 4) != 0) {
            list = playRetainBean.books;
        }
        if ((i3 & 8) != 0) {
            retainRewardBean = playRetainBean.exitRetainReward;
        }
        return playRetainBean.copy(i2, str, list, retainRewardBean);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<RecommendBook> component3() {
        return this.books;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RetainRewardBean getExitRetainReward() {
        return this.exitRetainReward;
    }

    @NotNull
    public final PlayRetainBean copy(int type, @Nullable String title, @Nullable List<RecommendBook> books, @Nullable RetainRewardBean exitRetainReward) {
        return new PlayRetainBean(type, title, books, exitRetainReward);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayRetainBean)) {
            return false;
        }
        PlayRetainBean playRetainBean = (PlayRetainBean) other;
        return this.type == playRetainBean.type && Intrinsics.b(this.title, playRetainBean.title) && Intrinsics.b(this.books, playRetainBean.books) && Intrinsics.b(this.exitRetainReward, playRetainBean.exitRetainReward);
    }

    @Nullable
    public final List<RecommendBook> getBooks() {
        return this.books;
    }

    @Nullable
    public final RetainRewardBean getExitRetainReward() {
        return this.exitRetainReward;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.type) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<RecommendBook> list = this.books;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        RetainRewardBean retainRewardBean = this.exitRetainReward;
        return iHashCode3 + (retainRewardBean != null ? retainRewardBean.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.type;
        String str = this.title;
        List<RecommendBook> list = this.books;
        RetainRewardBean retainRewardBean = this.exitRetainReward;
        StringBuilder sbN = dv9.n(i2, "PlayRetainBean(type=", ", title=", str, ", books=");
        sbN.append(list);
        sbN.append(", exitRetainReward=");
        sbN.append(retainRewardBean);
        sbN.append(")");
        return sbN.toString();
    }

    public PlayRetainBean(int i2, @Nullable String str, @Nullable List<RecommendBook> list, @Nullable RetainRewardBean retainRewardBean) {
        this.type = i2;
        this.title = str;
        this.books = list;
        this.exitRetainReward = retainRewardBean;
    }
}
