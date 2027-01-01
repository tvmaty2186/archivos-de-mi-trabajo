package com.aliyun.sls.android.ot.logs;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum LogLevel {
    UNDEFINED_SEVERITY_NUMBER(0),
    TRACE(1),
    DEBUG(5),
    INFO(9),
    WARN(13),
    ERROR(17),
    FATAL(21);

    private final int severityNumber;

    LogLevel(int i2) {
        this.severityNumber = i2;
    }

    public String getSeverityNumber() {
        int i2 = this.severityNumber;
        if (i2 == 1) {
            return "SEVERITY_NUMBER_TRACE";
        }
        if (i2 == 5) {
            return "SEVERITY_NUMBER_DEBUG";
        }
        if (i2 == 9) {
            return "SEVERITY_NUMBER_INFO";
        }
        if (i2 == 13) {
            return "SEVERITY_NUMBER_WARN";
        }
        if (i2 != 17) {
            return i2 != 21 ? "UNDEFINED_SEVERITY_NUMBER" : "SEVERITY_NUMBER_FATAL";
        }
        return "SEVERITY_NUMBER_ERROR";
    }
}
