package com.newleaf.app.android.victor.notification;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/notification/PushBooksResult;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "newRanking", "", "Lcom/newleaf/app/android/victor/notification/PushBooksItem;", "hotRanking", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getNewRanking", "()Ljava/util/List;", "getHotRanking", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PushBooksResult extends BaseBean {

    @SerializedName("hot_ranking")
    @Nullable
    private final List<PushBooksItem> hotRanking;

    @SerializedName("new_ranking")
    @Nullable
    private final List<PushBooksItem> newRanking;

    public PushBooksResult(@Nullable List<PushBooksItem> list, @Nullable List<PushBooksItem> list2) {
        this.newRanking = list;
        this.hotRanking = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PushBooksResult copy$default(PushBooksResult pushBooksResult, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = pushBooksResult.newRanking;
        }
        if ((i2 & 2) != 0) {
            list2 = pushBooksResult.hotRanking;
        }
        return pushBooksResult.copy(list, list2);
    }

    @Nullable
    public final List<PushBooksItem> component1() {
        return this.newRanking;
    }

    @Nullable
    public final List<PushBooksItem> component2() {
        return this.hotRanking;
    }

    @NotNull
    public final PushBooksResult copy(@Nullable List<PushBooksItem> newRanking, @Nullable List<PushBooksItem> hotRanking) {
        return new PushBooksResult(newRanking, hotRanking);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushBooksResult)) {
            return false;
        }
        PushBooksResult pushBooksResult = (PushBooksResult) other;
        return Intrinsics.b(this.newRanking, pushBooksResult.newRanking) && Intrinsics.b(this.hotRanking, pushBooksResult.hotRanking);
    }

    @Nullable
    public final List<PushBooksItem> getHotRanking() {
        return this.hotRanking;
    }

    @Nullable
    public final List<PushBooksItem> getNewRanking() {
        return this.newRanking;
    }

    public int hashCode() {
        List<PushBooksItem> list = this.newRanking;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PushBooksItem> list2 = this.hotRanking;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PushBooksResult(newRanking=" + this.newRanking + ", hotRanking=" + this.hotRanking + ")";
    }
}
