package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/bean/HallLoginRewardSwitch;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "enable", "", "frequency", "", "<init>", "(ZI)V", "getEnable", "()Z", "getFrequency", "()I", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallLoginRewardSwitch extends BaseBean {
    private final boolean enable;
    private final int frequency;

    public HallLoginRewardSwitch(boolean z, int i2) {
        this.enable = z;
        this.frequency = i2;
    }

    public static /* synthetic */ HallLoginRewardSwitch copy$default(HallLoginRewardSwitch hallLoginRewardSwitch, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = hallLoginRewardSwitch.enable;
        }
        if ((i3 & 2) != 0) {
            i2 = hallLoginRewardSwitch.frequency;
        }
        return hallLoginRewardSwitch.copy(z, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    @NotNull
    public final HallLoginRewardSwitch copy(boolean enable, int frequency) {
        return new HallLoginRewardSwitch(enable, frequency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallLoginRewardSwitch)) {
            return false;
        }
        HallLoginRewardSwitch hallLoginRewardSwitch = (HallLoginRewardSwitch) other;
        return this.enable == hallLoginRewardSwitch.enable && this.frequency == hallLoginRewardSwitch.frequency;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public int hashCode() {
        return Integer.hashCode(this.frequency) + (Boolean.hashCode(this.enable) * 31);
    }

    @NotNull
    public String toString() {
        return "HallLoginRewardSwitch(enable=" + this.enable + ", frequency=" + this.frequency + ")";
    }
}
