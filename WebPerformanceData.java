package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/WebPerformanceData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", HandleInvocationsFromAdViewer.KEY_ACTION, "", "timestamp", "", "is_offline_pack", "", "<init>", "(Ljava/lang/String;JI)V", "getAction", "()Ljava/lang/String;", "getTimestamp", "()J", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebPerformanceData extends BaseBean {

    @NotNull
    private final String action;
    private final int is_offline_pack;
    private final long timestamp;

    public WebPerformanceData(@NotNull String str, long j, int i2) {
        str.getClass();
        this.action = str;
        this.timestamp = j;
        this.is_offline_pack = i2;
    }

    public static /* synthetic */ WebPerformanceData copy$default(WebPerformanceData webPerformanceData, String str, long j, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = webPerformanceData.action;
        }
        if ((i3 & 2) != 0) {
            j = webPerformanceData.timestamp;
        }
        if ((i3 & 4) != 0) {
            i2 = webPerformanceData.is_offline_pack;
        }
        return webPerformanceData.copy(str, j, i2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIs_offline_pack() {
        return this.is_offline_pack;
    }

    @NotNull
    public final WebPerformanceData copy(@NotNull String action, long timestamp, int is_offline_pack) {
        action.getClass();
        return new WebPerformanceData(action, timestamp, is_offline_pack);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebPerformanceData)) {
            return false;
        }
        WebPerformanceData webPerformanceData = (WebPerformanceData) other;
        return Intrinsics.b(this.action, webPerformanceData.action) && this.timestamp == webPerformanceData.timestamp && this.is_offline_pack == webPerformanceData.is_offline_pack;
    }

    @NotNull
    public final String getAction() {
        return this.action;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Integer.hashCode(this.is_offline_pack) + y02.c(this.action.hashCode() * 31, 31, this.timestamp);
    }

    public final int is_offline_pack() {
        return this.is_offline_pack;
    }

    @NotNull
    public String toString() {
        String str = this.action;
        long j = this.timestamp;
        int i2 = this.is_offline_pack;
        StringBuilder sb = new StringBuilder("WebPerformanceData(action=");
        sb.append(str);
        sb.append(", timestamp=");
        sb.append(j);
        return v10.i(sb, ", is_offline_pack=", i2, ")");
    }
}
