package io.adjoe.core.net;

import io.adjoe.storage.Storage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u5 {
    public final Storage a;
    public boolean b;

    public u5(Storage storage) {
        storage.getClass();
        this.a = storage;
        this.b = storage.get("full-app-list-sent_state", false);
    }
}
