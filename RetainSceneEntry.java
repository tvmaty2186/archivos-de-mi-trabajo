package com.newleaf.app.android.victor.marketing.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.VipDialogBean;
import defpackage.ij6;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/newleaf/app/android/victor/marketing/bean/RetainSceneEntry;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "scene", "", "display_order", "config_id", "", "strategy", "Lcom/newleaf/app/android/victor/marketing/bean/PopupStrategy;", "retainPop", "Lcom/newleaf/app/android/victor/bean/VipDialogBean;", "<init>", "(IILjava/lang/String;Lcom/newleaf/app/android/victor/marketing/bean/PopupStrategy;Lcom/newleaf/app/android/victor/bean/VipDialogBean;)V", "getScene", "()I", "getDisplay_order", "getConfig_id", "()Ljava/lang/String;", "getStrategy", "()Lcom/newleaf/app/android/victor/marketing/bean/PopupStrategy;", "getRetainPop", "()Lcom/newleaf/app/android/victor/bean/VipDialogBean;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RetainSceneEntry extends BaseBean {

    @Nullable
    private final String config_id;
    private final int display_order;

    @Nullable
    private final VipDialogBean retainPop;
    private final int scene;

    @Nullable
    private final PopupStrategy strategy;

    public /* synthetic */ RetainSceneEntry(int i2, int i3, String str, PopupStrategy popupStrategy, VipDialogBean vipDialogBean, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? null : str, (i4 & 8) != 0 ? null : popupStrategy, (i4 & 16) != 0 ? null : vipDialogBean);
    }

    public static /* synthetic */ RetainSceneEntry copy$default(RetainSceneEntry retainSceneEntry, int i2, int i3, String str, PopupStrategy popupStrategy, VipDialogBean vipDialogBean, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = retainSceneEntry.scene;
        }
        if ((i4 & 2) != 0) {
            i3 = retainSceneEntry.display_order;
        }
        if ((i4 & 4) != 0) {
            str = retainSceneEntry.config_id;
        }
        if ((i4 & 8) != 0) {
            popupStrategy = retainSceneEntry.strategy;
        }
        if ((i4 & 16) != 0) {
            vipDialogBean = retainSceneEntry.retainPop;
        }
        VipDialogBean vipDialogBean2 = vipDialogBean;
        String str2 = str;
        return retainSceneEntry.copy(i2, i3, str2, popupStrategy, vipDialogBean2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getScene() {
        return this.scene;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDisplay_order() {
        return this.display_order;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConfig_id() {
        return this.config_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PopupStrategy getStrategy() {
        return this.strategy;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final VipDialogBean getRetainPop() {
        return this.retainPop;
    }

    @NotNull
    public final RetainSceneEntry copy(int scene, int display_order, @Nullable String config_id, @Nullable PopupStrategy strategy, @Nullable VipDialogBean retainPop) {
        return new RetainSceneEntry(scene, display_order, config_id, strategy, retainPop);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetainSceneEntry)) {
            return false;
        }
        RetainSceneEntry retainSceneEntry = (RetainSceneEntry) other;
        return this.scene == retainSceneEntry.scene && this.display_order == retainSceneEntry.display_order && Intrinsics.b(this.config_id, retainSceneEntry.config_id) && Intrinsics.b(this.strategy, retainSceneEntry.strategy) && Intrinsics.b(this.retainPop, retainSceneEntry.retainPop);
    }

    @Nullable
    public final String getConfig_id() {
        return this.config_id;
    }

    public final int getDisplay_order() {
        return this.display_order;
    }

    @Nullable
    public final VipDialogBean getRetainPop() {
        return this.retainPop;
    }

    public final int getScene() {
        return this.scene;
    }

    @Nullable
    public final PopupStrategy getStrategy() {
        return this.strategy;
    }

    public int hashCode() {
        int iD = ij6.d(this.display_order, Integer.hashCode(this.scene) * 31, 31);
        String str = this.config_id;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        PopupStrategy popupStrategy = this.strategy;
        int iHashCode2 = (iHashCode + (popupStrategy == null ? 0 : popupStrategy.hashCode())) * 31;
        VipDialogBean vipDialogBean = this.retainPop;
        return iHashCode2 + (vipDialogBean != null ? vipDialogBean.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.scene;
        int i3 = this.display_order;
        String str = this.config_id;
        PopupStrategy popupStrategy = this.strategy;
        VipDialogBean vipDialogBean = this.retainPop;
        StringBuilder sbM = jl5.m(i2, i3, "RetainSceneEntry(scene=", ", display_order=", ", config_id=");
        sbM.append(str);
        sbM.append(", strategy=");
        sbM.append(popupStrategy);
        sbM.append(", retainPop=");
        sbM.append(vipDialogBean);
        sbM.append(")");
        return sbM.toString();
    }

    public RetainSceneEntry(int i2, int i3, @Nullable String str, @Nullable PopupStrategy popupStrategy, @Nullable VipDialogBean vipDialogBean) {
        this.scene = i2;
        this.display_order = i3;
        this.config_id = str;
        this.strategy = popupStrategy;
        this.retainPop = vipDialogBean;
    }

    public RetainSceneEntry() {
        this(0, 0, null, null, null, 31, null);
    }
}
