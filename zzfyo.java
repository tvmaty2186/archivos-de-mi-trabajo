package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfyo implements Runnable {
    final /* synthetic */ zzfyp zza;
    private final WebView zzb;

    public zzfyo(zzfyp zzfypVar) {
        Objects.requireNonNull(zzfypVar);
        this.zza = zzfypVar;
        this.zzb = zzfypVar.zzr();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.destroy();
    }
}
