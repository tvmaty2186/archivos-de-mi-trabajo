package com.newleaf.app.android.victor.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.JsonObject;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u00104\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00101\"\u0004\b6\u00103R\u001c\u00107\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00101\"\u0004\b9\u00103R\u001c\u0010:\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00101\"\u0004\b<\u00103R\u001c\u0010=\u001a\u0004\u0018\u00010>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010C\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u00101\"\u0004\bE\u00103¨\u0006F"}, d2 = {"Lcom/newleaf/app/android/victor/bean/CheckResponse;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "<init>", "()V", "err_code", "", "getErr_code", "()I", "setErr_code", "(I)V", NotificationCompat.CATEGORY_STATUS, "getStatus", "setStatus", "coins", "getCoins", "setCoins", "bonus", "getBonus", "setBonus", "add_coins", "getAdd_coins", "setAdd_coins", "add_bonus", "getAdd_bonus", "setAdd_bonus", "add_points", "getAdd_points", "setAdd_points", "points", "getPoints", "setPoints", "amount", "", "getAmount", "()D", "setAmount", "(D)V", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "setAccount", "(Lcom/newleaf/app/android/victor/bean/Account;)V", "order_type", "getOrder_type", "setOrder_type", "play_trace_id", "", "getPlay_trace_id", "()Ljava/lang/String;", "setPlay_trace_id", "(Ljava/lang/String;)V", "pay_channel", "getPay_channel", "setPay_channel", "merchant_order_id", "getMerchant_order_id", "setMerchant_order_id", "payment_method", "getPayment_method", "setPayment_method", "discount_info", "Lcom/google/gson/JsonObject;", "getDiscount_info", "()Lcom/google/gson/JsonObject;", "setDiscount_info", "(Lcom/google/gson/JsonObject;)V", "sever_payment_info", "getSever_payment_info", "setSever_payment_info", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheckResponse extends BaseBean {

    @Nullable
    private Account account;
    private int add_bonus;
    private int add_coins;
    private int add_points;
    private double amount;
    private int bonus;
    private int coins;

    @Nullable
    private JsonObject discount_info;
    private int err_code;
    private int order_type;

    @Nullable
    private String play_trace_id;
    private int points;

    @Nullable
    private String sever_payment_info;
    private int status;

    @Nullable
    private String pay_channel = MBridgeConstans.ENDCARD_URL_TYPE_PL;

    @Nullable
    private String merchant_order_id = "";

    @Nullable
    private String payment_method = "";

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    public final int getAdd_bonus() {
        return this.add_bonus;
    }

    public final int getAdd_coins() {
        return this.add_coins;
    }

    public final int getAdd_points() {
        return this.add_points;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final int getBonus() {
        return this.bonus;
    }

    public final int getCoins() {
        return this.coins;
    }

    @Nullable
    public final JsonObject getDiscount_info() {
        return this.discount_info;
    }

    public final int getErr_code() {
        return this.err_code;
    }

    @Nullable
    public final String getMerchant_order_id() {
        return this.merchant_order_id;
    }

    public final int getOrder_type() {
        return this.order_type;
    }

    @Nullable
    public final String getPay_channel() {
        return this.pay_channel;
    }

    @Nullable
    public final String getPayment_method() {
        return this.payment_method;
    }

    @Nullable
    public final String getPlay_trace_id() {
        return this.play_trace_id;
    }

    public final int getPoints() {
        return this.points;
    }

    @Nullable
    public final String getSever_payment_info() {
        return this.sever_payment_info;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setAccount(@Nullable Account account) {
        this.account = account;
    }

    public final void setAdd_bonus(int i2) {
        this.add_bonus = i2;
    }

    public final void setAdd_coins(int i2) {
        this.add_coins = i2;
    }

    public final void setAdd_points(int i2) {
        this.add_points = i2;
    }

    public final void setAmount(double d) {
        this.amount = d;
    }

    public final void setBonus(int i2) {
        this.bonus = i2;
    }

    public final void setCoins(int i2) {
        this.coins = i2;
    }

    public final void setDiscount_info(@Nullable JsonObject jsonObject) {
        this.discount_info = jsonObject;
    }

    public final void setErr_code(int i2) {
        this.err_code = i2;
    }

    public final void setMerchant_order_id(@Nullable String str) {
        this.merchant_order_id = str;
    }

    public final void setOrder_type(int i2) {
        this.order_type = i2;
    }

    public final void setPay_channel(@Nullable String str) {
        this.pay_channel = str;
    }

    public final void setPayment_method(@Nullable String str) {
        this.payment_method = str;
    }

    public final void setPlay_trace_id(@Nullable String str) {
        this.play_trace_id = str;
    }

    public final void setPoints(int i2) {
        this.points = i2;
    }

    public final void setSever_payment_info(@Nullable String str) {
        this.sever_payment_info = str;
    }

    public final void setStatus(int i2) {
        this.status = i2;
    }
}
