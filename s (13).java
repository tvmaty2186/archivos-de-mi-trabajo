package io.adjoe.protection.core;

import android.app.usage.UsageEvents;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import androidx.annotation.NonNull;
import com.cms.ad.sdk.api.Const;
import defpackage.pq1;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class a implements Iterator<v> {
        private final UsageEvents a;
        private v b = a();

        public a(@NonNull UsageEvents usageEvents) {
            this.a = usageEvents;
        }

        private v a() {
            v vVar = null;
            while (vVar == null && this.a.hasNextEvent()) {
                UsageEvents.Event event = new UsageEvents.Event();
                this.a.getNextEvent(event);
                String packageName = event.getPackageName();
                switch (event.getEventType()) {
                    case 12:
                        if (w.a(packageName)) {
                            vVar = new v(event.getPackageName(), event.getTimeStamp());
                        }
                        break;
                }
            }
            return vVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.b != null;
        }

        @Override // java.util.Iterator
        public final v next() {
            v vVar = this.b;
            if (vVar == null) {
                return null;
            }
            this.b = a();
            return vVar;
        }
    }

    public static Set<x> a(Context context) {
        if (t.a(context)) {
            return Collections.EMPTY_SET;
        }
        UsageStatsManager usageStatsManager = (UsageStatsManager) pq1.getSystemService(context, UsageStatsManager.class);
        if (usageStatsManager == null) {
            return Collections.EMPTY_SET;
        }
        Map<String, UsageStats> mapQueryAndAggregateUsageStats = usageStatsManager.queryAndAggregateUsageStats(System.currentTimeMillis() - Const.EXPIRED_SPLASH_TIME, System.currentTimeMillis());
        HashSet hashSet = new HashSet(mapQueryAndAggregateUsageStats.size());
        for (Map.Entry<String, UsageStats> entry : mapQueryAndAggregateUsageStats.entrySet()) {
            String key = entry.getKey();
            if (w.a(key)) {
                hashSet.add(new x(key, entry.getValue().getLastTimeUsed()));
            }
        }
        Collection<? extends x> collectionA = i.a(new a(usageStatsManager.queryEvents(System.currentTimeMillis() - Const.EXPIRED_SPLASH_TIME, System.currentTimeMillis())));
        HashSet hashSet2 = new HashSet(collectionA.size() + hashSet.size());
        hashSet2.addAll(hashSet);
        hashSet2.addAll(collectionA);
        return Collections.unmodifiableSet(hashSet2);
    }
}
