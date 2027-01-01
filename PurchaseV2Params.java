package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/PurchaseV2Params;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "skuDetail", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "report", "Lcom/newleaf/app/android/victor/webReward/PurchaseV2Report;", "scene", "", "<init>", "(Lcom/newleaf/app/android/victor/bean/VipSkuDetail;Lcom/newleaf/app/android/victor/webReward/PurchaseV2Report;Ljava/lang/Integer;)V", "getSkuDetail", "()Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "getReport", "()Lcom/newleaf/app/android/victor/webReward/PurchaseV2Report;", "getScene", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Lcom/newleaf/app/android/victor/bean/VipSkuDetail;Lcom/newleaf/app/android/victor/webReward/PurchaseV2Report;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/webReward/PurchaseV2Params;", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PurchaseV2Params extends BaseBean {

    @Nullable
    private final PurchaseV2Report report;

    @Nullable
    private final Integer scene;

    @Nullable
    private final VipSkuDetail skuDetail;

    public /* synthetic */ PurchaseV2Params(VipSkuDetail vipSkuDetail, PurchaseV2Report purchaseV2Report, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(vipSkuDetail, purchaseV2Report, (i2 & 4) != 0 ? 0 : num);
    }

    public static /* synthetic */ PurchaseV2Params copy$default(PurchaseV2Params purchaseV2Params, VipSkuDetail vipSkuDetail, PurchaseV2Report purchaseV2Report, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            vipSkuDetail = purchaseV2Params.skuDetail;
        }
        if ((i2 & 2) != 0) {
            purchaseV2Report = purchaseV2Params.report;
        }
        if ((i2 & 4) != 0) {
            num = purchaseV2Params.scene;
        }
        return purchaseV2Params.copy(vipSkuDetail, purchaseV2Report, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VipSkuDetail getSkuDetail() {
        return this.skuDetail;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PurchaseV2Report getReport() {
        return this.report;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getScene() {
        return this.scene;
    }

    @NotNull
    public final PurchaseV2Params copy(@Nullable VipSkuDetail skuDetail, @Nullable PurchaseV2Report report, @Nullable Integer scene) {
        return new PurchaseV2Params(skuDetail, report, scene);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseV2Params)) {
            return false;
        }
        PurchaseV2Params purchaseV2Params = (PurchaseV2Params) other;
        return Intrinsics.b(this.skuDetail, purchaseV2Params.skuDetail) && Intrinsics.b(this.report, purchaseV2Params.report) && Intrinsics.b(this.scene, purchaseV2Params.scene);
    }

    @Nullable
    public final PurchaseV2Report getReport() {
        return this.report;
    }

    @Nullable
    public final Integer getScene() {
        return this.scene;
    }

    @Nullable
    public final VipSkuDetail getSkuDetail() {
        return this.skuDetail;
    }

    public int hashCode() {
        VipSkuDetail vipSkuDetail = this.skuDetail;
        int iHashCode = (vipSkuDetail == null ? 0 : vipSkuDetail.hashCode()) * 31;
        PurchaseV2Report purchaseV2Report = this.report;
        int iHashCode2 = (iHashCode + (purchaseV2Report == null ? 0 : purchaseV2Report.hashCode())) * 31;
        Integer num = this.scene;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PurchaseV2Params(skuDetail=" + this.skuDetail + ", report=" + this.report + ", scene=" + this.scene + ")";
    }

    public PurchaseV2Params(@Nullable VipSkuDetail vipSkuDetail, @Nullable PurchaseV2Report purchaseV2Report, @Nullable Integer num) {
        this.skuDetail = vipSkuDetail;
        this.report = purchaseV2Report;
        this.scene = num;
    }
}
