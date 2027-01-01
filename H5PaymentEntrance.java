package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/bean/H5PaymentEntrance;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "enable", "", "tips", "", "web_store_url", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getEnable", "()Z", "setEnable", "(Z)V", "getTips", "()Ljava/lang/String;", "setTips", "(Ljava/lang/String;)V", "getWeb_store_url", "setWeb_store_url", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class H5PaymentEntrance extends BaseBean {
    private boolean enable;

    @NotNull
    private String tips;

    @NotNull
    private String web_store_url;

    public /* synthetic */ H5PaymentEntrance(boolean z, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2);
    }

    public static /* synthetic */ H5PaymentEntrance copy$default(H5PaymentEntrance h5PaymentEntrance, boolean z, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = h5PaymentEntrance.enable;
        }
        if ((i2 & 2) != 0) {
            str = h5PaymentEntrance.tips;
        }
        if ((i2 & 4) != 0) {
            str2 = h5PaymentEntrance.web_store_url;
        }
        return h5PaymentEntrance.copy(z, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTips() {
        return this.tips;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWeb_store_url() {
        return this.web_store_url;
    }

    @NotNull
    public final H5PaymentEntrance copy(boolean enable, @NotNull String tips, @NotNull String web_store_url) {
        tips.getClass();
        web_store_url.getClass();
        return new H5PaymentEntrance(enable, tips, web_store_url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof H5PaymentEntrance)) {
            return false;
        }
        H5PaymentEntrance h5PaymentEntrance = (H5PaymentEntrance) other;
        return this.enable == h5PaymentEntrance.enable && Intrinsics.b(this.tips, h5PaymentEntrance.tips) && Intrinsics.b(this.web_store_url, h5PaymentEntrance.web_store_url);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    @NotNull
    public final String getTips() {
        return this.tips;
    }

    @NotNull
    public final String getWeb_store_url() {
        return this.web_store_url;
    }

    public int hashCode() {
        return this.web_store_url.hashCode() + y02.d(Boolean.hashCode(this.enable) * 31, 31, this.tips);
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setTips(@NotNull String str) {
        str.getClass();
        this.tips = str;
    }

    public final void setWeb_store_url(@NotNull String str) {
        str.getClass();
        this.web_store_url = str;
    }

    @NotNull
    public String toString() {
        boolean z = this.enable;
        String str = this.tips;
        String str2 = this.web_store_url;
        StringBuilder sb = new StringBuilder("H5PaymentEntrance(enable=");
        sb.append(z);
        sb.append(", tips=");
        sb.append(str);
        sb.append(", web_store_url=");
        return dv9.l(sb, str2, ")");
    }

    public H5PaymentEntrance(boolean z, @NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.enable = z;
        this.tips = str;
        this.web_store_url = str2;
    }

    public H5PaymentEntrance() {
        this(false, null, null, 7, null);
    }
}
