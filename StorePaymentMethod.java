package com.newleaf.app.android.victor.profile.store;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.k5c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/profile/store/StorePaymentMethod;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "paypalRate", "", "isSelect", "", "<init>", "(Ljava/lang/String;I)V", "getPaypalRate", "()Ljava/lang/String;", "setPaypalRate", "(Ljava/lang/String;)V", "()I", "setSelect", "(I)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StorePaymentMethod extends BaseBean {
    private int isSelect;

    @Nullable
    private String paypalRate;

    public /* synthetic */ StorePaymentMethod(String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? 1002 : i2);
    }

    public static /* synthetic */ StorePaymentMethod copy$default(StorePaymentMethod storePaymentMethod, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = storePaymentMethod.paypalRate;
        }
        if ((i3 & 2) != 0) {
            i2 = storePaymentMethod.isSelect;
        }
        return storePaymentMethod.copy(str, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaypalRate() {
        return this.paypalRate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIsSelect() {
        return this.isSelect;
    }

    @NotNull
    public final StorePaymentMethod copy(@Nullable String paypalRate, int isSelect) {
        return new StorePaymentMethod(paypalRate, isSelect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorePaymentMethod)) {
            return false;
        }
        StorePaymentMethod storePaymentMethod = (StorePaymentMethod) other;
        return Intrinsics.b(this.paypalRate, storePaymentMethod.paypalRate) && this.isSelect == storePaymentMethod.isSelect;
    }

    @Nullable
    public final String getPaypalRate() {
        return this.paypalRate;
    }

    public int hashCode() {
        String str = this.paypalRate;
        return Integer.hashCode(this.isSelect) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final int isSelect() {
        return this.isSelect;
    }

    public final void setPaypalRate(@Nullable String str) {
        this.paypalRate = str;
    }

    public final void setSelect(int i2) {
        this.isSelect = i2;
    }

    @NotNull
    public String toString() {
        return k5c.h(this.isSelect, "StorePaymentMethod(paypalRate=", this.paypalRate, ", isSelect=", ")");
    }

    public StorePaymentMethod(@Nullable String str, int i2) {
        this.paypalRate = str;
        this.isSelect = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StorePaymentMethod() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }
}
