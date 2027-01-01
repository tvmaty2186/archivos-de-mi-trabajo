package com.newleaf.app.android.victor.bean;

import androidx.core.app.NotificationCompat;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"Lcom/newleaf/app/android/victor/bean/CreateOrderResponse;", "Ljava/io/Serializable;", "<init>", "()V", NotificationCompat.CATEGORY_STATUS, "", "getStatus", "()I", "setStatus", "(I)V", TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID, "", "getOrder_id", "()Ljava/lang/String;", "setOrder_id", "(Ljava/lang/String;)V", "approve_link", "getApprove_link", "setApprove_link", "merchant_order_id", "getMerchant_order_id", "setMerchant_order_id", "play_trace_id", "getPlay_trace_id", "setPlay_trace_id", "vip_transfer", "getVip_transfer", "setVip_transfer", "sub_lev_trans_type", "getSub_lev_trans_type", "setSub_lev_trans_type", "trans_merchant_order_id", "getTrans_merchant_order_id", "setTrans_merchant_order_id", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CreateOrderResponse implements Serializable {

    @Nullable
    private String approve_link;

    @Nullable
    private String merchant_order_id;

    @Nullable
    private String order_id;

    @Nullable
    private String play_trace_id;
    private int status;
    private int sub_lev_trans_type;

    @Nullable
    private String trans_merchant_order_id;
    private int vip_transfer;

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

    public final void setApprove_link(@Nullable String str) {
        this.approve_link = str;
    }

    public final void setMerchant_order_id(@Nullable String str) {
        this.merchant_order_id = str;
    }

    public final void setOrder_id(@Nullable String str) {
        this.order_id = str;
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
}
