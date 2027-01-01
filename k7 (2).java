package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.internal.pendingInstalls.PendingInstallsHolder$PendingInstall;
import io.adjoe.storage.Storage;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k7 {
    public static final Time c = TimeKt.minutes(10);
    public final Storage a;
    public Map b;

    public k7(Storage storage) {
        storage.getClass();
        this.a = storage;
        this.b = storage.getObjectMap("pc", PendingInstallsHolder$PendingInstall.class, kotlin.collections.b.d());
    }

    public final void a() {
        HashMap map = new HashMap(this.b);
        for (Map.Entry entry : this.b.entrySet()) {
            PendingInstallsHolder$PendingInstall pendingInstallsHolder$PendingInstall = (PendingInstallsHolder$PendingInstall) entry.getValue();
            String str = (String) entry.getKey();
            if (TimeKt.now().minus(pendingInstallsHolder$PendingInstall.a).compareTo(c) > 0) {
                map.remove(str);
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Removed campaign because it was expired");
                logDebug.withData(new Pair("appID", str));
                logDebug.withTag(f7.v);
                logDebug.log();
            }
        }
        Storage.trySetObjectMap$default(this.a, "pc", map, PendingInstallsHolder$PendingInstall.class, false, 8, null);
        this.b = map;
    }

    public final void a(ArrayList arrayList) {
        arrayList.getClass();
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Removing pending campaigns");
        logDebug.withData(new Pair("campaignAppIds", arrayList));
        logDebug.withTag(f7.v);
        logDebug.log();
        HashMap map = new HashMap(this.b);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            map.remove((String) obj);
        }
        Storage.trySetObjectMap$default(this.a, "pc", map, PendingInstallsHolder$PendingInstall.class, false, 8, null);
        this.b = map;
    }
}
