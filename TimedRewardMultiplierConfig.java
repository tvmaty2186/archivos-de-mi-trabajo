package io.adjoe.sdk.internal;

import defpackage.jl5;
import io.adjoe.core.net.jf;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0003\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\f¨\u0006\u001f"}, d2 = {"Lio/adjoe/sdk/internal/TimedRewardMultiplierConfig;", "", "", "isPlaytimeWithMultiplier", "", "Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent;", "events", "<init>", "(ZLjava/util/List;)V", "component1", "()Z", "component2", "()Ljava/util/List;", "copy", "(ZLjava/util/List;)Lio/adjoe/sdk/internal/TimedRewardMultiplierConfig;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "Ljava/util/List;", "getEvents", "Companion", "io/adjoe/core/net/jf", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class TimedRewardMultiplierConfig {

    @NotNull
    public static final jf Companion = new jf();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean isPlaytimeWithMultiplier;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List events;

    public TimedRewardMultiplierConfig(boolean z, @NotNull List<TimedRewardMultiplierEvent> list) {
        list.getClass();
        this.isPlaytimeWithMultiplier = z;
        this.events = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimedRewardMultiplierConfig copy$default(TimedRewardMultiplierConfig timedRewardMultiplierConfig, boolean z, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = timedRewardMultiplierConfig.isPlaytimeWithMultiplier;
        }
        if ((i2 & 2) != 0) {
            list = timedRewardMultiplierConfig.events;
        }
        return timedRewardMultiplierConfig.copy(z, list);
    }

    @Nullable
    public static final TimedRewardMultiplierConfig fromJson(@Nullable JSONObject jSONObject) {
        Companion.getClass();
        return jf.a(jSONObject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsPlaytimeWithMultiplier() {
        return this.isPlaytimeWithMultiplier;
    }

    @NotNull
    public final List<TimedRewardMultiplierEvent> component2() {
        return this.events;
    }

    @NotNull
    public final TimedRewardMultiplierConfig copy(boolean isPlaytimeWithMultiplier, @NotNull List<TimedRewardMultiplierEvent> events) {
        events.getClass();
        return new TimedRewardMultiplierConfig(isPlaytimeWithMultiplier, events);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimedRewardMultiplierConfig)) {
            return false;
        }
        TimedRewardMultiplierConfig timedRewardMultiplierConfig = (TimedRewardMultiplierConfig) other;
        return this.isPlaytimeWithMultiplier == timedRewardMultiplierConfig.isPlaytimeWithMultiplier && Intrinsics.b(this.events, timedRewardMultiplierConfig.events);
    }

    @NotNull
    public final List<TimedRewardMultiplierEvent> getEvents() {
        return this.events;
    }

    public final int hashCode() {
        return this.events.hashCode() + (Boolean.hashCode(this.isPlaytimeWithMultiplier) * 31);
    }

    public final boolean isPlaytimeWithMultiplier() {
        return this.isPlaytimeWithMultiplier;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("TimedRewardMultiplierConfig(isPlaytimeWithMultiplier=");
        sb.append(this.isPlaytimeWithMultiplier);
        sb.append(", events=");
        return jl5.k(sb, this.events, ')');
    }
}
