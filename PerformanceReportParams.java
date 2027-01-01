package com.newleaf.app.android.victor.webReward;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ,\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0004HÖ\u0081\u0004R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/PerformanceReportParams;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/newleaf/app/android/victor/base/BaseBean;", "subEventName", "", "info", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "getSubEventName", "()Ljava/lang/String;", "getInfo", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/newleaf/app/android/victor/webReward/PerformanceReportParams;", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PerformanceReportParams<T> extends BaseBean {

    @Nullable
    private final T info;

    @Nullable
    private final String subEventName;

    public PerformanceReportParams(@Nullable String str, @Nullable T t) {
        this.subEventName = str;
        this.info = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PerformanceReportParams copy$default(PerformanceReportParams performanceReportParams, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            str = performanceReportParams.subEventName;
        }
        if ((i2 & 2) != 0) {
            obj = performanceReportParams.info;
        }
        return performanceReportParams.copy(str, obj);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubEventName() {
        return this.subEventName;
    }

    @Nullable
    public final T component2() {
        return this.info;
    }

    @NotNull
    public final PerformanceReportParams<T> copy(@Nullable String subEventName, @Nullable T info) {
        return new PerformanceReportParams<>(subEventName, info);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformanceReportParams)) {
            return false;
        }
        PerformanceReportParams performanceReportParams = (PerformanceReportParams) other;
        return Intrinsics.b(this.subEventName, performanceReportParams.subEventName) && Intrinsics.b(this.info, performanceReportParams.info);
    }

    @Nullable
    public final T getInfo() {
        return this.info;
    }

    @Nullable
    public final String getSubEventName() {
        return this.subEventName;
    }

    public int hashCode() {
        String str = this.subEventName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        T t = this.info;
        return iHashCode + (t != null ? t.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PerformanceReportParams(subEventName=" + this.subEventName + ", info=" + this.info + ")";
    }
}
