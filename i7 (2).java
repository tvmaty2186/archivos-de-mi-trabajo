package io.adjoe.core.net;

import io.adjoe.passkey.PasskeyData;
import io.adjoe.storage.Storage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i7 {
    public final Storage a;
    public PasskeyData b;

    public i7(Storage storage) {
        storage.getClass();
        this.a = storage;
        this.b = (PasskeyData) storage.getObject("rcp", PasskeyData.class, false);
    }
}
