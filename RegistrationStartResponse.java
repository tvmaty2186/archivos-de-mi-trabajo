package io.adjoe.passkey.api;

import defpackage.ij6;
import defpackage.y02;
import io.adjoe.foundation.AbstractC3008a0;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJB\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/passkey/api/RegistrationStartResponse;", "", "", "isAlreadyRegistered", "Lio/adjoe/passkey/api/RequestOptions;", "options", "", "rewardsConnectId", "sdkAppName", "sessionId", "<init>", "(ZLio/adjoe/passkey/api/RequestOptions;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(ZLio/adjoe/passkey/api/RequestOptions;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/passkey/api/RegistrationStartResponse;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RegistrationStartResponse {
    public final boolean a;
    public final RequestOptions b;
    public final String c;
    public final String d;
    public final String e;

    public RegistrationStartResponse(@Json(name = "IsAlreadyRegistered") boolean z, @Json(name = "Options") @NotNull RequestOptions requestOptions, @Json(name = "RewardsConnectUUID") @NotNull String str, @Json(name = "SdkAppName") @NotNull String str2, @Json(name = "SessionUUID") @NotNull String str3) {
        requestOptions.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = z;
        this.b = requestOptions;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @NotNull
    public final RegistrationStartResponse copy(@Json(name = "IsAlreadyRegistered") boolean isAlreadyRegistered, @Json(name = "Options") @NotNull RequestOptions options, @Json(name = "RewardsConnectUUID") @NotNull String rewardsConnectId, @Json(name = "SdkAppName") @NotNull String sdkAppName, @Json(name = "SessionUUID") @NotNull String sessionId) {
        options.getClass();
        rewardsConnectId.getClass();
        sdkAppName.getClass();
        sessionId.getClass();
        return new RegistrationStartResponse(isAlreadyRegistered, options, rewardsConnectId, sdkAppName, sessionId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegistrationStartResponse)) {
            return false;
        }
        RegistrationStartResponse registrationStartResponse = (RegistrationStartResponse) obj;
        return this.a == registrationStartResponse.a && Intrinsics.b(this.b, registrationStartResponse.b) && Intrinsics.b(this.c, registrationStartResponse.c) && Intrinsics.b(this.d, registrationStartResponse.d) && Intrinsics.b(this.e, registrationStartResponse.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC3008a0.a(this.d, AbstractC3008a0.a(this.c, y02.d(Boolean.hashCode(this.a) * 31, 31, this.b.a), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RegistrationStartResponse(isAlreadyRegistered=");
        sb.append(this.a);
        sb.append(", options=");
        sb.append(this.b);
        sb.append(", rewardsConnectId=");
        sb.append(this.c);
        sb.append(", sdkAppName=");
        sb.append(this.d);
        sb.append(", sessionId=");
        return ij6.i(')', this.e, sb);
    }
}
