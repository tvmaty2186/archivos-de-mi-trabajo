package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PayGoodsPrice;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "gte", "", "lte", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "getGte", "()Ljava/lang/Double;", "setGte", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getLte", "setLte", "component1", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/Double;)Lcom/newleaf/app/android/victor/bean/PayGoodsPrice;", "equals", "", "other", "", "hashCode", "", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayGoodsPrice extends BaseBean {

    @Nullable
    private Double gte;

    @Nullable
    private Double lte;

    public /* synthetic */ PayGoodsPrice(Double d, Double d2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : d, (i2 & 2) != 0 ? null : d2);
    }

    public static /* synthetic */ PayGoodsPrice copy$default(PayGoodsPrice payGoodsPrice, Double d, Double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d = payGoodsPrice.gte;
        }
        if ((i2 & 2) != 0) {
            d2 = payGoodsPrice.lte;
        }
        return payGoodsPrice.copy(d, d2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getGte() {
        return this.gte;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getLte() {
        return this.lte;
    }

    @NotNull
    public final PayGoodsPrice copy(@Nullable Double gte, @Nullable Double lte) {
        return new PayGoodsPrice(gte, lte);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayGoodsPrice)) {
            return false;
        }
        PayGoodsPrice payGoodsPrice = (PayGoodsPrice) other;
        return Intrinsics.b(this.gte, payGoodsPrice.gte) && Intrinsics.b(this.lte, payGoodsPrice.lte);
    }

    @Nullable
    public final Double getGte() {
        return this.gte;
    }

    @Nullable
    public final Double getLte() {
        return this.lte;
    }

    public int hashCode() {
        Double d = this.gte;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.lte;
        return iHashCode + (d2 != null ? d2.hashCode() : 0);
    }

    public final void setGte(@Nullable Double d) {
        this.gte = d;
    }

    public final void setLte(@Nullable Double d) {
        this.lte = d;
    }

    @NotNull
    public String toString() {
        return "PayGoodsPrice(gte=" + this.gte + ", lte=" + this.lte + ")";
    }

    public PayGoodsPrice(@Nullable Double d, @Nullable Double d2) {
        this.gte = d;
        this.lte = d2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PayGoodsPrice() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
