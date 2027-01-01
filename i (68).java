package com.moloco.sdk.internal.services;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i {
    public final Context a;
    public final com.moloco.sdk.acm.recorder.c b;

    public i(Context context, com.moloco.sdk.acm.recorder.c cVar) {
        this.a = context;
        this.b = cVar;
    }

    public final void a(String str) {
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebViewNotAvailable.c());
        dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), str);
        this.b.a(dVar);
    }
}
