package io.adjoe.utils;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0000\u001a\u00020\u0002\u001a\u000e\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0002\u001a\u000e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0002\u001a\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u0006\u0010\u0007\u001a\u00020\u0002\u001a\u000e\u0010\b\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0002¨\u0006\t"}, d2 = {"days", "Lio/adjoe/utils/Time;", "", "hours", "millis", "minutes", "now", "nowMillis", "seconds", "utils_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class TimeKt {
    public static final Time days(long j) {
        return new Time(j, TimeUnit.DAYS);
    }

    public static final Time hours(long j) {
        return new Time(j, TimeUnit.HOURS);
    }

    public static final Time millis(long j) {
        return new Time(j, TimeUnit.MILLISECONDS);
    }

    public static final Time minutes(long j) {
        return new Time(j, TimeUnit.MINUTES);
    }

    public static final Time now() {
        return new Time(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    public static final long nowMillis() {
        return System.currentTimeMillis();
    }

    public static final Time seconds(long j) {
        return new Time(j, TimeUnit.SECONDS);
    }
}
