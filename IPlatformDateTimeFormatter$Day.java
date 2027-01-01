package com.facebook.hermes.intl;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.gx8;
import defpackage.pp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformDateTimeFormatter$Day {
    NUMERIC,
    DIGIT2,
    UNDEFINED;

    public String getSkeleonSymbol() {
        int i2 = pp4.g[ordinal()];
        if (i2 == 1) {
            return DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D;
        }
        if (i2 == 2) {
            return "dd";
        }
        if (i2 == 3) {
            return "";
        }
        gx8.c();
        return null;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i2 = pp4.g[ordinal()];
        if (i2 == 1) {
            return "numeric";
        }
        if (i2 == 2) {
            return "2-digit";
        }
        if (i2 == 3) {
            return "";
        }
        gx8.c();
        return null;
    }
}
