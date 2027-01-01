package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcov implements zzipf {
    private final zzcoq zza;

    private zzcov(zzcoq zzcoqVar) {
        this.zza = zzcoqVar;
    }

    public static zzcov zzc(zzcoq zzcoqVar) {
        return new zzcov(zzcoqVar);
    }

    public static Context zzd(zzcoq zzcoqVar) {
        Context contextZzb = zzcoqVar.zzb();
        zzipn.zzb(contextZzb);
        return contextZzb;
    }

    public final Context zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
