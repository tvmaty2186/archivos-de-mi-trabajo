package com.google.android.gms.internal.ads;

import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfpa {
    private final zzfos zza;
    private final zu5 zzb;
    private boolean zzc = false;
    private boolean zzd = false;

    public zzfpa(final zzfny zzfnyVar, final zzfor zzforVar, final zzfos zzfosVar) {
        this.zza = zzfosVar;
        this.zzb = zzheh.zzh(zzheh.zzj(zzforVar.zza(zzfosVar), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzfoz
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzc(zzforVar, zzfnyVar, zzfosVar, (zzfoh) obj);
            }
        }, zzfosVar.zza()), Exception.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzfox
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzd(zzforVar, (Exception) obj);
            }
        }, zzfosVar.zza());
    }

    public final synchronized void zza(zzhed zzhedVar) {
        zzfos zzfosVar = this.zza;
        zzheh.zzs(zzheh.zzj(this.zzb, zzfoy.zza, zzfosVar.zza()), zzhedVar, zzfosVar.zza());
    }

    public final synchronized zu5 zzb(zzfos zzfosVar) {
        if (!this.zzd && !this.zzc) {
            zzfos zzfosVar2 = this.zza;
            if (zzfosVar2.zzb() != null && zzfosVar.zzb() != null && zzfosVar2.zzb().equals(zzfosVar.zzb())) {
                this.zzc = true;
                return this.zzb;
            }
        }
        return null;
    }

    public final /* synthetic */ zu5 zzc(zzfor zzforVar, zzfny zzfnyVar, zzfos zzfosVar, zzfoh zzfohVar) {
        synchronized (this) {
            try {
                this.zzd = true;
                zzforVar.zzb(zzfohVar);
                if (this.zzc) {
                    return zzheh.zza(new zzfoq(zzfohVar, zzfosVar));
                }
                zzfnyVar.zzb(zzfosVar.zzb(), zzfohVar);
                return zzheh.zza(null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ zu5 zzd(zzfor zzforVar, Exception exc) {
        synchronized (this) {
            this.zzd = true;
            throw exc;
        }
    }
}
