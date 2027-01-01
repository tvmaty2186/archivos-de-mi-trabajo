package com.newleaf.app.android.victor.common;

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
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u001f"}, d2 = {"com/newleaf/app/android/victor/common/WebPerformanceReport$WebActionInfo", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", HandleInvocationsFromAdViewer.KEY_ACTION, "", "timestamp", "", "is_offline_pack", "<init>", "(Ljava/lang/String;JI)V", "component1", "()Ljava/lang/String;", "component2", "()J", "component3", "()I", "Lcom/newleaf/app/android/victor/common/WebPerformanceReport$WebActionInfo;", "copy", "(Ljava/lang/String;JI)Lcom/newleaf/app/android/victor/common/WebPerformanceReport$WebActionInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAction", "J", "getTimestamp", "I", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebPerformanceReport$WebActionInfo extends BaseBean {

    @NotNull
    private final String action;
    private final int is_offline_pack;
    private final long timestamp;

    public WebPerformanceReport$WebActionInfo(@NotNull String str, long j, int i2) {
        str.getClass();
        this.action = str;
        this.timestamp = j;
        this.is_offline_pack = i2;
    }

    public static /* synthetic */ WebPerformanceReport$WebActionInfo copy$default(WebPerformanceReport$WebActionInfo webPerformanceReport$WebActionInfo, String str, long j, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = webPerformanceReport$WebActionInfo.action;
        }
        if ((i3 & 2) != 0) {
            j = webPerformanceReport$WebActionInfo.timestamp;
        }
        if ((i3 & 4) != 0) {
            i2 = webPerformanceReport$WebActionInfo.is_offline_pack;
        }
        return webPerformanceReport$WebActionInfo.copy(str, j, i2);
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
    public final WebPerformanceReport$WebActionInfo copy(@NotNull String action, long timestamp, int is_offline_pack) {
        action.getClass();
        return new WebPerformanceReport$WebActionInfo(action, timestamp, is_offline_pack);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebPerformanceReport$WebActionInfo)) {
            return false;
        }
        WebPerformanceReport$WebActionInfo webPerformanceReport$WebActionInfo = (WebPerformanceReport$WebActionInfo) other;
        return Intrinsics.b(this.action, webPerformanceReport$WebActionInfo.action) && this.timestamp == webPerformanceReport$WebActionInfo.timestamp && this.is_offline_pack == webPerformanceReport$WebActionInfo.is_offline_pack;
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
        StringBuilder sb = new StringBuilder("WebActionInfo(action=");
        sb.append(str);
        sb.append(", timestamp=");
        sb.append(j);
        return v10.i(sb, ", is_offline_pack=", i2, ")");
    }
}
