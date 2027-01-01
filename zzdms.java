package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdms extends zzdka implements zzbrm {
    public zzdms(Set set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzbrm
    public final synchronized void zza() {
        zzs(zzdmr.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrm
    public final void zzb(@Nullable final zzcdf zzcdfVar) {
        zzs(new zzdjz() { // from class: com.google.android.gms.internal.ads.zzdmp
            @Override // com.google.android.gms.internal.ads.zzdjz
            public final /* synthetic */ void zza(Object obj) {
                ((zzbrm) obj).zzb(zzcdfVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbrm
    public final void zzc() {
        zzs(zzdmq.zza);
    }
}
