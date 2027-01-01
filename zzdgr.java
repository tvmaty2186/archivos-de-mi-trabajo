package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdgr extends zzdka implements zzdew, zzdgb {
    private final zzflq zzb;
    private final AtomicBoolean zzc;
    private final zzfmb zzd;

    public zzdgr(Set set, zzflq zzflqVar, zzfmb zzfmbVar) {
        super(set);
        this.zzc = new AtomicBoolean();
        this.zzb = zzflqVar;
        this.zzd = zzfmbVar;
    }

    private final void zzb() {
        final com.google.android.gms.ads.internal.client.zzt zztVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjk)).booleanValue() && (zztVar = this.zzb.zzae) != null && zztVar.zza == 3 && this.zzc.compareAndSet(false, true)) {
            zzs(new zzdjz() { // from class: com.google.android.gms.internal.ads.zzdgq
                @Override // com.google.android.gms.internal.ads.zzdjz
                public final /* synthetic */ void zza(Object obj) {
                    ((zzdgt) obj).zzm(zztVar);
                }
            });
        }
    }

    public final void zza(final com.google.android.gms.ads.internal.client.zzt zztVar) {
        if (com.google.android.gms.ads.nonagon.signalgeneration.zzv.zza(this.zzd) && this.zzb.zzaB && this.zzc.compareAndSet(false, true)) {
            zzs(new zzdjz() { // from class: com.google.android.gms.internal.ads.zzdgp
                @Override // com.google.android.gms.internal.ads.zzdjz
                public final /* synthetic */ void zza(Object obj) {
                    ((zzdgt) obj).zzm(zztVar);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final void zzds() {
        int i2 = this.zzb.zzb;
        if (i2 == 2 || i2 == 5 || i2 == 4 || i2 == 6 || i2 == 7) {
            zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdgb
    public final void zzl() {
        if (this.zzb.zzb == 1) {
            zzb();
        }
    }
}
