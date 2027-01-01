package com.google.android.gms.internal.ads;

import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbvv {
    private final zzbuy zza;
    private zu5 zzb;

    public zzbvv(zzbuy zzbuyVar) {
        this.zza = zzbuyVar;
    }

    private final void zzd() {
        if (this.zzb == null) {
            final zzcha zzchaVar = new zzcha();
            this.zzb = zzchaVar;
            this.zza.zzb(null).zze(new zzche() { // from class: com.google.android.gms.internal.ads.zzbvu
                @Override // com.google.android.gms.internal.ads.zzche
                public final /* synthetic */ void zza(Object obj) {
                    zzchaVar.zzc((zzbuz) obj);
                }
            }, new zzchc() { // from class: com.google.android.gms.internal.ads.zzbvr
                @Override // com.google.android.gms.internal.ads.zzchc
                public final /* synthetic */ void zza() {
                    zzchaVar.zzd(new zzbvb("Cannot get Javascript Engine"));
                }
            });
        }
    }

    public final zzbvy zza(String str, zzbvf zzbvfVar, zzbve zzbveVar) {
        zzd();
        return new zzbvy(this.zzb, "google.afma.activeView.handleUpdate", zzbvfVar, zzbveVar);
    }

    public final void zzb(final String str, final zzbqs zzbqsVar) {
        zzd();
        this.zzb = zzheh.zzj(this.zzb, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzbvs
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                zzbuz zzbuzVar = (zzbuz) obj;
                zzbuzVar.zzm(str, zzbqsVar);
                return zzheh.zza(zzbuzVar);
            }
        }, zzcgv.zzh);
    }

    public final void zzc(final String str, final zzbqs zzbqsVar) {
        this.zzb = zzheh.zzk(this.zzb, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzbvt
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                zzbuz zzbuzVar = (zzbuz) obj;
                zzbuzVar.zzn(str, zzbqsVar);
                return zzbuzVar;
            }
        }, zzcgv.zzh);
    }
}
