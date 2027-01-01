package com.newleaf.app.android.victor.login.phone.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/login/phone/bean/BindPhoneResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "vipActivated", "Lcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;", "userInfo", "Lcom/newleaf/app/android/victor/bean/UserInfoDetail;", "<init>", "(Lcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;Lcom/newleaf/app/android/victor/bean/UserInfoDetail;)V", "getVipActivated", "()Lcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;", "getUserInfo", "()Lcom/newleaf/app/android/victor/bean/UserInfoDetail;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BindPhoneResp extends BaseBean {

    @SerializedName("user_info")
    @Nullable
    private final UserInfoDetail userInfo;

    @SerializedName("vip_activated")
    @Nullable
    private final SubScribeSuccessPopupInfo vipActivated;

    public /* synthetic */ BindPhoneResp(SubScribeSuccessPopupInfo subScribeSuccessPopupInfo, UserInfoDetail userInfoDetail, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : subScribeSuccessPopupInfo, (i2 & 2) != 0 ? null : userInfoDetail);
    }

    public static /* synthetic */ BindPhoneResp copy$default(BindPhoneResp bindPhoneResp, SubScribeSuccessPopupInfo subScribeSuccessPopupInfo, UserInfoDetail userInfoDetail, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            subScribeSuccessPopupInfo = bindPhoneResp.vipActivated;
        }
        if ((i2 & 2) != 0) {
            userInfoDetail = bindPhoneResp.userInfo;
        }
        return bindPhoneResp.copy(subScribeSuccessPopupInfo, userInfoDetail);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SubScribeSuccessPopupInfo getVipActivated() {
        return this.vipActivated;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UserInfoDetail getUserInfo() {
        return this.userInfo;
    }

    @NotNull
    public final BindPhoneResp copy(@Nullable SubScribeSuccessPopupInfo vipActivated, @Nullable UserInfoDetail userInfo) {
        return new BindPhoneResp(vipActivated, userInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BindPhoneResp)) {
            return false;
        }
        BindPhoneResp bindPhoneResp = (BindPhoneResp) other;
        return Intrinsics.b(this.vipActivated, bindPhoneResp.vipActivated) && Intrinsics.b(this.userInfo, bindPhoneResp.userInfo);
    }

    @Nullable
    public final UserInfoDetail getUserInfo() {
        return this.userInfo;
    }

    @Nullable
    public final SubScribeSuccessPopupInfo getVipActivated() {
        return this.vipActivated;
    }

    public int hashCode() {
        SubScribeSuccessPopupInfo subScribeSuccessPopupInfo = this.vipActivated;
        int iHashCode = (subScribeSuccessPopupInfo == null ? 0 : subScribeSuccessPopupInfo.hashCode()) * 31;
        UserInfoDetail userInfoDetail = this.userInfo;
        return iHashCode + (userInfoDetail != null ? userInfoDetail.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BindPhoneResp(vipActivated=" + this.vipActivated + ", userInfo=" + this.userInfo + ")";
    }

    public BindPhoneResp(@Nullable SubScribeSuccessPopupInfo subScribeSuccessPopupInfo, @Nullable UserInfoDetail userInfoDetail) {
        this.vipActivated = subScribeSuccessPopupInfo;
        this.userInfo = userInfoDetail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BindPhoneResp() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
