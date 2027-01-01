package io.adjoe.logging.backend.dto;

import defpackage.ij6;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0007\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/adjoe/logging/backend/dto/SDKLogRequest;", "", "", "algorithm", "logs", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/logging/backend/dto/SDKLogRequest;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SDKLogRequest {
    public final String a;
    public final String b;

    public SDKLogRequest(@Json(name = "Algorithm") @NotNull String str, @Json(name = "Data") @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    @NotNull
    public final SDKLogRequest copy(@Json(name = "Algorithm") @NotNull String algorithm, @Json(name = "Data") @NotNull String logs) {
        algorithm.getClass();
        logs.getClass();
        return new SDKLogRequest(algorithm, logs);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SDKLogRequest)) {
            return false;
        }
        SDKLogRequest sDKLogRequest = (SDKLogRequest) obj;
        return Intrinsics.b(this.a, sDKLogRequest.a) && Intrinsics.b(this.b, sDKLogRequest.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SDKLogRequest(algorithm=");
        sb.append(this.a);
        sb.append(", logs=");
        return ij6.i(')', this.b, sb);
    }
}
