package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import android.content.res.Resources;
import defpackage.vc7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class g {
    public static final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f a;

    static {
        int i2 = vc7.e;
        long j = vc7.b;
        a = new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f(((int) vc7.b(j)) / Resources.getSystem().getDisplayMetrics().density, ((int) vc7.c(j)) / Resources.getSystem().getDisplayMetrics().density);
    }
}
