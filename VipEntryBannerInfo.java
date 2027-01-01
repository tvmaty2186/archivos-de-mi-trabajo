package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/bean/VipEntryBannerInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "mark", "", "popupOrder", "", "triggerFrequency", "title", "subtitle", "buttonText", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMark", "()Ljava/lang/String;", "setMark", "(Ljava/lang/String;)V", "getPopupOrder", "()I", "setPopupOrder", "(I)V", "getTriggerFrequency", "setTriggerFrequency", "getTitle", "setTitle", "getSubtitle", "setSubtitle", "getButtonText", "setButtonText", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipEntryBannerInfo extends BaseBean {

    @SerializedName("button_text")
    @Nullable
    private String buttonText;

    @Nullable
    private String mark;

    @SerializedName("popup_order")
    private int popupOrder;

    @Nullable
    private String subtitle;

    @Nullable
    private String title;

    @SerializedName("trigger_frequency")
    private int triggerFrequency;

    public /* synthetic */ VipEntryBannerInfo(String str, int i2, int i3, String str2, String str3, String str4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, i2, i3, (i4 & 8) != 0 ? "" : str2, (i4 & 16) != 0 ? "" : str3, (i4 & 32) != 0 ? "" : str4);
    }

    public static /* synthetic */ VipEntryBannerInfo copy$default(VipEntryBannerInfo vipEntryBannerInfo, String str, int i2, int i3, String str2, String str3, String str4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = vipEntryBannerInfo.mark;
        }
        if ((i4 & 2) != 0) {
            i2 = vipEntryBannerInfo.popupOrder;
        }
        if ((i4 & 4) != 0) {
            i3 = vipEntryBannerInfo.triggerFrequency;
        }
        if ((i4 & 8) != 0) {
            str2 = vipEntryBannerInfo.title;
        }
        if ((i4 & 16) != 0) {
            str3 = vipEntryBannerInfo.subtitle;
        }
        if ((i4 & 32) != 0) {
            str4 = vipEntryBannerInfo.buttonText;
        }
        String str5 = str3;
        String str6 = str4;
        return vipEntryBannerInfo.copy(str, i2, i3, str2, str5, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMark() {
        return this.mark;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPopupOrder() {
        return this.popupOrder;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTriggerFrequency() {
        return this.triggerFrequency;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    public final VipEntryBannerInfo copy(@Nullable String mark, int popupOrder, int triggerFrequency, @Nullable String title, @Nullable String subtitle, @Nullable String buttonText) {
        return new VipEntryBannerInfo(mark, popupOrder, triggerFrequency, title, subtitle, buttonText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipEntryBannerInfo)) {
            return false;
        }
        VipEntryBannerInfo vipEntryBannerInfo = (VipEntryBannerInfo) other;
        return Intrinsics.b(this.mark, vipEntryBannerInfo.mark) && this.popupOrder == vipEntryBannerInfo.popupOrder && this.triggerFrequency == vipEntryBannerInfo.triggerFrequency && Intrinsics.b(this.title, vipEntryBannerInfo.title) && Intrinsics.b(this.subtitle, vipEntryBannerInfo.subtitle) && Intrinsics.b(this.buttonText, vipEntryBannerInfo.buttonText);
    }

    @Nullable
    public final String getButtonText() {
        return this.buttonText;
    }

    @Nullable
    public final String getMark() {
        return this.mark;
    }

    public final int getPopupOrder() {
        return this.popupOrder;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final int getTriggerFrequency() {
        return this.triggerFrequency;
    }

    public int hashCode() {
        String str = this.mark;
        int iD = ij6.d(this.triggerFrequency, ij6.d(this.popupOrder, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        String str2 = this.title;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.buttonText;
        return iHashCode2 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setButtonText(@Nullable String str) {
        this.buttonText = str;
    }

    public final void setMark(@Nullable String str) {
        this.mark = str;
    }

    public final void setPopupOrder(int i2) {
        this.popupOrder = i2;
    }

    public final void setSubtitle(@Nullable String str) {
        this.subtitle = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setTriggerFrequency(int i2) {
        this.triggerFrequency = i2;
    }

    @NotNull
    public String toString() {
        String str = this.mark;
        int i2 = this.popupOrder;
        int i3 = this.triggerFrequency;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.buttonText;
        StringBuilder sbL = v10.l(i2, "VipEntryBannerInfo(mark=", str, ", popupOrder=", ", triggerFrequency=");
        y02.p(i3, ", title=", str2, ", subtitle=", sbL);
        return v10.j(sbL, str3, ", buttonText=", str4, ")");
    }

    public VipEntryBannerInfo(@Nullable String str, int i2, int i3, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.mark = str;
        this.popupOrder = i2;
        this.triggerFrequency = i3;
        this.title = str2;
        this.subtitle = str3;
        this.buttonText = str4;
    }
}
