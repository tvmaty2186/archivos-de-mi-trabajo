package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/CancelRetainPopupConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "vipType", "", "configId", "", "triggerFrequency", "popupStage", "<init>", "(ILjava/lang/String;II)V", "getVipType", "()I", "getConfigId", "()Ljava/lang/String;", "getTriggerFrequency", "getPopupStage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CancelRetainPopupConfig extends BaseBean {

    @SerializedName("retain_cfg_key")
    @Nullable
    private final String configId;

    @SerializedName("popup_order")
    private final int popupStage;

    @SerializedName("trigger_frequency")
    private final int triggerFrequency;

    @SerializedName("vip_type")
    private final int vipType;

    public CancelRetainPopupConfig(int i2, @Nullable String str, int i3, int i4) {
        this.vipType = i2;
        this.configId = str;
        this.triggerFrequency = i3;
        this.popupStage = i4;
    }

    public static /* synthetic */ CancelRetainPopupConfig copy$default(CancelRetainPopupConfig cancelRetainPopupConfig, int i2, String str, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = cancelRetainPopupConfig.vipType;
        }
        if ((i5 & 2) != 0) {
            str = cancelRetainPopupConfig.configId;
        }
        if ((i5 & 4) != 0) {
            i3 = cancelRetainPopupConfig.triggerFrequency;
        }
        if ((i5 & 8) != 0) {
            i4 = cancelRetainPopupConfig.popupStage;
        }
        return cancelRetainPopupConfig.copy(i2, str, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getVipType() {
        return this.vipType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfigId() {
        return this.configId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTriggerFrequency() {
        return this.triggerFrequency;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPopupStage() {
        return this.popupStage;
    }

    @NotNull
    public final CancelRetainPopupConfig copy(int vipType, @Nullable String configId, int triggerFrequency, int popupStage) {
        return new CancelRetainPopupConfig(vipType, configId, triggerFrequency, popupStage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancelRetainPopupConfig)) {
            return false;
        }
        CancelRetainPopupConfig cancelRetainPopupConfig = (CancelRetainPopupConfig) other;
        return this.vipType == cancelRetainPopupConfig.vipType && Intrinsics.b(this.configId, cancelRetainPopupConfig.configId) && this.triggerFrequency == cancelRetainPopupConfig.triggerFrequency && this.popupStage == cancelRetainPopupConfig.popupStage;
    }

    @Nullable
    public final String getConfigId() {
        return this.configId;
    }

    public final int getPopupStage() {
        return this.popupStage;
    }

    public final int getTriggerFrequency() {
        return this.triggerFrequency;
    }

    public final int getVipType() {
        return this.vipType;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.vipType) * 31;
        String str = this.configId;
        return Integer.hashCode(this.popupStage) + ij6.d(this.triggerFrequency, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    @NotNull
    public String toString() {
        return js1.h(this.triggerFrequency, this.popupStage, ", popupStage=", ")", dv9.n(this.vipType, "CancelRetainPopupConfig(vipType=", ", configId=", this.configId, ", triggerFrequency="));
    }

    public /* synthetic */ CancelRetainPopupConfig(int i2, String str, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i5 & 2) != 0 ? "" : str, i3, i4);
    }
}
