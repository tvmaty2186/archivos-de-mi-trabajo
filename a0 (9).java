package io.adjoe.core.net;

import android.app.usage.UsageStats;
import io.adjoe.logger.LogTag;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long lastTimeUsed = ((UsageStats) obj2).getLastTimeUsed();
        long lastTimeUsed2 = ((UsageStats) obj).getLastTimeUsed();
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        if (lastTimeUsed < lastTimeUsed2) {
            return -1;
        }
        return lastTimeUsed == lastTimeUsed2 ? 0 : 1;
    }
}
