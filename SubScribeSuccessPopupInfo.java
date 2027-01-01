package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.qub;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003JU\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0014\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "confirmBtnText", "benefitsConfirmBtnText", "showBenefitsConfirmBtn", "", "reward", "Lcom/newleaf/app/android/victor/bean/SubScribeSuccessRewardInfo;", "benefitsList", "", "Lcom/newleaf/app/android/victor/bean/InterestDetail;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/newleaf/app/android/victor/bean/SubScribeSuccessRewardInfo;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getConfirmBtnText", "getBenefitsConfirmBtnText", "getShowBenefitsConfirmBtn", "()Z", "getReward", "()Lcom/newleaf/app/android/victor/bean/SubScribeSuccessRewardInfo;", "getBenefitsList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubScribeSuccessPopupInfo extends BaseBean {

    @SerializedName("benefits_confirm_btn_text")
    @Nullable
    private final String benefitsConfirmBtnText;

    @SerializedName("benefits_list")
    @Nullable
    private final List<InterestDetail> benefitsList;

    @SerializedName("confirm_btn_text")
    @Nullable
    private final String confirmBtnText;

    @Nullable
    private final SubScribeSuccessRewardInfo reward;

    @SerializedName("show_benefits_confirm_btn")
    private final boolean showBenefitsConfirmBtn;

    @Nullable
    private final String title;

    public /* synthetic */ SubScribeSuccessPopupInfo(String str, String str2, String str3, boolean z, SubScribeSuccessRewardInfo subScribeSuccessRewardInfo, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : subScribeSuccessRewardInfo, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubScribeSuccessPopupInfo copy$default(SubScribeSuccessPopupInfo subScribeSuccessPopupInfo, String str, String str2, String str3, boolean z, SubScribeSuccessRewardInfo subScribeSuccessRewardInfo, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = subScribeSuccessPopupInfo.title;
        }
        if ((i2 & 2) != 0) {
            str2 = subScribeSuccessPopupInfo.confirmBtnText;
        }
        if ((i2 & 4) != 0) {
            str3 = subScribeSuccessPopupInfo.benefitsConfirmBtnText;
        }
        if ((i2 & 8) != 0) {
            z = subScribeSuccessPopupInfo.showBenefitsConfirmBtn;
        }
        if ((i2 & 16) != 0) {
            subScribeSuccessRewardInfo = subScribeSuccessPopupInfo.reward;
        }
        if ((i2 & 32) != 0) {
            list = subScribeSuccessPopupInfo.benefitsList;
        }
        SubScribeSuccessRewardInfo subScribeSuccessRewardInfo2 = subScribeSuccessRewardInfo;
        List list2 = list;
        return subScribeSuccessPopupInfo.copy(str, str2, str3, z, subScribeSuccessRewardInfo2, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfirmBtnText() {
        return this.confirmBtnText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBenefitsConfirmBtnText() {
        return this.benefitsConfirmBtnText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowBenefitsConfirmBtn() {
        return this.showBenefitsConfirmBtn;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SubScribeSuccessRewardInfo getReward() {
        return this.reward;
    }

    @Nullable
    public final List<InterestDetail> component6() {
        return this.benefitsList;
    }

    @NotNull
    public final SubScribeSuccessPopupInfo copy(@Nullable String title, @Nullable String confirmBtnText, @Nullable String benefitsConfirmBtnText, boolean showBenefitsConfirmBtn, @Nullable SubScribeSuccessRewardInfo reward, @Nullable List<InterestDetail> benefitsList) {
        return new SubScribeSuccessPopupInfo(title, confirmBtnText, benefitsConfirmBtnText, showBenefitsConfirmBtn, reward, benefitsList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubScribeSuccessPopupInfo)) {
            return false;
        }
        SubScribeSuccessPopupInfo subScribeSuccessPopupInfo = (SubScribeSuccessPopupInfo) other;
        return Intrinsics.b(this.title, subScribeSuccessPopupInfo.title) && Intrinsics.b(this.confirmBtnText, subScribeSuccessPopupInfo.confirmBtnText) && Intrinsics.b(this.benefitsConfirmBtnText, subScribeSuccessPopupInfo.benefitsConfirmBtnText) && this.showBenefitsConfirmBtn == subScribeSuccessPopupInfo.showBenefitsConfirmBtn && Intrinsics.b(this.reward, subScribeSuccessPopupInfo.reward) && Intrinsics.b(this.benefitsList, subScribeSuccessPopupInfo.benefitsList);
    }

    @Nullable
    public final String getBenefitsConfirmBtnText() {
        return this.benefitsConfirmBtnText;
    }

    @Nullable
    public final List<InterestDetail> getBenefitsList() {
        return this.benefitsList;
    }

    @Nullable
    public final String getConfirmBtnText() {
        return this.confirmBtnText;
    }

    @Nullable
    public final SubScribeSuccessRewardInfo getReward() {
        return this.reward;
    }

    public final boolean getShowBenefitsConfirmBtn() {
        return this.showBenefitsConfirmBtn;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.confirmBtnText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.benefitsConfirmBtnText;
        int iA = qub.a((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.showBenefitsConfirmBtn);
        SubScribeSuccessRewardInfo subScribeSuccessRewardInfo = this.reward;
        int iHashCode3 = (iA + (subScribeSuccessRewardInfo == null ? 0 : subScribeSuccessRewardInfo.hashCode())) * 31;
        List<InterestDetail> list = this.benefitsList;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.confirmBtnText;
        String str3 = this.benefitsConfirmBtnText;
        boolean z = this.showBenefitsConfirmBtn;
        SubScribeSuccessRewardInfo subScribeSuccessRewardInfo = this.reward;
        List<InterestDetail> list = this.benefitsList;
        StringBuilder sbO = dv9.o("SubScribeSuccessPopupInfo(title=", str, ", confirmBtnText=", str2, ", benefitsConfirmBtnText=");
        dv9.y(sbO, str3, ", showBenefitsConfirmBtn=", z, ", reward=");
        sbO.append(subScribeSuccessRewardInfo);
        sbO.append(", benefitsList=");
        sbO.append(list);
        sbO.append(")");
        return sbO.toString();
    }

    public SubScribeSuccessPopupInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z, @Nullable SubScribeSuccessRewardInfo subScribeSuccessRewardInfo, @Nullable List<InterestDetail> list) {
        this.title = str;
        this.confirmBtnText = str2;
        this.benefitsConfirmBtnText = str3;
        this.showBenefitsConfirmBtn = z;
        this.reward = subScribeSuccessRewardInfo;
        this.benefitsList = list;
    }
}
