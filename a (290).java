package com.moloco.sdk.service_locator;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static final Lazy a = kotlin.a.b(new com.moloco.sdk.publisher.b(2));

    public static l0 a() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i iVarA = g.a();
        com.moloco.sdk.internal.error.b bVarB = b.b();
        iVarA.getClass();
        bVarB.getClass();
        return new l0(iVarA, bVarB);
    }
}
