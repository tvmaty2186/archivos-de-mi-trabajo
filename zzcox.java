package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcox implements zzipf {
    private final zzcoq zza;

    private zzcox(zzcoq zzcoqVar) {
        this.zza = zzcoqVar;
    }

    public static zzcox zzc(zzcoq zzcoqVar) {
        return new zzcox(zzcoqVar);
    }

    public static Context zzd(zzcoq zzcoqVar) {
        Context contextZza = zzcoqVar.zza();
        zzipn.zzb(contextZza);
        return contextZza;
    }

    public final Context zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
