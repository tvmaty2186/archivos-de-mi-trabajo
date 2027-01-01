package com.moloco.sdk.service_locator;

import com.moloco.sdk.internal.services.p;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static final Lazy a = kotlin.a.b(new com.moloco.sdk.publisher.b(3));
    public static final Lazy b = kotlin.a.b(new com.moloco.sdk.publisher.b(4));
    public static final Lazy c = kotlin.a.b(new com.moloco.sdk.publisher.b(5));
    public static final Lazy d = kotlin.a.b(new com.moloco.sdk.publisher.b(6));
    public static final Lazy e = kotlin.a.b(new com.moloco.sdk.publisher.b(7));

    public static p a() {
        return (p) c.getValue();
    }

    public static com.moloco.sdk.internal.error.b b() {
        return (com.moloco.sdk.internal.error.b) d.getValue();
    }
}
