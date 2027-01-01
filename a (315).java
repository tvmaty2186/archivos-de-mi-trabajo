package com.moloco.sdk.internal.services.config;

import com.moloco.sdk.internal.MolocoLogger;
import defpackage.ij6;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final List c = kotlin.collections.a.b(new com.moloco.sdk.internal.services.config.handlers.a());

    public final Object a(Class cls, Object obj) {
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "RemoteConfigService", ij6.m(cls, "Retrieving config: "), false, 4, null);
        Object obj2 = this.a.get(cls.getName());
        return obj2 == null ? obj : obj2;
    }
}
