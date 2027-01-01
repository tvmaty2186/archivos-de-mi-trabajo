package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfio implements zzfjh {
    private final zzfjh zza;
    private final zzfjh zzb;
    private final zzfou zzc;
    private final String zzd;
    private zzddk zze;
    private final Executor zzf;

    public zzfio(zzfjh zzfjhVar, zzfjh zzfjhVar2, zzfou zzfouVar, String str, Executor executor) {
        this.zza = zzfjhVar;
        this.zzb = zzfjhVar2;
        this.zzc = zzfouVar;
        this.zzd = str;
        this.zzf = executor;
    }

    private final zu5 zzg(zzfoh zzfohVar, zzfji zzfjiVar) {
        zzddk zzddkVar = zzfohVar.zza;
        this.zze = zzddkVar;
        if (zzfohVar.zzc != null) {
            if (zzddkVar.zzc() != null) {
                zzfohVar.zzc.zzp().zzv(zzfohVar.zza.zzc());
            }
            return zzheh.zza(zzfohVar.zzc);
        }
        zzddkVar.zza().zzh(zzfohVar.zzb);
        return ((zzfiy) this.zza).zzb(zzfjiVar, null, zzfohVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzddk zzd() {
        return this.zze;
    }

    public final synchronized zu5 zzb(final zzfji zzfjiVar, final zzfjg zzfjgVar, zzddk zzddkVar) {
        zzddj zzddjVarZza = zzfjgVar.zza(zzfjiVar.zzb);
        zzddjVarZza.zzi(new zzfip(this.zzd));
        final zzddk zzddkVar2 = (zzddk) zzddjVarZza.zzh();
        zzddkVar2.zzb();
        zzddkVar2.zzb();
        com.google.android.gms.ads.internal.client.zzm zzmVar = zzddkVar2.zzb().zzd;
        if (zzmVar.zzs != null || zzmVar.zzx != null) {
            this.zze = zzddkVar2;
            return ((zzfiy) this.zza).zzb(zzfjiVar, zzfjgVar, zzddkVar2);
        }
        zzfmj zzfmjVarZzb = zzddkVar2.zzb();
        com.google.android.gms.ads.internal.client.zzm zzmVar2 = zzfmjVarZzb.zzd;
        String str = zzfmjVarZzb.zzg;
        com.google.android.gms.ads.internal.client.zzx zzxVar = zzfmjVarZzb.zzk;
        Executor executor = this.zzf;
        final zzfin zzfinVar = new zzfin(zzfjgVar, zzfjiVar, zzmVar2, str, executor, zzxVar, null);
        return (zzhdy) zzheh.zzj(zzhdy.zzw(((zzfiu) this.zzb).zza(zzfjiVar, zzfjgVar, zzddkVar2)), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzfim
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zze(zzfjiVar, zzfinVar, zzfjgVar, zzddkVar2, (zzfit) obj);
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    public final /* bridge */ /* synthetic */ zu5 zzc(zzfji zzfjiVar, zzfjg zzfjgVar, Object obj) {
        return zzb(zzfjiVar, zzfjgVar, null);
    }

    public final /* synthetic */ zu5 zze(zzfji zzfjiVar, zzfin zzfinVar, zzfjg zzfjgVar, zzddk zzddkVar, zzfit zzfitVar) {
        if (zzfitVar != null) {
            zzfin zzfinVar2 = new zzfin(zzfinVar.zza, zzfinVar.zzb, zzfinVar.zzc, zzfinVar.zzd, zzfinVar.zze, zzfinVar.zzf, zzfitVar.zza);
            zzfoh zzfohVar = zzfitVar.zzc;
            if (zzfohVar != null) {
                this.zze = null;
                this.zzc.zza(zzfinVar2);
                return zzg(zzfohVar, zzfjiVar);
            }
            zzfou zzfouVar = this.zzc;
            zu5 zu5VarZzb = zzfouVar.zzb(zzfinVar2);
            if (zu5VarZzb != null) {
                this.zze = null;
                return zzheh.zzj(zu5VarZzb, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzfil
                    @Override // com.google.android.gms.internal.ads.zzhdo
                    public final /* synthetic */ zu5 zza(Object obj) {
                        return this.zza.zzf((zzfoq) obj);
                    }
                }, this.zzf);
            }
            zzfouVar.zza(zzfinVar2);
            zzfjiVar = new zzfji(zzfjiVar.zzb, zzfitVar.zzb);
        }
        zu5 zu5VarZzb2 = ((zzfiy) this.zza).zzb(zzfjiVar, zzfjgVar, zzddkVar);
        this.zze = zzddkVar;
        return zu5VarZzb2;
    }

    public final /* synthetic */ zu5 zzf(zzfoq zzfoqVar) throws zzefo {
        zzfoh zzfohVar;
        zzfos zzfosVar;
        if (zzfoqVar == null || (zzfohVar = zzfoqVar.zza) == null || (zzfosVar = zzfoqVar.zzb) == null) {
            throw new zzefo(1, "Empty prefetch");
        }
        zzbiw.zzb.zzc zzcVarZzs = zzbiw.zzb.zzs();
        zzbiw.zzb.zza.C0161zza c0161zzaZzs = zzbiw.zzb.zza.zzs();
        c0161zzaZzs.zzc(zzbiw.zzb.zzd.IN_MEMORY);
        c0161zzaZzs.zzg(zzbiw.zzb.zze.zzs());
        zzcVarZzs.zzh(c0161zzaZzs);
        zzfohVar.zza.zza().zzd().zzl(zzcVarZzs.zzbu());
        return zzg(zzfohVar, ((zzfin) zzfosVar).zzb);
    }
}
