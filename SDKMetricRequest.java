package io.adjoe.monitoring.dto;

import defpackage.js1;
import defpackage.qub;
import io.adjoe.foundation.AbstractC3008a0;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ8\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/monitoring/dto/SDKMetricRequest;", "", "Lio/adjoe/monitoring/dto/Label;", "labels", "", "isError", "", "metricName", "", "duration", "<init>", "(Lio/adjoe/monitoring/dto/Label;ZLjava/lang/String;J)V", "copy", "(Lio/adjoe/monitoring/dto/Label;ZLjava/lang/String;J)Lio/adjoe/monitoring/dto/SDKMetricRequest;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SDKMetricRequest {
    public final Label a;
    public final boolean b;
    public final String c;
    public final long d;

    public SDKMetricRequest(@Json(name = "Labels") @NotNull Label label, @Json(name = "IsError") boolean z, @Json(name = "Name") @NotNull String str, @Json(name = "Duration") long j) {
        label.getClass();
        str.getClass();
        this.a = label;
        this.b = z;
        this.c = str;
        this.d = j;
    }

    @NotNull
    public final SDKMetricRequest copy(@Json(name = "Labels") @NotNull Label labels, @Json(name = "IsError") boolean isError, @Json(name = "Name") @NotNull String metricName, @Json(name = "Duration") long duration) {
        labels.getClass();
        metricName.getClass();
        return new SDKMetricRequest(labels, isError, metricName, duration);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SDKMetricRequest)) {
            return false;
        }
        SDKMetricRequest sDKMetricRequest = (SDKMetricRequest) obj;
        return Intrinsics.b(this.a, sDKMetricRequest.a) && this.b == sDKMetricRequest.b && Intrinsics.b(this.c, sDKMetricRequest.c) && this.d == sDKMetricRequest.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC3008a0.a(this.c, qub.a(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SDKMetricRequest(labels=");
        sb.append(this.a);
        sb.append(", isError=");
        sb.append(this.b);
        sb.append(", metricName=");
        sb.append(this.c);
        sb.append(", duration=");
        return js1.j(sb, this.d, ')');
    }
}
