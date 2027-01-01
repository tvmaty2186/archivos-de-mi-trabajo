package com.newleaf.app.android.victor.profile.setting.deleteaccount;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J=\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010$\u001a\u00020\bHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/DeleteAccountInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "coins", "", "bonus", "vip_type", "vip_expire", "vipTitle", "", "<init>", "(IIIILjava/lang/String;)V", "getCoins", "()I", "setCoins", "(I)V", "getBonus", "setBonus", "getVip_type", "setVip_type", "getVip_expire", "setVip_expire", "getVipTitle", "()Ljava/lang/String;", "setVipTitle", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeleteAccountInfo extends BaseBean {
    private int bonus;
    private int coins;

    @SerializedName("vip_title")
    @Nullable
    private String vipTitle;
    private int vip_expire;
    private int vip_type;

    public /* synthetic */ DeleteAccountInfo(int i2, int i3, int i4, int i5, String str, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? 0 : i3, (i6 & 4) != 0 ? 0 : i4, (i6 & 8) != 0 ? 0 : i5, (i6 & 16) != 0 ? "" : str);
    }

    public static /* synthetic */ DeleteAccountInfo copy$default(DeleteAccountInfo deleteAccountInfo, int i2, int i3, int i4, int i5, String str, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = deleteAccountInfo.coins;
        }
        if ((i6 & 2) != 0) {
            i3 = deleteAccountInfo.bonus;
        }
        if ((i6 & 4) != 0) {
            i4 = deleteAccountInfo.vip_type;
        }
        if ((i6 & 8) != 0) {
            i5 = deleteAccountInfo.vip_expire;
        }
        if ((i6 & 16) != 0) {
            str = deleteAccountInfo.vipTitle;
        }
        String str2 = str;
        int i7 = i4;
        return deleteAccountInfo.copy(i2, i3, i7, i5, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCoins() {
        return this.coins;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getVip_type() {
        return this.vip_type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getVip_expire() {
        return this.vip_expire;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVipTitle() {
        return this.vipTitle;
    }

    @NotNull
    public final DeleteAccountInfo copy(int coins, int bonus, int vip_type, int vip_expire, @Nullable String vipTitle) {
        return new DeleteAccountInfo(coins, bonus, vip_type, vip_expire, vipTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteAccountInfo)) {
            return false;
        }
        DeleteAccountInfo deleteAccountInfo = (DeleteAccountInfo) other;
        return this.coins == deleteAccountInfo.coins && this.bonus == deleteAccountInfo.bonus && this.vip_type == deleteAccountInfo.vip_type && this.vip_expire == deleteAccountInfo.vip_expire && Intrinsics.b(this.vipTitle, deleteAccountInfo.vipTitle);
    }

    public final int getBonus() {
        return this.bonus;
    }

    public final int getCoins() {
        return this.coins;
    }

    @Nullable
    public final String getVipTitle() {
        return this.vipTitle;
    }

    public final int getVip_expire() {
        return this.vip_expire;
    }

    public final int getVip_type() {
        return this.vip_type;
    }

    public int hashCode() {
        int iD = ij6.d(this.vip_expire, ij6.d(this.vip_type, ij6.d(this.bonus, Integer.hashCode(this.coins) * 31, 31), 31), 31);
        String str = this.vipTitle;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final void setBonus(int i2) {
        this.bonus = i2;
    }

    public final void setCoins(int i2) {
        this.coins = i2;
    }

    public final void setVipTitle(@Nullable String str) {
        this.vipTitle = str;
    }

    public final void setVip_expire(int i2) {
        this.vip_expire = i2;
    }

    public final void setVip_type(int i2) {
        this.vip_type = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.coins;
        int i3 = this.bonus;
        int i4 = this.vip_type;
        int i5 = this.vip_expire;
        String str = this.vipTitle;
        StringBuilder sbM = jl5.m(i2, i3, "DeleteAccountInfo(coins=", ", bonus=", ", vip_type=");
        dv9.r(i4, i5, ", vip_expire=", ", vipTitle=", sbM);
        return dv9.l(sbM, str, ")");
    }

    public DeleteAccountInfo(int i2, int i3, int i4, int i5, @Nullable String str) {
        this.coins = i2;
        this.bonus = i3;
        this.vip_type = i4;
        this.vip_expire = i5;
        this.vipTitle = str;
    }

    public DeleteAccountInfo() {
        this(0, 0, 0, 0, null, 31, null);
    }
}
