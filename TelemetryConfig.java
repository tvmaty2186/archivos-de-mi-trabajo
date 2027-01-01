package io.adjoe.sdk;

import defpackage.ij6;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/adjoe/sdk/TelemetryConfig;", "", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class TelemetryConfig {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Integer e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3088h;

    public TelemetryConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Integer num, String str, String str2, String str3) {
        this.a = bool;
        this.b = bool2;
        this.c = bool3;
        this.d = bool4;
        this.e = num;
        this.f = str;
        this.g = str2;
        this.f3088h = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TelemetryConfig)) {
            return false;
        }
        TelemetryConfig telemetryConfig = (TelemetryConfig) obj;
        return Intrinsics.b(this.a, telemetryConfig.a) && Intrinsics.b(this.b, telemetryConfig.b) && Intrinsics.b(this.c, telemetryConfig.c) && Intrinsics.b(this.d, telemetryConfig.d) && Intrinsics.b(this.e, telemetryConfig.e) && Intrinsics.b(this.f, telemetryConfig.f) && Intrinsics.b(this.g, telemetryConfig.g) && Intrinsics.b(this.f3088h, telemetryConfig.f3088h);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.c;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.d;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f3088h;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TelemetryConfig(enableSDKMetrics=");
        sb.append(this.a);
        sb.append(", enableSDKLogs=");
        sb.append(this.b);
        sb.append(", enableSoftwareLogging=");
        sb.append(this.c);
        sb.append(", enableForceSendLogsEscalation=");
        sb.append(this.d);
        sb.append(", stackTraceMaxDepth=");
        sb.append(this.e);
        sb.append(", minimalLogsLevel=");
        sb.append(this.f);
        sb.append(", minimalEscalationLogsLevel=");
        sb.append(this.g);
        sb.append(", logsPublicKey=");
        return ij6.i(')', this.f3088h, sb);
    }
}
