package io.adjoe.logging.backend.dto;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/adjoe/logging/backend/dto/BatchSDKLogsRequest;", "", "Lio/adjoe/logging/backend/dto/SDKMetaDataRequest;", TtmlNode.TAG_METADATA, "Lio/adjoe/logging/backend/dto/SDKLogRequest;", "logs", "<init>", "(Lio/adjoe/logging/backend/dto/SDKMetaDataRequest;Lio/adjoe/logging/backend/dto/SDKLogRequest;)V", "copy", "(Lio/adjoe/logging/backend/dto/SDKMetaDataRequest;Lio/adjoe/logging/backend/dto/SDKLogRequest;)Lio/adjoe/logging/backend/dto/BatchSDKLogsRequest;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class BatchSDKLogsRequest {
    public final SDKMetaDataRequest a;
    public final SDKLogRequest b;

    public BatchSDKLogsRequest(@Json(name = "Metadata") @NotNull SDKMetaDataRequest sDKMetaDataRequest, @Json(name = "Logs") @NotNull SDKLogRequest sDKLogRequest) {
        sDKMetaDataRequest.getClass();
        sDKLogRequest.getClass();
        this.a = sDKMetaDataRequest;
        this.b = sDKLogRequest;
    }

    @NotNull
    public final BatchSDKLogsRequest copy(@Json(name = "Metadata") @NotNull SDKMetaDataRequest metadata, @Json(name = "Logs") @NotNull SDKLogRequest logs) {
        metadata.getClass();
        logs.getClass();
        return new BatchSDKLogsRequest(metadata, logs);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatchSDKLogsRequest)) {
            return false;
        }
        BatchSDKLogsRequest batchSDKLogsRequest = (BatchSDKLogsRequest) obj;
        return Intrinsics.b(this.a, batchSDKLogsRequest.a) && Intrinsics.b(this.b, batchSDKLogsRequest.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BatchSDKLogsRequest(metadata=" + this.a + ", logs=" + this.b + ')';
    }
}
