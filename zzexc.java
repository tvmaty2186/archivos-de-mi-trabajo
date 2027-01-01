package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzexc implements zzfdv {
    private final Executor zza;
    private final zzcgh zzb;

    public zzexc(Executor executor, zzcgh zzcghVar) {
        this.zza = executor;
        this.zzb = zzcghVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzea)).booleanValue()) {
            return zzheh.zza(new zzexd(null));
        }
        zzcgh zzcghVar = this.zzb;
        return zzheh.zzk(zzcghVar.zzr(), zzexb.zza, this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 10;
    }
}
