package com.crazymaple.eventtracking;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\f¨\u0006'"}, d2 = {"Lcom/crazymaple/eventtracking/ApmSingleReportData;", "", "", "eventId", "", "accepted", ErrorResponseData.JSON_ERROR_CODE, NotificationCompat.CATEGORY_STATUS, ErrorResponseData.JSON_ERROR_MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/crazymaple/eventtracking/ApmSingleReportData;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEventId", "b", "Ljava/lang/Boolean;", "getAccepted", "c", "getErrorCode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getStatus", "e", "getErrorMessage", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ApmSingleReportData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String eventId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Boolean accepted;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String errorCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String status;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String errorMessage;

    public ApmSingleReportData(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.eventId = str;
        this.accepted = bool;
        this.errorCode = str2;
        this.status = str3;
        this.errorMessage = str4;
    }

    public static /* synthetic */ ApmSingleReportData copy$default(ApmSingleReportData apmSingleReportData, String str, Boolean bool, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = apmSingleReportData.eventId;
        }
        if ((i2 & 2) != 0) {
            bool = apmSingleReportData.accepted;
        }
        if ((i2 & 4) != 0) {
            str2 = apmSingleReportData.errorCode;
        }
        if ((i2 & 8) != 0) {
            str3 = apmSingleReportData.status;
        }
        if ((i2 & 16) != 0) {
            str4 = apmSingleReportData.errorMessage;
        }
        String str5 = str4;
        String str6 = str2;
        return apmSingleReportData.copy(str, bool, str6, str3, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventId() {
        return this.eventId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getAccepted() {
        return this.accepted;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final ApmSingleReportData copy(@Nullable String eventId, @Nullable Boolean accepted, @Nullable String errorCode, @Nullable String status, @Nullable String errorMessage) {
        return new ApmSingleReportData(eventId, accepted, errorCode, status, errorMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApmSingleReportData)) {
            return false;
        }
        ApmSingleReportData apmSingleReportData = (ApmSingleReportData) other;
        return Intrinsics.b(this.eventId, apmSingleReportData.eventId) && Intrinsics.b(this.accepted, apmSingleReportData.accepted) && Intrinsics.b(this.errorCode, apmSingleReportData.errorCode) && Intrinsics.b(this.status, apmSingleReportData.status) && Intrinsics.b(this.errorMessage, apmSingleReportData.errorMessage);
    }

    @Nullable
    public final Boolean getAccepted() {
        return this.accepted;
    }

    @Nullable
    public final String getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final String getEventId() {
        return this.eventId;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.eventId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.accepted;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.errorCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.errorMessage;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ApmSingleReportData(eventId=");
        sb.append(this.eventId);
        sb.append(", accepted=");
        sb.append(this.accepted);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", errorMessage=");
        return ij6.i(')', this.errorMessage, sb);
    }
}
