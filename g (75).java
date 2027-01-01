package com.moloco.sdk.service_locator;

import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class g {
    public static final Lazy a = kotlin.a.b(new com.moloco.sdk.publisher.b(20));
    public static final Lazy b = kotlin.a.b(new com.moloco.sdk.publisher.b(21));

    public static com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i a() {
        return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i) b.getValue();
    }

    public static com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j b() {
        return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j) a.getValue();
    }
}
