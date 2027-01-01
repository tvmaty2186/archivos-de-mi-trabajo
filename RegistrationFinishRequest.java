package io.adjoe.passkey.api;

import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import io.adjoe.foundation.AbstractC3008a0;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import io.adjoe.utils.joshi.RawJson;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ=\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"Lio/adjoe/passkey/api/RegistrationFinishRequest;", "", "", "rewardsConnectId", "sessionId", "Lio/adjoe/utils/joshi/RawJson;", "registrationResponseJson", "userId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "copy-1BeJD1M", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/passkey/api/RegistrationFinishRequest;", "copy", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RegistrationFinishRequest {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public RegistrationFinishRequest(@Json(name = "RewardsConnectUUID") String str, @Json(name = "SessionUUID") String str2, @Json(name = "WebauthnRequest") String str3, @Json(name = "UserUUID") String str4, DefaultConstructorMarker defaultConstructorMarker) {
        qub.D(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-1BeJD1M, reason: not valid java name */
    public final RegistrationFinishRequest m668copy1BeJD1M(@Json(name = "RewardsConnectUUID") @NotNull String rewardsConnectId, @Json(name = "SessionUUID") @NotNull String sessionId, @Json(name = "WebauthnRequest") @NotNull String registrationResponseJson, @Json(name = "UserUUID") @Nullable String userId) {
        rewardsConnectId.getClass();
        sessionId.getClass();
        registrationResponseJson.getClass();
        return new RegistrationFinishRequest(rewardsConnectId, sessionId, registrationResponseJson, userId, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegistrationFinishRequest)) {
            return false;
        }
        RegistrationFinishRequest registrationFinishRequest = (RegistrationFinishRequest) obj;
        return Intrinsics.b(this.a, registrationFinishRequest.a) && Intrinsics.b(this.b, registrationFinishRequest.b) && Intrinsics.b(this.c, registrationFinishRequest.c) && Intrinsics.b(this.d, registrationFinishRequest.d);
    }

    public final int hashCode() {
        int iD = y02.d(AbstractC3008a0.a(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        String str = this.d;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RegistrationFinishRequest(rewardsConnectId=");
        sb.append(this.a);
        sb.append(", sessionId=");
        sb.append(this.b);
        sb.append(", registrationResponseJson=");
        sb.append((Object) RawJson.m689toStringimpl(this.c));
        sb.append(", userId=");
        return ij6.i(')', this.d, sb);
    }
}
