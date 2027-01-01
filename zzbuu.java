package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbuu implements zzchc {
    final /* synthetic */ zzbus zza;

    public zzbuu(zzbux zzbuxVar, zzbus zzbusVar) {
        this.zza = zzbusVar;
        Objects.requireNonNull(zzbuxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zza() {
        com.google.android.gms.ads.internal.util.zze.zza("Rejecting reference for JS Engine.");
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziS)).booleanValue();
        zzbus zzbusVar = this.zza;
        if (zBooleanValue) {
            zzbusVar.zzh(new IllegalStateException("Unable to create JS engine reference."), "SdkJavascriptFactory.createNewReference.FailureCallback");
        } else {
            zzbusVar.zzg();
        }
    }
}
