package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzere implements zzenj {
    private final Context zza;
    private final zzdxc zzb;

    public zzere(Context context, zzdxc zzdxcVar) {
        this.zza = context;
        this.zzb = zzdxcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        try {
            zzbyf zzbyfVar = (zzbyf) zzengVar.zzb;
            zzbyfVar.zzo(zzflqVar.zzZ);
            zzfmj zzfmjVar = zzfmbVar.zza.zza;
            int i2 = zzfmjVar.zzp.zza;
            String str = zzflqVar.zzU;
            if (i2 == 3) {
                zzbyfVar.zzp(str, zzflqVar.zzv.toString(), zzfmjVar.zzd, new vb7(this.zza), new zzerd(this, zzengVar, null), (zzbwm) zzengVar.zzc);
            } else {
                zzbyfVar.zzl(str, zzflqVar.zzv.toString(), zzfmjVar.zzd, new vb7(this.zza), new zzerd(this, zzengVar, null), (zzbwm) zzengVar.zzc);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzb("Remote exception loading a rewarded RTB ad", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzepb zzepbVar = new zzepb(zzflqVar, (zzbyf) zzengVar.zzb, AdFormat.REWARDED);
        zzdwy zzdwyVarZzf = this.zzb.zzf(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdwz(zzepbVar));
        zzepbVar.zzc(zzdwyVarZzf.zzd());
        ((zzeos) zzengVar.zzc).zzb(zzdwyVarZzf.zzn());
        return zzdwyVarZzf.zzh();
    }
}
