package com.newleaf.app.android.victor.hall.plantgrass;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.qub;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/newleaf/app/android/victor/hall/plantgrass/PlayListUncollectResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "list", "", "Lcom/newleaf/app/android/victor/hall/plantgrass/PlayListCollectItem;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayListUncollectResp extends BaseBean {

    @Nullable
    private final List<PlayListCollectItem> list;

    public /* synthetic */ PlayListUncollectResp(List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlayListUncollectResp copy$default(PlayListUncollectResp playListUncollectResp, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = playListUncollectResp.list;
        }
        return playListUncollectResp.copy(list);
    }

    @Nullable
    public final List<PlayListCollectItem> component1() {
        return this.list;
    }

    @NotNull
    public final PlayListUncollectResp copy(@Nullable List<PlayListCollectItem> list) {
        return new PlayListUncollectResp(list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PlayListUncollectResp) && Intrinsics.b(this.list, ((PlayListUncollectResp) other).list);
    }

    @Nullable
    public final List<PlayListCollectItem> getList() {
        return this.list;
    }

    public int hashCode() {
        List<PlayListCollectItem> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return qub.g("PlayListUncollectResp(list=", ")", this.list);
    }

    public PlayListUncollectResp(@Nullable List<PlayListCollectItem> list) {
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayListUncollectResp() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
