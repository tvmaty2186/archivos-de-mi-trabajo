package com.cms.ad.sdk.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/cms/ad/sdk/api/UserInfo;", "", "userId", "", "userType", "Lcom/cms/ad/sdk/api/Const$UserType;", "<init>", "(Ljava/lang/String;Lcom/cms/ad/sdk/api/Const$UserType;)V", "getUserId", "()Ljava/lang/String;", "getUserType", "()Lcom/cms/ad/sdk/api/Const$UserType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UserInfo {

    @NotNull
    private final String userId;

    @NotNull
    private final Const.UserType userType;

    public UserInfo(@NotNull String str, @NotNull Const.UserType userType) {
        str.getClass();
        userType.getClass();
        this.userId = str;
        this.userType = userType;
    }

    public static /* synthetic */ UserInfo copy$default(UserInfo userInfo, String str, Const.UserType userType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = userInfo.userId;
        }
        if ((i2 & 2) != 0) {
            userType = userInfo.userType;
        }
        return userInfo.copy(str, userType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Const.UserType getUserType() {
        return this.userType;
    }

    @NotNull
    public final UserInfo copy(@NotNull String userId, @NotNull Const.UserType userType) {
        userId.getClass();
        userType.getClass();
        return new UserInfo(userId, userType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) other;
        return Intrinsics.b(this.userId, userInfo.userId) && this.userType == userInfo.userType;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    public final Const.UserType getUserType() {
        return this.userType;
    }

    public int hashCode() {
        return this.userType.hashCode() + (this.userId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "UserInfo(userId=" + this.userId + ", userType=" + this.userType + ')';
    }
}
