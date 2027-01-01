package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import defpackage.vb7;
import defpackage.x7c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzepg implements zzenj {
    private final Context zza;
    private final zzdor zzb;

    public zzepg(Context context, zzdor zzdorVar) {
        this.zza = context;
        this.zzb = zzdorVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        try {
            zzbyf zzbyfVar = (zzbyf) zzengVar.zzb;
            zzbyfVar.zzo(zzflqVar.zzZ);
            zzbyfVar.zzj(zzflqVar.zzU, zzflqVar.zzv.toString(), zzfmbVar.zza.zza.zzd, new vb7(this.zza), new zzepf(this, zzengVar, null), (zzbwm) zzengVar.zzc);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzb("Remote exception loading a interstitial RTB ad", e);
            x7c.p(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzepb zzepbVar = new zzepb(zzflqVar, (zzbyf) zzengVar.zzb, AdFormat.INTERSTITIAL);
        zzdnl zzdnlVarZzd = this.zzb.zzd(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdno(zzepbVar, null));
        zzepbVar.zzc(zzdnlVarZzd.zzd());
        ((zzeos) zzengVar.zzc).zzb(zzdnlVarZzd.zzg());
        return zzdnlVarZzd.zzh();
    }
}
