package com.newleaf.app.android.victor.player.ad;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.qub;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/RecommendVideoCardData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_list", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "<init>", "(Ljava/util/List;)V", "getBook_list", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecommendVideoCardData extends BaseBean {

    @Nullable
    private final List<HallBookBean> book_list;

    public RecommendVideoCardData(@Nullable List<HallBookBean> list) {
        this.book_list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommendVideoCardData copy$default(RecommendVideoCardData recommendVideoCardData, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = recommendVideoCardData.book_list;
        }
        return recommendVideoCardData.copy(list);
    }

    @Nullable
    public final List<HallBookBean> component1() {
        return this.book_list;
    }

    @NotNull
    public final RecommendVideoCardData copy(@Nullable List<HallBookBean> book_list) {
        return new RecommendVideoCardData(book_list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RecommendVideoCardData) && Intrinsics.b(this.book_list, ((RecommendVideoCardData) other).book_list);
    }

    @Nullable
    public final List<HallBookBean> getBook_list() {
        return this.book_list;
    }

    public int hashCode() {
        List<HallBookBean> list = this.book_list;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return qub.g("RecommendVideoCardData(book_list=", ")", this.book_list);
    }
}
