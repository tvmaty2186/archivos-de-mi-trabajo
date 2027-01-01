package com.newleaf.app.android.victor.report.entity;

import defpackage.dv9;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class ReportRespon implements Serializable {
    public int code;
    public String message;

    public String toString() {
        StringBuilder sb = new StringBuilder("KissReportRespon{error_code=");
        sb.append(this.code);
        sb.append(", error_msg='");
        return dv9.l(sb, this.message, "'}");
    }
}
