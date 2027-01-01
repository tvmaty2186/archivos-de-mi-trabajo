package io.adjoe.core.net;

import io.adjoe.sdk.connect.bridge.ApplicationClickInfo;
import io.adjoe.storage.Storage;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class jd implements kd {
    public static final Time d = TimeKt.days(2);
    public final Storage a;
    public final j0 b;
    public volatile Map c;

    public jd(Storage storage, j0 j0Var) {
        storage.getClass();
        j0Var.getClass();
        this.a = storage;
        this.b = j0Var;
        this.c = storage.getObjectMap("rcc", ApplicationClickInfo.class, kotlin.collections.b.d());
    }
}
