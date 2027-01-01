package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfbs implements zzfdt {
    public final zzflp zza;

    public zzfbs(zzflp zzflpVar) {
        this.zza = zzflpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdt
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        zzflp zzflpVar = this.zza;
        if (zzflpVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznO)).booleanValue()) {
                return;
            }
            bundle.putBoolean("render_in_browser", zzflpVar.zzb());
            bundle.putBoolean("disable_ml", zzflpVar.zzc());
        }
    }
}
