package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import defpackage.vb7;
import defpackage.x7c;
import defpackage.zu5;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeoh implements zzenj {
    private final Context zza;
    private final zzcxv zzb;
    private final Executor zzc;

    public zzeoh(Context context, zzcxv zzcxvVar, Executor executor) {
        this.zza = context;
        this.zzb = zzcxvVar;
        this.zzc = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        com.google.android.gms.ads.internal.client.zzr zzrVar;
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        com.google.android.gms.ads.internal.client.zzr zzrVar2 = zzfmjVar.zzf;
        if (zzrVar2.zzn) {
            zzrVar = new com.google.android.gms.ads.internal.client.zzr(this.zza, com.google.android.gms.ads.zzc.zzb(zzrVar2.zze, zzrVar2.zzb));
        } else {
            zzrVar = (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjm)).booleanValue() && zzflqVar.zzag) ? new com.google.android.gms.ads.internal.client.zzr(this.zza, com.google.android.gms.ads.zzc.zzc(zzrVar2.zze, zzrVar2.zzb)) : zzfmp.zza(this.zza, zzflqVar.zzu);
        }
        com.google.android.gms.ads.internal.client.zzr zzrVar3 = zzrVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjm)).booleanValue() && zzflqVar.zzag) {
            ((zzfnh) zzengVar.zzb).zzb(this.zza, zzrVar3, zzfmjVar.zzd, zzflqVar.zzv.toString(), com.google.android.gms.ads.internal.util.zzbp.zzm(zzflqVar.zzs), (zzbwm) zzengVar.zzc);
        } else {
            ((zzfnh) zzengVar.zzb).zzg(this.zza, zzrVar3, zzfmjVar.zzd, zzflqVar.zzv.toString(), com.google.android.gms.ads.internal.util.zzbp.zzm(zzflqVar.zzs), (zzbwm) zzengVar.zzc);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, final zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        final View viewZza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjm)).booleanValue() && zzflqVar.zzag) {
            zzbwp zzbwpVarZzc = ((zzfnh) zzengVar.zzb).zzc();
            if (zzbwpVarZzc == null) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzf("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad.");
                throw new zzfmq(new Exception("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."));
            }
            try {
                viewZza = (View) vb7.G(zzbwpVarZzc.zze());
                boolean zZzf = zzbwpVarZzc.zzf();
                if (viewZza == null) {
                    throw new zzfmq(new Exception("BannerAdapterWrapper interscrollerView should not be null"));
                }
                if (zZzf) {
                    try {
                        viewZza = (View) zzheh.zzj(zzheh.zza(null), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeof
                            @Override // com.google.android.gms.internal.ads.zzhdo
                            public final /* synthetic */ zu5 zza(Object obj) {
                                return this.zza.zzc(viewZza, zzflqVar, obj);
                            }
                        }, zzcgv.zzf).get();
                    } catch (InterruptedException | ExecutionException e) {
                        x7c.p(e);
                        return null;
                    }
                }
            } catch (RemoteException e2) {
                x7c.p(e2);
                return null;
            }
        } else {
            viewZza = ((zzfnh) zzengVar.zzb).zza();
        }
        zzcxv zzcxvVar = this.zzb;
        zzczo zzczoVar = new zzczo(zzfmbVar, zzflqVar, zzengVar.zza);
        final zzfnh zzfnhVar = (zzfnh) zzengVar.zzb;
        Objects.requireNonNull(zzfnhVar);
        zzcwr zzcwrVarZzf = zzcxvVar.zzf(zzczoVar, new zzcwx(viewZza, null, new zzcyw() { // from class: com.google.android.gms.internal.ads.zzeog
            @Override // com.google.android.gms.internal.ads.zzcyw
            public final /* synthetic */ com.google.android.gms.ads.internal.client.zzea zza() {
                return zzfnhVar.zzt();
            }
        }, (zzflr) zzflqVar.zzu.get(0)));
        zzcwrVarZzf.zzk().zza(viewZza);
        zzcwrVarZzf.zza().zzq(new zzcue(zzfnhVar), this.zzc);
        ((zzeos) zzengVar.zzc).zzb(zzcwrVarZzf.zzf());
        return zzcwrVarZzf.zzi();
    }

    public final /* synthetic */ zu5 zzc(View view, zzflq zzflqVar, Object obj) {
        return zzheh.zza(zzcyk.zza(this.zza, view, zzflqVar));
    }
}
