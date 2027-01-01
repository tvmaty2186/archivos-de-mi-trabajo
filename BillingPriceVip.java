package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/BillingPriceVip;", "Lcom/newleaf/app/android/victor/webReward/BillingPriceIAP;", "disPrice", "", "disPriceNum", "", "discountOff", "", "<init>", "(Ljava/lang/String;JI)V", "getDisPrice", "()Ljava/lang/String;", "getDisPriceNum", "()J", "getDiscountOff", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BillingPriceVip extends BillingPriceIAP {

    @NotNull
    private final String disPrice;
    private final long disPriceNum;
    private final int discountOff;

    public BillingPriceVip(@NotNull String str, long j, int i2) {
        str.getClass();
        this.disPrice = str;
        this.disPriceNum = j;
        this.discountOff = i2;
    }

    public static /* synthetic */ BillingPriceVip copy$default(BillingPriceVip billingPriceVip, String str, long j, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = billingPriceVip.disPrice;
        }
        if ((i3 & 2) != 0) {
            j = billingPriceVip.disPriceNum;
        }
        if ((i3 & 4) != 0) {
            i2 = billingPriceVip.discountOff;
        }
        return billingPriceVip.copy(str, j, i2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisPrice() {
        return this.disPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getDisPriceNum() {
        return this.disPriceNum;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDiscountOff() {
        return this.discountOff;
    }

    @NotNull
    public final BillingPriceVip copy(@NotNull String disPrice, long disPriceNum, int discountOff) {
        disPrice.getClass();
        return new BillingPriceVip(disPrice, disPriceNum, discountOff);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillingPriceVip)) {
            return false;
        }
        BillingPriceVip billingPriceVip = (BillingPriceVip) other;
        return Intrinsics.b(this.disPrice, billingPriceVip.disPrice) && this.disPriceNum == billingPriceVip.disPriceNum && this.discountOff == billingPriceVip.discountOff;
    }

    @NotNull
    public final String getDisPrice() {
        return this.disPrice;
    }

    public final long getDisPriceNum() {
        return this.disPriceNum;
    }

    public final int getDiscountOff() {
        return this.discountOff;
    }

    public int hashCode() {
        return Integer.hashCode(this.discountOff) + y02.c(this.disPrice.hashCode() * 31, 31, this.disPriceNum);
    }

    @NotNull
    public String toString() {
        String str = this.disPrice;
        long j = this.disPriceNum;
        int i2 = this.discountOff;
        StringBuilder sb = new StringBuilder("BillingPriceVip(disPrice=");
        sb.append(str);
        sb.append(", disPriceNum=");
        sb.append(j);
        return v10.i(sb, ", discountOff=", i2, ")");
    }
}
