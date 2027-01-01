package com.newleaf.app.android.victor.bean;

import com.applovin.sdk.AppLovinMediationProvider;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/StartAdSwitch;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "enable", "", "interval_time", "", "interval_sec", AppLovinMediationProvider.MAX, "<init>", "(ZIII)V", "getEnable", "()Z", "getInterval_time", "()I", "getInterval_sec", "getMax", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StartAdSwitch extends BaseBean {
    private final boolean enable;
    private final int interval_sec;
    private final int interval_time;
    private final int max;

    public /* synthetic */ StartAdSwitch(boolean z, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? false : z, (i5 & 2) != 0 ? 1 : i2, (i5 & 4) != 0 ? 60 : i3, (i5 & 8) != 0 ? 10 : i4);
    }

    public static /* synthetic */ StartAdSwitch copy$default(StartAdSwitch startAdSwitch, boolean z, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z = startAdSwitch.enable;
        }
        if ((i5 & 2) != 0) {
            i2 = startAdSwitch.interval_time;
        }
        if ((i5 & 4) != 0) {
            i3 = startAdSwitch.interval_sec;
        }
        if ((i5 & 8) != 0) {
            i4 = startAdSwitch.max;
        }
        return startAdSwitch.copy(z, i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getInterval_time() {
        return this.interval_time;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getInterval_sec() {
        return this.interval_sec;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMax() {
        return this.max;
    }

    @NotNull
    public final StartAdSwitch copy(boolean enable, int interval_time, int interval_sec, int max) {
        return new StartAdSwitch(enable, interval_time, interval_sec, max);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartAdSwitch)) {
            return false;
        }
        StartAdSwitch startAdSwitch = (StartAdSwitch) other;
        return this.enable == startAdSwitch.enable && this.interval_time == startAdSwitch.interval_time && this.interval_sec == startAdSwitch.interval_sec && this.max == startAdSwitch.max;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getInterval_sec() {
        return this.interval_sec;
    }

    public final int getInterval_time() {
        return this.interval_time;
    }

    public final int getMax() {
        return this.max;
    }

    public int hashCode() {
        return Integer.hashCode(this.max) + ij6.d(this.interval_sec, ij6.d(this.interval_time, Boolean.hashCode(this.enable) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        boolean z = this.enable;
        int i2 = this.interval_time;
        int i3 = this.interval_sec;
        int i4 = this.max;
        StringBuilder sb = new StringBuilder("StartAdSwitch(enable=");
        sb.append(z);
        sb.append(", interval_time=");
        sb.append(i2);
        sb.append(", interval_sec=");
        return js1.h(i3, i4, ", max=", ")", sb);
    }

    public StartAdSwitch(boolean z, int i2, int i3, int i4) {
        this.enable = z;
        this.interval_time = i2;
        this.interval_sec = i3;
        this.max = i4;
    }

    public StartAdSwitch() {
        this(false, 0, 0, 0, 15, null);
    }
}
