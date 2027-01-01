package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import defpackage.ij6;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003JM\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006("}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountInfoResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "userInfo", "Lcom/newleaf/app/android/victor/bean/UserInfoDetail;", "survey", "Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountSurveyInfo;", "doubleCheck", "Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountDoubleCheckInfo;", "cancelSubscription", "Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountNoticeInfo;", "deleteCount", "", "maxLimit", "<init>", "(Lcom/newleaf/app/android/victor/bean/UserInfoDetail;Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountSurveyInfo;Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountDoubleCheckInfo;Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountNoticeInfo;II)V", "getUserInfo", "()Lcom/newleaf/app/android/victor/bean/UserInfoDetail;", "getSurvey", "()Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountSurveyInfo;", "getDoubleCheck", "()Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountDoubleCheckInfo;", "getCancelSubscription", "()Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountNoticeInfo;", "getDeleteCount", "()I", "getMaxLimit", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeleteAccountInfoResp extends BaseBean {

    @SerializedName("cancel_subscription")
    @Nullable
    private final DeleteAccountNoticeInfo cancelSubscription;

    @SerializedName("delete_count")
    private final int deleteCount;

    @SerializedName("double_check")
    @Nullable
    private final DeleteAccountDoubleCheckInfo doubleCheck;

    @SerializedName("max_limit")
    private final int maxLimit;

    @Nullable
    private final DeleteAccountSurveyInfo survey;

    @SerializedName("user_info")
    @Nullable
    private final UserInfoDetail userInfo;

    public /* synthetic */ DeleteAccountInfoResp(UserInfoDetail userInfoDetail, DeleteAccountSurveyInfo deleteAccountSurveyInfo, DeleteAccountDoubleCheckInfo deleteAccountDoubleCheckInfo, DeleteAccountNoticeInfo deleteAccountNoticeInfo, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : userInfoDetail, (i4 & 2) != 0 ? null : deleteAccountSurveyInfo, (i4 & 4) != 0 ? null : deleteAccountDoubleCheckInfo, (i4 & 8) != 0 ? null : deleteAccountNoticeInfo, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? 0 : i3);
    }

    public static /* synthetic */ DeleteAccountInfoResp copy$default(DeleteAccountInfoResp deleteAccountInfoResp, UserInfoDetail userInfoDetail, DeleteAccountSurveyInfo deleteAccountSurveyInfo, DeleteAccountDoubleCheckInfo deleteAccountDoubleCheckInfo, DeleteAccountNoticeInfo deleteAccountNoticeInfo, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            userInfoDetail = deleteAccountInfoResp.userInfo;
        }
        if ((i4 & 2) != 0) {
            deleteAccountSurveyInfo = deleteAccountInfoResp.survey;
        }
        if ((i4 & 4) != 0) {
            deleteAccountDoubleCheckInfo = deleteAccountInfoResp.doubleCheck;
        }
        if ((i4 & 8) != 0) {
            deleteAccountNoticeInfo = deleteAccountInfoResp.cancelSubscription;
        }
        if ((i4 & 16) != 0) {
            i2 = deleteAccountInfoResp.deleteCount;
        }
        if ((i4 & 32) != 0) {
            i3 = deleteAccountInfoResp.maxLimit;
        }
        int i5 = i2;
        int i6 = i3;
        return deleteAccountInfoResp.copy(userInfoDetail, deleteAccountSurveyInfo, deleteAccountDoubleCheckInfo, deleteAccountNoticeInfo, i5, i6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserInfoDetail getUserInfo() {
        return this.userInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeleteAccountSurveyInfo getSurvey() {
        return this.survey;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeleteAccountDoubleCheckInfo getDoubleCheck() {
        return this.doubleCheck;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DeleteAccountNoticeInfo getCancelSubscription() {
        return this.cancelSubscription;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDeleteCount() {
        return this.deleteCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMaxLimit() {
        return this.maxLimit;
    }

    @NotNull
    public final DeleteAccountInfoResp copy(@Nullable UserInfoDetail userInfo, @Nullable DeleteAccountSurveyInfo survey, @Nullable DeleteAccountDoubleCheckInfo doubleCheck, @Nullable DeleteAccountNoticeInfo cancelSubscription, int deleteCount, int maxLimit) {
        return new DeleteAccountInfoResp(userInfo, survey, doubleCheck, cancelSubscription, deleteCount, maxLimit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteAccountInfoResp)) {
            return false;
        }
        DeleteAccountInfoResp deleteAccountInfoResp = (DeleteAccountInfoResp) other;
        return Intrinsics.b(this.userInfo, deleteAccountInfoResp.userInfo) && Intrinsics.b(this.survey, deleteAccountInfoResp.survey) && Intrinsics.b(this.doubleCheck, deleteAccountInfoResp.doubleCheck) && Intrinsics.b(this.cancelSubscription, deleteAccountInfoResp.cancelSubscription) && this.deleteCount == deleteAccountInfoResp.deleteCount && this.maxLimit == deleteAccountInfoResp.maxLimit;
    }

    @Nullable
    public final DeleteAccountNoticeInfo getCancelSubscription() {
        return this.cancelSubscription;
    }

    public final int getDeleteCount() {
        return this.deleteCount;
    }

    @Nullable
    public final DeleteAccountDoubleCheckInfo getDoubleCheck() {
        return this.doubleCheck;
    }

    public final int getMaxLimit() {
        return this.maxLimit;
    }

    @Nullable
    public final DeleteAccountSurveyInfo getSurvey() {
        return this.survey;
    }

    @Nullable
    public final UserInfoDetail getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        UserInfoDetail userInfoDetail = this.userInfo;
        int iHashCode = (userInfoDetail == null ? 0 : userInfoDetail.hashCode()) * 31;
        DeleteAccountSurveyInfo deleteAccountSurveyInfo = this.survey;
        int iHashCode2 = (iHashCode + (deleteAccountSurveyInfo == null ? 0 : deleteAccountSurveyInfo.hashCode())) * 31;
        DeleteAccountDoubleCheckInfo deleteAccountDoubleCheckInfo = this.doubleCheck;
        int iHashCode3 = (iHashCode2 + (deleteAccountDoubleCheckInfo == null ? 0 : deleteAccountDoubleCheckInfo.hashCode())) * 31;
        DeleteAccountNoticeInfo deleteAccountNoticeInfo = this.cancelSubscription;
        return Integer.hashCode(this.maxLimit) + ij6.d(this.deleteCount, (iHashCode3 + (deleteAccountNoticeInfo != null ? deleteAccountNoticeInfo.hashCode() : 0)) * 31, 31);
    }

    @NotNull
    public String toString() {
        UserInfoDetail userInfoDetail = this.userInfo;
        DeleteAccountSurveyInfo deleteAccountSurveyInfo = this.survey;
        DeleteAccountDoubleCheckInfo deleteAccountDoubleCheckInfo = this.doubleCheck;
        DeleteAccountNoticeInfo deleteAccountNoticeInfo = this.cancelSubscription;
        int i2 = this.deleteCount;
        int i3 = this.maxLimit;
        StringBuilder sb = new StringBuilder("DeleteAccountInfoResp(userInfo=");
        sb.append(userInfoDetail);
        sb.append(", survey=");
        sb.append(deleteAccountSurveyInfo);
        sb.append(", doubleCheck=");
        sb.append(deleteAccountDoubleCheckInfo);
        sb.append(", cancelSubscription=");
        sb.append(deleteAccountNoticeInfo);
        sb.append(", deleteCount=");
        return js1.h(i2, i3, ", maxLimit=", ")", sb);
    }

    public DeleteAccountInfoResp(@Nullable UserInfoDetail userInfoDetail, @Nullable DeleteAccountSurveyInfo deleteAccountSurveyInfo, @Nullable DeleteAccountDoubleCheckInfo deleteAccountDoubleCheckInfo, @Nullable DeleteAccountNoticeInfo deleteAccountNoticeInfo, int i2, int i3) {
        this.userInfo = userInfoDetail;
        this.survey = deleteAccountSurveyInfo;
        this.doubleCheck = deleteAccountDoubleCheckInfo;
        this.cancelSubscription = deleteAccountNoticeInfo;
        this.deleteCount = i2;
        this.maxLimit = i3;
    }

    public DeleteAccountInfoResp() {
        this(null, null, null, null, 0, 0, 63, null);
    }
}
