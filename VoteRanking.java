package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/VoteRanking;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "data", "Lcom/newleaf/app/android/victor/common/vote/BookVoteRankingBean;", "<init>", "(Lcom/newleaf/app/android/victor/common/vote/BookVoteRankingBean;)V", "getData", "()Lcom/newleaf/app/android/victor/common/vote/BookVoteRankingBean;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VoteRanking extends BaseBean {

    @Nullable
    private final BookVoteRankingBean data;

    public /* synthetic */ VoteRanking(BookVoteRankingBean bookVoteRankingBean, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : bookVoteRankingBean);
    }

    public static /* synthetic */ VoteRanking copy$default(VoteRanking voteRanking, BookVoteRankingBean bookVoteRankingBean, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bookVoteRankingBean = voteRanking.data;
        }
        return voteRanking.copy(bookVoteRankingBean);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BookVoteRankingBean getData() {
        return this.data;
    }

    @NotNull
    public final VoteRanking copy(@Nullable BookVoteRankingBean data) {
        return new VoteRanking(data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VoteRanking) && Intrinsics.b(this.data, ((VoteRanking) other).data);
    }

    @Nullable
    public final BookVoteRankingBean getData() {
        return this.data;
    }

    public int hashCode() {
        BookVoteRankingBean bookVoteRankingBean = this.data;
        if (bookVoteRankingBean == null) {
            return 0;
        }
        return bookVoteRankingBean.hashCode();
    }

    @NotNull
    public String toString() {
        return "VoteRanking(data=" + this.data + ")";
    }

    public VoteRanking(@Nullable BookVoteRankingBean bookVoteRankingBean) {
        this.data = bookVoteRankingBean;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoteRanking() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
