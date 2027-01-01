package io.adjoe.monitoring.model;

import defpackage.qub;
import defpackage.y02;
import io.adjoe.foundation.AbstractC3008a0;
import io.adjoe.joshi.JsonClass;
import io.adjoe.utils.Time;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/adjoe/monitoring/model/MetricRecord;", "", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MetricRecord {
    public final String a;
    public final String b;
    public final long c;
    public final boolean d;
    public final Time e;

    public MetricRecord(String str, String str2, long j, boolean z, Time time) {
        str.getClass();
        str2.getClass();
        time.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = z;
        this.e = time;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetricRecord)) {
            return false;
        }
        MetricRecord metricRecord = (MetricRecord) obj;
        return Intrinsics.b(this.a, metricRecord.a) && Intrinsics.b(this.b, metricRecord.b) && this.c == metricRecord.c && this.d == metricRecord.d && Intrinsics.b(this.e, metricRecord.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + qub.a(y02.c(AbstractC3008a0.a(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        return "MetricRecord(id=" + this.a + ", name=" + this.b + ", durationNanos=" + this.c + ", isError=" + this.d + ", timestamp=" + this.e + ')';
    }
}
