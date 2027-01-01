package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/SignInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "day_no", "", "coin_num", "is_geted", "", "<init>", "(IIZ)V", "getDay_no", "()I", "getCoin_num", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SignInfo extends BaseBean {
    private final int coin_num;
    private final int day_no;
    private final boolean is_geted;

    public SignInfo(int i2, int i3, boolean z) {
        this.day_no = i2;
        this.coin_num = i3;
        this.is_geted = z;
    }

    public static /* synthetic */ SignInfo copy$default(SignInfo signInfo, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = signInfo.day_no;
        }
        if ((i4 & 2) != 0) {
            i3 = signInfo.coin_num;
        }
        if ((i4 & 4) != 0) {
            z = signInfo.is_geted;
        }
        return signInfo.copy(i2, i3, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDay_no() {
        return this.day_no;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCoin_num() {
        return this.coin_num;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIs_geted() {
        return this.is_geted;
    }

    @NotNull
    public final SignInfo copy(int day_no, int coin_num, boolean is_geted) {
        return new SignInfo(day_no, coin_num, is_geted);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignInfo)) {
            return false;
        }
        SignInfo signInfo = (SignInfo) other;
        return this.day_no == signInfo.day_no && this.coin_num == signInfo.coin_num && this.is_geted == signInfo.is_geted;
    }

    public final int getCoin_num() {
        return this.coin_num;
    }

    public final int getDay_no() {
        return this.day_no;
    }

    public int hashCode() {
        return Boolean.hashCode(this.is_geted) + ij6.d(this.coin_num, Integer.hashCode(this.day_no) * 31, 31);
    }

    public final boolean is_geted() {
        return this.is_geted;
    }

    @NotNull
    public String toString() {
        int i2 = this.day_no;
        int i3 = this.coin_num;
        return js1.l(jl5.m(i2, i3, "SignInfo(day_no=", ", coin_num=", ", is_geted="), this.is_geted, ")");
    }
}
