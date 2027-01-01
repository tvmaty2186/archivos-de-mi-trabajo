package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcpl implements zzipf {
    private final zzipo zza;

    private zzcpl(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzcpl zza(zzipo zzipoVar) {
        return new zzcpl(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context contextZza = ((zzcox) this.zza).zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznn)).booleanValue()) {
            return com.google.android.gms.ads.internal.util.client.zzf.zzf(contextZza);
        }
        return null;
    }
}
