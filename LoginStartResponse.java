package io.adjoe.passkey.api;

import defpackage.ij6;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/adjoe/passkey/api/LoginStartResponse;", "", "Lio/adjoe/passkey/api/RequestOptions;", "options", "", "sessionId", "<init>", "(Lio/adjoe/passkey/api/RequestOptions;Ljava/lang/String;)V", "copy", "(Lio/adjoe/passkey/api/RequestOptions;Ljava/lang/String;)Lio/adjoe/passkey/api/LoginStartResponse;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LoginStartResponse {
    public final RequestOptions a;
    public final String b;

    public LoginStartResponse(@Json(name = "Options") @NotNull RequestOptions requestOptions, @Json(name = "SessionUUID") @NotNull String str) {
        requestOptions.getClass();
        str.getClass();
        this.a = requestOptions;
        this.b = str;
    }

    @NotNull
    public final LoginStartResponse copy(@Json(name = "Options") @NotNull RequestOptions options, @Json(name = "SessionUUID") @NotNull String sessionId) {
        options.getClass();
        sessionId.getClass();
        return new LoginStartResponse(options, sessionId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginStartResponse)) {
            return false;
        }
        LoginStartResponse loginStartResponse = (LoginStartResponse) obj;
        return Intrinsics.b(this.a, loginStartResponse.a) && Intrinsics.b(this.b, loginStartResponse.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoginStartResponse(options=");
        sb.append(this.a);
        sb.append(", sessionId=");
        return ij6.i(')', this.b, sb);
    }
}
