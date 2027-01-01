package com.newleaf.app.android.victor.webReward;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.k5c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/PurchaseResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", NotificationCompat.CATEGORY_STATUS, "", ErrorResponseData.JSON_ERROR_CODE, "", "<init>", "(Ljava/lang/String;I)V", "getStatus", "()Ljava/lang/String;", "getErrorCode", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PurchaseResp extends BaseBean {
    private final int errorCode;

    @NotNull
    private final String status;

    public PurchaseResp(@NotNull String str, int i2) {
        str.getClass();
        this.status = str;
        this.errorCode = i2;
    }

    public static /* synthetic */ PurchaseResp copy$default(PurchaseResp purchaseResp, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = purchaseResp.status;
        }
        if ((i3 & 2) != 0) {
            i2 = purchaseResp.errorCode;
        }
        return purchaseResp.copy(str, i2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final PurchaseResp copy(@NotNull String status, int errorCode) {
        status.getClass();
        return new PurchaseResp(status, errorCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseResp)) {
            return false;
        }
        PurchaseResp purchaseResp = (PurchaseResp) other;
        return Intrinsics.b(this.status, purchaseResp.status) && this.errorCode == purchaseResp.errorCode;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Integer.hashCode(this.errorCode) + (this.status.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return k5c.h(this.errorCode, "PurchaseResp(status=", this.status, ", errorCode=", ")");
    }

    public /* synthetic */ PurchaseResp(String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 0 : i2);
    }
}
