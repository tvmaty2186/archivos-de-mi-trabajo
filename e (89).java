package com.moloco.sdk.service_locator;

import com.moloco.sdk.internal.services.q;
import com.moloco.sdk.internal.services.s;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static final Lazy a = kotlin.a.b(new com.moloco.sdk.publisher.b(10));
    public static final Lazy b = kotlin.a.b(new com.moloco.sdk.publisher.b(11));
    public static final Lazy c = kotlin.a.b(new com.moloco.sdk.publisher.b(12));
    public static final Lazy d = kotlin.a.b(new com.moloco.sdk.publisher.b(13));
    public static final Lazy e = kotlin.a.b(new com.moloco.sdk.publisher.b(14));
    public static final Lazy f = kotlin.a.b(new com.moloco.sdk.publisher.b(15));
    public static final Lazy g = kotlin.a.b(new com.moloco.sdk.publisher.b(16));

    public static s a() {
        return (s) a.getValue();
    }

    public static q b() {
        return (q) b.getValue();
    }
}
