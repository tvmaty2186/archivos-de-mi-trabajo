package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096\u0082\u0004J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J;\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\n\u0010#\u001a\u00020\bHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PaypalOrderInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "orderId", "", "merchantOrderId", "approveLink", "ownerUid", "gid", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getOrderId", "()Ljava/lang/String;", "setOrderId", "(Ljava/lang/String;)V", "getMerchantOrderId", "setMerchantOrderId", "getApproveLink", "setApproveLink", "getOwnerUid", "setOwnerUid", "getGid", "()I", "setGid", "(I)V", "equals", "", "other", "", "component1", "component2", "component3", "component4", "component5", "copy", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaypalOrderInfo extends BaseBean {

    @NotNull
    private String approveLink;
    private int gid;

    @NotNull
    private String merchantOrderId;

    @NotNull
    private String orderId;

    @NotNull
    private String ownerUid;

    public PaypalOrderInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2) {
        ij6.w(str, str2, str3, str4);
        this.orderId = str;
        this.merchantOrderId = str2;
        this.approveLink = str3;
        this.ownerUid = str4;
        this.gid = i2;
    }

    public static /* synthetic */ PaypalOrderInfo copy$default(PaypalOrderInfo paypalOrderInfo, String str, String str2, String str3, String str4, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = paypalOrderInfo.orderId;
        }
        if ((i3 & 2) != 0) {
            str2 = paypalOrderInfo.merchantOrderId;
        }
        if ((i3 & 4) != 0) {
            str3 = paypalOrderInfo.approveLink;
        }
        if ((i3 & 8) != 0) {
            str4 = paypalOrderInfo.ownerUid;
        }
        if ((i3 & 16) != 0) {
            i2 = paypalOrderInfo.gid;
        }
        int i4 = i2;
        String str5 = str3;
        return paypalOrderInfo.copy(str, str2, str5, str4, i4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMerchantOrderId() {
        return this.merchantOrderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getApproveLink() {
        return this.approveLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOwnerUid() {
        return this.ownerUid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getGid() {
        return this.gid;
    }

    @NotNull
    public final PaypalOrderInfo copy(@NotNull String orderId, @NotNull String merchantOrderId, @NotNull String approveLink, @NotNull String ownerUid, int gid) {
        orderId.getClass();
        merchantOrderId.getClass();
        approveLink.getClass();
        ownerUid.getClass();
        return new PaypalOrderInfo(orderId, merchantOrderId, approveLink, ownerUid, gid);
    }

    public boolean equals(@Nullable Object other) {
        if (other instanceof PaypalOrderInfo) {
            PaypalOrderInfo paypalOrderInfo = (PaypalOrderInfo) other;
            if (Intrinsics.b(this.orderId, paypalOrderInfo.orderId) && Intrinsics.b(this.ownerUid, paypalOrderInfo.ownerUid)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String getApproveLink() {
        return this.approveLink;
    }

    public final int getGid() {
        return this.gid;
    }

    @NotNull
    public final String getMerchantOrderId() {
        return this.merchantOrderId;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final String getOwnerUid() {
        return this.ownerUid;
    }

    public int hashCode() {
        return Integer.hashCode(this.gid) + y02.d(y02.d(y02.d(this.orderId.hashCode() * 31, 31, this.merchantOrderId), 31, this.approveLink), 31, this.ownerUid);
    }

    public final void setApproveLink(@NotNull String str) {
        str.getClass();
        this.approveLink = str;
    }

    public final void setGid(int i2) {
        this.gid = i2;
    }

    public final void setMerchantOrderId(@NotNull String str) {
        str.getClass();
        this.merchantOrderId = str;
    }

    public final void setOrderId(@NotNull String str) {
        str.getClass();
        this.orderId = str;
    }

    public final void setOwnerUid(@NotNull String str) {
        str.getClass();
        this.ownerUid = str;
    }

    @NotNull
    public String toString() {
        String str = this.orderId;
        String str2 = this.merchantOrderId;
        String str3 = this.approveLink;
        String str4 = this.ownerUid;
        int i2 = this.gid;
        StringBuilder sbO = dv9.o("PaypalOrderInfo(orderId=", str, ", merchantOrderId=", str2, ", approveLink=");
        dv9.x(sbO, str3, ", ownerUid=", str4, ", gid=");
        return js1.k(sbO, ")", i2);
    }

    public /* synthetic */ PaypalOrderInfo(String str, String str2, String str3, String str4, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i3 & 16) != 0 ? 1 : i2);
    }
}
