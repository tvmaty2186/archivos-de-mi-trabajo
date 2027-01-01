package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/UpdateVipProductsParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "data", "Lcom/newleaf/app/android/victor/webReward/UpdateVipProductsData;", "<init>", "(Lcom/newleaf/app/android/victor/webReward/UpdateVipProductsData;)V", "getData", "()Lcom/newleaf/app/android/victor/webReward/UpdateVipProductsData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UpdateVipProductsParams extends BaseBean {

    @Nullable
    private final UpdateVipProductsData data;

    public UpdateVipProductsParams(@Nullable UpdateVipProductsData updateVipProductsData) {
        this.data = updateVipProductsData;
    }

    public static /* synthetic */ UpdateVipProductsParams copy$default(UpdateVipProductsParams updateVipProductsParams, UpdateVipProductsData updateVipProductsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            updateVipProductsData = updateVipProductsParams.data;
        }
        return updateVipProductsParams.copy(updateVipProductsData);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UpdateVipProductsData getData() {
        return this.data;
    }

    @NotNull
    public final UpdateVipProductsParams copy(@Nullable UpdateVipProductsData data) {
        return new UpdateVipProductsParams(data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UpdateVipProductsParams) && Intrinsics.b(this.data, ((UpdateVipProductsParams) other).data);
    }

    @Nullable
    public final UpdateVipProductsData getData() {
        return this.data;
    }

    public int hashCode() {
        UpdateVipProductsData updateVipProductsData = this.data;
        if (updateVipProductsData == null) {
            return 0;
        }
        return updateVipProductsData.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpdateVipProductsParams(data=" + this.data + ")";
    }
}
