package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzerg extends zzesh {
    private final zzdms zza;

    public zzerg(zzdea zzdeaVar, zzdmh zzdmhVar, zzdeu zzdeuVar, zzdfj zzdfjVar, zzdfo zzdfoVar, zzdep zzdepVar, zzdjg zzdjgVar, zzdnf zzdnfVar, zzdgn zzdgnVar, zzdms zzdmsVar, zzdjc zzdjcVar) {
        super(zzdeaVar, zzdmhVar, zzdeuVar, zzdfjVar, zzdfoVar, zzdjgVar, zzdgnVar, zzdnfVar, zzdjcVar, zzdepVar);
        this.zza = zzdmsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzesh, com.google.android.gms.internal.ads.zzbwm
    public final void zzn() {
        this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzesh, com.google.android.gms.internal.ads.zzbwm
    public final void zzo() {
        this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzesh, com.google.android.gms.internal.ads.zzbwm
    public final void zzp(zzcdf zzcdfVar) {
        this.zza.zzb(zzcdfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzesh, com.google.android.gms.internal.ads.zzbwm
    public final void zzr(zzcdj zzcdjVar) throws RemoteException {
        this.zza.zzb(new zzcdf(zzcdjVar.zze(), zzcdjVar.zzf()));
    }

    @Override // com.google.android.gms.internal.ads.zzesh, com.google.android.gms.internal.ads.zzbwm
    public final void zzt() throws RemoteException {
        this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzesh, com.google.android.gms.internal.ads.zzbwm
    public final void zzz() throws RemoteException {
        this.zza.zzb(null);
    }
}
