package com.google.android.gms.internal.ads;

import androidx.core.app.NotificationCompat;
import defpackage.qub;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzckb implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ zzcke zzd;

    public zzckb(zzcke zzckeVar, String str, String str2, int i2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i2;
        Objects.requireNonNull(zzckeVar);
        this.zzd = zzckeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap mapL = qub.l(NotificationCompat.CATEGORY_EVENT, "precacheComplete");
        mapL.put("src", this.zza);
        mapL.put("cachedSrc", this.zzb);
        mapL.put("totalBytes", Integer.toString(this.zzc));
        this.zzd.zzw("onPrecacheEvent", mapL);
    }
}
