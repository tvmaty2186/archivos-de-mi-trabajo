package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbgn implements Runnable {
    final /* synthetic */ View zza;
    final /* synthetic */ zzbgr zzb;

    public zzbgn(zzbgr zzbgrVar, View view) {
        this.zza = view;
        Objects.requireNonNull(zzbgrVar);
        this.zzb = zzbgrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb(this.zza);
    }
}
