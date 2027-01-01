package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/WebPerformanceParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "traceId", "", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "", "data", "Lcom/newleaf/app/android/victor/webReward/WebPerformanceData;", "<init>", "(Ljava/lang/String;ZLcom/newleaf/app/android/victor/webReward/WebPerformanceData;)V", "getTraceId", "()Ljava/lang/String;", "getComplete", "()Z", "getData", "()Lcom/newleaf/app/android/victor/webReward/WebPerformanceData;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebPerformanceParams extends BaseBean {
    private final boolean complete;

    @Nullable
    private final WebPerformanceData data;

    @Nullable
    private final String traceId;

    public WebPerformanceParams(@Nullable String str, boolean z, @Nullable WebPerformanceData webPerformanceData) {
        this.traceId = str;
        this.complete = z;
        this.data = webPerformanceData;
    }

    public static /* synthetic */ WebPerformanceParams copy$default(WebPerformanceParams webPerformanceParams, String str, boolean z, WebPerformanceData webPerformanceData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = webPerformanceParams.traceId;
        }
        if ((i2 & 2) != 0) {
            z = webPerformanceParams.complete;
        }
        if ((i2 & 4) != 0) {
            webPerformanceData = webPerformanceParams.data;
        }
        return webPerformanceParams.copy(str, z, webPerformanceData);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getComplete() {
        return this.complete;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WebPerformanceData getData() {
        return this.data;
    }

    @NotNull
    public final WebPerformanceParams copy(@Nullable String traceId, boolean complete, @Nullable WebPerformanceData data) {
        return new WebPerformanceParams(traceId, complete, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebPerformanceParams)) {
            return false;
        }
        WebPerformanceParams webPerformanceParams = (WebPerformanceParams) other;
        return Intrinsics.b(this.traceId, webPerformanceParams.traceId) && this.complete == webPerformanceParams.complete && Intrinsics.b(this.data, webPerformanceParams.data);
    }

    public final boolean getComplete() {
        return this.complete;
    }

    @Nullable
    public final WebPerformanceData getData() {
        return this.data;
    }

    @Nullable
    public final String getTraceId() {
        return this.traceId;
    }

    public int hashCode() {
        String str = this.traceId;
        int iA = qub.a((str == null ? 0 : str.hashCode()) * 31, 31, this.complete);
        WebPerformanceData webPerformanceData = this.data;
        return iA + (webPerformanceData != null ? webPerformanceData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WebPerformanceParams(traceId=" + this.traceId + ", complete=" + this.complete + ", data=" + this.data + ")";
    }
}
