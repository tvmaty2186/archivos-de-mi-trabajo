package com.google.android.gms.internal.ads;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.qub;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcjy implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ zzcke zze;

    public zzcjy(zzcke zzckeVar, String str, String str2, int i2, int i3, boolean z) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i2;
        this.zzd = i3;
        Objects.requireNonNull(zzckeVar);
        this.zze = zzckeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap mapL = qub.l(NotificationCompat.CATEGORY_EVENT, "precacheProgress");
        mapL.put("src", this.zza);
        mapL.put("cachedSrc", this.zzb);
        mapL.put("bytesLoaded", Integer.toString(this.zzc));
        mapL.put("totalBytes", Integer.toString(this.zzd));
        mapL.put("cacheReady", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.zze.zzw("onPrecacheEvent", mapL);
    }
}
