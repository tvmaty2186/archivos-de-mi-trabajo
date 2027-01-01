package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzerb implements zzenj {
    private final Context zza;
    private final Executor zzb;
    private final zzdxc zzc;

    public zzerb(Context context, Executor executor, zzdxc zzdxcVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzdxcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        try {
            zzfmj zzfmjVar = zzfmbVar.zza.zza;
            if (zzfmjVar.zzp.zza == 3) {
                ((zzfnh) zzengVar.zzb).zzx(this.zza, zzfmjVar.zzd, zzflqVar.zzv.toString(), (zzbwm) zzengVar.zzc);
            } else {
                ((zzfnh) zzengVar.zzb).zzv(this.zza, zzfmjVar.zzd, zzflqVar.zzv.toString(), (zzbwm) zzengVar.zzc);
            }
        } catch (Exception e) {
            String str = zzengVar.zza;
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Fail to load ad from adapter ".concat(String.valueOf(str)), e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzdwy zzdwyVarZzf = this.zzc.zzf(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdwz(new zzera(this, zzengVar, zzflqVar)));
        zzdwyVarZzf.zza().zzq(new zzcue((zzfnh) zzengVar.zzb), this.zzb);
        ((zzeos) zzengVar.zzc).zzb(zzdwyVarZzf.zzm());
        return zzdwyVarZzf.zzh();
    }
}
