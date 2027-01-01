package com.newleaf.app.android.victor.paylib.iap;

import com.android.billingclient.api.Purchase;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/paylib/iap/PendingPurchase;", "Ljava/io/Serializable;", "<init>", "()V", "pendingPurchase", "Lcom/android/billingclient/api/Purchase;", "getPendingPurchase", "()Lcom/android/billingclient/api/Purchase;", "setPendingPurchase", "(Lcom/android/billingclient/api/Purchase;)V", "pendingProductType", "", "getPendingProductType", "()Ljava/lang/String;", "setPendingProductType", "(Ljava/lang/String;)V", "pendingRetryTime", "", "getPendingRetryTime", "()I", "setPendingRetryTime", "(I)V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PendingPurchase implements Serializable {

    @NotNull
    private String pendingProductType = "inapp";

    @Nullable
    private Purchase pendingPurchase;
    private int pendingRetryTime;

    @NotNull
    public final String getPendingProductType() {
        return this.pendingProductType;
    }

    @Nullable
    public final Purchase getPendingPurchase() {
        return this.pendingPurchase;
    }

    public final int getPendingRetryTime() {
        return this.pendingRetryTime;
    }

    public final void setPendingProductType(@NotNull String str) {
        str.getClass();
        this.pendingProductType = str;
    }

    public final void setPendingPurchase(@Nullable Purchase purchase) {
        this.pendingPurchase = purchase;
    }

    public final void setPendingRetryTime(int i2) {
        this.pendingRetryTime = i2;
    }
}
