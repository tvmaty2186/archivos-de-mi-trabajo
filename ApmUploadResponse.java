package com.crazymaple.eventtracking;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b7\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0084\u0001\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b(\u0010\u001cJ\u0010\u0010)\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b\u0005\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u0010\u001cR\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b=\u00107\u001a\u0004\b>\u0010\u001cR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010!R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010#R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010%¨\u0006H"}, d2 = {"Lcom/crazymaple/eventtracking/ApmUploadResponse;", "", "Lcom/crazymaple/eventtracking/ApmUploadResponseType;", "type", "", "isSuccessful", "", "httpCode", "", "httpMessage", "code", "message", "rawBody", "Lcom/crazymaple/eventtracking/ApmSingleReportData;", "singleData", "Lcom/crazymaple/eventtracking/ApmBatchReportData;", "batchData", "", "cause", "<init>", "(Lcom/crazymaple/eventtracking/ApmUploadResponseType;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/crazymaple/eventtracking/ApmSingleReportData;Lcom/crazymaple/eventtracking/ApmBatchReportData;Ljava/lang/Throwable;)V", "component1", "()Lcom/crazymaple/eventtracking/ApmUploadResponseType;", "component2", "()Z", "component3", "()Ljava/lang/Integer;", "component4", "()Ljava/lang/String;", "component5", "component6", "component7", "component8", "()Lcom/crazymaple/eventtracking/ApmSingleReportData;", "component9", "()Lcom/crazymaple/eventtracking/ApmBatchReportData;", "component10", "()Ljava/lang/Throwable;", "copy", "(Lcom/crazymaple/eventtracking/ApmUploadResponseType;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/crazymaple/eventtracking/ApmSingleReportData;Lcom/crazymaple/eventtracking/ApmBatchReportData;Ljava/lang/Throwable;)Lcom/crazymaple/eventtracking/ApmUploadResponse;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/crazymaple/eventtracking/ApmUploadResponseType;", "getType", "b", "Z", "c", "Ljava/lang/Integer;", "getHttpCode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "getHttpMessage", "e", "getCode", "f", "getMessage", "g", "getRawBody", "h", "Lcom/crazymaple/eventtracking/ApmSingleReportData;", "getSingleData", "i", "Lcom/crazymaple/eventtracking/ApmBatchReportData;", "getBatchData", "j", "Ljava/lang/Throwable;", "getCause", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ApmUploadResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ApmUploadResponseType type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean isSuccessful;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Integer httpCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String httpMessage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Integer code;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String message;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String rawBody;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final ApmSingleReportData singleData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final ApmBatchReportData batchData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Throwable cause;

    public ApmUploadResponse(@NotNull ApmUploadResponseType apmUploadResponseType, boolean z, @Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable String str2, @Nullable String str3, @Nullable ApmSingleReportData apmSingleReportData, @Nullable ApmBatchReportData apmBatchReportData, @Nullable Throwable th) {
        apmUploadResponseType.getClass();
        this.type = apmUploadResponseType;
        this.isSuccessful = z;
        this.httpCode = num;
        this.httpMessage = str;
        this.code = num2;
        this.message = str2;
        this.rawBody = str3;
        this.singleData = apmSingleReportData;
        this.batchData = apmBatchReportData;
        this.cause = th;
    }

    public static /* synthetic */ ApmUploadResponse copy$default(ApmUploadResponse apmUploadResponse, ApmUploadResponseType apmUploadResponseType, boolean z, Integer num, String str, Integer num2, String str2, String str3, ApmSingleReportData apmSingleReportData, ApmBatchReportData apmBatchReportData, Throwable th, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            apmUploadResponseType = apmUploadResponse.type;
        }
        if ((i2 & 2) != 0) {
            z = apmUploadResponse.isSuccessful;
        }
        if ((i2 & 4) != 0) {
            num = apmUploadResponse.httpCode;
        }
        if ((i2 & 8) != 0) {
            str = apmUploadResponse.httpMessage;
        }
        if ((i2 & 16) != 0) {
            num2 = apmUploadResponse.code;
        }
        if ((i2 & 32) != 0) {
            str2 = apmUploadResponse.message;
        }
        if ((i2 & 64) != 0) {
            str3 = apmUploadResponse.rawBody;
        }
        if ((i2 & 128) != 0) {
            apmSingleReportData = apmUploadResponse.singleData;
        }
        if ((i2 & 256) != 0) {
            apmBatchReportData = apmUploadResponse.batchData;
        }
        if ((i2 & 512) != 0) {
            th = apmUploadResponse.cause;
        }
        ApmBatchReportData apmBatchReportData2 = apmBatchReportData;
        Throwable th2 = th;
        String str4 = str3;
        ApmSingleReportData apmSingleReportData2 = apmSingleReportData;
        Integer num3 = num2;
        String str5 = str2;
        return apmUploadResponse.copy(apmUploadResponseType, z, num, str, num3, str5, str4, apmSingleReportData2, apmBatchReportData2, th2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ApmUploadResponseType getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Throwable getCause() {
        return this.cause;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSuccessful() {
        return this.isSuccessful;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getHttpCode() {
        return this.httpCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHttpMessage() {
        return this.httpMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getCode() {
        return this.code;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRawBody() {
        return this.rawBody;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ApmSingleReportData getSingleData() {
        return this.singleData;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ApmBatchReportData getBatchData() {
        return this.batchData;
    }

    @NotNull
    public final ApmUploadResponse copy(@NotNull ApmUploadResponseType type, boolean isSuccessful, @Nullable Integer httpCode, @Nullable String httpMessage, @Nullable Integer code, @Nullable String message, @Nullable String rawBody, @Nullable ApmSingleReportData singleData, @Nullable ApmBatchReportData batchData, @Nullable Throwable cause) {
        type.getClass();
        return new ApmUploadResponse(type, isSuccessful, httpCode, httpMessage, code, message, rawBody, singleData, batchData, cause);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApmUploadResponse)) {
            return false;
        }
        ApmUploadResponse apmUploadResponse = (ApmUploadResponse) other;
        return this.type == apmUploadResponse.type && this.isSuccessful == apmUploadResponse.isSuccessful && Intrinsics.b(this.httpCode, apmUploadResponse.httpCode) && Intrinsics.b(this.httpMessage, apmUploadResponse.httpMessage) && Intrinsics.b(this.code, apmUploadResponse.code) && Intrinsics.b(this.message, apmUploadResponse.message) && Intrinsics.b(this.rawBody, apmUploadResponse.rawBody) && Intrinsics.b(this.singleData, apmUploadResponse.singleData) && Intrinsics.b(this.batchData, apmUploadResponse.batchData) && Intrinsics.b(this.cause, apmUploadResponse.cause);
    }

    @Nullable
    public final ApmBatchReportData getBatchData() {
        return this.batchData;
    }

    @Nullable
    public final Throwable getCause() {
        return this.cause;
    }

    @Nullable
    public final Integer getCode() {
        return this.code;
    }

    @Nullable
    public final Integer getHttpCode() {
        return this.httpCode;
    }

    @Nullable
    public final String getHttpMessage() {
        return this.httpMessage;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getRawBody() {
        return this.rawBody;
    }

    @Nullable
    public final ApmSingleReportData getSingleData() {
        return this.singleData;
    }

    @NotNull
    public final ApmUploadResponseType getType() {
        return this.type;
    }

    public int hashCode() {
        int iA = qub.a(this.type.hashCode() * 31, 31, this.isSuccessful);
        Integer num = this.httpCode;
        int iHashCode = (iA + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.httpMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.code;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rawBody;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ApmSingleReportData apmSingleReportData = this.singleData;
        int iHashCode6 = (iHashCode5 + (apmSingleReportData == null ? 0 : apmSingleReportData.hashCode())) * 31;
        ApmBatchReportData apmBatchReportData = this.batchData;
        int iHashCode7 = (iHashCode6 + (apmBatchReportData == null ? 0 : apmBatchReportData.hashCode())) * 31;
        Throwable th = this.cause;
        return iHashCode7 + (th != null ? th.hashCode() : 0);
    }

    public final boolean isSuccessful() {
        return this.isSuccessful;
    }

    @NotNull
    public String toString() {
        return "ApmUploadResponse(type=" + this.type + ", isSuccessful=" + this.isSuccessful + ", httpCode=" + this.httpCode + ", httpMessage=" + this.httpMessage + ", code=" + this.code + ", message=" + this.message + ", rawBody=" + this.rawBody + ", singleData=" + this.singleData + ", batchData=" + this.batchData + ", cause=" + this.cause + ')';
    }

    public /* synthetic */ ApmUploadResponse(ApmUploadResponseType apmUploadResponseType, boolean z, Integer num, String str, Integer num2, String str2, String str3, ApmSingleReportData apmSingleReportData, ApmBatchReportData apmBatchReportData, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(apmUploadResponseType, z, num, str, num2, str2, str3, (i2 & 128) != 0 ? null : apmSingleReportData, (i2 & 256) != 0 ? null : apmBatchReportData, (i2 & 512) != 0 ? null : th);
    }
}
