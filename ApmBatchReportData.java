package com.crazymaple.eventtracking;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.ij6;
import defpackage.jl5;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J>\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010¨\u0006%"}, d2 = {"Lcom/crazymaple/eventtracking/ApmBatchReportData;", "", "", "acceptedCount", "rejectedCount", "validatedCount", "", "Lcom/crazymaple/eventtracking/ApmSingleReportData;", "results", "<init>", "(IIILjava/util/List;)V", "component1", "()I", "component2", "component3", "component4", "()Ljava/util/List;", "copy", "(IIILjava/util/List;)Lcom/crazymaple/eventtracking/ApmBatchReportData;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getAcceptedCount", "b", "getRejectedCount", "c", "getValidatedCount", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "getResults", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ApmBatchReportData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int acceptedCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int rejectedCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int validatedCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List results;

    public ApmBatchReportData(int i2, int i3, int i4, @NotNull List<ApmSingleReportData> list) {
        list.getClass();
        this.acceptedCount = i2;
        this.rejectedCount = i3;
        this.validatedCount = i4;
        this.results = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApmBatchReportData copy$default(ApmBatchReportData apmBatchReportData, int i2, int i3, int i4, List list, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = apmBatchReportData.acceptedCount;
        }
        if ((i5 & 2) != 0) {
            i3 = apmBatchReportData.rejectedCount;
        }
        if ((i5 & 4) != 0) {
            i4 = apmBatchReportData.validatedCount;
        }
        if ((i5 & 8) != 0) {
            list = apmBatchReportData.results;
        }
        return apmBatchReportData.copy(i2, i3, i4, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAcceptedCount() {
        return this.acceptedCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRejectedCount() {
        return this.rejectedCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getValidatedCount() {
        return this.validatedCount;
    }

    @NotNull
    public final List<ApmSingleReportData> component4() {
        return this.results;
    }

    @NotNull
    public final ApmBatchReportData copy(int acceptedCount, int rejectedCount, int validatedCount, @NotNull List<ApmSingleReportData> results) {
        results.getClass();
        return new ApmBatchReportData(acceptedCount, rejectedCount, validatedCount, results);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApmBatchReportData)) {
            return false;
        }
        ApmBatchReportData apmBatchReportData = (ApmBatchReportData) other;
        return this.acceptedCount == apmBatchReportData.acceptedCount && this.rejectedCount == apmBatchReportData.rejectedCount && this.validatedCount == apmBatchReportData.validatedCount && Intrinsics.b(this.results, apmBatchReportData.results);
    }

    public final int getAcceptedCount() {
        return this.acceptedCount;
    }

    public final int getRejectedCount() {
        return this.rejectedCount;
    }

    @NotNull
    public final List<ApmSingleReportData> getResults() {
        return this.results;
    }

    public final int getValidatedCount() {
        return this.validatedCount;
    }

    public int hashCode() {
        return this.results.hashCode() + ij6.d(this.validatedCount, ij6.d(this.rejectedCount, Integer.hashCode(this.acceptedCount) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ApmBatchReportData(acceptedCount=");
        sb.append(this.acceptedCount);
        sb.append(", rejectedCount=");
        sb.append(this.rejectedCount);
        sb.append(", validatedCount=");
        sb.append(this.validatedCount);
        sb.append(", results=");
        return jl5.k(sb, this.results, ')');
    }
}
