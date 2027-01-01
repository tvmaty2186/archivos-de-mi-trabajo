package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/bean/VipLimitTimePopup;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "trigger_frequency", "", "trigger_condition", "trigger_scene", "popup_order", "vip_limit_time_cfg_key", "", "<init>", "(IIIILjava/lang/String;)V", "getTrigger_frequency", "()I", "getTrigger_condition", "getTrigger_scene", "getPopup_order", "getVip_limit_time_cfg_key", "()Ljava/lang/String;", "setVip_limit_time_cfg_key", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipLimitTimePopup extends BaseBean {
    private final int popup_order;
    private final int trigger_condition;
    private final int trigger_frequency;
    private final int trigger_scene;

    @NotNull
    private String vip_limit_time_cfg_key;

    public /* synthetic */ VipLimitTimePopup(int i2, int i3, int i4, int i5, String str, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 1 : i2, (i6 & 2) != 0 ? 1 : i3, (i6 & 4) != 0 ? 1 : i4, (i6 & 8) != 0 ? 1 : i5, (i6 & 16) != 0 ? "" : str);
    }

    public static /* synthetic */ VipLimitTimePopup copy$default(VipLimitTimePopup vipLimitTimePopup, int i2, int i3, int i4, int i5, String str, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = vipLimitTimePopup.trigger_frequency;
        }
        if ((i6 & 2) != 0) {
            i3 = vipLimitTimePopup.trigger_condition;
        }
        if ((i6 & 4) != 0) {
            i4 = vipLimitTimePopup.trigger_scene;
        }
        if ((i6 & 8) != 0) {
            i5 = vipLimitTimePopup.popup_order;
        }
        if ((i6 & 16) != 0) {
            str = vipLimitTimePopup.vip_limit_time_cfg_key;
        }
        String str2 = str;
        int i7 = i4;
        return vipLimitTimePopup.copy(i2, i3, i7, i5, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTrigger_frequency() {
        return this.trigger_frequency;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTrigger_condition() {
        return this.trigger_condition;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTrigger_scene() {
        return this.trigger_scene;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPopup_order() {
        return this.popup_order;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVip_limit_time_cfg_key() {
        return this.vip_limit_time_cfg_key;
    }

    @NotNull
    public final VipLimitTimePopup copy(int trigger_frequency, int trigger_condition, int trigger_scene, int popup_order, @NotNull String vip_limit_time_cfg_key) {
        vip_limit_time_cfg_key.getClass();
        return new VipLimitTimePopup(trigger_frequency, trigger_condition, trigger_scene, popup_order, vip_limit_time_cfg_key);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipLimitTimePopup)) {
            return false;
        }
        VipLimitTimePopup vipLimitTimePopup = (VipLimitTimePopup) other;
        return this.trigger_frequency == vipLimitTimePopup.trigger_frequency && this.trigger_condition == vipLimitTimePopup.trigger_condition && this.trigger_scene == vipLimitTimePopup.trigger_scene && this.popup_order == vipLimitTimePopup.popup_order && Intrinsics.b(this.vip_limit_time_cfg_key, vipLimitTimePopup.vip_limit_time_cfg_key);
    }

    public final int getPopup_order() {
        return this.popup_order;
    }

    public final int getTrigger_condition() {
        return this.trigger_condition;
    }

    public final int getTrigger_frequency() {
        return this.trigger_frequency;
    }

    public final int getTrigger_scene() {
        return this.trigger_scene;
    }

    @NotNull
    public final String getVip_limit_time_cfg_key() {
        return this.vip_limit_time_cfg_key;
    }

    public int hashCode() {
        return this.vip_limit_time_cfg_key.hashCode() + ij6.d(this.popup_order, ij6.d(this.trigger_scene, ij6.d(this.trigger_condition, Integer.hashCode(this.trigger_frequency) * 31, 31), 31), 31);
    }

    public final void setVip_limit_time_cfg_key(@NotNull String str) {
        str.getClass();
        this.vip_limit_time_cfg_key = str;
    }

    @NotNull
    public String toString() {
        int i2 = this.trigger_frequency;
        int i3 = this.trigger_condition;
        int i4 = this.trigger_scene;
        int i5 = this.popup_order;
        String str = this.vip_limit_time_cfg_key;
        StringBuilder sbM = jl5.m(i2, i3, "VipLimitTimePopup(trigger_frequency=", ", trigger_condition=", ", trigger_scene=");
        dv9.r(i4, i5, ", popup_order=", ", vip_limit_time_cfg_key=", sbM);
        return dv9.l(sbM, str, ")");
    }

    public VipLimitTimePopup(int i2, int i3, int i4, int i5, @NotNull String str) {
        str.getClass();
        this.trigger_frequency = i2;
        this.trigger_condition = i3;
        this.trigger_scene = i4;
        this.popup_order = i5;
        this.vip_limit_time_cfg_key = str;
    }

    public VipLimitTimePopup() {
        this(0, 0, 0, 0, null, 31, null);
    }
}
