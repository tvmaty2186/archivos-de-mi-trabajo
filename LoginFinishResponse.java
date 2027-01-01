package io.adjoe.passkey.api;

import defpackage.ij6;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/adjoe/passkey/api/LoginFinishResponse;", "", "", "message", "rewardsConnectId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/passkey/api/LoginFinishResponse;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LoginFinishResponse {
    public final String a;
    public final String b;

    public LoginFinishResponse(@Nullable String str, @Json(name = "RewardsConnectUUID") @Nullable String str2) {
        this.a = str;
        this.b = str2;
    }

    @NotNull
    public final LoginFinishResponse copy(@Nullable String message, @Json(name = "RewardsConnectUUID") @Nullable String rewardsConnectId) {
        return new LoginFinishResponse(message, rewardsConnectId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginFinishResponse)) {
            return false;
        }
        LoginFinishResponse loginFinishResponse = (LoginFinishResponse) obj;
        return Intrinsics.b(this.a, loginFinishResponse.a) && Intrinsics.b(this.b, loginFinishResponse.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoginFinishResponse(message=");
        sb.append(this.a);
        sb.append(", rewardsConnectId=");
        return ij6.i(')', this.b, sb);
    }
}
