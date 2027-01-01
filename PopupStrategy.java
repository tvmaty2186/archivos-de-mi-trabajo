package com.newleaf.app.android.victor.marketing.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/marketing/bean/PopupStrategy;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "trigger_condition", "", "trigger_frequency", "popup_order", "trigger_count", "vip_type", "<init>", "(IIIII)V", "getTrigger_condition", "()I", "getTrigger_frequency", "getPopup_order", "getTrigger_count", "getVip_type", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PopupStrategy extends BaseBean {
    private final int popup_order;
    private final int trigger_condition;
    private final int trigger_count;
    private final int trigger_frequency;
    private final int vip_type;

    public /* synthetic */ PopupStrategy(int i2, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i2, (i7 & 2) != 0 ? 0 : i3, (i7 & 4) != 0 ? 0 : i4, (i7 & 8) != 0 ? 0 : i5, (i7 & 16) != 0 ? 0 : i6);
    }

    public static /* synthetic */ PopupStrategy copy$default(PopupStrategy popupStrategy, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = popupStrategy.trigger_condition;
        }
        if ((i7 & 2) != 0) {
            i3 = popupStrategy.trigger_frequency;
        }
        if ((i7 & 4) != 0) {
            i4 = popupStrategy.popup_order;
        }
        if ((i7 & 8) != 0) {
            i5 = popupStrategy.trigger_count;
        }
        if ((i7 & 16) != 0) {
            i6 = popupStrategy.vip_type;
        }
        int i8 = i6;
        int i9 = i4;
        return popupStrategy.copy(i2, i3, i9, i5, i8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTrigger_condition() {
        return this.trigger_condition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTrigger_frequency() {
        return this.trigger_frequency;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPopup_order() {
        return this.popup_order;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTrigger_count() {
        return this.trigger_count;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVip_type() {
        return this.vip_type;
    }

    @NotNull
    public final PopupStrategy copy(int trigger_condition, int trigger_frequency, int popup_order, int trigger_count, int vip_type) {
        return new PopupStrategy(trigger_condition, trigger_frequency, popup_order, trigger_count, vip_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PopupStrategy)) {
            return false;
        }
        PopupStrategy popupStrategy = (PopupStrategy) other;
        return this.trigger_condition == popupStrategy.trigger_condition && this.trigger_frequency == popupStrategy.trigger_frequency && this.popup_order == popupStrategy.popup_order && this.trigger_count == popupStrategy.trigger_count && this.vip_type == popupStrategy.vip_type;
    }

    public final int getPopup_order() {
        return this.popup_order;
    }

    public final int getTrigger_condition() {
        return this.trigger_condition;
    }

    public final int getTrigger_count() {
        return this.trigger_count;
    }

    public final int getTrigger_frequency() {
        return this.trigger_frequency;
    }

    public final int getVip_type() {
        return this.vip_type;
    }

    public int hashCode() {
        return Integer.hashCode(this.vip_type) + ij6.d(this.trigger_count, ij6.d(this.popup_order, ij6.d(this.trigger_frequency, Integer.hashCode(this.trigger_condition) * 31, 31), 31), 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.trigger_condition;
        int i3 = this.trigger_frequency;
        int i4 = this.popup_order;
        int i5 = this.trigger_count;
        int i6 = this.vip_type;
        StringBuilder sbM = jl5.m(i2, i3, "PopupStrategy(trigger_condition=", ", trigger_frequency=", ", popup_order=");
        dv9.r(i4, i5, ", trigger_count=", ", vip_type=", sbM);
        return js1.k(sbM, ")", i6);
    }

    public PopupStrategy(int i2, int i3, int i4, int i5, int i6) {
        this.trigger_condition = i2;
        this.trigger_frequency = i3;
        this.popup_order = i4;
        this.trigger_count = i5;
        this.vip_type = i6;
    }

    public PopupStrategy() {
        this(0, 0, 0, 0, 0, 31, null);
    }
}
