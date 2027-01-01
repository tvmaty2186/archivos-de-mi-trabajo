package com.newleaf.app.android.victor.marketing.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import defpackage.ij6;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/marketing/bean/DiscountSceneEntry;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "scene", "", "display_order", "config_id", "", "strategy", "Lcom/newleaf/app/android/victor/marketing/bean/PopupStrategy;", "isShow", "popupInfo", "Lcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountInfo;", "<init>", "(IILjava/lang/String;Lcom/newleaf/app/android/victor/marketing/bean/PopupStrategy;ILcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountInfo;)V", "getScene", "()I", "getDisplay_order", "getConfig_id", "()Ljava/lang/String;", "getStrategy", "()Lcom/newleaf/app/android/victor/marketing/bean/PopupStrategy;", "getPopupInfo", "()Lcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DiscountSceneEntry extends BaseBean {

    @Nullable
    private final String config_id;
    private final int display_order;
    private final int isShow;

    @Nullable
    private final VipLimitTimeDiscountInfo popupInfo;
    private final int scene;

    @Nullable
    private final PopupStrategy strategy;

    public /* synthetic */ DiscountSceneEntry(int i2, int i3, String str, PopupStrategy popupStrategy, int i4, VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? null : str, (i5 & 8) != 0 ? null : popupStrategy, (i5 & 16) != 0 ? 0 : i4, (i5 & 32) != 0 ? null : vipLimitTimeDiscountInfo);
    }

    public static /* synthetic */ DiscountSceneEntry copy$default(DiscountSceneEntry discountSceneEntry, int i2, int i3, String str, PopupStrategy popupStrategy, int i4, VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = discountSceneEntry.scene;
        }
        if ((i5 & 2) != 0) {
            i3 = discountSceneEntry.display_order;
        }
        if ((i5 & 4) != 0) {
            str = discountSceneEntry.config_id;
        }
        if ((i5 & 8) != 0) {
            popupStrategy = discountSceneEntry.strategy;
        }
        if ((i5 & 16) != 0) {
            i4 = discountSceneEntry.isShow;
        }
        if ((i5 & 32) != 0) {
            vipLimitTimeDiscountInfo = discountSceneEntry.popupInfo;
        }
        int i6 = i4;
        VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo2 = vipLimitTimeDiscountInfo;
        return discountSceneEntry.copy(i2, i3, str, popupStrategy, i6, vipLimitTimeDiscountInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getScene() {
        return this.scene;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDisplay_order() {
        return this.display_order;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConfig_id() {
        return this.config_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PopupStrategy getStrategy() {
        return this.strategy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getIsShow() {
        return this.isShow;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final VipLimitTimeDiscountInfo getPopupInfo() {
        return this.popupInfo;
    }

    @NotNull
    public final DiscountSceneEntry copy(int scene, int display_order, @Nullable String config_id, @Nullable PopupStrategy strategy, int isShow, @Nullable VipLimitTimeDiscountInfo popupInfo) {
        return new DiscountSceneEntry(scene, display_order, config_id, strategy, isShow, popupInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscountSceneEntry)) {
            return false;
        }
        DiscountSceneEntry discountSceneEntry = (DiscountSceneEntry) other;
        return this.scene == discountSceneEntry.scene && this.display_order == discountSceneEntry.display_order && Intrinsics.b(this.config_id, discountSceneEntry.config_id) && Intrinsics.b(this.strategy, discountSceneEntry.strategy) && this.isShow == discountSceneEntry.isShow && Intrinsics.b(this.popupInfo, discountSceneEntry.popupInfo);
    }

    @Nullable
    public final String getConfig_id() {
        return this.config_id;
    }

    public final int getDisplay_order() {
        return this.display_order;
    }

    @Nullable
    public final VipLimitTimeDiscountInfo getPopupInfo() {
        return this.popupInfo;
    }

    public final int getScene() {
        return this.scene;
    }

    @Nullable
    public final PopupStrategy getStrategy() {
        return this.strategy;
    }

    public int hashCode() {
        int iD = ij6.d(this.display_order, Integer.hashCode(this.scene) * 31, 31);
        String str = this.config_id;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        PopupStrategy popupStrategy = this.strategy;
        int iD2 = ij6.d(this.isShow, (iHashCode + (popupStrategy == null ? 0 : popupStrategy.hashCode())) * 31, 31);
        VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = this.popupInfo;
        return iD2 + (vipLimitTimeDiscountInfo != null ? vipLimitTimeDiscountInfo.hashCode() : 0);
    }

    public final int isShow() {
        return this.isShow;
    }

    @NotNull
    public String toString() {
        int i2 = this.scene;
        int i3 = this.display_order;
        String str = this.config_id;
        PopupStrategy popupStrategy = this.strategy;
        int i4 = this.isShow;
        VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = this.popupInfo;
        StringBuilder sbM = jl5.m(i2, i3, "DiscountSceneEntry(scene=", ", display_order=", ", config_id=");
        sbM.append(str);
        sbM.append(", strategy=");
        sbM.append(popupStrategy);
        sbM.append(", isShow=");
        sbM.append(i4);
        sbM.append(", popupInfo=");
        sbM.append(vipLimitTimeDiscountInfo);
        sbM.append(")");
        return sbM.toString();
    }

    public DiscountSceneEntry(int i2, int i3, @Nullable String str, @Nullable PopupStrategy popupStrategy, int i4, @Nullable VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo) {
        this.scene = i2;
        this.display_order = i3;
        this.config_id = str;
        this.strategy = popupStrategy;
        this.isShow = i4;
        this.popupInfo = vipLimitTimeDiscountInfo;
    }

    public DiscountSceneEntry() {
        this(0, 0, null, null, 0, null, 63, null);
    }
}
