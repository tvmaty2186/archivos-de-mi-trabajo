package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/bean/ThirdPrice;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "price", "", "thirdDiscount_price", "promotion_price", "thirdDiscount_promotion_price", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPrice", "()Ljava/lang/String;", "setPrice", "(Ljava/lang/String;)V", "getThirdDiscount_price", "setThirdDiscount_price", "getPromotion_price", "setPromotion_price", "getThirdDiscount_promotion_price", "setThirdDiscount_promotion_price", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ThirdPrice extends BaseBean {

    @NotNull
    private String price;

    @NotNull
    private String promotion_price;

    @NotNull
    private String thirdDiscount_price;

    @NotNull
    private String thirdDiscount_promotion_price;

    public /* synthetic */ ThirdPrice(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4);
    }

    public static /* synthetic */ ThirdPrice copy$default(ThirdPrice thirdPrice, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = thirdPrice.price;
        }
        if ((i2 & 2) != 0) {
            str2 = thirdPrice.thirdDiscount_price;
        }
        if ((i2 & 4) != 0) {
            str3 = thirdPrice.promotion_price;
        }
        if ((i2 & 8) != 0) {
            str4 = thirdPrice.thirdDiscount_promotion_price;
        }
        return thirdPrice.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getThirdDiscount_price() {
        return this.thirdDiscount_price;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPromotion_price() {
        return this.promotion_price;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThirdDiscount_promotion_price() {
        return this.thirdDiscount_promotion_price;
    }

    @NotNull
    public final ThirdPrice copy(@NotNull String price, @NotNull String thirdDiscount_price, @NotNull String promotion_price, @NotNull String thirdDiscount_promotion_price) {
        price.getClass();
        thirdDiscount_price.getClass();
        promotion_price.getClass();
        thirdDiscount_promotion_price.getClass();
        return new ThirdPrice(price, thirdDiscount_price, promotion_price, thirdDiscount_promotion_price);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThirdPrice)) {
            return false;
        }
        ThirdPrice thirdPrice = (ThirdPrice) other;
        return Intrinsics.b(this.price, thirdPrice.price) && Intrinsics.b(this.thirdDiscount_price, thirdPrice.thirdDiscount_price) && Intrinsics.b(this.promotion_price, thirdPrice.promotion_price) && Intrinsics.b(this.thirdDiscount_promotion_price, thirdPrice.thirdDiscount_promotion_price);
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    public final String getPromotion_price() {
        return this.promotion_price;
    }

    @NotNull
    public final String getThirdDiscount_price() {
        return this.thirdDiscount_price;
    }

    @NotNull
    public final String getThirdDiscount_promotion_price() {
        return this.thirdDiscount_promotion_price;
    }

    public int hashCode() {
        return this.thirdDiscount_promotion_price.hashCode() + y02.d(y02.d(this.price.hashCode() * 31, 31, this.thirdDiscount_price), 31, this.promotion_price);
    }

    public final void setPrice(@NotNull String str) {
        str.getClass();
        this.price = str;
    }

    public final void setPromotion_price(@NotNull String str) {
        str.getClass();
        this.promotion_price = str;
    }

    public final void setThirdDiscount_price(@NotNull String str) {
        str.getClass();
        this.thirdDiscount_price = str;
    }

    public final void setThirdDiscount_promotion_price(@NotNull String str) {
        str.getClass();
        this.thirdDiscount_promotion_price = str;
    }

    @NotNull
    public String toString() {
        String str = this.price;
        String str2 = this.thirdDiscount_price;
        return v10.j(dv9.o("ThirdPrice(price=", str, ", thirdDiscount_price=", str2, ", promotion_price="), this.promotion_price, ", thirdDiscount_promotion_price=", this.thirdDiscount_promotion_price, ")");
    }

    public ThirdPrice(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        ij6.w(str, str2, str3, str4);
        this.price = str;
        this.thirdDiscount_price = str2;
        this.promotion_price = str3;
        this.thirdDiscount_promotion_price = str4;
    }

    public ThirdPrice() {
        this(null, null, null, null, 15, null);
    }
}
