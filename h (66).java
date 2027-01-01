package com.moloco.sdk.service_locator;

import com.moloco.sdk.internal.publisher.w;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class h {
    public static final Lazy a = kotlin.a.b(new com.moloco.sdk.publisher.b(22));
    public static final Lazy b = kotlin.a.b(new com.moloco.sdk.publisher.b(23));
    public static final Lazy c = kotlin.a.b(new com.moloco.sdk.publisher.b(24));
    public static final Lazy d = kotlin.a.b(new com.moloco.sdk.publisher.b(25));
    public static final Lazy e = kotlin.a.b(new com.moloco.sdk.publisher.b(26));

    public static p0 a() {
        return new p0(w.b(null));
    }

    public static com.moloco.sdk.internal.services.g b() {
        return (com.moloco.sdk.internal.services.g) a.getValue();
    }

    public static com.moloco.sdk.internal.b c() {
        return (com.moloco.sdk.internal.b) d.getValue();
    }
}
