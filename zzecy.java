package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzecy extends zzbsw {
    final /* synthetic */ Object zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzfrj zzd;
    final /* synthetic */ zzcha zze;
    final /* synthetic */ zzedh zzf;

    public zzecy(zzedh zzedhVar, Object obj, String str, long j, zzfrj zzfrjVar, zzcha zzchaVar) {
        this.zza = obj;
        this.zzb = str;
        this.zzc = j;
        this.zzd = zzfrjVar;
        this.zze = zzchaVar;
        Objects.requireNonNull(zzedhVar);
        this.zzf = zzedhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbsx
    public final void zze() {
        synchronized (this.zza) {
            zzedh zzedhVar = this.zzf;
            String str = this.zzb;
            zzedhVar.zzm(str, true, "", (int) (com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - this.zzc));
            zzedhVar.zzr().zzb(str);
            zzedhVar.zzs().zzb(str);
            zzfrw zzfrwVarZzt = zzedhVar.zzt();
            zzfrj zzfrjVar = this.zzd;
            zzfrjVar.zzd(true);
            zzfrwVarZzt.zzb(zzfrjVar.zzm());
            this.zze.zzc(Boolean.TRUE);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbsx
    public final void zzf(String str) {
        synchronized (this.zza) {
            zzedh zzedhVar = this.zzf;
            String str2 = this.zzb;
            zzedhVar.zzm(str2, false, str, (int) (com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - this.zzc));
            zzedhVar.zzr().zzc(str2, "error");
            zzedhVar.zzs().zzc(str2, "error");
            zzfrw zzfrwVarZzt = zzedhVar.zzt();
            zzfrj zzfrjVar = this.zzd;
            zzfrjVar.zzk(str);
            zzfrjVar.zzd(false);
            zzfrwVarZzt.zzb(zzfrjVar.zzm());
            this.zze.zzc(Boolean.FALSE);
        }
    }
}
