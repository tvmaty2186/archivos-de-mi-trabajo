package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhar extends zzgxa {
    final transient zzgwr zza;

    public zzhar(Map map, zzgwr zzgwrVar) {
        super(map);
        this.zza = zzgwrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgxa, com.google.android.gms.internal.ads.zzgxr
    public final /* bridge */ /* synthetic */ Collection zzc() {
        return (List) this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgxr, com.google.android.gms.internal.ads.zzgxu
    public final Set zzh() {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgxr, com.google.android.gms.internal.ads.zzgxu
    public final Map zzl() {
        return zzm();
    }
}
