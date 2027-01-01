package io.adjoe.sdk.connect.bridge;

import io.adjoe.joshi.JsonClass;
import io.adjoe.utils.Time;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/adjoe/sdk/connect/bridge/ApplicationClickInfo;", "", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ApplicationClickInfo {
    public final Time a;

    public ApplicationClickInfo(Time time) {
        time.getClass();
        this.a = time;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ApplicationClickInfo) && Intrinsics.b(this.a, ((ApplicationClickInfo) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ApplicationClickInfo(clickTime=" + this.a + ')';
    }
}
