package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/bean/WatchFullInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "enable", "", "watch_full_seconds", "", "<init>", "(ZI)V", "getEnable", "()Z", "setEnable", "(Z)V", "getWatch_full_seconds", "()I", "setWatch_full_seconds", "(I)V", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WatchFullInfo extends BaseBean {
    private boolean enable;
    private int watch_full_seconds;

    public WatchFullInfo(boolean z, int i2) {
        this.enable = z;
        this.watch_full_seconds = i2;
    }

    public static /* synthetic */ WatchFullInfo copy$default(WatchFullInfo watchFullInfo, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = watchFullInfo.enable;
        }
        if ((i3 & 2) != 0) {
            i2 = watchFullInfo.watch_full_seconds;
        }
        return watchFullInfo.copy(z, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWatch_full_seconds() {
        return this.watch_full_seconds;
    }

    @NotNull
    public final WatchFullInfo copy(boolean enable, int watch_full_seconds) {
        return new WatchFullInfo(enable, watch_full_seconds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchFullInfo)) {
            return false;
        }
        WatchFullInfo watchFullInfo = (WatchFullInfo) other;
        return this.enable == watchFullInfo.enable && this.watch_full_seconds == watchFullInfo.watch_full_seconds;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getWatch_full_seconds() {
        return this.watch_full_seconds;
    }

    public int hashCode() {
        return Integer.hashCode(this.watch_full_seconds) + (Boolean.hashCode(this.enable) * 31);
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setWatch_full_seconds(int i2) {
        this.watch_full_seconds = i2;
    }

    @NotNull
    public String toString() {
        return "WatchFullInfo(enable=" + this.enable + ", watch_full_seconds=" + this.watch_full_seconds + ")";
    }
}
