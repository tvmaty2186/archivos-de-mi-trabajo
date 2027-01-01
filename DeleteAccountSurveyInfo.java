package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountSurveyInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "reasons", "", "Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountReasonInfo;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getReasons", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeleteAccountSurveyInfo extends BaseBean {

    @Nullable
    private final List<DeleteAccountReasonInfo> reasons;

    @Nullable
    private final String title;

    public /* synthetic */ DeleteAccountSurveyInfo(String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeleteAccountSurveyInfo copy$default(DeleteAccountSurveyInfo deleteAccountSurveyInfo, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deleteAccountSurveyInfo.title;
        }
        if ((i2 & 2) != 0) {
            list = deleteAccountSurveyInfo.reasons;
        }
        return deleteAccountSurveyInfo.copy(str, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<DeleteAccountReasonInfo> component2() {
        return this.reasons;
    }

    @NotNull
    public final DeleteAccountSurveyInfo copy(@Nullable String title, @Nullable List<DeleteAccountReasonInfo> reasons) {
        return new DeleteAccountSurveyInfo(title, reasons);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteAccountSurveyInfo)) {
            return false;
        }
        DeleteAccountSurveyInfo deleteAccountSurveyInfo = (DeleteAccountSurveyInfo) other;
        return Intrinsics.b(this.title, deleteAccountSurveyInfo.title) && Intrinsics.b(this.reasons, deleteAccountSurveyInfo.reasons);
    }

    @Nullable
    public final List<DeleteAccountReasonInfo> getReasons() {
        return this.reasons;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<DeleteAccountReasonInfo> list = this.reasons;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DeleteAccountSurveyInfo(title=" + this.title + ", reasons=" + this.reasons + ")";
    }

    public DeleteAccountSurveyInfo(@Nullable String str, @Nullable List<DeleteAccountReasonInfo> list) {
        this.title = str;
        this.reasons = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeleteAccountSurveyInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
