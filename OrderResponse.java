package com.newleaf.app.android.victor.bean;

import androidx.core.app.NotificationCompat;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.y02;
import defpackage.yz0;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b*\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jo\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0083\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00104\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016¨\u00065"}, d2 = {"Lcom/newleaf/app/android/victor/bean/OrderResponse;", "Lcom/newleaf/app/android/victor/base/BaseBean;", NotificationCompat.CATEGORY_STATUS, "", TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID, "", "approve_link", "merchant_order_id", "play_trace_id", "vip_transfer", "sub_lev_trans_type", "trans_merchant_order_id", "paymentLink", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getStatus", "()I", "setStatus", "(I)V", "getOrder_id", "()Ljava/lang/String;", "setOrder_id", "(Ljava/lang/String;)V", "getApprove_link", "setApprove_link", "getMerchant_order_id", "setMerchant_order_id", "getPlay_trace_id", "setPlay_trace_id", "getVip_transfer", "setVip_transfer", "getSub_lev_trans_type", "setSub_lev_trans_type", "getTrans_merchant_order_id", "setTrans_merchant_order_id", "getPaymentLink", "setPaymentLink", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OrderResponse extends BaseBean {

    @Nullable
    private String approve_link;

    @Nullable
    private String merchant_order_id;

    @Nullable
    private String order_id;

    @Nullable
    private String paymentLink;

    @Nullable
    private String play_trace_id;
    private int status;
    private int sub_lev_trans_type;

    @Nullable
    private String trans_merchant_order_id;
    private int vip_transfer;

    public /* synthetic */ OrderResponse(int i2, String str, String str2, String str3, String str4, int i3, int i4, String str5, String str6, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? null : str, (i5 & 4) != 0 ? null : str2, (i5 & 8) != 0 ? null : str3, (i5 & 16) != 0 ? null : str4, (i5 & 32) != 0 ? 0 : i3, (i5 & 64) != 0 ? 0 : i4, (i5 & 128) != 0 ? null : str5, (i5 & 256) != 0 ? null : str6);
    }

    public static /* synthetic */ OrderResponse copy$default(OrderResponse orderResponse, int i2, String str, String str2, String str3, String str4, int i3, int i4, String str5, String str6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = orderResponse.status;
        }
        if ((i5 & 2) != 0) {
            str = orderResponse.order_id;
        }
        if ((i5 & 4) != 0) {
            str2 = orderResponse.approve_link;
        }
        if ((i5 & 8) != 0) {
            str3 = orderResponse.merchant_order_id;
        }
        if ((i5 & 16) != 0) {
            str4 = orderResponse.play_trace_id;
        }
        if ((i5 & 32) != 0) {
            i3 = orderResponse.vip_transfer;
        }
        if ((i5 & 64) != 0) {
            i4 = orderResponse.sub_lev_trans_type;
        }
        if ((i5 & 128) != 0) {
            str5 = orderResponse.trans_merchant_order_id;
        }
        if ((i5 & 256) != 0) {
            str6 = orderResponse.paymentLink;
        }
        String str7 = str5;
        String str8 = str6;
        int i6 = i3;
        int i7 = i4;
        String str9 = str4;
        String str10 = str2;
        return orderResponse.copy(i2, str, str10, str3, str9, i6, i7, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrder_id() {
        return this.order_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getApprove_link() {
        return this.approve_link;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMerchant_order_id() {
        return this.merchant_order_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlay_trace_id() {
        return this.play_trace_id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getVip_transfer() {
        return this.vip_transfer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSub_lev_trans_type() {
        return this.sub_lev_trans_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTrans_merchant_order_id() {
        return this.trans_merchant_order_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPaymentLink() {
        return this.paymentLink;
    }

    @NotNull
    public final OrderResponse copy(int status, @Nullable String order_id, @Nullable String approve_link, @Nullable String merchant_order_id, @Nullable String play_trace_id, int vip_transfer, int sub_lev_trans_type, @Nullable String trans_merchant_order_id, @Nullable String paymentLink) {
        return new OrderResponse(status, order_id, approve_link, merchant_order_id, play_trace_id, vip_transfer, sub_lev_trans_type, trans_merchant_order_id, paymentLink);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderResponse)) {
            return false;
        }
        OrderResponse orderResponse = (OrderResponse) other;
        return this.status == orderResponse.status && Intrinsics.b(this.order_id, orderResponse.order_id) && Intrinsics.b(this.approve_link, orderResponse.approve_link) && Intrinsics.b(this.merchant_order_id, orderResponse.merchant_order_id) && Intrinsics.b(this.play_trace_id, orderResponse.play_trace_id) && this.vip_transfer == orderResponse.vip_transfer && this.sub_lev_trans_type == orderResponse.sub_lev_trans_type && Intrinsics.b(this.trans_merchant_order_id, orderResponse.trans_merchant_order_id) && Intrinsics.b(this.paymentLink, orderResponse.paymentLink);
    }

    @Nullable
    public final String getApprove_link() {
        return this.approve_link;
    }

    @Nullable
    public final String getMerchant_order_id() {
        return this.merchant_order_id;
    }

    @Nullable
    public final String getOrder_id() {
        return this.order_id;
    }

    @Nullable
    public final String getPaymentLink() {
        return this.paymentLink;
    }

    @Nullable
    public final String getPlay_trace_id() {
        return this.play_trace_id;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getSub_lev_trans_type() {
        return this.sub_lev_trans_type;
    }

    @Nullable
    public final String getTrans_merchant_order_id() {
        return this.trans_merchant_order_id;
    }

    public final int getVip_transfer() {
        return this.vip_transfer;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.status) * 31;
        String str = this.order_id;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.approve_link;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.merchant_order_id;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.play_trace_id;
        int iD = ij6.d(this.sub_lev_trans_type, ij6.d(this.vip_transfer, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31);
        String str5 = this.trans_merchant_order_id;
        int iHashCode5 = (iD + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.paymentLink;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setApprove_link(@Nullable String str) {
        this.approve_link = str;
    }

    public final void setMerchant_order_id(@Nullable String str) {
        this.merchant_order_id = str;
    }

    public final void setOrder_id(@Nullable String str) {
        this.order_id = str;
    }

    public final void setPaymentLink(@Nullable String str) {
        this.paymentLink = str;
    }

    public final void setPlay_trace_id(@Nullable String str) {
        this.play_trace_id = str;
    }

    public final void setStatus(int i2) {
        this.status = i2;
    }

    public final void setSub_lev_trans_type(int i2) {
        this.sub_lev_trans_type = i2;
    }

    public final void setTrans_merchant_order_id(@Nullable String str) {
        this.trans_merchant_order_id = str;
    }

    public final void setVip_transfer(int i2) {
        this.vip_transfer = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.status;
        String str = this.order_id;
        String str2 = this.approve_link;
        String str3 = this.merchant_order_id;
        String str4 = this.play_trace_id;
        int i3 = this.vip_transfer;
        int i4 = this.sub_lev_trans_type;
        String str5 = this.trans_merchant_order_id;
        String str6 = this.paymentLink;
        StringBuilder sbN = dv9.n(i2, "OrderResponse(status=", ", order_id=", str, ", approve_link=");
        dv9.x(sbN, str2, ", merchant_order_id=", str3, ", play_trace_id=");
        yz0.l(i3, str4, ", vip_transfer=", ", sub_lev_trans_type=", sbN);
        y02.p(i4, ", trans_merchant_order_id=", str5, ", paymentLink=", sbN);
        return dv9.l(sbN, str6, ")");
    }

    public OrderResponse(int i2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i3, int i4, @Nullable String str5, @Nullable String str6) {
        this.status = i2;
        this.order_id = str;
        this.approve_link = str2;
        this.merchant_order_id = str3;
        this.play_trace_id = str4;
        this.vip_transfer = i3;
        this.sub_lev_trans_type = i4;
        this.trans_merchant_order_id = str5;
        this.paymentLink = str6;
    }

    public OrderResponse() {
        this(0, null, null, null, null, 0, 0, null, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
    }
}
