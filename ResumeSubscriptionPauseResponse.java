package com.newleaf.app.android.victor.bean;

import androidx.core.app.NotificationCompat;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.vx8;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u0000 92\u00020\u0001:\u0001:B_\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJh\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0012J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0010J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b(\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010+R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b,\u0010\u0010\"\u0004\b-\u0010+R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010&\u001a\u0004\b.\u0010\u0012\"\u0004\b/\u00100R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010\u0018\"\u0004\b3\u00104R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00105\u001a\u0004\b6\u0010\u001a\"\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/newleaf/app/android/victor/bean/ResumeSubscriptionPauseResponse;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", NotificationCompat.CATEGORY_STATUS, "", TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID, "renewal_url", "result_code", "err_code", "err_msg", "Lcom/newleaf/app/android/victor/bean/Account;", "account", "withCoupon", "<init>", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/newleaf/app/android/victor/bean/Account;Ljava/lang/Integer;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Lcom/newleaf/app/android/victor/bean/Account;", "component8", "()Ljava/lang/Integer;", "copy", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/newleaf/app/android/victor/bean/Account;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/bean/ResumeSubscriptionPauseResponse;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getStatus", "Ljava/lang/String;", "getOrder_id", "getRenewal_url", "getResult_code", "setResult_code", "(I)V", "getErr_code", "setErr_code", "getErr_msg", "setErr_msg", "(Ljava/lang/String;)V", "Lcom/newleaf/app/android/victor/bean/Account;", "getAccount", "setAccount", "(Lcom/newleaf/app/android/victor/bean/Account;)V", "Ljava/lang/Integer;", "getWithCoupon", "setWithCoupon", "(Ljava/lang/Integer;)V", "Companion", "vx8", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ResumeSubscriptionPauseResponse extends BaseBean {

    @NotNull
    public static final vx8 Companion = new vx8();
    public static final int RESULT_RENEWAL_PAYMENT_FAILED = 3;
    public static final int RESULT_RENEWAL_PAYMENT_PUASED = 1;
    public static final int RESULT_RENEWAL_PAYMENT_SUCCESS = 2;

    @Nullable
    private Account account;
    private int err_code;

    @NotNull
    private String err_msg;

    @Nullable
    private final String order_id;

    @Nullable
    private final String renewal_url;
    private int result_code;
    private final int status;

    @Nullable
    private Integer withCoupon;

    public /* synthetic */ ResumeSubscriptionPauseResponse(int i2, String str, String str2, int i3, int i4, String str3, Account account, Integer num, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? null : str, (i5 & 4) != 0 ? null : str2, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) != 0 ? 0 : i4, (i5 & 32) != 0 ? "" : str3, (i5 & 64) != 0 ? null : account, (i5 & 128) != 0 ? 0 : num);
    }

    public static /* synthetic */ ResumeSubscriptionPauseResponse copy$default(ResumeSubscriptionPauseResponse resumeSubscriptionPauseResponse, int i2, String str, String str2, int i3, int i4, String str3, Account account, Integer num, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = resumeSubscriptionPauseResponse.status;
        }
        if ((i5 & 2) != 0) {
            str = resumeSubscriptionPauseResponse.order_id;
        }
        if ((i5 & 4) != 0) {
            str2 = resumeSubscriptionPauseResponse.renewal_url;
        }
        if ((i5 & 8) != 0) {
            i3 = resumeSubscriptionPauseResponse.result_code;
        }
        if ((i5 & 16) != 0) {
            i4 = resumeSubscriptionPauseResponse.err_code;
        }
        if ((i5 & 32) != 0) {
            str3 = resumeSubscriptionPauseResponse.err_msg;
        }
        if ((i5 & 64) != 0) {
            account = resumeSubscriptionPauseResponse.account;
        }
        if ((i5 & 128) != 0) {
            num = resumeSubscriptionPauseResponse.withCoupon;
        }
        Account account2 = account;
        Integer num2 = num;
        int i6 = i4;
        String str4 = str3;
        return resumeSubscriptionPauseResponse.copy(i2, str, str2, i3, i6, str4, account2, num2);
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
    public final String getRenewal_url() {
        return this.renewal_url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getResult_code() {
        return this.result_code;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getErr_code() {
        return this.err_code;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getErr_msg() {
        return this.err_msg;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getWithCoupon() {
        return this.withCoupon;
    }

    @NotNull
    public final ResumeSubscriptionPauseResponse copy(int status, @Nullable String order_id, @Nullable String renewal_url, int result_code, int err_code, @NotNull String err_msg, @Nullable Account account, @Nullable Integer withCoupon) {
        err_msg.getClass();
        return new ResumeSubscriptionPauseResponse(status, order_id, renewal_url, result_code, err_code, err_msg, account, withCoupon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResumeSubscriptionPauseResponse)) {
            return false;
        }
        ResumeSubscriptionPauseResponse resumeSubscriptionPauseResponse = (ResumeSubscriptionPauseResponse) other;
        return this.status == resumeSubscriptionPauseResponse.status && Intrinsics.b(this.order_id, resumeSubscriptionPauseResponse.order_id) && Intrinsics.b(this.renewal_url, resumeSubscriptionPauseResponse.renewal_url) && this.result_code == resumeSubscriptionPauseResponse.result_code && this.err_code == resumeSubscriptionPauseResponse.err_code && Intrinsics.b(this.err_msg, resumeSubscriptionPauseResponse.err_msg) && Intrinsics.b(this.account, resumeSubscriptionPauseResponse.account) && Intrinsics.b(this.withCoupon, resumeSubscriptionPauseResponse.withCoupon);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    public final int getErr_code() {
        return this.err_code;
    }

    @NotNull
    public final String getErr_msg() {
        return this.err_msg;
    }

    @Nullable
    public final String getOrder_id() {
        return this.order_id;
    }

    @Nullable
    public final String getRenewal_url() {
        return this.renewal_url;
    }

    public final int getResult_code() {
        return this.result_code;
    }

    public final int getStatus() {
        return this.status;
    }

    @Nullable
    public final Integer getWithCoupon() {
        return this.withCoupon;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.status) * 31;
        String str = this.order_id;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.renewal_url;
        int iD = y02.d(ij6.d(this.err_code, ij6.d(this.result_code, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31, this.err_msg);
        Account account = this.account;
        int iHashCode3 = (iD + (account == null ? 0 : account.hashCode())) * 31;
        Integer num = this.withCoupon;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final void setAccount(@Nullable Account account) {
        this.account = account;
    }

    public final void setErr_code(int i2) {
        this.err_code = i2;
    }

    public final void setErr_msg(@NotNull String str) {
        str.getClass();
        this.err_msg = str;
    }

    public final void setResult_code(int i2) {
        this.result_code = i2;
    }

    public final void setWithCoupon(@Nullable Integer num) {
        this.withCoupon = num;
    }

    @NotNull
    public String toString() {
        int i2 = this.status;
        String str = this.order_id;
        String str2 = this.renewal_url;
        int i3 = this.result_code;
        int i4 = this.err_code;
        String str3 = this.err_msg;
        Account account = this.account;
        Integer num = this.withCoupon;
        StringBuilder sbN = dv9.n(i2, "ResumeSubscriptionPauseResponse(status=", ", order_id=", str, ", renewal_url=");
        yz0.l(i3, str2, ", result_code=", ", err_code=", sbN);
        y02.p(i4, ", err_msg=", str3, ", account=", sbN);
        sbN.append(account);
        sbN.append(", withCoupon=");
        sbN.append(num);
        sbN.append(")");
        return sbN.toString();
    }

    public ResumeSubscriptionPauseResponse(int i2, @Nullable String str, @Nullable String str2, int i3, int i4, @NotNull String str3, @Nullable Account account, @Nullable Integer num) {
        str3.getClass();
        this.status = i2;
        this.order_id = str;
        this.renewal_url = str2;
        this.result_code = i3;
        this.err_code = i4;
        this.err_msg = str3;
        this.account = account;
        this.withCoupon = num;
    }

    public ResumeSubscriptionPauseResponse() {
        this(0, null, null, 0, 0, null, null, null, 255, null);
    }
}
