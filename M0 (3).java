package io.adjoe.foundation;

import io.adjoe.monitoring.model.MetricRecord;
import io.adjoe.storage.Storage;
import io.adjoe.utils.TimeKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class M0 {
    public final Storage a;
    public List b;

    public M0(Storage storage) {
        storage.getClass();
        this.a = storage;
        List objectList = storage.getObjectList("sdk-metrics-cache", MetricRecord.class, EmptyList.INSTANCE);
        this.b = objectList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : objectList) {
            if (((MetricRecord) obj).e.compareTo(TimeKt.now().minus(TimeKt.days(7L))) >= 0) {
                arrayList.add(obj);
            }
        }
        this.a.setObjectList("sdk-metrics-cache", arrayList, MetricRecord.class);
        this.b = arrayList;
    }
}
