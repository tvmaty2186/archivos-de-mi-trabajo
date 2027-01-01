package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/ChangeUserResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "loginInfo", "Lcom/newleaf/app/android/victor/bean/UserInfo;", "<init>", "(Lcom/newleaf/app/android/victor/bean/UserInfo;)V", "getLoginInfo", "()Lcom/newleaf/app/android/victor/bean/UserInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChangeUserResp extends BaseBean {

    @Nullable
    private final UserInfo loginInfo;

    public ChangeUserResp(@Nullable UserInfo userInfo) {
        this.loginInfo = userInfo;
    }

    public static /* synthetic */ ChangeUserResp copy$default(ChangeUserResp changeUserResp, UserInfo userInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            userInfo = changeUserResp.loginInfo;
        }
        return changeUserResp.copy(userInfo);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserInfo getLoginInfo() {
        return this.loginInfo;
    }

    @NotNull
    public final ChangeUserResp copy(@Nullable UserInfo loginInfo) {
        return new ChangeUserResp(loginInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ChangeUserResp) && Intrinsics.b(this.loginInfo, ((ChangeUserResp) other).loginInfo);
    }

    @Nullable
    public final UserInfo getLoginInfo() {
        return this.loginInfo;
    }

    public int hashCode() {
        UserInfo userInfo = this.loginInfo;
        if (userInfo == null) {
            return 0;
        }
        return userInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChangeUserResp(loginInfo=" + this.loginInfo + ")";
    }
}
