package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.k5c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u009e\u0001\u00106\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00107J\u0014\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0083\u0004J\n\u0010<\u001a\u00020\u0004HÖ\u0081\u0004J\n\u0010=\u001a\u00020>HÖ\u0081\u0004R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\"\u0010\u001c\"\u0004\b#\u0010\u001eR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b$\u0010\u001c\"\u0004\b%\u0010\u001eR\u001e\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b&\u0010\u001c\"\u0004\b'\u0010\u001eR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010\u0014R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0012\"\u0004\b+\u0010\u0014¨\u0006?"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PayGoodsConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "goods_types", "", "", "vip_types", "price", "Lcom/newleaf/app/android/victor/bean/PayGoodsPrice;", "show_good", "show_more", "show_style", "show_price", "show_num", "subscription", "iap", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/newleaf/app/android/victor/bean/PayGoodsPrice;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)V", "getGoods_types", "()Ljava/util/List;", "setGoods_types", "(Ljava/util/List;)V", "getVip_types", "setVip_types", "getPrice", "()Lcom/newleaf/app/android/victor/bean/PayGoodsPrice;", "setPrice", "(Lcom/newleaf/app/android/victor/bean/PayGoodsPrice;)V", "getShow_good", "()Ljava/lang/Integer;", "setShow_good", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getShow_more", "setShow_more", "getShow_style", "setShow_style", "getShow_price", "setShow_price", "getShow_num", "setShow_num", "getSubscription", "setSubscription", "getIap", "setIap", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/util/List;Ljava/util/List;Lcom/newleaf/app/android/victor/bean/PayGoodsPrice;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)Lcom/newleaf/app/android/victor/bean/PayGoodsConfig;", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayGoodsConfig extends BaseBean {

    @Nullable
    private List<Integer> goods_types;

    @Nullable
    private List<Integer> iap;

    @Nullable
    private PayGoodsPrice price;

    @Nullable
    private Integer show_good;

    @Nullable
    private Integer show_more;

    @Nullable
    private Integer show_num;

    @Nullable
    private Integer show_price;

    @Nullable
    private Integer show_style;

    @Nullable
    private List<Integer> subscription;

    @Nullable
    private List<Integer> vip_types;

    public /* synthetic */ PayGoodsConfig(List list, List list2, PayGoodsPrice payGoodsPrice, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, List list3, List list4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? null : list2, (i2 & 4) != 0 ? null : payGoodsPrice, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : num2, (i2 & 32) != 0 ? null : num3, (i2 & 64) != 0 ? null : num4, (i2 & 128) != 0 ? null : num5, (i2 & 256) != 0 ? null : list3, (i2 & 512) != 0 ? null : list4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayGoodsConfig copy$default(PayGoodsConfig payGoodsConfig, List list, List list2, PayGoodsPrice payGoodsPrice, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, List list3, List list4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = payGoodsConfig.goods_types;
        }
        if ((i2 & 2) != 0) {
            list2 = payGoodsConfig.vip_types;
        }
        if ((i2 & 4) != 0) {
            payGoodsPrice = payGoodsConfig.price;
        }
        if ((i2 & 8) != 0) {
            num = payGoodsConfig.show_good;
        }
        if ((i2 & 16) != 0) {
            num2 = payGoodsConfig.show_more;
        }
        if ((i2 & 32) != 0) {
            num3 = payGoodsConfig.show_style;
        }
        if ((i2 & 64) != 0) {
            num4 = payGoodsConfig.show_price;
        }
        if ((i2 & 128) != 0) {
            num5 = payGoodsConfig.show_num;
        }
        if ((i2 & 256) != 0) {
            list3 = payGoodsConfig.subscription;
        }
        if ((i2 & 512) != 0) {
            list4 = payGoodsConfig.iap;
        }
        List list5 = list3;
        List list6 = list4;
        Integer num6 = num4;
        Integer num7 = num5;
        Integer num8 = num2;
        Integer num9 = num3;
        return payGoodsConfig.copy(list, list2, payGoodsPrice, num, num8, num9, num6, num7, list5, list6);
    }

    @Nullable
    public final List<Integer> component1() {
        return this.goods_types;
    }

    @Nullable
    public final List<Integer> component10() {
        return this.iap;
    }

    @Nullable
    public final List<Integer> component2() {
        return this.vip_types;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PayGoodsPrice getPrice() {
        return this.price;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getShow_good() {
        return this.show_good;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getShow_more() {
        return this.show_more;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getShow_style() {
        return this.show_style;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getShow_price() {
        return this.show_price;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getShow_num() {
        return this.show_num;
    }

    @Nullable
    public final List<Integer> component9() {
        return this.subscription;
    }

    @NotNull
    public final PayGoodsConfig copy(@Nullable List<Integer> goods_types, @Nullable List<Integer> vip_types, @Nullable PayGoodsPrice price, @Nullable Integer show_good, @Nullable Integer show_more, @Nullable Integer show_style, @Nullable Integer show_price, @Nullable Integer show_num, @Nullable List<Integer> subscription, @Nullable List<Integer> iap) {
        return new PayGoodsConfig(goods_types, vip_types, price, show_good, show_more, show_style, show_price, show_num, subscription, iap);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayGoodsConfig)) {
            return false;
        }
        PayGoodsConfig payGoodsConfig = (PayGoodsConfig) other;
        return Intrinsics.b(this.goods_types, payGoodsConfig.goods_types) && Intrinsics.b(this.vip_types, payGoodsConfig.vip_types) && Intrinsics.b(this.price, payGoodsConfig.price) && Intrinsics.b(this.show_good, payGoodsConfig.show_good) && Intrinsics.b(this.show_more, payGoodsConfig.show_more) && Intrinsics.b(this.show_style, payGoodsConfig.show_style) && Intrinsics.b(this.show_price, payGoodsConfig.show_price) && Intrinsics.b(this.show_num, payGoodsConfig.show_num) && Intrinsics.b(this.subscription, payGoodsConfig.subscription) && Intrinsics.b(this.iap, payGoodsConfig.iap);
    }

    @Nullable
    public final List<Integer> getGoods_types() {
        return this.goods_types;
    }

    @Nullable
    public final List<Integer> getIap() {
        return this.iap;
    }

    @Nullable
    public final PayGoodsPrice getPrice() {
        return this.price;
    }

    @Nullable
    public final Integer getShow_good() {
        return this.show_good;
    }

    @Nullable
    public final Integer getShow_more() {
        return this.show_more;
    }

    @Nullable
    public final Integer getShow_num() {
        return this.show_num;
    }

    @Nullable
    public final Integer getShow_price() {
        return this.show_price;
    }

    @Nullable
    public final Integer getShow_style() {
        return this.show_style;
    }

    @Nullable
    public final List<Integer> getSubscription() {
        return this.subscription;
    }

    @Nullable
    public final List<Integer> getVip_types() {
        return this.vip_types;
    }

    public int hashCode() {
        List<Integer> list = this.goods_types;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Integer> list2 = this.vip_types;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        PayGoodsPrice payGoodsPrice = this.price;
        int iHashCode3 = (iHashCode2 + (payGoodsPrice == null ? 0 : payGoodsPrice.hashCode())) * 31;
        Integer num = this.show_good;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.show_more;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.show_style;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.show_price;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.show_num;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        List<Integer> list3 = this.subscription;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Integer> list4 = this.iap;
        return iHashCode9 + (list4 != null ? list4.hashCode() : 0);
    }

    public final void setGoods_types(@Nullable List<Integer> list) {
        this.goods_types = list;
    }

    public final void setIap(@Nullable List<Integer> list) {
        this.iap = list;
    }

    public final void setPrice(@Nullable PayGoodsPrice payGoodsPrice) {
        this.price = payGoodsPrice;
    }

    public final void setShow_good(@Nullable Integer num) {
        this.show_good = num;
    }

    public final void setShow_more(@Nullable Integer num) {
        this.show_more = num;
    }

    public final void setShow_num(@Nullable Integer num) {
        this.show_num = num;
    }

    public final void setShow_price(@Nullable Integer num) {
        this.show_price = num;
    }

    public final void setShow_style(@Nullable Integer num) {
        this.show_style = num;
    }

    public final void setSubscription(@Nullable List<Integer> list) {
        this.subscription = list;
    }

    public final void setVip_types(@Nullable List<Integer> list) {
        this.vip_types = list;
    }

    @NotNull
    public String toString() {
        List<Integer> list = this.goods_types;
        List<Integer> list2 = this.vip_types;
        PayGoodsPrice payGoodsPrice = this.price;
        Integer num = this.show_good;
        Integer num2 = this.show_more;
        Integer num3 = this.show_style;
        Integer num4 = this.show_price;
        Integer num5 = this.show_num;
        List<Integer> list3 = this.subscription;
        List<Integer> list4 = this.iap;
        StringBuilder sb = new StringBuilder("PayGoodsConfig(goods_types=");
        sb.append(list);
        sb.append(", vip_types=");
        sb.append(list2);
        sb.append(", price=");
        sb.append(payGoodsPrice);
        sb.append(", show_good=");
        sb.append(num);
        sb.append(", show_more=");
        k5c.u(sb, num2, ", show_style=", num3, ", show_price=");
        k5c.u(sb, num4, ", show_num=", num5, ", subscription=");
        sb.append(list3);
        sb.append(", iap=");
        sb.append(list4);
        sb.append(")");
        return sb.toString();
    }

    public PayGoodsConfig(@Nullable List<Integer> list, @Nullable List<Integer> list2, @Nullable PayGoodsPrice payGoodsPrice, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Integer num5, @Nullable List<Integer> list3, @Nullable List<Integer> list4) {
        this.goods_types = list;
        this.vip_types = list2;
        this.price = payGoodsPrice;
        this.show_good = num;
        this.show_more = num2;
        this.show_style = num3;
        this.show_price = num4;
        this.show_num = num5;
        this.subscription = list3;
        this.iap = list4;
    }

    public PayGoodsConfig() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }
}
