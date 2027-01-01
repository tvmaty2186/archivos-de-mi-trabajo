package com.newleaf.app.android.victor.notification;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/notification/CachePushIndexClientData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "cache_expire_days", "", "retry_times", "<init>", "(II)V", "getCache_expire_days", "()I", "getRetry_times", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CachePushIndexClientData extends BaseBean {
    private final int cache_expire_days;
    private final int retry_times;

    public CachePushIndexClientData(int i2, int i3) {
        this.cache_expire_days = i2;
        this.retry_times = i3;
    }

    public static /* synthetic */ CachePushIndexClientData copy$default(CachePushIndexClientData cachePushIndexClientData, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = cachePushIndexClientData.cache_expire_days;
        }
        if ((i4 & 2) != 0) {
            i3 = cachePushIndexClientData.retry_times;
        }
        return cachePushIndexClientData.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCache_expire_days() {
        return this.cache_expire_days;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRetry_times() {
        return this.retry_times;
    }

    @NotNull
    public final CachePushIndexClientData copy(int cache_expire_days, int retry_times) {
        return new CachePushIndexClientData(cache_expire_days, retry_times);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CachePushIndexClientData)) {
            return false;
        }
        CachePushIndexClientData cachePushIndexClientData = (CachePushIndexClientData) other;
        return this.cache_expire_days == cachePushIndexClientData.cache_expire_days && this.retry_times == cachePushIndexClientData.retry_times;
    }

    public final int getCache_expire_days() {
        return this.cache_expire_days;
    }

    public final int getRetry_times() {
        return this.retry_times;
    }

    public int hashCode() {
        return Integer.hashCode(this.retry_times) + (Integer.hashCode(this.cache_expire_days) * 31);
    }

    @NotNull
    public String toString() {
        return ij6.j(this.cache_expire_days, this.retry_times, "CachePushIndexClientData(cache_expire_days=", ", retry_times=", ")");
    }
}
