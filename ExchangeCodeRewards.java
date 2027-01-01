package com.newleaf.app.android.victor.profile.redeemcode;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/profile/redeemcode/ExchangeCodeRewards;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bonus", "", "bonus_expire_day", "<init>", "(II)V", "getBonus", "()I", "setBonus", "(I)V", "getBonus_expire_day", "setBonus_expire_day", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExchangeCodeRewards extends BaseBean {
    private int bonus;
    private int bonus_expire_day;

    public ExchangeCodeRewards(int i2, int i3) {
        this.bonus = i2;
        this.bonus_expire_day = i3;
    }

    public static /* synthetic */ ExchangeCodeRewards copy$default(ExchangeCodeRewards exchangeCodeRewards, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = exchangeCodeRewards.bonus;
        }
        if ((i4 & 2) != 0) {
            i3 = exchangeCodeRewards.bonus_expire_day;
        }
        return exchangeCodeRewards.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBonus_expire_day() {
        return this.bonus_expire_day;
    }

    @NotNull
    public final ExchangeCodeRewards copy(int bonus, int bonus_expire_day) {
        return new ExchangeCodeRewards(bonus, bonus_expire_day);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeCodeRewards)) {
            return false;
        }
        ExchangeCodeRewards exchangeCodeRewards = (ExchangeCodeRewards) other;
        return this.bonus == exchangeCodeRewards.bonus && this.bonus_expire_day == exchangeCodeRewards.bonus_expire_day;
    }

    public final int getBonus() {
        return this.bonus;
    }

    public final int getBonus_expire_day() {
        return this.bonus_expire_day;
    }

    public int hashCode() {
        return Integer.hashCode(this.bonus_expire_day) + (Integer.hashCode(this.bonus) * 31);
    }

    public final void setBonus(int i2) {
        this.bonus = i2;
    }

    public final void setBonus_expire_day(int i2) {
        this.bonus_expire_day = i2;
    }

    @NotNull
    public String toString() {
        return ij6.j(this.bonus, this.bonus_expire_day, "ExchangeCodeRewards(bonus=", ", bonus_expire_day=", ")");
    }
}
