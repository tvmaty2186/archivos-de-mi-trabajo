package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/BillingPriceIAP;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "<init>", "()V", "has_discount", "", "getHas_discount", "()I", "setHas_discount", "(I)V", "price", "", "getPrice", "()Ljava/lang/String;", "setPrice", "(Ljava/lang/String;)V", "priceNum", "", "getPriceNum", "()J", "setPriceNum", "(J)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BillingPriceIAP extends BaseBean {
    private int has_discount;

    @NotNull
    private String price = "";
    private long priceNum;

    public final int getHas_discount() {
        return this.has_discount;
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    public final long getPriceNum() {
        return this.priceNum;
    }

    public final void setHas_discount(int i2) {
        this.has_discount = i2;
    }

    public final void setPrice(@NotNull String str) {
        str.getClass();
        this.price = str;
    }

    public final void setPriceNum(long j) {
        this.priceNum = j;
    }
}
