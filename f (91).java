package com.moloco.sdk.internal.services;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f {
    public final Context a;

    public f(Context context) {
        this.a = context;
    }

    public final e a() {
        Context context = this.a;
        com.moloco.sdk.common_adapter_internal.a aVarA = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.r(context).a();
        float f = aVarA.c;
        return new e(aVarA.a, f, aVarA.b, aVarA.d, aVarA.f, aVarA.e, context.getResources().getDisplayMetrics().xdpi, context.getResources().getDisplayMetrics().ydpi);
    }
}
