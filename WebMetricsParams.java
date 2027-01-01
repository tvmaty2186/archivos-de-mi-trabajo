package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/WebMetricsParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "trace_id", "", "sub_event_name", "load_type", "failure_reason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTrace_id", "()Ljava/lang/String;", "getSub_event_name", "getLoad_type", "getFailure_reason", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebMetricsParams extends BaseBean {

    @Nullable
    private final String failure_reason;

    @Nullable
    private final String load_type;

    @Nullable
    private final String sub_event_name;

    @Nullable
    private final String trace_id;

    public WebMetricsParams(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.trace_id = str;
        this.sub_event_name = str2;
        this.load_type = str3;
        this.failure_reason = str4;
    }

    public static /* synthetic */ WebMetricsParams copy$default(WebMetricsParams webMetricsParams, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = webMetricsParams.trace_id;
        }
        if ((i2 & 2) != 0) {
            str2 = webMetricsParams.sub_event_name;
        }
        if ((i2 & 4) != 0) {
            str3 = webMetricsParams.load_type;
        }
        if ((i2 & 8) != 0) {
            str4 = webMetricsParams.failure_reason;
        }
        return webMetricsParams.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTrace_id() {
        return this.trace_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSub_event_name() {
        return this.sub_event_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLoad_type() {
        return this.load_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFailure_reason() {
        return this.failure_reason;
    }

    @NotNull
    public final WebMetricsParams copy(@Nullable String trace_id, @Nullable String sub_event_name, @Nullable String load_type, @Nullable String failure_reason) {
        return new WebMetricsParams(trace_id, sub_event_name, load_type, failure_reason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebMetricsParams)) {
            return false;
        }
        WebMetricsParams webMetricsParams = (WebMetricsParams) other;
        return Intrinsics.b(this.trace_id, webMetricsParams.trace_id) && Intrinsics.b(this.sub_event_name, webMetricsParams.sub_event_name) && Intrinsics.b(this.load_type, webMetricsParams.load_type) && Intrinsics.b(this.failure_reason, webMetricsParams.failure_reason);
    }

    @Nullable
    public final String getFailure_reason() {
        return this.failure_reason;
    }

    @Nullable
    public final String getLoad_type() {
        return this.load_type;
    }

    @Nullable
    public final String getSub_event_name() {
        return this.sub_event_name;
    }

    @Nullable
    public final String getTrace_id() {
        return this.trace_id;
    }

    public int hashCode() {
        String str = this.trace_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sub_event_name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.load_type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.failure_reason;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.trace_id;
        String str2 = this.sub_event_name;
        return v10.j(dv9.o("WebMetricsParams(trace_id=", str, ", sub_event_name=", str2, ", load_type="), this.load_type, ", failure_reason=", this.failure_reason, ")");
    }
}
