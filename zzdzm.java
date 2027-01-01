package com.google.android.gms.internal.ads;

import io.bidmachine.protobuf.EventTypeExtended;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdzm implements zzdhi, zzdfq, zzdef, zzdew, com.google.android.gms.ads.internal.client.zza, zzdjt {
    private final zzbiq zza;
    private boolean zzb = false;

    public zzdzm(zzbiq zzbiqVar, zzfjl zzfjlVar) {
        this.zza = zzbiqVar;
        zzbiqVar.zzc(2);
        if (zzfjlVar != null) {
            zzbiqVar.zzc(EventTypeExtended.EVENT_TYPE_CLICK_BY_SOURCE_VALUE);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final synchronized void onAdClicked() {
        boolean z = this.zzb;
        zzbiq zzbiqVar = this.zza;
        if (z) {
            zzbiqVar.zzc(8);
        } else {
            zzbiqVar.zzc(7);
            this.zzb = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdef
    public final void zzdK(com.google.android.gms.ads.internal.client.zze zzeVar) {
        switch (zzeVar.zza) {
            case 1:
                this.zza.zzc(101);
                break;
            case 2:
                this.zza.zzc(102);
                break;
            case 3:
                this.zza.zzc(5);
                break;
            case 4:
                this.zza.zzc(103);
                break;
            case 5:
                this.zza.zzc(104);
                break;
            case 6:
                this.zza.zzc(105);
                break;
            case 7:
                this.zza.zzc(106);
                break;
            default:
                this.zza.zzc(4);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdR(final zzfmb zzfmbVar) {
        this.zza.zzb(new zzbip() { // from class: com.google.android.gms.internal.ads.zzdzl
            @Override // com.google.android.gms.internal.ads.zzbip
            public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                zzbiw.zza.zzb zzbVarZzcd = zzaVar.zzY().zzcd();
                zzbiw.zzi.zza zzaVarZzcd = zzaVar.zzY().zzp().zzcd();
                zzaVarZzcd.zzd(zzfmbVar.zzb.zzb.zzb);
                zzbVarZzcd.zzr(zzaVarZzcd);
                zzaVar.zzaa(zzbVarZzcd);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final synchronized void zzds() {
        this.zza.zzc(6);
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final void zzg() {
        this.zza.zzc(3);
    }

    @Override // com.google.android.gms.internal.ads.zzdjt
    public final void zzj(final zzbiw.zzb zzbVar) {
        zzbip zzbipVar = new zzbip() { // from class: com.google.android.gms.internal.ads.zzdzi
            @Override // com.google.android.gms.internal.ads.zzbip
            public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                zzaVar.zzar(zzbVar);
            }
        };
        zzbiq zzbiqVar = this.zza;
        zzbiqVar.zzb(zzbipVar);
        zzbiqVar.zzc(1103);
    }

    @Override // com.google.android.gms.internal.ads.zzdjt
    public final void zzk(final zzbiw.zzb zzbVar) {
        zzbip zzbipVar = new zzbip() { // from class: com.google.android.gms.internal.ads.zzdzj
            @Override // com.google.android.gms.internal.ads.zzbip
            public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                zzaVar.zzar(zzbVar);
            }
        };
        zzbiq zzbiqVar = this.zza;
        zzbiqVar.zzb(zzbipVar);
        zzbiqVar.zzc(1102);
    }

    @Override // com.google.android.gms.internal.ads.zzdjt
    public final void zzl(final zzbiw.zzb zzbVar) {
        zzbip zzbipVar = new zzbip() { // from class: com.google.android.gms.internal.ads.zzdzk
            @Override // com.google.android.gms.internal.ads.zzbip
            public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                zzaVar.zzar(zzbVar);
            }
        };
        zzbiq zzbiqVar = this.zza;
        zzbiqVar.zzb(zzbipVar);
        zzbiqVar.zzc(1104);
    }

    @Override // com.google.android.gms.internal.ads.zzdjt
    public final void zzm(boolean z) {
        this.zza.zzc(true != z ? 1106 : 1105);
    }

    @Override // com.google.android.gms.internal.ads.zzdjt
    public final void zzn(boolean z) {
        this.zza.zzc(true != z ? 1108 : 1107);
    }

    @Override // com.google.android.gms.internal.ads.zzdjt
    public final void zzo() {
        this.zza.zzc(1109);
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdQ(zzcch zzcchVar) {
    }
}
