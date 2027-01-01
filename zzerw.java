package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzerw implements zzenj {
    private final Context zza;
    private final Executor zzb;
    private final zzdxc zzc;

    public zzerw(Context context, Executor executor, zzdxc zzdxcVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzdxcVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zze(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) {
        try {
            ((zzfnh) zzengVar.zzb).zzl(zzfmbVar.zza.zza.zzd, zzflqVar.zzv.toString());
        } catch (Exception e) {
            String str = zzengVar.zza;
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Fail to load ad from adapter ".concat(String.valueOf(str)), e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        zzfnh zzfnhVar = (zzfnh) zzengVar.zzb;
        if (zzfnhVar.zzn()) {
            zze(zzfmbVar, zzflqVar, zzengVar);
            return;
        }
        zzert zzertVar = new zzert(this, zzfmbVar, zzflqVar, zzengVar);
        zzdfm zzdfmVar = zzengVar.zzc;
        ((zzeot) zzdfmVar).zzc(zzertVar);
        Context context = this.zza;
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        String string = zzflqVar.zzv.toString();
        zzfnhVar.zzk(context, zzfmjVar.zzd, null, (zzcde) zzdfmVar, string);
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzdwy zzdwyVarZzf = this.zzc.zzf(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdwz(new zzeru(this, zzengVar, zzflqVar)));
        zzdwyVarZzf.zza().zzq(new zzcue((zzfnh) zzengVar.zzb), this.zzb);
        zzdfj zzdfjVarZzb = zzdwyVarZzf.zzb();
        zzdea zzdeaVarZzc = zzdwyVarZzf.zzc();
        ((zzeot) zzengVar.zzc).zzb(new zzerv(this, zzdwyVarZzf.zzi(), zzdeaVarZzc, zzdfjVarZzb, zzdwyVarZzf.zzk()));
        return zzdwyVarZzf.zzh();
    }

    public final /* synthetic */ Executor zzc() {
        return this.zzb;
    }
}
