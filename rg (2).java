package io.adjoe.core.net;

import io.adjoe.storage.Storage;
import io.adjoe.utils.Time;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class rg {
    public final Storage a;
    public Map b;

    public rg(Storage storage) {
        storage.getClass();
        this.a = storage;
        this.b = Storage.getObjectMap$default(storage, "viewedCampaigns", Time.class, false, 4, null);
    }
}
