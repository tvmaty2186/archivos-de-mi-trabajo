package com.google.ads.mediation.applovin;

import com.google.android.gms.ads.AdError;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Runnable {
    public final /* synthetic */ AdError a;
    public final /* synthetic */ d b;

    public c(d dVar, AdError adError) {
        this.b = dVar;
        this.a = adError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.adLoadCallback.onFailure(this.a);
    }
}
