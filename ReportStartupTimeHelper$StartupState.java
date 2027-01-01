package com.newleaf.app.android.victor.common;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"com/newleaf/app/android/victor/common/ReportStartupTimeHelper$StartupState", "", "Lcom/newleaf/app/android/victor/common/ReportStartupTimeHelper$StartupState;", "IDLE", "STARTED", "TIMEOUT", "FINISHED", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
final class ReportStartupTimeHelper$StartupState {
    public static final ReportStartupTimeHelper$StartupState FINISHED;
    public static final ReportStartupTimeHelper$StartupState IDLE;
    public static final ReportStartupTimeHelper$StartupState STARTED;
    public static final ReportStartupTimeHelper$StartupState TIMEOUT;
    public static final /* synthetic */ ReportStartupTimeHelper$StartupState[] a;
    public static final /* synthetic */ EnumEntries b;

    static {
        ReportStartupTimeHelper$StartupState reportStartupTimeHelper$StartupState = new ReportStartupTimeHelper$StartupState("IDLE", 0);
        IDLE = reportStartupTimeHelper$StartupState;
        ReportStartupTimeHelper$StartupState reportStartupTimeHelper$StartupState2 = new ReportStartupTimeHelper$StartupState("STARTED", 1);
        STARTED = reportStartupTimeHelper$StartupState2;
        ReportStartupTimeHelper$StartupState reportStartupTimeHelper$StartupState3 = new ReportStartupTimeHelper$StartupState("TIMEOUT", 2);
        TIMEOUT = reportStartupTimeHelper$StartupState3;
        ReportStartupTimeHelper$StartupState reportStartupTimeHelper$StartupState4 = new ReportStartupTimeHelper$StartupState("FINISHED", 3);
        FINISHED = reportStartupTimeHelper$StartupState4;
        ReportStartupTimeHelper$StartupState[] reportStartupTimeHelper$StartupStateArr = {reportStartupTimeHelper$StartupState, reportStartupTimeHelper$StartupState2, reportStartupTimeHelper$StartupState3, reportStartupTimeHelper$StartupState4};
        a = reportStartupTimeHelper$StartupStateArr;
        b = kotlin.enums.a.a(reportStartupTimeHelper$StartupStateArr);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return b;
    }

    public static ReportStartupTimeHelper$StartupState valueOf(String str) {
        return (ReportStartupTimeHelper$StartupState) Enum.valueOf(ReportStartupTimeHelper$StartupState.class, str);
    }

    public static ReportStartupTimeHelper$StartupState[] values() {
        return (ReportStartupTimeHelper$StartupState[]) a.clone();
    }
}
