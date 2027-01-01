package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbso implements zzhdo {
    final /* synthetic */ zzbsg zza;

    public zzbso(zzbss zzbssVar, zzbsg zzbsgVar) {
        this.zza = zzbsgVar;
        Objects.requireNonNull(zzbssVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* bridge */ /* synthetic */ zu5 zza(Object obj) throws Exception {
        zzcha zzchaVar = new zzcha();
        ((zzbsm) obj).zze(this.zza, new zzbsn(this, zzchaVar));
        return zzchaVar;
    }
}
