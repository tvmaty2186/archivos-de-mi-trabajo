package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.js1;
import defpackage.qub;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PermissionSwitch;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "enable", "", "signInSwitch", "preTimes", "", "signInPreTimes", "<init>", "(ZZII)V", "getEnable", "()Z", "getSignInSwitch", "getPreTimes", "()I", "getSignInPreTimes", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PermissionSwitch extends BaseBean {
    private final boolean enable;

    @SerializedName("pre_times")
    private final int preTimes;

    @SerializedName("sign_in_pre_times")
    private final int signInPreTimes;

    @SerializedName("sign_in_switch")
    private final boolean signInSwitch;

    public PermissionSwitch(boolean z, boolean z2, int i2, int i3) {
        this.enable = z;
        this.signInSwitch = z2;
        this.preTimes = i2;
        this.signInPreTimes = i3;
    }

    public static /* synthetic */ PermissionSwitch copy$default(PermissionSwitch permissionSwitch, boolean z, boolean z2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = permissionSwitch.enable;
        }
        if ((i4 & 2) != 0) {
            z2 = permissionSwitch.signInSwitch;
        }
        if ((i4 & 4) != 0) {
            i2 = permissionSwitch.preTimes;
        }
        if ((i4 & 8) != 0) {
            i3 = permissionSwitch.signInPreTimes;
        }
        return permissionSwitch.copy(z, z2, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSignInSwitch() {
        return this.signInSwitch;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPreTimes() {
        return this.preTimes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSignInPreTimes() {
        return this.signInPreTimes;
    }

    @NotNull
    public final PermissionSwitch copy(boolean enable, boolean signInSwitch, int preTimes, int signInPreTimes) {
        return new PermissionSwitch(enable, signInSwitch, preTimes, signInPreTimes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PermissionSwitch)) {
            return false;
        }
        PermissionSwitch permissionSwitch = (PermissionSwitch) other;
        return this.enable == permissionSwitch.enable && this.signInSwitch == permissionSwitch.signInSwitch && this.preTimes == permissionSwitch.preTimes && this.signInPreTimes == permissionSwitch.signInPreTimes;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getPreTimes() {
        return this.preTimes;
    }

    public final int getSignInPreTimes() {
        return this.signInPreTimes;
    }

    public final boolean getSignInSwitch() {
        return this.signInSwitch;
    }

    public int hashCode() {
        return Integer.hashCode(this.signInPreTimes) + ij6.d(this.preTimes, qub.a(Boolean.hashCode(this.enable) * 31, 31, this.signInSwitch), 31);
    }

    @NotNull
    public String toString() {
        boolean z = this.enable;
        boolean z2 = this.signInSwitch;
        int i2 = this.preTimes;
        int i3 = this.signInPreTimes;
        StringBuilder sb = new StringBuilder("PermissionSwitch(enable=");
        sb.append(z);
        sb.append(", signInSwitch=");
        sb.append(z2);
        sb.append(", preTimes=");
        return js1.h(i2, i3, ", signInPreTimes=", ")", sb);
    }
}
