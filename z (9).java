package io.adjoe.core.net;

import android.app.usage.UsageStats;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Long.valueOf(((UsageStats) obj2).getLastTimeUsed()).compareTo(Long.valueOf(((UsageStats) obj).getLastTimeUsed()));
    }
}
