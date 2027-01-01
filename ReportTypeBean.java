package com.newleaf.app.android.victor.profile.report;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/profile/report/ReportTypeBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "reportId", "", "content", "", "other", "", "<init>", "(ILjava/lang/String;Z)V", "getReportId", "()I", "getContent", "()Ljava/lang/String;", "getOther", "()Z", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReportTypeBean extends BaseBean {

    @Nullable
    private final String content;
    private final boolean other;
    private final int reportId;

    public /* synthetic */ ReportTypeBean(int i2, String str, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? false : z);
    }

    public static /* synthetic */ ReportTypeBean copy$default(ReportTypeBean reportTypeBean, int i2, String str, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = reportTypeBean.reportId;
        }
        if ((i3 & 2) != 0) {
            str = reportTypeBean.content;
        }
        if ((i3 & 4) != 0) {
            z = reportTypeBean.other;
        }
        return reportTypeBean.copy(i2, str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getReportId() {
        return this.reportId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getOther() {
        return this.other;
    }

    @NotNull
    public final ReportTypeBean copy(int reportId, @Nullable String content, boolean other) {
        return new ReportTypeBean(reportId, content, other);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportTypeBean)) {
            return false;
        }
        ReportTypeBean reportTypeBean = (ReportTypeBean) other;
        return this.reportId == reportTypeBean.reportId && Intrinsics.b(this.content, reportTypeBean.content) && this.other == reportTypeBean.other;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final boolean getOther() {
        return this.other;
    }

    public final int getReportId() {
        return this.reportId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.reportId) * 31;
        String str = this.content;
        return Boolean.hashCode(this.other) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.reportId;
        String str = this.content;
        return js1.l(dv9.n(i2, "ReportTypeBean(reportId=", ", content=", str, ", other="), this.other, ")");
    }

    public ReportTypeBean(int i2, @Nullable String str, boolean z) {
        this.reportId = i2;
        this.content = str;
        this.other = z;
    }

    public ReportTypeBean() {
        this(0, null, false, 7, null);
    }
}
