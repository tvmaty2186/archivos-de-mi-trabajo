package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.y02;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000bj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005`\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J)\u0010(\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000bj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005`\fHÆ\u0003Je\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2(\b\u0002\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000bj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005`\fHÆ\u0001J\u0014\u0010*\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0083\u0004J\n\u0010-\u001a\u00020.HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR:\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000bj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00060"}, d2 = {"Lcom/newleaf/app/android/victor/bean/UpdateUidPopupInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "showPopup", "", "title", "", "content", "curLoginAccount", "Lcom/newleaf/app/android/victor/bean/UserInfoDetail;", "preLoginAccount", "loginParam", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/UserInfoDetail;Lcom/newleaf/app/android/victor/bean/UserInfoDetail;Ljava/util/HashMap;)V", "getShowPopup", "()Z", "setShowPopup", "(Z)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getContent", "setContent", "getCurLoginAccount", "()Lcom/newleaf/app/android/victor/bean/UserInfoDetail;", "setCurLoginAccount", "(Lcom/newleaf/app/android/victor/bean/UserInfoDetail;)V", "getPreLoginAccount", "setPreLoginAccount", "getLoginParam", "()Ljava/util/HashMap;", "setLoginParam", "(Ljava/util/HashMap;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UpdateUidPopupInfo extends BaseBean {

    @NotNull
    private String content;

    @SerializedName("current_login_account")
    @NotNull
    private UserInfoDetail curLoginAccount;

    @NotNull
    private HashMap<String, String> loginParam;

    @SerializedName("previous_account")
    @NotNull
    private UserInfoDetail preLoginAccount;
    private boolean showPopup;

    @NotNull
    private String title;

    public UpdateUidPopupInfo(boolean z, @NotNull String str, @NotNull String str2, @NotNull UserInfoDetail userInfoDetail, @NotNull UserInfoDetail userInfoDetail2, @NotNull HashMap<String, String> map) {
        str.getClass();
        str2.getClass();
        userInfoDetail.getClass();
        userInfoDetail2.getClass();
        map.getClass();
        this.showPopup = z;
        this.title = str;
        this.content = str2;
        this.curLoginAccount = userInfoDetail;
        this.preLoginAccount = userInfoDetail2;
        this.loginParam = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateUidPopupInfo copy$default(UpdateUidPopupInfo updateUidPopupInfo, boolean z, String str, String str2, UserInfoDetail userInfoDetail, UserInfoDetail userInfoDetail2, HashMap map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = updateUidPopupInfo.showPopup;
        }
        if ((i2 & 2) != 0) {
            str = updateUidPopupInfo.title;
        }
        if ((i2 & 4) != 0) {
            str2 = updateUidPopupInfo.content;
        }
        if ((i2 & 8) != 0) {
            userInfoDetail = updateUidPopupInfo.curLoginAccount;
        }
        if ((i2 & 16) != 0) {
            userInfoDetail2 = updateUidPopupInfo.preLoginAccount;
        }
        if ((i2 & 32) != 0) {
            map = updateUidPopupInfo.loginParam;
        }
        UserInfoDetail userInfoDetail3 = userInfoDetail2;
        HashMap map2 = map;
        return updateUidPopupInfo.copy(z, str, str2, userInfoDetail, userInfoDetail3, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowPopup() {
        return this.showPopup;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UserInfoDetail getCurLoginAccount() {
        return this.curLoginAccount;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UserInfoDetail getPreLoginAccount() {
        return this.preLoginAccount;
    }

    @NotNull
    public final HashMap<String, String> component6() {
        return this.loginParam;
    }

    @NotNull
    public final UpdateUidPopupInfo copy(boolean showPopup, @NotNull String title, @NotNull String content, @NotNull UserInfoDetail curLoginAccount, @NotNull UserInfoDetail preLoginAccount, @NotNull HashMap<String, String> loginParam) {
        title.getClass();
        content.getClass();
        curLoginAccount.getClass();
        preLoginAccount.getClass();
        loginParam.getClass();
        return new UpdateUidPopupInfo(showPopup, title, content, curLoginAccount, preLoginAccount, loginParam);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateUidPopupInfo)) {
            return false;
        }
        UpdateUidPopupInfo updateUidPopupInfo = (UpdateUidPopupInfo) other;
        return this.showPopup == updateUidPopupInfo.showPopup && Intrinsics.b(this.title, updateUidPopupInfo.title) && Intrinsics.b(this.content, updateUidPopupInfo.content) && Intrinsics.b(this.curLoginAccount, updateUidPopupInfo.curLoginAccount) && Intrinsics.b(this.preLoginAccount, updateUidPopupInfo.preLoginAccount) && Intrinsics.b(this.loginParam, updateUidPopupInfo.loginParam);
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final UserInfoDetail getCurLoginAccount() {
        return this.curLoginAccount;
    }

    @NotNull
    public final HashMap<String, String> getLoginParam() {
        return this.loginParam;
    }

    @NotNull
    public final UserInfoDetail getPreLoginAccount() {
        return this.preLoginAccount;
    }

    public final boolean getShowPopup() {
        return this.showPopup;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.loginParam.hashCode() + ((this.preLoginAccount.hashCode() + ((this.curLoginAccount.hashCode() + y02.d(y02.d(Boolean.hashCode(this.showPopup) * 31, 31, this.title), 31, this.content)) * 31)) * 31);
    }

    public final void setContent(@NotNull String str) {
        str.getClass();
        this.content = str;
    }

    public final void setCurLoginAccount(@NotNull UserInfoDetail userInfoDetail) {
        userInfoDetail.getClass();
        this.curLoginAccount = userInfoDetail;
    }

    public final void setLoginParam(@NotNull HashMap<String, String> map) {
        map.getClass();
        this.loginParam = map;
    }

    public final void setPreLoginAccount(@NotNull UserInfoDetail userInfoDetail) {
        userInfoDetail.getClass();
        this.preLoginAccount = userInfoDetail;
    }

    public final void setShowPopup(boolean z) {
        this.showPopup = z;
    }

    public final void setTitle(@NotNull String str) {
        str.getClass();
        this.title = str;
    }

    @NotNull
    public String toString() {
        return "UpdateUidPopupInfo(showPopup=" + this.showPopup + ", title=" + this.title + ", content=" + this.content + ", curLoginAccount=" + this.curLoginAccount + ", preLoginAccount=" + this.preLoginAccount + ", loginParam=" + this.loginParam + ")";
    }
}
