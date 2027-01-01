package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzens implements zzenj {
    private final Context zza;
    private final zzcwe zzb;
    private final Executor zzc;

    public zzens(Context context, zzcwe zzcweVar, Executor executor) {
        this.zza = context;
        this.zzb = zzcweVar;
        this.zzc = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        zzfnh zzfnhVar = (zzfnh) zzengVar.zzb;
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        String string = zzflqVar.zzv.toString();
        zzfnhVar.zzy(this.zza, zzfmjVar.zzd, string, (zzbwm) zzengVar.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzcwb zzcwbVarZzf = this.zzb.zzf(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdno(new zzenr(this, zzengVar, zzflqVar), null), new zzcwc(zzflqVar.zzaa));
        zzcwbVarZzf.zza().zzq(new zzcue((zzfnh) zzengVar.zzb), this.zzc);
        ((zzeos) zzengVar.zzc).zzb(zzcwbVarZzf.zzf());
        return zzcwbVarZzf.zzh();
    }
}
