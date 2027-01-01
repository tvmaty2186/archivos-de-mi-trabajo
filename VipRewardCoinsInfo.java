package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020\bHÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/VipRewardCoinsInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "rewardIcon", "", "vipIcon", "title", "content", "coins", "", "confirmBtnText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getRewardIcon", "()Ljava/lang/String;", "setRewardIcon", "(Ljava/lang/String;)V", "getVipIcon", "setVipIcon", "getTitle", "setTitle", "getContent", "setContent", "getCoins", "()I", "setCoins", "(I)V", "getConfirmBtnText", "setConfirmBtnText", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipRewardCoinsInfo extends BaseBean {
    private int coins;

    @SerializedName("confirm_btn_text")
    @Nullable
    private String confirmBtnText;

    @Nullable
    private String content;

    @SerializedName("reward_icon")
    @Nullable
    private String rewardIcon;

    @Nullable
    private String title;

    @SerializedName("vip_icon")
    @Nullable
    private String vipIcon;

    public /* synthetic */ VipRewardCoinsInfo(String str, String str2, String str3, String str4, int i2, String str5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? "" : str5);
    }

    public static /* synthetic */ VipRewardCoinsInfo copy$default(VipRewardCoinsInfo vipRewardCoinsInfo, String str, String str2, String str3, String str4, int i2, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = vipRewardCoinsInfo.rewardIcon;
        }
        if ((i3 & 2) != 0) {
            str2 = vipRewardCoinsInfo.vipIcon;
        }
        if ((i3 & 4) != 0) {
            str3 = vipRewardCoinsInfo.title;
        }
        if ((i3 & 8) != 0) {
            str4 = vipRewardCoinsInfo.content;
        }
        if ((i3 & 16) != 0) {
            i2 = vipRewardCoinsInfo.coins;
        }
        if ((i3 & 32) != 0) {
            str5 = vipRewardCoinsInfo.confirmBtnText;
        }
        int i4 = i2;
        String str6 = str5;
        return vipRewardCoinsInfo.copy(str, str2, str3, str4, i4, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRewardIcon() {
        return this.rewardIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVipIcon() {
        return this.vipIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCoins() {
        return this.coins;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConfirmBtnText() {
        return this.confirmBtnText;
    }

    @NotNull
    public final VipRewardCoinsInfo copy(@Nullable String rewardIcon, @Nullable String vipIcon, @Nullable String title, @Nullable String content, int coins, @Nullable String confirmBtnText) {
        return new VipRewardCoinsInfo(rewardIcon, vipIcon, title, content, coins, confirmBtnText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipRewardCoinsInfo)) {
            return false;
        }
        VipRewardCoinsInfo vipRewardCoinsInfo = (VipRewardCoinsInfo) other;
        return Intrinsics.b(this.rewardIcon, vipRewardCoinsInfo.rewardIcon) && Intrinsics.b(this.vipIcon, vipRewardCoinsInfo.vipIcon) && Intrinsics.b(this.title, vipRewardCoinsInfo.title) && Intrinsics.b(this.content, vipRewardCoinsInfo.content) && this.coins == vipRewardCoinsInfo.coins && Intrinsics.b(this.confirmBtnText, vipRewardCoinsInfo.confirmBtnText);
    }

    public final int getCoins() {
        return this.coins;
    }

    @Nullable
    public final String getConfirmBtnText() {
        return this.confirmBtnText;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getRewardIcon() {
        return this.rewardIcon;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getVipIcon() {
        return this.vipIcon;
    }

    public int hashCode() {
        String str = this.rewardIcon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.vipIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.content;
        int iD = ij6.d(this.coins, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.confirmBtnText;
        return iD + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setCoins(int i2) {
        this.coins = i2;
    }

    public final void setConfirmBtnText(@Nullable String str) {
        this.confirmBtnText = str;
    }

    public final void setContent(@Nullable String str) {
        this.content = str;
    }

    public final void setRewardIcon(@Nullable String str) {
        this.rewardIcon = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setVipIcon(@Nullable String str) {
        this.vipIcon = str;
    }

    @NotNull
    public String toString() {
        String str = this.rewardIcon;
        String str2 = this.vipIcon;
        String str3 = this.title;
        String str4 = this.content;
        int i2 = this.coins;
        String str5 = this.confirmBtnText;
        StringBuilder sbO = dv9.o("VipRewardCoinsInfo(rewardIcon=", str, ", vipIcon=", str2, ", title=");
        dv9.x(sbO, str3, ", content=", str4, ", coins=");
        sbO.append(i2);
        sbO.append(", confirmBtnText=");
        sbO.append(str5);
        sbO.append(")");
        return sbO.toString();
    }

    public VipRewardCoinsInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i2, @Nullable String str5) {
        this.rewardIcon = str;
        this.vipIcon = str2;
        this.title = str3;
        this.content = str4;
        this.coins = i2;
        this.confirmBtnText = str5;
    }

    public VipRewardCoinsInfo() {
        this(null, null, null, null, 0, null, 63, null);
    }
}
