package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class zznr {
    private final zzka zza;

    @Deprecated
    public zznr(Context context, zznn zznnVar) {
        this.zza = new zzka(context, zznnVar);
    }

    @Deprecated
    public final zznr zza(final zzabr zzabrVar) {
        zzka zzkaVar = this.zza;
        zzgvz.zzh(!zzkaVar.zzw);
        zzabrVar.getClass();
        zzkaVar.zze = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzjx
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                int i2 = zzka.zzB;
                return zzabrVar;
            }
        };
        return this;
    }

    @Deprecated
    public final zznr zzb(final zzmg zzmgVar) {
        zzka zzkaVar = this.zza;
        zzgvz.zzh(!zzkaVar.zzw);
        zzmgVar.getClass();
        zzkaVar.zzf = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzjy
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                int i2 = zzka.zzB;
                return zzmgVar;
            }
        };
        return this;
    }

    @Deprecated
    public final zzns zzc() {
        zzka zzkaVar = this.zza;
        zzgvz.zzh(!zzkaVar.zzw);
        zzkaVar.zzw = true;
        return new zzns(zzkaVar);
    }
}
