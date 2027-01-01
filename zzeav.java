package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeav {
    final /* synthetic */ zzeaw zza;
    private final Map zzb;

    public zzeav(zzeaw zzeawVar) {
        Objects.requireNonNull(zzeawVar);
        this.zza = zzeawVar;
        this.zzb = new ConcurrentHashMap();
    }

    public final zzeav zza(zzflt zzfltVar) {
        zzc("gqi", zzfltVar.zzb);
        return this;
    }

    public final zzeav zzb(zzflq zzflqVar) {
        zzc("aai", zzflqVar.zzw);
        zzc("request_id", zzflqVar.zzan);
        zzc("ad_format", zzflq.zza(zzflqVar.zzb));
        return this;
    }

    public final zzeav zzc(String str, @Nullable String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.zzb.put(str, str2);
        }
        return this;
    }

    public final void zzd() {
        this.zza.zzd().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeau
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzh();
            }
        });
    }

    public final com.google.android.gms.ads.internal.util.client.zzt zze() {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqm)).booleanValue()) {
            zzd();
            return com.google.android.gms.ads.internal.util.client.zzt.SUCCESS;
        }
        zzeaw zzeawVar = this.zza;
        return zzeawVar.zzc().zze(this.zzb);
    }

    public final void zzf() {
        this.zza.zzd().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeat
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzi();
            }
        });
    }

    public final String zzg() {
        return this.zza.zzc().zzc(this.zzb);
    }

    public final /* synthetic */ void zzh() {
        this.zza.zzc().zzb(this.zzb);
    }

    public final /* synthetic */ void zzi() {
        this.zza.zzc().zzf(this.zzb);
    }

    public final /* synthetic */ zzeav zzj() {
        this.zzb.putAll(this.zza.zze());
        return this;
    }
}
