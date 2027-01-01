package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u00109\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0007HÆ\u0003J\t\u0010<\u001a\u00020\u0007HÆ\u0003J\t\u0010=\u001a\u00020\u0007HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010@\u001a\u00020\u0007HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0011\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0003HÆ\u0003J\u0011\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J§\u0001\u0010E\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00032\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010IHÖ\u0083\u0004J\n\u0010J\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010K\u001a\u00020\fHÖ\u0081\u0004R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\r\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010 R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0018\"\u0004\b6\u0010\u001aR\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0018\"\u0004\b8\u0010\u001a¨\u0006L"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PayWays;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "iap", "", "Lcom/newleaf/app/android/victor/bean/PurchaseItem;", "subscription", "show_good", "", "show_more", "show_num", "show_price", "protection_url", "", "show_style", "retention_popup_config", "Lcom/newleaf/app/android/victor/bean/PayRetentionPopupConfig;", "enter_directly", "Lcom/newleaf/app/android/victor/bean/PayEnterDirectly;", "goods_configs", "Lcom/newleaf/app/android/victor/bean/PayGoodsConfig;", "all_pay_ways", "<init>", "(Ljava/util/List;Ljava/util/List;IIIILjava/lang/String;ILcom/newleaf/app/android/victor/bean/PayRetentionPopupConfig;Lcom/newleaf/app/android/victor/bean/PayEnterDirectly;Ljava/util/List;Ljava/util/List;)V", "getIap", "()Ljava/util/List;", "setIap", "(Ljava/util/List;)V", "getSubscription", "setSubscription", "getShow_good", "()I", "setShow_good", "(I)V", "getShow_more", "setShow_more", "getShow_num", "setShow_num", "getShow_price", "setShow_price", "getProtection_url", "()Ljava/lang/String;", "setProtection_url", "(Ljava/lang/String;)V", "getShow_style", "setShow_style", "getRetention_popup_config", "()Lcom/newleaf/app/android/victor/bean/PayRetentionPopupConfig;", "setRetention_popup_config", "(Lcom/newleaf/app/android/victor/bean/PayRetentionPopupConfig;)V", "getEnter_directly", "()Lcom/newleaf/app/android/victor/bean/PayEnterDirectly;", "setEnter_directly", "(Lcom/newleaf/app/android/victor/bean/PayEnterDirectly;)V", "getGoods_configs", "setGoods_configs", "getAll_pay_ways", "setAll_pay_ways", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayWays extends BaseBean {

    @Nullable
    private List<PurchaseItem> all_pay_ways;

    @Nullable
    private PayEnterDirectly enter_directly;

    @Nullable
    private List<PayGoodsConfig> goods_configs;

    @Nullable
    private List<PurchaseItem> iap;

    @Nullable
    private String protection_url;

    @Nullable
    private PayRetentionPopupConfig retention_popup_config;
    private int show_good;
    private int show_more;
    private int show_num;
    private int show_price;
    private int show_style;

    @Nullable
    private List<PurchaseItem> subscription;

    public /* synthetic */ PayWays(List list, List list2, int i2, int i3, int i4, int i5, String str, int i6, PayRetentionPopupConfig payRetentionPopupConfig, PayEnterDirectly payEnterDirectly, List list3, List list4, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : list, (i7 & 2) != 0 ? null : list2, (i7 & 4) != 0 ? 0 : i2, (i7 & 8) == 0 ? i3 : 0, (i7 & 16) != 0 ? 1 : i4, (i7 & 32) != 0 ? 1 : i5, (i7 & 64) != 0 ? "" : str, (i7 & 128) == 0 ? i6 : 1, (i7 & 256) != 0 ? null : payRetentionPopupConfig, (i7 & 512) != 0 ? null : payEnterDirectly, (i7 & 1024) != 0 ? null : list3, (i7 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : list4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayWays copy$default(PayWays payWays, List list, List list2, int i2, int i3, int i4, int i5, String str, int i6, PayRetentionPopupConfig payRetentionPopupConfig, PayEnterDirectly payEnterDirectly, List list3, List list4, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = payWays.iap;
        }
        if ((i7 & 2) != 0) {
            list2 = payWays.subscription;
        }
        if ((i7 & 4) != 0) {
            i2 = payWays.show_good;
        }
        if ((i7 & 8) != 0) {
            i3 = payWays.show_more;
        }
        if ((i7 & 16) != 0) {
            i4 = payWays.show_num;
        }
        if ((i7 & 32) != 0) {
            i5 = payWays.show_price;
        }
        if ((i7 & 64) != 0) {
            str = payWays.protection_url;
        }
        if ((i7 & 128) != 0) {
            i6 = payWays.show_style;
        }
        if ((i7 & 256) != 0) {
            payRetentionPopupConfig = payWays.retention_popup_config;
        }
        if ((i7 & 512) != 0) {
            payEnterDirectly = payWays.enter_directly;
        }
        if ((i7 & 1024) != 0) {
            list3 = payWays.goods_configs;
        }
        if ((i7 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
            list4 = payWays.all_pay_ways;
        }
        List list5 = list3;
        List list6 = list4;
        PayRetentionPopupConfig payRetentionPopupConfig2 = payRetentionPopupConfig;
        PayEnterDirectly payEnterDirectly2 = payEnterDirectly;
        String str2 = str;
        int i8 = i6;
        int i9 = i4;
        int i10 = i5;
        return payWays.copy(list, list2, i2, i3, i9, i10, str2, i8, payRetentionPopupConfig2, payEnterDirectly2, list5, list6);
    }

    @Nullable
    public final List<PurchaseItem> component1() {
        return this.iap;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PayEnterDirectly getEnter_directly() {
        return this.enter_directly;
    }

    @Nullable
    public final List<PayGoodsConfig> component11() {
        return this.goods_configs;
    }

    @Nullable
    public final List<PurchaseItem> component12() {
        return this.all_pay_ways;
    }

    @Nullable
    public final List<PurchaseItem> component2() {
        return this.subscription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getShow_good() {
        return this.show_good;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getShow_more() {
        return this.show_more;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getShow_num() {
        return this.show_num;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getShow_price() {
        return this.show_price;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProtection_url() {
        return this.protection_url;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getShow_style() {
        return this.show_style;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PayRetentionPopupConfig getRetention_popup_config() {
        return this.retention_popup_config;
    }

    @NotNull
    public final PayWays copy(@Nullable List<PurchaseItem> iap, @Nullable List<PurchaseItem> subscription, int show_good, int show_more, int show_num, int show_price, @Nullable String protection_url, int show_style, @Nullable PayRetentionPopupConfig retention_popup_config, @Nullable PayEnterDirectly enter_directly, @Nullable List<PayGoodsConfig> goods_configs, @Nullable List<PurchaseItem> all_pay_ways) {
        return new PayWays(iap, subscription, show_good, show_more, show_num, show_price, protection_url, show_style, retention_popup_config, enter_directly, goods_configs, all_pay_ways);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayWays)) {
            return false;
        }
        PayWays payWays = (PayWays) other;
        return Intrinsics.b(this.iap, payWays.iap) && Intrinsics.b(this.subscription, payWays.subscription) && this.show_good == payWays.show_good && this.show_more == payWays.show_more && this.show_num == payWays.show_num && this.show_price == payWays.show_price && Intrinsics.b(this.protection_url, payWays.protection_url) && this.show_style == payWays.show_style && Intrinsics.b(this.retention_popup_config, payWays.retention_popup_config) && Intrinsics.b(this.enter_directly, payWays.enter_directly) && Intrinsics.b(this.goods_configs, payWays.goods_configs) && Intrinsics.b(this.all_pay_ways, payWays.all_pay_ways);
    }

    @Nullable
    public final List<PurchaseItem> getAll_pay_ways() {
        return this.all_pay_ways;
    }

    @Nullable
    public final PayEnterDirectly getEnter_directly() {
        return this.enter_directly;
    }

    @Nullable
    public final List<PayGoodsConfig> getGoods_configs() {
        return this.goods_configs;
    }

    @Nullable
    public final List<PurchaseItem> getIap() {
        return this.iap;
    }

    @Nullable
    public final String getProtection_url() {
        return this.protection_url;
    }

    @Nullable
    public final PayRetentionPopupConfig getRetention_popup_config() {
        return this.retention_popup_config;
    }

    public final int getShow_good() {
        return this.show_good;
    }

    public final int getShow_more() {
        return this.show_more;
    }

    public final int getShow_num() {
        return this.show_num;
    }

    public final int getShow_price() {
        return this.show_price;
    }

    public final int getShow_style() {
        return this.show_style;
    }

    @Nullable
    public final List<PurchaseItem> getSubscription() {
        return this.subscription;
    }

    public int hashCode() {
        List<PurchaseItem> list = this.iap;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PurchaseItem> list2 = this.subscription;
        int iD = ij6.d(this.show_price, ij6.d(this.show_num, ij6.d(this.show_more, ij6.d(this.show_good, (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31, 31), 31), 31), 31);
        String str = this.protection_url;
        int iD2 = ij6.d(this.show_style, (iD + (str == null ? 0 : str.hashCode())) * 31, 31);
        PayRetentionPopupConfig payRetentionPopupConfig = this.retention_popup_config;
        int iHashCode2 = (iD2 + (payRetentionPopupConfig == null ? 0 : payRetentionPopupConfig.hashCode())) * 31;
        PayEnterDirectly payEnterDirectly = this.enter_directly;
        int iHashCode3 = (iHashCode2 + (payEnterDirectly == null ? 0 : payEnterDirectly.hashCode())) * 31;
        List<PayGoodsConfig> list3 = this.goods_configs;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<PurchaseItem> list4 = this.all_pay_ways;
        return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
    }

    public final void setAll_pay_ways(@Nullable List<PurchaseItem> list) {
        this.all_pay_ways = list;
    }

    public final void setEnter_directly(@Nullable PayEnterDirectly payEnterDirectly) {
        this.enter_directly = payEnterDirectly;
    }

    public final void setGoods_configs(@Nullable List<PayGoodsConfig> list) {
        this.goods_configs = list;
    }

    public final void setIap(@Nullable List<PurchaseItem> list) {
        this.iap = list;
    }

    public final void setProtection_url(@Nullable String str) {
        this.protection_url = str;
    }

    public final void setRetention_popup_config(@Nullable PayRetentionPopupConfig payRetentionPopupConfig) {
        this.retention_popup_config = payRetentionPopupConfig;
    }

    public final void setShow_good(int i2) {
        this.show_good = i2;
    }

    public final void setShow_more(int i2) {
        this.show_more = i2;
    }

    public final void setShow_num(int i2) {
        this.show_num = i2;
    }

    public final void setShow_price(int i2) {
        this.show_price = i2;
    }

    public final void setShow_style(int i2) {
        this.show_style = i2;
    }

    public final void setSubscription(@Nullable List<PurchaseItem> list) {
        this.subscription = list;
    }

    @NotNull
    public String toString() {
        List<PurchaseItem> list = this.iap;
        List<PurchaseItem> list2 = this.subscription;
        int i2 = this.show_good;
        int i3 = this.show_more;
        int i4 = this.show_num;
        int i5 = this.show_price;
        String str = this.protection_url;
        int i6 = this.show_style;
        PayRetentionPopupConfig payRetentionPopupConfig = this.retention_popup_config;
        PayEnterDirectly payEnterDirectly = this.enter_directly;
        List<PayGoodsConfig> list3 = this.goods_configs;
        List<PurchaseItem> list4 = this.all_pay_ways;
        StringBuilder sb = new StringBuilder("PayWays(iap=");
        sb.append(list);
        sb.append(", subscription=");
        sb.append(list2);
        sb.append(", show_good=");
        dv9.r(i2, i3, ", show_more=", ", show_num=", sb);
        dv9.r(i4, i5, ", show_price=", ", protection_url=", sb);
        yz0.l(i6, str, ", show_style=", ", retention_popup_config=", sb);
        sb.append(payRetentionPopupConfig);
        sb.append(", enter_directly=");
        sb.append(payEnterDirectly);
        sb.append(", goods_configs=");
        sb.append(list3);
        sb.append(", all_pay_ways=");
        sb.append(list4);
        sb.append(")");
        return sb.toString();
    }

    public PayWays(@Nullable List<PurchaseItem> list, @Nullable List<PurchaseItem> list2, int i2, int i3, int i4, int i5, @Nullable String str, int i6, @Nullable PayRetentionPopupConfig payRetentionPopupConfig, @Nullable PayEnterDirectly payEnterDirectly, @Nullable List<PayGoodsConfig> list3, @Nullable List<PurchaseItem> list4) {
        this.iap = list;
        this.subscription = list2;
        this.show_good = i2;
        this.show_more = i3;
        this.show_num = i4;
        this.show_price = i5;
        this.protection_url = str;
        this.show_style = i6;
        this.retention_popup_config = payRetentionPopupConfig;
        this.enter_directly = payEnterDirectly;
        this.goods_configs = list3;
        this.all_pay_ways = list4;
    }

    public PayWays() {
        this(null, null, 0, 0, 0, 0, null, 0, null, null, null, null, 4095, null);
    }
}
