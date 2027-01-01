package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import defpackage.vb7;
import defpackage.x7c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzenv implements zzenj {
    private final Context zza;
    private final zzcwe zzb;

    public zzenv(Context context, zzcwe zzcweVar) {
        this.zza = context;
        this.zzb = zzcweVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        try {
            zzbyf zzbyfVar = (zzbyf) zzengVar.zzb;
            zzbyfVar.zzo(zzflqVar.zzZ);
            zzbyfVar.zzs(zzflqVar.zzU, zzflqVar.zzv.toString(), zzfmbVar.zza.zza.zzd, new vb7(this.zza), new zzenu(zzengVar, null), (zzbwm) zzengVar.zzc);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzb("Remote exception loading an app open RTB ad", e);
            x7c.p(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzepb zzepbVar = new zzepb(zzflqVar, (zzbyf) zzengVar.zzb, AdFormat.APP_OPEN_AD);
        zzcwb zzcwbVarZzf = this.zzb.zzf(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdno(zzepbVar, null), new zzcwc(zzflqVar.zzaa));
        zzepbVar.zzc(zzcwbVarZzf.zzd());
        ((zzeos) zzengVar.zzc).zzb(zzcwbVarZzf.zzg());
        return zzcwbVarZzf.zzh();
    }
}
