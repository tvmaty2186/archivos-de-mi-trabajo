package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcmw implements Runnable {
    final /* synthetic */ zzcnc zza;

    public zzcmw(zzcnc zzcncVar) {
        Objects.requireNonNull(zzcncVar);
        this.zza = zzcncVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        super/*android.webkit.WebView*/.destroy();
    }
}
