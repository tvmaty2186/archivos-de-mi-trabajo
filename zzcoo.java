package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.nonagon.devicetier.DeviceTierManager;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzcoo implements zzcsv {
    private static zzcoo zza;

    private static synchronized zzcoo zzH(Context context, zzbwg zzbwgVar, int i2, boolean z, int i3, zzcpy zzcpyVar) {
        try {
            zzcoo zzcooVar = zza;
            if (zzcooVar != null) {
                return zzcooVar;
            }
            long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
            zzbjr.zza(context);
            if (((Boolean) zzblk.zze.zze()).booleanValue()) {
                zzbjc.zza(context);
            }
            zzfnf zzfnfVarZza = zzfnf.zza(context);
            VersionInfoParcel versionInfoParcelZzb = zzfnfVarZza.zzb(ModuleDescriptor.MODULE_VERSION, false, i3);
            zzfnfVarZza.zzc(zzbwgVar);
            zzcqn zzcqnVar = new zzcqn(null);
            zzcop zzcopVar = new zzcop();
            zzcopVar.zza(versionInfoParcelZzb);
            zzcopVar.zzb(context);
            zzcopVar.zzc(jCurrentTimeMillis);
            zzcqnVar.zza(new zzcoq(zzcopVar, null));
            zzcqnVar.zzb(new zzcrk(zzcpyVar));
            zzcoo zzcooVarZzc = zzcqnVar.zzc();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpO)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zze().zza(zzfpl.zzc(), zzcooVarZzc.zzD(), context);
                com.google.android.gms.ads.internal.zzt.zze().zzb();
            }
            ((zzefm) ((zzcqc) zzcooVarZzc).zzs.zzb()).zza();
            ((zzcoh) ((zzcqc) zzcooVarZzc).zzr.zzb()).zza(context, versionInfoParcelZzb);
            com.google.android.gms.ads.internal.zzt.zzh().zzf(context, versionInfoParcelZzb, zzcooVarZzc.zzD());
            com.google.android.gms.ads.internal.zzt.zzj().zza(context);
            com.google.android.gms.ads.internal.zzt.zzc().zzc(context);
            com.google.android.gms.ads.internal.zzt.zzc().zzd(context);
            com.google.android.gms.ads.internal.util.zzd.zza(context);
            com.google.android.gms.ads.internal.zzt.zzg().zza(context);
            com.google.android.gms.ads.internal.zzt.zzA().zza(context);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqk)).booleanValue()) {
                String str = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzql);
                if (!str.isEmpty()) {
                    if (Arrays.asList(str.split(",")).contains(context.getPackageName())) {
                        zzcooVarZzc.zzE().zza(com.google.android.gms.ads.internal.zzt.zzg());
                    }
                }
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqj)).booleanValue()) {
                    zzcooVarZzc.zzE().zza(com.google.android.gms.ads.internal.zzt.zzg());
                }
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqu)).booleanValue()) {
                ((DeviceTierManager) ((zzcqc) zzcooVarZzc).zzm.zzb()).initialize();
            }
            ((com.google.android.gms.ads.internal.util.zzbz) ((zzcqc) zzcooVarZzc).zzaz.zzb()).zza();
            zzcfe.zzb(context);
            com.google.android.gms.ads.internal.zzt.zzD().zza(zzcooVarZzc.zzD());
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhu)).booleanValue()) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbp)).booleanValue()) {
                    new zzelf(context, versionInfoParcelZzb, new zzbiq(new zzbiv(context)), new zzekk(new zzekg(context), (zzher) ((zzcqc) zzcooVarZzc).zzd.zzb())).zza(com.google.android.gms.ads.internal.zzt.zzh().zzp().zzx());
                }
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqd)).booleanValue()) {
                zzcooVarZzc.zzg().zza();
            }
            zza = zzcooVarZzc;
            return zzcooVarZzc;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static zzcoo zza(Context context, zzbwg zzbwgVar, int i2) {
        return zzH(context, zzbwgVar, ModuleDescriptor.MODULE_VERSION, false, i2, new zzcpy());
    }

    public abstract zzecn zzA();

    public abstract zzfmz zzB();

    public abstract zzeez zzC();

    public abstract zzeaw zzD();

    public abstract zzdyf zzE();

    @Override // com.google.android.gms.internal.ads.zzcsv
    public final zzcfx zzF() {
        return zzG();
    }

    public abstract zzcfx zzG();

    public abstract Executor zzb();

    public abstract ScheduledExecutorService zzc();

    public abstract zzdhd zzd();

    public abstract zzcrw zze();

    public abstract zzfuw zzf();

    public abstract zzeir zzg();

    public abstract zzeit zzh();

    public abstract zzcxu zzi();

    public abstract zzfif zzj();

    public abstract zzcwd zzk();

    public abstract zzfgr zzl();

    public abstract zzdoq zzm();

    public abstract zzfjv zzn();

    public abstract zzdpm zzo();

    public abstract zzdxb zzp();

    public abstract zzflj zzq();

    public abstract com.google.android.gms.ads.nonagon.signalgeneration.zzw zzr();

    public abstract com.google.android.gms.ads.nonagon.signalgeneration.zzap zzs();

    public abstract com.google.android.gms.ads.nonagon.signalgeneration.zzq zzt();

    public abstract zzemc zzu();

    public abstract zzfni zzv();

    public abstract zzeec zzw();

    public abstract zzfrw zzx();

    @Override // com.google.android.gms.internal.ads.zzcsv
    public final zzfex zzy(zzcch zzcchVar, int i2) {
        return zzz(new zzfga(zzcchVar, i2));
    }

    public abstract zzfex zzz(zzfga zzfgaVar);
}
