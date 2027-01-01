package com.moloco.sdk.service_locator;

import com.moloco.sdk.internal.services.n;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class l {
    public static final Lazy a = kotlin.a.b(new i(2));
    public static final Lazy b = kotlin.a.b(new i(3));
    public static final Lazy c = kotlin.a.b(new i(4));

    public static com.moloco.sdk.internal.services.events.a a() {
        return new com.moloco.sdk.internal.services.events.a(e.a(), (com.moloco.sdk.internal.services.c) j.b.getValue(), e.b(), (com.moloco.sdk.internal.services.f) e.d.getValue(), (com.moloco.sdk.internal.services.usertracker.b) b.getValue(), (n) h.c.getValue(), (com.moloco.sdk.internal.services.proto.a) h.b.getValue(), (com.moloco.sdk.internal.services.events.c) c.getValue());
    }
}
