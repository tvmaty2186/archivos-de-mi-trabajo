package com.newleaf.app.android.victor.notification;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/notification/CachePushIndexRsp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "sync_time", "", "index_list", "", "Lcom/newleaf/app/android/victor/notification/CachePushIndexItem;", "<init>", "(JLjava/util/List;)V", "getSync_time", "()J", "getIndex_list", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CachePushIndexRsp extends BaseBean {

    @Nullable
    private final List<CachePushIndexItem> index_list;
    private final long sync_time;

    public CachePushIndexRsp(long j, @Nullable List<CachePushIndexItem> list) {
        this.sync_time = j;
        this.index_list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CachePushIndexRsp copy$default(CachePushIndexRsp cachePushIndexRsp, long j, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = cachePushIndexRsp.sync_time;
        }
        if ((i2 & 2) != 0) {
            list = cachePushIndexRsp.index_list;
        }
        return cachePushIndexRsp.copy(j, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSync_time() {
        return this.sync_time;
    }

    @Nullable
    public final List<CachePushIndexItem> component2() {
        return this.index_list;
    }

    @NotNull
    public final CachePushIndexRsp copy(long sync_time, @Nullable List<CachePushIndexItem> index_list) {
        return new CachePushIndexRsp(sync_time, index_list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CachePushIndexRsp)) {
            return false;
        }
        CachePushIndexRsp cachePushIndexRsp = (CachePushIndexRsp) other;
        return this.sync_time == cachePushIndexRsp.sync_time && Intrinsics.b(this.index_list, cachePushIndexRsp.index_list);
    }

    @Nullable
    public final List<CachePushIndexItem> getIndex_list() {
        return this.index_list;
    }

    public final long getSync_time() {
        return this.sync_time;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.sync_time) * 31;
        List<CachePushIndexItem> list = this.index_list;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "CachePushIndexRsp(sync_time=" + this.sync_time + ", index_list=" + this.index_list + ")";
    }
}
