package com.newleaf.app.android.victor.player.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.pu0;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u0000 /2\u00020\u0001:\u00010BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012Jd\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0010J\u001a\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b&\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b)\u0010\u0010R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b*\u0010\u0010R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\"\u001a\u0004\b+\u0010\u0010\"\u0004\b,\u0010-R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b.\u0010\u0012¨\u00061"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/ButtonBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "type", "", "title", "subtitle", "", "highlight", "jumpType", "balancePriceSwitch", "iconRes", "btnText", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZIIILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Z", "component5", "component6", "component7", "component8", "copy", "(ILjava/lang/String;Ljava/lang/String;ZIIILjava/lang/String;)Lcom/newleaf/app/android/victor/player/bean/ButtonBean;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getType", "Ljava/lang/String;", "getTitle", "getSubtitle", "Z", "getHighlight", "getJumpType", "getBalancePriceSwitch", "getIconRes", "setIconRes", "(I)V", "getBtnText", "Companion", "pu0", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ButtonBean extends BaseBean {
    public static final int BUTTON_TYPE_AD = 1;
    public static final int BUTTON_TYPE_BUFFER = 3;
    public static final int BUTTON_TYPE_COINS = 2;
    public static final int BUTTON_TYPE_REWARD = 4;

    @NotNull
    public static final pu0 Companion = new pu0();
    public static final int JUMP_TYPE_EARN_REWARD = 1;
    public static final int JUMP_TYPE_RECHARGE = 3;
    public static final int JUMP_TYPE_VIP = 2;

    @SerializedName("balance_price_switch")
    private final int balancePriceSwitch;

    @SerializedName("btn_text")
    @Nullable
    private final String btnText;
    private final boolean highlight;
    private int iconRes;

    @SerializedName("jump_type")
    private final int jumpType;

    @Nullable
    private final String subtitle;

    @NotNull
    private final String title;
    private final int type;

    public /* synthetic */ ButtonBean(int i2, String str, String str2, boolean z, int i3, int i4, int i5, String str3, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i6 & 2) != 0 ? "" : str, (i6 & 4) != 0 ? "" : str2, (i6 & 8) != 0 ? false : z, (i6 & 16) != 0 ? 1 : i3, (i6 & 32) != 0 ? 0 : i4, (i6 & 64) != 0 ? 0 : i5, (i6 & 128) != 0 ? "" : str3);
    }

    public static /* synthetic */ ButtonBean copy$default(ButtonBean buttonBean, int i2, String str, String str2, boolean z, int i3, int i4, int i5, String str3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = buttonBean.type;
        }
        if ((i6 & 2) != 0) {
            str = buttonBean.title;
        }
        if ((i6 & 4) != 0) {
            str2 = buttonBean.subtitle;
        }
        if ((i6 & 8) != 0) {
            z = buttonBean.highlight;
        }
        if ((i6 & 16) != 0) {
            i3 = buttonBean.jumpType;
        }
        if ((i6 & 32) != 0) {
            i4 = buttonBean.balancePriceSwitch;
        }
        if ((i6 & 64) != 0) {
            i5 = buttonBean.iconRes;
        }
        if ((i6 & 128) != 0) {
            str3 = buttonBean.btnText;
        }
        int i7 = i5;
        String str4 = str3;
        int i8 = i3;
        int i9 = i4;
        return buttonBean.copy(i2, str, str2, z, i8, i9, i7, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHighlight() {
        return this.highlight;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getJumpType() {
        return this.jumpType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getBalancePriceSwitch() {
        return this.balancePriceSwitch;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBtnText() {
        return this.btnText;
    }

    @NotNull
    public final ButtonBean copy(int type, @NotNull String title, @Nullable String subtitle, boolean highlight, int jumpType, int balancePriceSwitch, int iconRes, @Nullable String btnText) {
        title.getClass();
        return new ButtonBean(type, title, subtitle, highlight, jumpType, balancePriceSwitch, iconRes, btnText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonBean)) {
            return false;
        }
        ButtonBean buttonBean = (ButtonBean) other;
        return this.type == buttonBean.type && Intrinsics.b(this.title, buttonBean.title) && Intrinsics.b(this.subtitle, buttonBean.subtitle) && this.highlight == buttonBean.highlight && this.jumpType == buttonBean.jumpType && this.balancePriceSwitch == buttonBean.balancePriceSwitch && this.iconRes == buttonBean.iconRes && Intrinsics.b(this.btnText, buttonBean.btnText);
    }

    public final int getBalancePriceSwitch() {
        return this.balancePriceSwitch;
    }

    @Nullable
    public final String getBtnText() {
        return this.btnText;
    }

    public final boolean getHighlight() {
        return this.highlight;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iD = y02.d(Integer.hashCode(this.type) * 31, 31, this.title);
        String str = this.subtitle;
        int iD2 = ij6.d(this.iconRes, ij6.d(this.balancePriceSwitch, ij6.d(this.jumpType, qub.a((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.highlight), 31), 31), 31);
        String str2 = this.btnText;
        return iD2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setIconRes(int i2) {
        this.iconRes = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.type;
        String str = this.title;
        String str2 = this.subtitle;
        boolean z = this.highlight;
        int i3 = this.jumpType;
        int i4 = this.balancePriceSwitch;
        int i5 = this.iconRes;
        String str3 = this.btnText;
        StringBuilder sbN = dv9.n(i2, "ButtonBean(type=", ", title=", str, ", subtitle=");
        dv9.y(sbN, str2, ", highlight=", z, ", jumpType=");
        dv9.r(i3, i4, ", balancePriceSwitch=", ", iconRes=", sbN);
        sbN.append(i5);
        sbN.append(", btnText=");
        sbN.append(str3);
        sbN.append(")");
        return sbN.toString();
    }

    public ButtonBean(int i2, @NotNull String str, @Nullable String str2, boolean z, int i3, int i4, int i5, @Nullable String str3) {
        str.getClass();
        this.type = i2;
        this.title = str;
        this.subtitle = str2;
        this.highlight = z;
        this.jumpType = i3;
        this.balancePriceSwitch = i4;
        this.iconRes = i5;
        this.btnText = str3;
    }
}
