package com.newleaf.app.android.victor.bean;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PaypalSwitch;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "enable", "", CampaignEx.JSON_KEY_DESC, "", "fastpay_desc", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getEnable", "()Z", "setEnable", "(Z)V", "getDesc", "()Ljava/lang/String;", "setDesc", "(Ljava/lang/String;)V", "getFastpay_desc", "setFastpay_desc", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaypalSwitch extends BaseBean {

    @Nullable
    private String desc;
    private boolean enable;

    @Nullable
    private String fastpay_desc;

    public /* synthetic */ PaypalSwitch(boolean z, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ PaypalSwitch copy$default(PaypalSwitch paypalSwitch, boolean z, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = paypalSwitch.enable;
        }
        if ((i2 & 2) != 0) {
            str = paypalSwitch.desc;
        }
        if ((i2 & 4) != 0) {
            str2 = paypalSwitch.fastpay_desc;
        }
        return paypalSwitch.copy(z, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFastpay_desc() {
        return this.fastpay_desc;
    }

    @NotNull
    public final PaypalSwitch copy(boolean enable, @Nullable String desc, @Nullable String fastpay_desc) {
        return new PaypalSwitch(enable, desc, fastpay_desc);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaypalSwitch)) {
            return false;
        }
        PaypalSwitch paypalSwitch = (PaypalSwitch) other;
        return this.enable == paypalSwitch.enable && Intrinsics.b(this.desc, paypalSwitch.desc) && Intrinsics.b(this.fastpay_desc, paypalSwitch.fastpay_desc);
    }

    @Nullable
    public final String getDesc() {
        return this.desc;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final String getFastpay_desc() {
        return this.fastpay_desc;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.enable) * 31;
        String str = this.desc;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fastpay_desc;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setDesc(@Nullable String str) {
        this.desc = str;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setFastpay_desc(@Nullable String str) {
        this.fastpay_desc = str;
    }

    @NotNull
    public String toString() {
        boolean z = this.enable;
        String str = this.desc;
        String str2 = this.fastpay_desc;
        StringBuilder sb = new StringBuilder("PaypalSwitch(enable=");
        sb.append(z);
        sb.append(", desc=");
        sb.append(str);
        sb.append(", fastpay_desc=");
        return dv9.l(sb, str2, ")");
    }

    public PaypalSwitch(boolean z, @Nullable String str, @Nullable String str2) {
        this.enable = z;
        this.desc = str;
        this.fastpay_desc = str2;
    }

    public PaypalSwitch() {
        this(false, null, null, 7, null);
    }
}
