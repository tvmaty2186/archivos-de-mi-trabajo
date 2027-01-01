package io.adjoe.logging.backend.dto;

import defpackage.do3;
import defpackage.ij6;
import io.adjoe.foundation.AbstractC3008a0;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0086\u0001\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00022\b\b\u0003\u0010\t\u001a\u00020\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/adjoe/logging/backend/dto/SDKMetaDataRequest;", "", "", "sdkHash", "wrapper", "sdkVersion", "osVersion", "platform", "appID", "deviceModel", "userUUID", "externalUserUUID", "rewardsConnectUUID", "deviceID", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/logging/backend/dto/SDKMetaDataRequest;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SDKMetaDataRequest {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3082i;
    public final String j;
    public final String k;

    public SDKMetaDataRequest(@Json(name = "SDKHash") @NotNull String str, @Json(name = "Wrapper") @NotNull String str2, @Json(name = "SDKVersion") @NotNull String str3, @Json(name = "OSVersion") @NotNull String str4, @Json(name = "Platform") @NotNull String str5, @Json(name = "AppID") @NotNull String str6, @Json(name = "DeviceModel") @NotNull String str7, @Json(name = "UserUUID") @Nullable String str8, @Json(name = "ExternalUserUUID") @Nullable String str9, @Json(name = "RewardsConnectUUID") @Nullable String str10, @Json(name = "DeviceID") @Nullable String str11) {
        do3.r(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.f3081h = str8;
        this.f3082i = str9;
        this.j = str10;
        this.k = str11;
    }

    @NotNull
    public final SDKMetaDataRequest copy(@Json(name = "SDKHash") @NotNull String sdkHash, @Json(name = "Wrapper") @NotNull String wrapper, @Json(name = "SDKVersion") @NotNull String sdkVersion, @Json(name = "OSVersion") @NotNull String osVersion, @Json(name = "Platform") @NotNull String platform, @Json(name = "AppID") @NotNull String appID, @Json(name = "DeviceModel") @NotNull String deviceModel, @Json(name = "UserUUID") @Nullable String userUUID, @Json(name = "ExternalUserUUID") @Nullable String externalUserUUID, @Json(name = "RewardsConnectUUID") @Nullable String rewardsConnectUUID, @Json(name = "DeviceID") @Nullable String deviceID) {
        do3.r(sdkHash, wrapper, sdkVersion, osVersion, platform);
        appID.getClass();
        deviceModel.getClass();
        return new SDKMetaDataRequest(sdkHash, wrapper, sdkVersion, osVersion, platform, appID, deviceModel, userUUID, externalUserUUID, rewardsConnectUUID, deviceID);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SDKMetaDataRequest)) {
            return false;
        }
        SDKMetaDataRequest sDKMetaDataRequest = (SDKMetaDataRequest) obj;
        return Intrinsics.b(this.a, sDKMetaDataRequest.a) && Intrinsics.b(this.b, sDKMetaDataRequest.b) && Intrinsics.b(this.c, sDKMetaDataRequest.c) && Intrinsics.b(this.d, sDKMetaDataRequest.d) && Intrinsics.b(this.e, sDKMetaDataRequest.e) && Intrinsics.b(this.f, sDKMetaDataRequest.f) && Intrinsics.b(this.g, sDKMetaDataRequest.g) && Intrinsics.b(this.f3081h, sDKMetaDataRequest.f3081h) && Intrinsics.b(this.f3082i, sDKMetaDataRequest.f3082i) && Intrinsics.b(this.j, sDKMetaDataRequest.j) && Intrinsics.b(this.k, sDKMetaDataRequest.k);
    }

    public final int hashCode() {
        int iA = AbstractC3008a0.a(this.g, AbstractC3008a0.a(this.f, AbstractC3008a0.a(this.e, AbstractC3008a0.a(this.d, AbstractC3008a0.a(this.c, AbstractC3008a0.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31);
        String str = this.f3081h;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f3082i;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SDKMetaDataRequest(sdkHash=");
        sb.append(this.a);
        sb.append(", wrapper=");
        sb.append(this.b);
        sb.append(", sdkVersion=");
        sb.append(this.c);
        sb.append(", osVersion=");
        sb.append(this.d);
        sb.append(", platform=");
        sb.append(this.e);
        sb.append(", appID=");
        sb.append(this.f);
        sb.append(", deviceModel=");
        sb.append(this.g);
        sb.append(", userUUID=");
        sb.append(this.f3081h);
        sb.append(", externalUserUUID=");
        sb.append(this.f3082i);
        sb.append(", rewardsConnectUUID=");
        sb.append(this.j);
        sb.append(", deviceID=");
        return ij6.i(')', this.k, sb);
    }
}
