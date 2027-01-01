package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0003HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/BillingPriceV2Item;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "skuDetail", "", "<init>", "(Ljava/lang/Object;)V", "getSkuDetail", "()Ljava/lang/Object;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BillingPriceV2Item extends BaseBean {

    @NotNull
    private final Object skuDetail;

    public BillingPriceV2Item(@NotNull Object obj) {
        obj.getClass();
        this.skuDetail = obj;
    }

    public static /* synthetic */ BillingPriceV2Item copy$default(BillingPriceV2Item billingPriceV2Item, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = billingPriceV2Item.skuDetail;
        }
        return billingPriceV2Item.copy(obj);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getSkuDetail() {
        return this.skuDetail;
    }

    @NotNull
    public final BillingPriceV2Item copy(@NotNull Object skuDetail) {
        skuDetail.getClass();
        return new BillingPriceV2Item(skuDetail);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BillingPriceV2Item) && Intrinsics.b(this.skuDetail, ((BillingPriceV2Item) other).skuDetail);
    }

    @NotNull
    public final Object getSkuDetail() {
        return this.skuDetail;
    }

    public int hashCode() {
        return this.skuDetail.hashCode();
    }

    @NotNull
    public String toString() {
        return "BillingPriceV2Item(skuDetail=" + this.skuDetail + ")";
    }
}
