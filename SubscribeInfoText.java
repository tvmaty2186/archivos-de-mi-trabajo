package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003JQ\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SubscribeInfoText;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "subtitle", "expired", "vipBenefits", "Lcom/newleaf/app/android/victor/bean/VipBenefit;", "mark", "good", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/VipBenefit;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/VipSkuDetail;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getSubtitle", "setSubtitle", "getExpired", "setExpired", "getVipBenefits", "()Lcom/newleaf/app/android/victor/bean/VipBenefit;", "getMark", "setMark", "getGood", "()Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "setGood", "(Lcom/newleaf/app/android/victor/bean/VipSkuDetail;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubscribeInfoText extends BaseBean {

    @Nullable
    private String expired;

    @Nullable
    private VipSkuDetail good;

    @Nullable
    private String mark;

    @Nullable
    private String subtitle;

    @Nullable
    private String title;

    @SerializedName("benefits_list")
    @Nullable
    private final VipBenefit vipBenefits;

    public /* synthetic */ SubscribeInfoText(String str, String str2, String str3, VipBenefit vipBenefit, String str4, VipSkuDetail vipSkuDetail, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, vipBenefit, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? null : vipSkuDetail);
    }

    public static /* synthetic */ SubscribeInfoText copy$default(SubscribeInfoText subscribeInfoText, String str, String str2, String str3, VipBenefit vipBenefit, String str4, VipSkuDetail vipSkuDetail, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = subscribeInfoText.title;
        }
        if ((i2 & 2) != 0) {
            str2 = subscribeInfoText.subtitle;
        }
        if ((i2 & 4) != 0) {
            str3 = subscribeInfoText.expired;
        }
        if ((i2 & 8) != 0) {
            vipBenefit = subscribeInfoText.vipBenefits;
        }
        if ((i2 & 16) != 0) {
            str4 = subscribeInfoText.mark;
        }
        if ((i2 & 32) != 0) {
            vipSkuDetail = subscribeInfoText.good;
        }
        String str5 = str4;
        VipSkuDetail vipSkuDetail2 = vipSkuDetail;
        return subscribeInfoText.copy(str, str2, str3, vipBenefit, str5, vipSkuDetail2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExpired() {
        return this.expired;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final VipBenefit getVipBenefits() {
        return this.vipBenefits;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMark() {
        return this.mark;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final VipSkuDetail getGood() {
        return this.good;
    }

    @NotNull
    public final SubscribeInfoText copy(@Nullable String title, @Nullable String subtitle, @Nullable String expired, @Nullable VipBenefit vipBenefits, @Nullable String mark, @Nullable VipSkuDetail good) {
        return new SubscribeInfoText(title, subtitle, expired, vipBenefits, mark, good);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscribeInfoText)) {
            return false;
        }
        SubscribeInfoText subscribeInfoText = (SubscribeInfoText) other;
        return Intrinsics.b(this.title, subscribeInfoText.title) && Intrinsics.b(this.subtitle, subscribeInfoText.subtitle) && Intrinsics.b(this.expired, subscribeInfoText.expired) && Intrinsics.b(this.vipBenefits, subscribeInfoText.vipBenefits) && Intrinsics.b(this.mark, subscribeInfoText.mark) && Intrinsics.b(this.good, subscribeInfoText.good);
    }

    @Nullable
    public final String getExpired() {
        return this.expired;
    }

    @Nullable
    public final VipSkuDetail getGood() {
        return this.good;
    }

    @Nullable
    public final String getMark() {
        return this.mark;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final VipBenefit getVipBenefits() {
        return this.vipBenefits;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.expired;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        VipBenefit vipBenefit = this.vipBenefits;
        int iHashCode4 = (iHashCode3 + (vipBenefit == null ? 0 : vipBenefit.hashCode())) * 31;
        String str4 = this.mark;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        VipSkuDetail vipSkuDetail = this.good;
        return iHashCode5 + (vipSkuDetail != null ? vipSkuDetail.hashCode() : 0);
    }

    public final void setExpired(@Nullable String str) {
        this.expired = str;
    }

    public final void setGood(@Nullable VipSkuDetail vipSkuDetail) {
        this.good = vipSkuDetail;
    }

    public final void setMark(@Nullable String str) {
        this.mark = str;
    }

    public final void setSubtitle(@Nullable String str) {
        this.subtitle = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.expired;
        VipBenefit vipBenefit = this.vipBenefits;
        String str4 = this.mark;
        VipSkuDetail vipSkuDetail = this.good;
        StringBuilder sbO = dv9.o("SubscribeInfoText(title=", str, ", subtitle=", str2, ", expired=");
        sbO.append(str3);
        sbO.append(", vipBenefits=");
        sbO.append(vipBenefit);
        sbO.append(", mark=");
        sbO.append(str4);
        sbO.append(", good=");
        sbO.append(vipSkuDetail);
        sbO.append(")");
        return sbO.toString();
    }

    public SubscribeInfoText(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable VipBenefit vipBenefit, @Nullable String str4, @Nullable VipSkuDetail vipSkuDetail) {
        this.title = str;
        this.subtitle = str2;
        this.expired = str3;
        this.vipBenefits = vipBenefit;
        this.mark = str4;
        this.good = vipSkuDetail;
    }
}
