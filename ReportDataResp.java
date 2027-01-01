package com.newleaf.app.android.victor.profile.report;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.qub;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/newleaf/app/android/victor/profile/report/ReportDataResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "reportTypes", "", "Lcom/newleaf/app/android/victor/profile/report/ReportTypeBean;", "<init>", "(Ljava/util/List;)V", "getReportTypes", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReportDataResp extends BaseBean {

    @SerializedName("report_types")
    @NotNull
    private final List<ReportTypeBean> reportTypes;

    public ReportDataResp(List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.INSTANCE : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReportDataResp copy$default(ReportDataResp reportDataResp, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = reportDataResp.reportTypes;
        }
        return reportDataResp.copy(list);
    }

    @NotNull
    public final List<ReportTypeBean> component1() {
        return this.reportTypes;
    }

    @NotNull
    public final ReportDataResp copy(@NotNull List<ReportTypeBean> reportTypes) {
        reportTypes.getClass();
        return new ReportDataResp(reportTypes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ReportDataResp) && Intrinsics.b(this.reportTypes, ((ReportDataResp) other).reportTypes);
    }

    @NotNull
    public final List<ReportTypeBean> getReportTypes() {
        return this.reportTypes;
    }

    public int hashCode() {
        return this.reportTypes.hashCode();
    }

    @NotNull
    public String toString() {
        return qub.g("ReportDataResp(reportTypes=", ")", this.reportTypes);
    }

    public ReportDataResp(@NotNull List<ReportTypeBean> list) {
        list.getClass();
        this.reportTypes = list;
    }

    public ReportDataResp() {
        this(null, 1, null);
    }
}
