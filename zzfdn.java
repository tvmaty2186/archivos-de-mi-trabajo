package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfdn implements zzfdv {
    private final boolean zza;

    public zzfdn(@Nullable zzfjl zzfjlVar) {
        this.zza = zzfjlVar != null;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return zzheh.zza(new zzfdm(this.zza, null));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 36;
    }
}
