package com.crazymaple.apm.runtime.incident;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"com/crazymaple/apm/runtime/incident/ApmLagReportPipeline$Admission", "", "Lcom/crazymaple/apm/runtime/incident/ApmLagReportPipeline$Admission;", "ADMITTED", "DUPLICATE", "DAILY_LIMIT", "observability-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class ApmLagReportPipeline$Admission {
    public static final ApmLagReportPipeline$Admission ADMITTED;
    public static final ApmLagReportPipeline$Admission DAILY_LIMIT;
    public static final ApmLagReportPipeline$Admission DUPLICATE;
    public static final /* synthetic */ ApmLagReportPipeline$Admission[] a;
    public static final /* synthetic */ EnumEntries b;

    static {
        ApmLagReportPipeline$Admission apmLagReportPipeline$Admission = new ApmLagReportPipeline$Admission("ADMITTED", 0);
        ADMITTED = apmLagReportPipeline$Admission;
        ApmLagReportPipeline$Admission apmLagReportPipeline$Admission2 = new ApmLagReportPipeline$Admission("DUPLICATE", 1);
        DUPLICATE = apmLagReportPipeline$Admission2;
        ApmLagReportPipeline$Admission apmLagReportPipeline$Admission3 = new ApmLagReportPipeline$Admission("DAILY_LIMIT", 2);
        DAILY_LIMIT = apmLagReportPipeline$Admission3;
        ApmLagReportPipeline$Admission[] apmLagReportPipeline$AdmissionArr = {apmLagReportPipeline$Admission, apmLagReportPipeline$Admission2, apmLagReportPipeline$Admission3};
        a = apmLagReportPipeline$AdmissionArr;
        b = kotlin.enums.a.a(apmLagReportPipeline$AdmissionArr);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return b;
    }

    public static ApmLagReportPipeline$Admission valueOf(String str) {
        return (ApmLagReportPipeline$Admission) Enum.valueOf(ApmLagReportPipeline$Admission.class, str);
    }

    public static ApmLagReportPipeline$Admission[] values() {
        return (ApmLagReportPipeline$Admission[]) a.clone();
    }
}
