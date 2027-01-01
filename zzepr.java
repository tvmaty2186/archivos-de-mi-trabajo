package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzepr implements zzenj {
    private final Context zza;
    private final zzdpn zzb;
    private final Executor zzc;

    public zzepr(Context context, zzdpn zzdpnVar, Executor executor) {
        this.zza = context;
        this.zzb = zzdpnVar;
        this.zzc = executor;
    }

    private static final boolean zzc(zzfmb zzfmbVar, int i2) {
        return zzfmbVar.zza.zza.zzh.contains(Integer.toString(i2));
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        zzfnh zzfnhVar = (zzfnh) zzengVar.zzb;
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        String string = zzflqVar.zzv.toString();
        String strZzm = com.google.android.gms.ads.internal.util.zzbp.zzm(zzflqVar.zzs);
        zzfnhVar.zzo(this.zza, zzfmjVar.zzd, string, strZzm, (zzbwm) zzengVar.zzc, zzfmjVar.zzj, zzfmjVar.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzdre zzdreVarZzag;
        zzfnh zzfnhVar = (zzfnh) zzengVar.zzb;
        zzbwr zzbwrVarZzD = zzfnhVar.zzD();
        zzbws zzbwsVarZzE = zzfnhVar.zzE();
        zzbwv zzbwvVarZzu = zzfnhVar.zzu();
        if (zzbwvVarZzu != null && zzc(zzfmbVar, 6)) {
            zzdreVarZzag = zzdre.zzaf(zzbwvVarZzu);
        } else if (zzbwrVarZzD != null && zzc(zzfmbVar, 6)) {
            zzdreVarZzag = zzdre.zzai(zzbwrVarZzD);
        } else if (zzbwrVarZzD != null && zzc(zzfmbVar, 2)) {
            zzdreVarZzag = zzdre.zzah(zzbwrVarZzD);
        } else if (zzbwsVarZzE != null && zzc(zzfmbVar, 6)) {
            zzdreVarZzag = zzdre.zzaj(zzbwsVarZzE);
        } else {
            if (zzbwsVarZzE == null || !zzc(zzfmbVar, 1)) {
                throw new zzeqs(1, "No native ad mappers");
            }
            zzdreVarZzag = zzdre.zzag(zzbwsVarZzE);
        }
        if (zzdreVarZzag != null) {
            zzfmj zzfmjVar = zzfmbVar.zza.zza;
            if (zzfmjVar.zzh.contains(Integer.toString(zzdreVarZzag.zzx()))) {
                zzdrg zzdrgVarZze = this.zzb.zze(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdrp(zzdreVarZzag), new zzdti(zzbwsVarZzE, zzbwrVarZzD, zzbwvVarZzu));
                ((zzeos) zzengVar.zzc).zzb(zzdrgVarZze.zzf());
                zzdrgVarZze.zza().zzq(new zzcue(zzfnhVar), this.zzc);
                return zzdrgVarZze.zzh();
            }
        }
        throw new zzeqs(1, "No corresponding native ad listener");
    }
}
