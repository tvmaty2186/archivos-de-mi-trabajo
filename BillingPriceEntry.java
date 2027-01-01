package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/BillingPriceEntry;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "skuDetail", "", "skuLocalDetail", "Lcom/newleaf/app/android/victor/webReward/BillingPriceIAP;", "<init>", "(Ljava/lang/Object;Lcom/newleaf/app/android/victor/webReward/BillingPriceIAP;)V", "getSkuDetail", "()Ljava/lang/Object;", "getSkuLocalDetail", "()Lcom/newleaf/app/android/victor/webReward/BillingPriceIAP;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BillingPriceEntry extends BaseBean {

    @Nullable
    private final Object skuDetail;

    @NotNull
    private final BillingPriceIAP skuLocalDetail;

    public BillingPriceEntry(@Nullable Object obj, @NotNull BillingPriceIAP billingPriceIAP) {
        billingPriceIAP.getClass();
        this.skuDetail = obj;
        this.skuLocalDetail = billingPriceIAP;
    }

    public static /* synthetic */ BillingPriceEntry copy$default(BillingPriceEntry billingPriceEntry, Object obj, BillingPriceIAP billingPriceIAP, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = billingPriceEntry.skuDetail;
        }
        if ((i2 & 2) != 0) {
            billingPriceIAP = billingPriceEntry.skuLocalDetail;
        }
        return billingPriceEntry.copy(obj, billingPriceIAP);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getSkuDetail() {
        return this.skuDetail;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BillingPriceIAP getSkuLocalDetail() {
        return this.skuLocalDetail;
    }

    @NotNull
    public final BillingPriceEntry copy(@Nullable Object skuDetail, @NotNull BillingPriceIAP skuLocalDetail) {
        skuLocalDetail.getClass();
        return new BillingPriceEntry(skuDetail, skuLocalDetail);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillingPriceEntry)) {
            return false;
        }
        BillingPriceEntry billingPriceEntry = (BillingPriceEntry) other;
        return Intrinsics.b(this.skuDetail, billingPriceEntry.skuDetail) && Intrinsics.b(this.skuLocalDetail, billingPriceEntry.skuLocalDetail);
    }

    @Nullable
    public final Object getSkuDetail() {
        return this.skuDetail;
    }

    @NotNull
    public final BillingPriceIAP getSkuLocalDetail() {
        return this.skuLocalDetail;
    }

    public int hashCode() {
        Object obj = this.skuDetail;
        return this.skuLocalDetail.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return "BillingPriceEntry(skuDetail=" + this.skuDetail + ", skuLocalDetail=" + this.skuLocalDetail + ")";
    }
}
