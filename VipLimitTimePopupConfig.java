package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006\""}, d2 = {"Lcom/newleaf/app/android/victor/bean/VipLimitTimePopupConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "configId", "", "triggerCondition", "", "triggerFrequency", "triggerScene", "", "popupStage", "<init>", "(Ljava/lang/String;IILjava/util/List;I)V", "getConfigId", "()Ljava/lang/String;", "setConfigId", "(Ljava/lang/String;)V", "getTriggerCondition", "()I", "getTriggerFrequency", "getTriggerScene", "()Ljava/util/List;", "getPopupStage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipLimitTimePopupConfig extends BaseBean {

    @SerializedName("vip_limit_time_cfg_key")
    @Nullable
    private String configId;

    @SerializedName("popup_order")
    private final int popupStage;

    @SerializedName("trigger_condition")
    private final int triggerCondition;

    @SerializedName("trigger_frequency")
    private final int triggerFrequency;

    @SerializedName("trigger_scene_list")
    @Nullable
    private final List<Integer> triggerScene;

    public /* synthetic */ VipLimitTimePopupConfig(String str, int i2, int i3, List list, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, i2, i3, (i5 & 8) != 0 ? null : list, i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VipLimitTimePopupConfig copy$default(VipLimitTimePopupConfig vipLimitTimePopupConfig, String str, int i2, int i3, List list, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = vipLimitTimePopupConfig.configId;
        }
        if ((i5 & 2) != 0) {
            i2 = vipLimitTimePopupConfig.triggerCondition;
        }
        if ((i5 & 4) != 0) {
            i3 = vipLimitTimePopupConfig.triggerFrequency;
        }
        if ((i5 & 8) != 0) {
            list = vipLimitTimePopupConfig.triggerScene;
        }
        if ((i5 & 16) != 0) {
            i4 = vipLimitTimePopupConfig.popupStage;
        }
        int i6 = i4;
        int i7 = i3;
        return vipLimitTimePopupConfig.copy(str, i2, i7, list, i6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfigId() {
        return this.configId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTriggerCondition() {
        return this.triggerCondition;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTriggerFrequency() {
        return this.triggerFrequency;
    }

    @Nullable
    public final List<Integer> component4() {
        return this.triggerScene;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPopupStage() {
        return this.popupStage;
    }

    @NotNull
    public final VipLimitTimePopupConfig copy(@Nullable String configId, int triggerCondition, int triggerFrequency, @Nullable List<Integer> triggerScene, int popupStage) {
        return new VipLimitTimePopupConfig(configId, triggerCondition, triggerFrequency, triggerScene, popupStage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipLimitTimePopupConfig)) {
            return false;
        }
        VipLimitTimePopupConfig vipLimitTimePopupConfig = (VipLimitTimePopupConfig) other;
        return Intrinsics.b(this.configId, vipLimitTimePopupConfig.configId) && this.triggerCondition == vipLimitTimePopupConfig.triggerCondition && this.triggerFrequency == vipLimitTimePopupConfig.triggerFrequency && Intrinsics.b(this.triggerScene, vipLimitTimePopupConfig.triggerScene) && this.popupStage == vipLimitTimePopupConfig.popupStage;
    }

    @Nullable
    public final String getConfigId() {
        return this.configId;
    }

    public final int getPopupStage() {
        return this.popupStage;
    }

    public final int getTriggerCondition() {
        return this.triggerCondition;
    }

    public final int getTriggerFrequency() {
        return this.triggerFrequency;
    }

    @Nullable
    public final List<Integer> getTriggerScene() {
        return this.triggerScene;
    }

    public int hashCode() {
        String str = this.configId;
        int iD = ij6.d(this.triggerFrequency, ij6.d(this.triggerCondition, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        List<Integer> list = this.triggerScene;
        return Integer.hashCode(this.popupStage) + ((iD + (list != null ? list.hashCode() : 0)) * 31);
    }

    public final void setConfigId(@Nullable String str) {
        this.configId = str;
    }

    @NotNull
    public String toString() {
        String str = this.configId;
        int i2 = this.triggerCondition;
        int i3 = this.triggerFrequency;
        List<Integer> list = this.triggerScene;
        int i4 = this.popupStage;
        StringBuilder sbL = v10.l(i2, "VipLimitTimePopupConfig(configId=", str, ", triggerCondition=", ", triggerFrequency=");
        sbL.append(i3);
        sbL.append(", triggerScene=");
        sbL.append(list);
        sbL.append(", popupStage=");
        return js1.k(sbL, ")", i4);
    }

    public VipLimitTimePopupConfig(@Nullable String str, int i2, int i3, @Nullable List<Integer> list, int i4) {
        this.configId = str;
        this.triggerCondition = i2;
        this.triggerFrequency = i3;
        this.triggerScene = list;
        this.popupStage = i4;
    }
}
