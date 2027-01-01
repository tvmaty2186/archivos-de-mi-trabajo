package com.google.android.gms.internal.ads;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.qub;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcka implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ long zzf;
    final /* synthetic */ boolean zzg;
    final /* synthetic */ int zzh;
    final /* synthetic */ int zzi;
    final /* synthetic */ zzcke zzj;

    public zzcka(zzcke zzckeVar, String str, String str2, int i2, int i3, long j, long j2, boolean z, int i4, int i5) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = j;
        this.zzf = j2;
        this.zzg = z;
        this.zzh = i4;
        this.zzi = i5;
        Objects.requireNonNull(zzckeVar);
        this.zzj = zzckeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap mapL = qub.l(NotificationCompat.CATEGORY_EVENT, "precacheProgress");
        mapL.put("src", this.zza);
        mapL.put("cachedSrc", this.zzb);
        mapL.put("bytesLoaded", Integer.toString(this.zzc));
        mapL.put("totalBytes", Integer.toString(this.zzd));
        mapL.put("bufferedDuration", Long.toString(this.zze));
        mapL.put("totalDuration", Long.toString(this.zzf));
        mapL.put("cacheReady", true != this.zzg ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1");
        mapL.put("playerCount", Integer.toString(this.zzh));
        mapL.put("playerPreparedCount", Integer.toString(this.zzi));
        this.zzj.zzw("onPrecacheEvent", mapL);
    }
}
