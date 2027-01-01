package io.adjoe.passkey.api;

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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"Lio/adjoe/passkey/api/LoginFinishRequest;", "", "", "sessionId", "advertiserUserId", "Lio/adjoe/utils/joshi/RawJson;", "loginResponseJson", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "copy-lll19KU", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/passkey/api/LoginFinishRequest;", "copy", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LoginFinishRequest {
    public final String a;
    public final String b;
    public final String c;

    public LoginFinishRequest(@Json(name = "SessionUUID") String str, @Json(name = "AdvertiserUserUUID") String str2, @Json(name = "WebauthnRequest") String str3, DefaultConstructorMarker defaultConstructorMarker) {
        str.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-lll19KU, reason: not valid java name */
    public final LoginFinishRequest m667copylll19KU(@Json(name = "SessionUUID") @NotNull String sessionId, @Json(name = "AdvertiserUserUUID") @Nullable String advertiserUserId, @Json(name = "WebauthnRequest") @NotNull String loginResponseJson) {
        sessionId.getClass();
        loginResponseJson.getClass();
        return new LoginFinishRequest(sessionId, advertiserUserId, loginResponseJson, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginFinishRequest)) {
            return false;
        }
        LoginFinishRequest loginFinishRequest = (LoginFinishRequest) obj;
        return Intrinsics.b(this.a, loginFinishRequest.a) && Intrinsics.b(this.b, loginFinishRequest.b) && Intrinsics.b(this.c, loginFinishRequest.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "LoginFinishRequest(sessionId=" + this.a + ", advertiserUserId=" + this.b + ", loginResponseJson=" + ((Object) RawJson.m689toStringimpl(this.c)) + ')';
    }
}
