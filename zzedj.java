package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzedj implements zzdlk {
    private final Bundle zza = new Bundle();

    @Override // com.google.android.gms.internal.ads.zzdlk
    public final synchronized void zza(String str) {
        this.zza.putInt(str, 1);
    }

    @Override // com.google.android.gms.internal.ads.zzdlk
    public final synchronized void zzb(String str) {
        this.zza.putInt(str, 2);
    }

    @Override // com.google.android.gms.internal.ads.zzdlk
    public final synchronized void zzc(String str, String str2) {
        this.zza.putInt(str, 3);
    }

    public final synchronized Bundle zzg() {
        return new Bundle(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdlk
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzdlk
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.zzdlk
    public final void zzd(String str) {
    }
}
