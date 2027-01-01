package com.newleaf.app.android.victor.library.bean;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0006HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/library/bean/VipSubCfg;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "subStatus", "", "isVipRenew", "perkPromotionText", "", "numberTime", AppLovinEventTypes.USER_VIEWED_PRODUCT, "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "<init>", "(IILjava/lang/String;ILcom/newleaf/app/android/victor/bean/VipSkuDetail;)V", "getSubStatus", "()I", "getPerkPromotionText", "()Ljava/lang/String;", "getNumberTime", "getProduct", "()Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipSubCfg extends BaseBean {

    @SerializedName("is_vip_renew")
    private final int isVipRenew;

    @SerializedName("number_time")
    private final int numberTime;

    @SerializedName("perk_promotion_text")
    @Nullable
    private final String perkPromotionText;

    @Nullable
    private final VipSkuDetail product;

    @SerializedName("sub_status")
    private final int subStatus;

    public VipSubCfg(int i2, int i3, @Nullable String str, int i4, @Nullable VipSkuDetail vipSkuDetail) {
        this.subStatus = i2;
        this.isVipRenew = i3;
        this.perkPromotionText = str;
        this.numberTime = i4;
        this.product = vipSkuDetail;
    }

    public static /* synthetic */ VipSubCfg copy$default(VipSubCfg vipSubCfg, int i2, int i3, String str, int i4, VipSkuDetail vipSkuDetail, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = vipSubCfg.subStatus;
        }
        if ((i5 & 2) != 0) {
            i3 = vipSubCfg.isVipRenew;
        }
        if ((i5 & 4) != 0) {
            str = vipSubCfg.perkPromotionText;
        }
        if ((i5 & 8) != 0) {
            i4 = vipSubCfg.numberTime;
        }
        if ((i5 & 16) != 0) {
            vipSkuDetail = vipSubCfg.product;
        }
        VipSkuDetail vipSkuDetail2 = vipSkuDetail;
        String str2 = str;
        return vipSubCfg.copy(i2, i3, str2, i4, vipSkuDetail2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSubStatus() {
        return this.subStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIsVipRenew() {
        return this.isVipRenew;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPerkPromotionText() {
        return this.perkPromotionText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getNumberTime() {
        return this.numberTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final VipSkuDetail getProduct() {
        return this.product;
    }

    @NotNull
    public final VipSubCfg copy(int subStatus, int isVipRenew, @Nullable String perkPromotionText, int numberTime, @Nullable VipSkuDetail product) {
        return new VipSubCfg(subStatus, isVipRenew, perkPromotionText, numberTime, product);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipSubCfg)) {
            return false;
        }
        VipSubCfg vipSubCfg = (VipSubCfg) other;
        return this.subStatus == vipSubCfg.subStatus && this.isVipRenew == vipSubCfg.isVipRenew && Intrinsics.b(this.perkPromotionText, vipSubCfg.perkPromotionText) && this.numberTime == vipSubCfg.numberTime && Intrinsics.b(this.product, vipSubCfg.product);
    }

    public final int getNumberTime() {
        return this.numberTime;
    }

    @Nullable
    public final String getPerkPromotionText() {
        return this.perkPromotionText;
    }

    @Nullable
    public final VipSkuDetail getProduct() {
        return this.product;
    }

    public final int getSubStatus() {
        return this.subStatus;
    }

    public int hashCode() {
        int iD = ij6.d(this.isVipRenew, Integer.hashCode(this.subStatus) * 31, 31);
        String str = this.perkPromotionText;
        int iD2 = ij6.d(this.numberTime, (iD + (str == null ? 0 : str.hashCode())) * 31, 31);
        VipSkuDetail vipSkuDetail = this.product;
        return iD2 + (vipSkuDetail != null ? vipSkuDetail.hashCode() : 0);
    }

    public final int isVipRenew() {
        return this.isVipRenew;
    }

    @NotNull
    public String toString() {
        int i2 = this.subStatus;
        int i3 = this.isVipRenew;
        String str = this.perkPromotionText;
        int i4 = this.numberTime;
        VipSkuDetail vipSkuDetail = this.product;
        StringBuilder sbM = jl5.m(i2, i3, "VipSubCfg(subStatus=", ", isVipRenew=", ", perkPromotionText=");
        yz0.l(i4, str, ", numberTime=", ", product=", sbM);
        sbM.append(vipSkuDetail);
        sbM.append(")");
        return sbM.toString();
    }
}
