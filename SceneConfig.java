package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SceneConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "type", "", "popupOrder", "triggerFrequency", "<init>", "(III)V", "getType", "()I", "setType", "(I)V", "getPopupOrder", "setPopupOrder", "getTriggerFrequency", "setTriggerFrequency", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SceneConfig extends BaseBean {

    @SerializedName("popup_order")
    private int popupOrder;

    @SerializedName("trigger_frequency")
    private int triggerFrequency;
    private int type;

    public /* synthetic */ SceneConfig(int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 1 : i2, (i5 & 2) != 0 ? 1 : i3, (i5 & 4) != 0 ? 1 : i4);
    }

    public static /* synthetic */ SceneConfig copy$default(SceneConfig sceneConfig, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = sceneConfig.type;
        }
        if ((i5 & 2) != 0) {
            i3 = sceneConfig.popupOrder;
        }
        if ((i5 & 4) != 0) {
            i4 = sceneConfig.triggerFrequency;
        }
        return sceneConfig.copy(i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPopupOrder() {
        return this.popupOrder;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTriggerFrequency() {
        return this.triggerFrequency;
    }

    @NotNull
    public final SceneConfig copy(int type, int popupOrder, int triggerFrequency) {
        return new SceneConfig(type, popupOrder, triggerFrequency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SceneConfig)) {
            return false;
        }
        SceneConfig sceneConfig = (SceneConfig) other;
        return this.type == sceneConfig.type && this.popupOrder == sceneConfig.popupOrder && this.triggerFrequency == sceneConfig.triggerFrequency;
    }

    public final int getPopupOrder() {
        return this.popupOrder;
    }

    public final int getTriggerFrequency() {
        return this.triggerFrequency;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.triggerFrequency) + ij6.d(this.popupOrder, Integer.hashCode(this.type) * 31, 31);
    }

    public final void setPopupOrder(int i2) {
        this.popupOrder = i2;
    }

    public final void setTriggerFrequency(int i2) {
        this.triggerFrequency = i2;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.type;
        int i3 = this.popupOrder;
        return js1.k(jl5.m(i2, i3, "SceneConfig(type=", ", popupOrder=", ", triggerFrequency="), ")", this.triggerFrequency);
    }

    public SceneConfig(int i2, int i3, int i4) {
        this.type = i2;
        this.popupOrder = i3;
        this.triggerFrequency = i4;
    }

    public SceneConfig() {
        this(0, 0, 0, 7, null);
    }
}
