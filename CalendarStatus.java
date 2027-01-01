package com.newleaf.app.android.victor.notice.calendar;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0002\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/newleaf/app/android/victor/notice/calendar/CalendarStatus;", "", "value", "", "<init>", "(Ljava/lang/String;IJ)V", "ALREADY_EXIST", "SUCCESS", "PERMISSION_DENY", "FAIL", "PARAMETER_ERROR", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CalendarStatus {
    ALREADY_EXIST(-100),
    SUCCESS(0),
    PERMISSION_DENY(-101),
    FAIL(-102),
    PARAMETER_ERROR(-103);

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    private final long value;

    CalendarStatus(long j) {
        this.value = j;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: value, reason: from getter */
    public final long getValue() {
        return this.value;
    }
}
