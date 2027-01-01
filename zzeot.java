package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeot extends zzcdd implements zzdfm {
    private zzcde zza;
    private zzdfl zzb;
    private zzdmu zzc;

    @Override // com.google.android.gms.internal.ads.zzdfm
    public final synchronized void zza(zzdfl zzdflVar) {
        this.zzb = zzdflVar;
    }

    public final synchronized void zzb(zzcde zzcdeVar) {
        this.zza = zzcdeVar;
    }

    public final synchronized void zzc(zzdmu zzdmuVar) {
        this.zzc = zzdmuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final synchronized void zze(lp4 lp4Var) throws RemoteException {
        zzdmu zzdmuVar = this.zzc;
        if (zzdmuVar != null) {
            final zzeng zzengVar = ((zzert) zzdmuVar).zzc;
            final zzflq zzflqVar = ((zzert) zzdmuVar).zzb;
            final zzfmb zzfmbVar = ((zzert) zzdmuVar).zza;
            final zzert zzertVar = (zzert) zzdmuVar;
            ((zzert) zzdmuVar).zzd.zzc().execute(new Runnable(zzertVar, zzfmbVar, zzflqVar, zzengVar) { // from class: com.google.android.gms.internal.ads.zzers
                private final /* synthetic */ zzfmb zza;
                private final /* synthetic */ zzflq zzb;
                private final /* synthetic */ zzeng zzc;

                {
                    this.zza = zzfmbVar;
                    this.zzb = zzflqVar;
                    this.zzc = zzengVar;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzerw.zze(this.zza, this.zzb, this.zzc);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final synchronized void zzf(lp4 lp4Var, int i2) throws RemoteException {
        zzdmu zzdmuVar = this.zzc;
        if (zzdmuVar != null) {
            String str = ((zzert) zzdmuVar).zzc.zza;
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Fail to initialize adapter ".concat(String.valueOf(str)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final synchronized void zzg(lp4 lp4Var) throws RemoteException {
        zzdfl zzdflVar = this.zzb;
        if (zzdflVar != null) {
            zzdflVar.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final synchronized void zzh(lp4 lp4Var) throws RemoteException {
        zzcde zzcdeVar = this.zza;
        if (zzcdeVar != null) {
            ((zzerv) zzcdeVar).zza.zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final synchronized void zzi(lp4 lp4Var) throws RemoteException {
        zzcde zzcdeVar = this.zza;
        if (zzcdeVar != null) {
            ((zzerv) zzcdeVar).zzd.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final synchronized void zzj(lp4 lp4Var) throws RemoteException {
        zzcde zzcdeVar = this.zza;
        if (zzcdeVar != null) {
            zzcdeVar.zzj(lp4Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final synchronized void zzk(lp4 lp4Var, zzcdf zzcdfVar) throws RemoteException {
        zzcde zzcdeVar = this.zza;
        if (zzcdeVar != null) {
            ((zzerv) zzcdeVar).zzd.zzb(zzcdfVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final synchronized void zzl(lp4 lp4Var) throws RemoteException {
        zzcde zzcdeVar = this.zza;
        if (zzcdeVar != null) {
            ((zzerv) zzcdeVar).zzb.onAdClicked();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final synchronized void zzm(lp4 lp4Var, int i2) throws RemoteException {
        zzdfl zzdflVar = this.zzb;
        if (zzdflVar != null) {
            zzdflVar.zzb(i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final synchronized void zzn(lp4 lp4Var) throws RemoteException {
        zzcde zzcdeVar = this.zza;
        if (zzcdeVar != null) {
            ((zzerv) zzcdeVar).zzc.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final synchronized void zzo(lp4 lp4Var) throws RemoteException {
        zzcde zzcdeVar = this.zza;
        if (zzcdeVar != null) {
            ((zzerv) zzcdeVar).zzc.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final synchronized void zzp(lp4 lp4Var) throws RemoteException {
        zzcde zzcdeVar = this.zza;
        if (zzcdeVar != null) {
            ((zzerv) zzcdeVar).zzd.zzb(null);
        }
    }
}
