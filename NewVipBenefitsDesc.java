package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/NewVipBenefitsDesc;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "popTitle", "", "benefitsList", "", "mNoticeDetail", "Lcom/newleaf/app/android/victor/bean/NoticeDetail;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/newleaf/app/android/victor/bean/NoticeDetail;)V", "getPopTitle", "()Ljava/lang/String;", "getBenefitsList", "()Ljava/util/List;", "getMNoticeDetail", "()Lcom/newleaf/app/android/victor/bean/NoticeDetail;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NewVipBenefitsDesc extends BaseBean {

    @SerializedName("benefits_list")
    @NotNull
    private final List<String> benefitsList;

    @NotNull
    private final NoticeDetail mNoticeDetail;

    @SerializedName("pop_title")
    @NotNull
    private final String popTitle;

    public NewVipBenefitsDesc(@NotNull String str, @NotNull List<String> list, @NotNull NoticeDetail noticeDetail) {
        str.getClass();
        list.getClass();
        noticeDetail.getClass();
        this.popTitle = str;
        this.benefitsList = list;
        this.mNoticeDetail = noticeDetail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewVipBenefitsDesc copy$default(NewVipBenefitsDesc newVipBenefitsDesc, String str, List list, NoticeDetail noticeDetail, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = newVipBenefitsDesc.popTitle;
        }
        if ((i2 & 2) != 0) {
            list = newVipBenefitsDesc.benefitsList;
        }
        if ((i2 & 4) != 0) {
            noticeDetail = newVipBenefitsDesc.mNoticeDetail;
        }
        return newVipBenefitsDesc.copy(str, list, noticeDetail);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPopTitle() {
        return this.popTitle;
    }

    @NotNull
    public final List<String> component2() {
        return this.benefitsList;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NoticeDetail getMNoticeDetail() {
        return this.mNoticeDetail;
    }

    @NotNull
    public final NewVipBenefitsDesc copy(@NotNull String popTitle, @NotNull List<String> benefitsList, @NotNull NoticeDetail mNoticeDetail) {
        popTitle.getClass();
        benefitsList.getClass();
        mNoticeDetail.getClass();
        return new NewVipBenefitsDesc(popTitle, benefitsList, mNoticeDetail);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewVipBenefitsDesc)) {
            return false;
        }
        NewVipBenefitsDesc newVipBenefitsDesc = (NewVipBenefitsDesc) other;
        return Intrinsics.b(this.popTitle, newVipBenefitsDesc.popTitle) && Intrinsics.b(this.benefitsList, newVipBenefitsDesc.benefitsList) && Intrinsics.b(this.mNoticeDetail, newVipBenefitsDesc.mNoticeDetail);
    }

    @NotNull
    public final List<String> getBenefitsList() {
        return this.benefitsList;
    }

    @NotNull
    public final NoticeDetail getMNoticeDetail() {
        return this.mNoticeDetail;
    }

    @NotNull
    public final String getPopTitle() {
        return this.popTitle;
    }

    public int hashCode() {
        return this.mNoticeDetail.hashCode() + dv9.a(this.popTitle.hashCode() * 31, 31, this.benefitsList);
    }

    @NotNull
    public String toString() {
        return "NewVipBenefitsDesc(popTitle=" + this.popTitle + ", benefitsList=" + this.benefitsList + ", mNoticeDetail=" + this.mNoticeDetail + ")";
    }
}
