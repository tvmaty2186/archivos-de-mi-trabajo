package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u000b\"\u0004\b\u0011\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PaymentProcessEmailBindSwitch;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "enable", "", "bonus", "", "displayTimes", "isBindEmail", "<init>", "(ZIIZ)V", "getEnable", "()Z", "setEnable", "(Z)V", "getBonus", "()I", "getDisplayTimes", "setBindEmail", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaymentProcessEmailBindSwitch extends BaseBean {
    private final int bonus;

    @SerializedName("display_times")
    private final int displayTimes;
    private boolean enable;

    @SerializedName("is_bind")
    private boolean isBindEmail;

    public PaymentProcessEmailBindSwitch(boolean z, int i2, int i3, boolean z2) {
        this.enable = z;
        this.bonus = i2;
        this.displayTimes = i3;
        this.isBindEmail = z2;
    }

    public static /* synthetic */ PaymentProcessEmailBindSwitch copy$default(PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch, boolean z, int i2, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = paymentProcessEmailBindSwitch.enable;
        }
        if ((i4 & 2) != 0) {
            i2 = paymentProcessEmailBindSwitch.bonus;
        }
        if ((i4 & 4) != 0) {
            i3 = paymentProcessEmailBindSwitch.displayTimes;
        }
        if ((i4 & 8) != 0) {
            z2 = paymentProcessEmailBindSwitch.isBindEmail;
        }
        return paymentProcessEmailBindSwitch.copy(z, i2, i3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDisplayTimes() {
        return this.displayTimes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsBindEmail() {
        return this.isBindEmail;
    }

    @NotNull
    public final PaymentProcessEmailBindSwitch copy(boolean enable, int bonus, int displayTimes, boolean isBindEmail) {
        return new PaymentProcessEmailBindSwitch(enable, bonus, displayTimes, isBindEmail);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentProcessEmailBindSwitch)) {
            return false;
        }
        PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch = (PaymentProcessEmailBindSwitch) other;
        return this.enable == paymentProcessEmailBindSwitch.enable && this.bonus == paymentProcessEmailBindSwitch.bonus && this.displayTimes == paymentProcessEmailBindSwitch.displayTimes && this.isBindEmail == paymentProcessEmailBindSwitch.isBindEmail;
    }

    public final int getBonus() {
        return this.bonus;
    }

    public final int getDisplayTimes() {
        return this.displayTimes;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isBindEmail) + ij6.d(this.displayTimes, ij6.d(this.bonus, Boolean.hashCode(this.enable) * 31, 31), 31);
    }

    public final boolean isBindEmail() {
        return this.isBindEmail;
    }

    public final void setBindEmail(boolean z) {
        this.isBindEmail = z;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    @NotNull
    public String toString() {
        return "PaymentProcessEmailBindSwitch(enable=" + this.enable + ", bonus=" + this.bonus + ", displayTimes=" + this.displayTimes + ", isBindEmail=" + this.isBindEmail + ")";
    }
}
