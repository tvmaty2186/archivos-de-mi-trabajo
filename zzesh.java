package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.AdError;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzesh extends zzbwl {
    private final zzdea zza;
    private final zzdmh zzb;
    private final zzdeu zzc;
    private final zzdfj zzd;
    private final zzdfo zze;
    private final zzdjg zzf;
    private final zzdgn zzg;
    private final zzdnf zzh;
    private final zzdjc zzi;
    private final zzdep zzj;

    public zzesh(zzdea zzdeaVar, zzdmh zzdmhVar, zzdeu zzdeuVar, zzdfj zzdfjVar, zzdfo zzdfoVar, zzdjg zzdjgVar, zzdgn zzdgnVar, zzdnf zzdnfVar, zzdjc zzdjcVar, zzdep zzdepVar) {
        this.zza = zzdeaVar;
        this.zzb = zzdmhVar;
        this.zzc = zzdeuVar;
        this.zzd = zzdfjVar;
        this.zze = zzdfoVar;
        this.zzf = zzdjgVar;
        this.zzg = zzdgnVar;
        this.zzh = zzdnfVar;
        this.zzi = zzdjcVar;
        this.zzj = zzdepVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zze() {
        this.zza.onAdClicked();
        this.zzb.zzdv();
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzf() {
        this.zzg.zzdX(4);
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzh() {
        this.zzd.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzi() {
        this.zzg.zzh();
        this.zzi.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzj() {
        this.zze.zzg();
    }

    public void zzk() {
        this.zzc.zza();
        this.zzi.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzl(String str, String str2) {
        this.zzf.zzb(str, str2);
    }

    public void zzn() {
        this.zzh.zzb();
    }

    public void zzo() {
        this.zzh.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzq() {
        this.zzh.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    @Deprecated
    public final void zzs(int i2) throws RemoteException {
        zzy(new com.google.android.gms.ads.internal.client.zze(i2, "", AdError.UNDEFINED_DOMAIN, null, null));
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzu() throws RemoteException {
        this.zzh.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzv(String str) {
        zzy(new com.google.android.gms.ads.internal.client.zze(0, str, AdError.UNDEFINED_DOMAIN, null, null));
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzy(com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zzj.zzc(zzfnl.zzc(8, zzeVar));
    }

    public void zzt() throws RemoteException {
    }

    public void zzz() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzg(int i2) {
    }

    public void zzp(zzcdf zzcdfVar) {
    }

    public void zzr(zzcdj zzcdjVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzx(com.google.android.gms.ads.internal.client.zze zzeVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzm(zzbnx zzbnxVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzw(int i2, String str) {
    }
}
