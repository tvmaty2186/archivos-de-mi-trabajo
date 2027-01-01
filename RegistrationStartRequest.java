package io.adjoe.passkey.api;

import defpackage.ij6;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J4\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/adjoe/passkey/api/RegistrationStartRequest;", "", "", "userId", "externalUserId", "rewardsConnectId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/passkey/api/RegistrationStartRequest;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RegistrationStartRequest {
    public final String a;
    public final String b;
    public final String c;

    public RegistrationStartRequest(@Json(name = "UserUUID") @Nullable String str, @Json(name = "ExternalUserID") @Nullable String str2, @Json(name = "RewardsConnectUUID") @Nullable String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @NotNull
    public final RegistrationStartRequest copy(@Json(name = "UserUUID") @Nullable String userId, @Json(name = "ExternalUserID") @Nullable String externalUserId, @Json(name = "RewardsConnectUUID") @Nullable String rewardsConnectId) {
        return new RegistrationStartRequest(userId, externalUserId, rewardsConnectId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegistrationStartRequest)) {
            return false;
        }
        RegistrationStartRequest registrationStartRequest = (RegistrationStartRequest) obj;
        return Intrinsics.b(this.a, registrationStartRequest.a) && Intrinsics.b(this.b, registrationStartRequest.b) && Intrinsics.b(this.c, registrationStartRequest.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RegistrationStartRequest(userId=");
        sb.append(this.a);
        sb.append(", externalUserId=");
        sb.append(this.b);
        sb.append(", rewardsConnectId=");
        return ij6.i(')', this.c, sb);
    }

    public /* synthetic */ RegistrationStartRequest(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3);
    }
}
