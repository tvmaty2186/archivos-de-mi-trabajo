package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/LoConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "start_times", "", "end_times", "interval", "<init>", "(III)V", "getStart_times", "()I", "setStart_times", "(I)V", "getEnd_times", "setEnd_times", "getInterval", "setInterval", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoConfig extends BaseBean {
    private int end_times;
    private int interval;
    private int start_times;

    public /* synthetic */ LoConfig(int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 3 : i2, (i5 & 2) != 0 ? 6 : i3, (i5 & 4) != 0 ? 2 : i4);
    }

    public static /* synthetic */ LoConfig copy$default(LoConfig loConfig, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = loConfig.start_times;
        }
        if ((i5 & 2) != 0) {
            i3 = loConfig.end_times;
        }
        if ((i5 & 4) != 0) {
            i4 = loConfig.interval;
        }
        return loConfig.copy(i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStart_times() {
        return this.start_times;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEnd_times() {
        return this.end_times;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getInterval() {
        return this.interval;
    }

    @NotNull
    public final LoConfig copy(int start_times, int end_times, int interval) {
        return new LoConfig(start_times, end_times, interval);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoConfig)) {
            return false;
        }
        LoConfig loConfig = (LoConfig) other;
        return this.start_times == loConfig.start_times && this.end_times == loConfig.end_times && this.interval == loConfig.interval;
    }

    public final int getEnd_times() {
        return this.end_times;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final int getStart_times() {
        return this.start_times;
    }

    public int hashCode() {
        return Integer.hashCode(this.interval) + ij6.d(this.end_times, Integer.hashCode(this.start_times) * 31, 31);
    }

    public final void setEnd_times(int i2) {
        this.end_times = i2;
    }

    public final void setInterval(int i2) {
        this.interval = i2;
    }

    public final void setStart_times(int i2) {
        this.start_times = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.start_times;
        int i3 = this.end_times;
        return js1.k(jl5.m(i2, i3, "LoConfig(start_times=", ", end_times=", ", interval="), ")", this.interval);
    }

    public LoConfig(int i2, int i3, int i4) {
        this.start_times = i2;
        this.end_times = i3;
        this.interval = i4;
    }

    public LoConfig() {
        this(0, 0, 0, 7, null);
    }
}
