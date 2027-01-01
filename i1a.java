package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class i1a implements ao4 {
    public volatile boolean a = false;
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final LinkedBlockingQueue c = new LinkedBlockingQueue();

    @Override // defpackage.ao4
    public final synchronized cz5 d(String str) {
        h1a h1aVar;
        h1aVar = (h1a) this.b.get(str);
        if (h1aVar == null) {
            h1aVar = new h1a(str, this.c, this.a);
            this.b.put(str, h1aVar);
        }
        return h1aVar;
    }
}
