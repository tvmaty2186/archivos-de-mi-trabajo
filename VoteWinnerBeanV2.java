package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/VoteWinnerBeanV2;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "list", "", "Lcom/newleaf/app/android/victor/common/vote/VoteWinnerItemV2;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VoteWinnerBeanV2 extends BaseBean {

    @Nullable
    private final List<VoteWinnerItemV2> list;

    @Nullable
    private final String title;

    public VoteWinnerBeanV2(@Nullable String str, @Nullable List<VoteWinnerItemV2> list) {
        this.title = str;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoteWinnerBeanV2 copy$default(VoteWinnerBeanV2 voteWinnerBeanV2, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = voteWinnerBeanV2.title;
        }
        if ((i2 & 2) != 0) {
            list = voteWinnerBeanV2.list;
        }
        return voteWinnerBeanV2.copy(str, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<VoteWinnerItemV2> component2() {
        return this.list;
    }

    @NotNull
    public final VoteWinnerBeanV2 copy(@Nullable String title, @Nullable List<VoteWinnerItemV2> list) {
        return new VoteWinnerBeanV2(title, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteWinnerBeanV2)) {
            return false;
        }
        VoteWinnerBeanV2 voteWinnerBeanV2 = (VoteWinnerBeanV2) other;
        return Intrinsics.b(this.title, voteWinnerBeanV2.title) && Intrinsics.b(this.list, voteWinnerBeanV2.list);
    }

    @Nullable
    public final List<VoteWinnerItemV2> getList() {
        return this.list;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<VoteWinnerItemV2> list = this.list;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VoteWinnerBeanV2(title=" + this.title + ", list=" + this.list + ")";
    }
}
