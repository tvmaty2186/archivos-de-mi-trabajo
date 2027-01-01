package com.newleaf.app.android.victor.vip;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/newleaf/app/android/victor/vip/VipBenefitDialogConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "popupId", "", "popupTimes", "", "title", "subtitle", CampaignEx.JSON_KEY_DESC, "confirmBtnText", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPopupId", "()Ljava/lang/String;", "getPopupTimes", "()I", "getTitle", "getSubtitle", "getDesc", "getConfirmBtnText", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipBenefitDialogConfig extends BaseBean {

    @SerializedName("confirm_btn_text")
    @NotNull
    private final String confirmBtnText;

    @NotNull
    private final String desc;

    @SerializedName("popup_id")
    @NotNull
    private final String popupId;

    @SerializedName("popup_times")
    private final int popupTimes;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    public /* synthetic */ VipBenefitDialogConfig(String str, int i2, String str2, String str3, String str4, String str5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 1 : i2, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? "" : str5);
    }

    public static /* synthetic */ VipBenefitDialogConfig copy$default(VipBenefitDialogConfig vipBenefitDialogConfig, String str, int i2, String str2, String str3, String str4, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = vipBenefitDialogConfig.popupId;
        }
        if ((i3 & 2) != 0) {
            i2 = vipBenefitDialogConfig.popupTimes;
        }
        if ((i3 & 4) != 0) {
            str2 = vipBenefitDialogConfig.title;
        }
        if ((i3 & 8) != 0) {
            str3 = vipBenefitDialogConfig.subtitle;
        }
        if ((i3 & 16) != 0) {
            str4 = vipBenefitDialogConfig.desc;
        }
        if ((i3 & 32) != 0) {
            str5 = vipBenefitDialogConfig.confirmBtnText;
        }
        String str6 = str4;
        String str7 = str5;
        return vipBenefitDialogConfig.copy(str, i2, str2, str3, str6, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPopupId() {
        return this.popupId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPopupTimes() {
        return this.popupTimes;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConfirmBtnText() {
        return this.confirmBtnText;
    }

    @NotNull
    public final VipBenefitDialogConfig copy(@NotNull String popupId, int popupTimes, @NotNull String title, @NotNull String subtitle, @NotNull String desc, @NotNull String confirmBtnText) {
        popupId.getClass();
        title.getClass();
        subtitle.getClass();
        desc.getClass();
        confirmBtnText.getClass();
        return new VipBenefitDialogConfig(popupId, popupTimes, title, subtitle, desc, confirmBtnText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipBenefitDialogConfig)) {
            return false;
        }
        VipBenefitDialogConfig vipBenefitDialogConfig = (VipBenefitDialogConfig) other;
        return Intrinsics.b(this.popupId, vipBenefitDialogConfig.popupId) && this.popupTimes == vipBenefitDialogConfig.popupTimes && Intrinsics.b(this.title, vipBenefitDialogConfig.title) && Intrinsics.b(this.subtitle, vipBenefitDialogConfig.subtitle) && Intrinsics.b(this.desc, vipBenefitDialogConfig.desc) && Intrinsics.b(this.confirmBtnText, vipBenefitDialogConfig.confirmBtnText);
    }

    @NotNull
    public final String getConfirmBtnText() {
        return this.confirmBtnText;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    @NotNull
    public final String getPopupId() {
        return this.popupId;
    }

    public final int getPopupTimes() {
        return this.popupTimes;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.confirmBtnText.hashCode() + y02.d(y02.d(y02.d(ij6.d(this.popupTimes, this.popupId.hashCode() * 31, 31), 31, this.title), 31, this.subtitle), 31, this.desc);
    }

    @NotNull
    public String toString() {
        String str = this.popupId;
        int i2 = this.popupTimes;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.desc;
        String str5 = this.confirmBtnText;
        StringBuilder sbL = v10.l(i2, "VipBenefitDialogConfig(popupId=", str, ", popupTimes=", ", title=");
        dv9.x(sbL, str2, ", subtitle=", str3, ", desc=");
        return v10.j(sbL, str4, ", confirmBtnText=", str5, ")");
    }

    public VipBenefitDialogConfig(@NotNull String str, int i2, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        do3.r(str, str2, str3, str4, str5);
        this.popupId = str;
        this.popupTimes = i2;
        this.title = str2;
        this.subtitle = str3;
        this.desc = str4;
        this.confirmBtnText = str5;
    }

    public VipBenefitDialogConfig() {
        this(null, 0, null, null, null, null, 63, null);
    }
}
