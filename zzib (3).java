package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzib implements zzhv {
    private final Context zza;
    private final zzhv zzb;

    public zzib(Context context) {
        zzid zzidVar = new zzid();
        this.zza = context.getApplicationContext();
        this.zzb = zzidVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    public final /* bridge */ /* synthetic */ zzhw zza() {
        return new zzic(this.zza, this.zzb.zza());
    }
}
