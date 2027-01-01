package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdwh implements zzbqs {
    final /* synthetic */ zzdwi zza;
    private final WeakReference zzb;
    private final String zzc;
    private final zzbqs zzd;

    public /* synthetic */ zzdwh(zzdwi zzdwiVar, WeakReference weakReference, String str, zzbqs zzbqsVar, byte[] bArr) {
        Objects.requireNonNull(zzdwiVar);
        this.zza = zzdwiVar;
        this.zzb = weakReference;
        this.zzc = str;
        this.zzd = zzbqsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final void zza(Object obj, Map map) {
        Object obj2 = this.zzb.get();
        if (obj2 == null) {
            this.zza.zze(this.zzc, this);
        } else {
            this.zzd.zza(obj2, map);
        }
    }
}
