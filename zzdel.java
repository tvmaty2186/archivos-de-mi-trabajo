package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdel extends zzdka implements zzdeg {
    public zzdel(Set set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzdeg
    public final void zzc(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzs(new zzdjz() { // from class: com.google.android.gms.internal.ads.zzdek
            @Override // com.google.android.gms.internal.ads.zzdjz
            public final /* synthetic */ void zza(Object obj) {
                ((zzdes) obj).zzj(zzeVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdeg
    public final void zzd(final zzdoy zzdoyVar) {
        zzs(new zzdjz() { // from class: com.google.android.gms.internal.ads.zzdei
            @Override // com.google.android.gms.internal.ads.zzdjz
            public final /* synthetic */ void zza(Object obj) {
                zzdes zzdesVar = (zzdes) obj;
                String message = zzdoyVar.getMessage();
                if (message == null) {
                    message = "Internal show error.";
                }
                zzdesVar.zzj(zzfnl.zzd(12, message, null));
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdeg
    public final void zze() {
        zzs(zzdej.zza);
    }
}
