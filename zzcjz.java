package com.google.android.gms.internal.ads;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.qub;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcjz implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ long zzf;
    final /* synthetic */ long zzg;
    final /* synthetic */ boolean zzh;
    final /* synthetic */ int zzi;
    final /* synthetic */ int zzj;
    final /* synthetic */ zzcke zzk;

    public zzcjz(zzcke zzckeVar, String str, String str2, long j, long j2, long j3, long j4, long j5, boolean z, int i2, int i3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = j;
        this.zzd = j2;
        this.zze = j3;
        this.zzf = j4;
        this.zzg = j5;
        this.zzh = z;
        this.zzi = i2;
        this.zzj = i3;
        Objects.requireNonNull(zzckeVar);
        this.zzk = zzckeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap mapL = qub.l(NotificationCompat.CATEGORY_EVENT, "precacheProgress");
        mapL.put("src", this.zza);
        mapL.put("cachedSrc", this.zzb);
        mapL.put("bufferedDuration", Long.toString(this.zzc));
        mapL.put("totalDuration", Long.toString(this.zzd));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue()) {
            mapL.put("qoeLoadedBytes", Long.toString(this.zze));
            mapL.put("qoeCachedBytes", Long.toString(this.zzf));
            mapL.put("totalBytes", Long.toString(this.zzg));
            mapL.put("reportTime", Long.toString(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis()));
        }
        mapL.put("cacheReady", true != this.zzh ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1");
        mapL.put("playerCount", Integer.toString(this.zzi));
        mapL.put("playerPreparedCount", Integer.toString(this.zzj));
        this.zzk.zzw("onPrecacheEvent", mapL);
    }
}
