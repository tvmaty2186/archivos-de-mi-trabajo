package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountPageStatus;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "coins", "", "bonus", "vipPoint", "vipStatus", "vipExpireTime", "<init>", "(IIIII)V", "getCoins", "()I", "getBonus", "getVipPoint", "getVipStatus", "getVipExpireTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeleteAccountPageStatus extends BaseBean {
    private final int bonus;
    private final int coins;

    @SerializedName("vip_expire_time")
    private final int vipExpireTime;

    @SerializedName("vip_point")
    private final int vipPoint;

    @SerializedName("vip_status")
    private final int vipStatus;

    public /* synthetic */ DeleteAccountPageStatus(int i2, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i2, (i7 & 2) != 0 ? 0 : i3, (i7 & 4) != 0 ? 0 : i4, (i7 & 8) != 0 ? 0 : i5, (i7 & 16) != 0 ? 0 : i6);
    }

    public static /* synthetic */ DeleteAccountPageStatus copy$default(DeleteAccountPageStatus deleteAccountPageStatus, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = deleteAccountPageStatus.coins;
        }
        if ((i7 & 2) != 0) {
            i3 = deleteAccountPageStatus.bonus;
        }
        if ((i7 & 4) != 0) {
            i4 = deleteAccountPageStatus.vipPoint;
        }
        if ((i7 & 8) != 0) {
            i5 = deleteAccountPageStatus.vipStatus;
        }
        if ((i7 & 16) != 0) {
            i6 = deleteAccountPageStatus.vipExpireTime;
        }
        int i8 = i6;
        int i9 = i4;
        return deleteAccountPageStatus.copy(i2, i3, i9, i5, i8);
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
    public final int getVipPoint() {
        return this.vipPoint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getVipStatus() {
        return this.vipStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVipExpireTime() {
        return this.vipExpireTime;
    }

    @NotNull
    public final DeleteAccountPageStatus copy(int coins, int bonus, int vipPoint, int vipStatus, int vipExpireTime) {
        return new DeleteAccountPageStatus(coins, bonus, vipPoint, vipStatus, vipExpireTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteAccountPageStatus)) {
            return false;
        }
        DeleteAccountPageStatus deleteAccountPageStatus = (DeleteAccountPageStatus) other;
        return this.coins == deleteAccountPageStatus.coins && this.bonus == deleteAccountPageStatus.bonus && this.vipPoint == deleteAccountPageStatus.vipPoint && this.vipStatus == deleteAccountPageStatus.vipStatus && this.vipExpireTime == deleteAccountPageStatus.vipExpireTime;
    }

    public final int getBonus() {
        return this.bonus;
    }

    public final int getCoins() {
        return this.coins;
    }

    public final int getVipExpireTime() {
        return this.vipExpireTime;
    }

    public final int getVipPoint() {
        return this.vipPoint;
    }

    public final int getVipStatus() {
        return this.vipStatus;
    }

    public int hashCode() {
        return Integer.hashCode(this.vipExpireTime) + ij6.d(this.vipStatus, ij6.d(this.vipPoint, ij6.d(this.bonus, Integer.hashCode(this.coins) * 31, 31), 31), 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.coins;
        int i3 = this.bonus;
        int i4 = this.vipPoint;
        int i5 = this.vipStatus;
        int i6 = this.vipExpireTime;
        StringBuilder sbM = jl5.m(i2, i3, "DeleteAccountPageStatus(coins=", ", bonus=", ", vipPoint=");
        dv9.r(i4, i5, ", vipStatus=", ", vipExpireTime=", sbM);
        return js1.k(sbM, ")", i6);
    }

    public DeleteAccountPageStatus(int i2, int i3, int i4, int i5, int i6) {
        this.coins = i2;
        this.bonus = i3;
        this.vipPoint = i4;
        this.vipStatus = i5;
        this.vipExpireTime = i6;
    }

    public DeleteAccountPageStatus() {
        this(0, 0, 0, 0, 0, 31, null);
    }
}
