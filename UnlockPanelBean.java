package com.newleaf.app.android.victor.player.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import defpackage.js1;
import defpackage.qub;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jk\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010&\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014¨\u0006+"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/UnlockPanelBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "style", "", "title", "", "subtitle", "balanceTitle", "balanceSubTitle", TJAdUnitConstants.String.BUTTONS, "", "Lcom/newleaf/app/android/victor/player/bean/ButtonBean;", "autoUnlockSwitch", "", "autoUnlockTitle", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;)V", "getStyle", "()I", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getBalanceTitle", "getBalanceSubTitle", "getButtons", "()Ljava/util/List;", "getAutoUnlockSwitch", "()Z", "getAutoUnlockTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UnlockPanelBean extends BaseBean {

    @SerializedName("auto_unlock_switch")
    private final boolean autoUnlockSwitch;

    @SerializedName("auto_unlock_title")
    @Nullable
    private final String autoUnlockTitle;

    @SerializedName("balance_subtitle")
    @Nullable
    private final String balanceSubTitle;

    @SerializedName("balance_title")
    @Nullable
    private final String balanceTitle;

    @Nullable
    private final List<ButtonBean> buttons;
    private final int style;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    public UnlockPanelBean(int i2, String str, String str2, String str3, String str4, List list, boolean z, String str5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 1 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? EmptyList.INSTANCE : list, (i3 & 64) != 0 ? false : z, (i3 & 128) != 0 ? "" : str5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UnlockPanelBean copy$default(UnlockPanelBean unlockPanelBean, int i2, String str, String str2, String str3, String str4, List list, boolean z, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = unlockPanelBean.style;
        }
        if ((i3 & 2) != 0) {
            str = unlockPanelBean.title;
        }
        if ((i3 & 4) != 0) {
            str2 = unlockPanelBean.subtitle;
        }
        if ((i3 & 8) != 0) {
            str3 = unlockPanelBean.balanceTitle;
        }
        if ((i3 & 16) != 0) {
            str4 = unlockPanelBean.balanceSubTitle;
        }
        if ((i3 & 32) != 0) {
            list = unlockPanelBean.buttons;
        }
        if ((i3 & 64) != 0) {
            z = unlockPanelBean.autoUnlockSwitch;
        }
        if ((i3 & 128) != 0) {
            str5 = unlockPanelBean.autoUnlockTitle;
        }
        boolean z2 = z;
        String str6 = str5;
        String str7 = str4;
        List list2 = list;
        return unlockPanelBean.copy(i2, str, str2, str3, str7, list2, z2, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStyle() {
        return this.style;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBalanceTitle() {
        return this.balanceTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBalanceSubTitle() {
        return this.balanceSubTitle;
    }

    @Nullable
    public final List<ButtonBean> component6() {
        return this.buttons;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAutoUnlockSwitch() {
        return this.autoUnlockSwitch;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAutoUnlockTitle() {
        return this.autoUnlockTitle;
    }

    @NotNull
    public final UnlockPanelBean copy(int style, @Nullable String title, @Nullable String subtitle, @Nullable String balanceTitle, @Nullable String balanceSubTitle, @Nullable List<ButtonBean> buttons, boolean autoUnlockSwitch, @Nullable String autoUnlockTitle) {
        return new UnlockPanelBean(style, title, subtitle, balanceTitle, balanceSubTitle, buttons, autoUnlockSwitch, autoUnlockTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnlockPanelBean)) {
            return false;
        }
        UnlockPanelBean unlockPanelBean = (UnlockPanelBean) other;
        return this.style == unlockPanelBean.style && Intrinsics.b(this.title, unlockPanelBean.title) && Intrinsics.b(this.subtitle, unlockPanelBean.subtitle) && Intrinsics.b(this.balanceTitle, unlockPanelBean.balanceTitle) && Intrinsics.b(this.balanceSubTitle, unlockPanelBean.balanceSubTitle) && Intrinsics.b(this.buttons, unlockPanelBean.buttons) && this.autoUnlockSwitch == unlockPanelBean.autoUnlockSwitch && Intrinsics.b(this.autoUnlockTitle, unlockPanelBean.autoUnlockTitle);
    }

    public final boolean getAutoUnlockSwitch() {
        return this.autoUnlockSwitch;
    }

    @Nullable
    public final String getAutoUnlockTitle() {
        return this.autoUnlockTitle;
    }

    @Nullable
    public final String getBalanceSubTitle() {
        return this.balanceSubTitle;
    }

    @Nullable
    public final String getBalanceTitle() {
        return this.balanceTitle;
    }

    @Nullable
    public final List<ButtonBean> getButtons() {
        return this.buttons;
    }

    public final int getStyle() {
        return this.style;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.style) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.balanceTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.balanceSubTitle;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<ButtonBean> list = this.buttons;
        int iA = qub.a((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31, 31, this.autoUnlockSwitch);
        String str5 = this.autoUnlockTitle;
        return iA + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.style;
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.balanceTitle;
        String str4 = this.balanceSubTitle;
        List<ButtonBean> list = this.buttons;
        boolean z = this.autoUnlockSwitch;
        String str5 = this.autoUnlockTitle;
        StringBuilder sbN = dv9.n(i2, "UnlockPanelBean(style=", ", title=", str, ", subtitle=");
        dv9.x(sbN, str2, ", balanceTitle=", str3, ", balanceSubTitle=");
        js1.t(sbN, str4, ", buttons=", list, ", autoUnlockSwitch=");
        sbN.append(z);
        sbN.append(", autoUnlockTitle=");
        sbN.append(str5);
        sbN.append(")");
        return sbN.toString();
    }

    public UnlockPanelBean(int i2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<ButtonBean> list, boolean z, @Nullable String str5) {
        this.style = i2;
        this.title = str;
        this.subtitle = str2;
        this.balanceTitle = str3;
        this.balanceSubTitle = str4;
        this.buttons = list;
        this.autoUnlockSwitch = z;
        this.autoUnlockTitle = str5;
    }

    public UnlockPanelBean() {
        this(0, null, null, null, null, null, false, null, 255, null);
    }
}
