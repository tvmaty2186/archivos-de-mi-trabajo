package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfja implements zzgvq {
    final /* synthetic */ zzfjd zza;

    public zzfja(zzfjd zzfjdVar) {
        Objects.requireNonNull(zzfjdVar);
        this.zza = zzfjdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgvq
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object apply(@NullableDecl Object obj) {
        zzcch zzcchVar = (zzcch) obj;
        zzfjb zzfjbVar = new zzfjb(zzcchVar, new zzfok(zzcchVar.zzj), null);
        zzfjd zzfjdVar = this.zza;
        zzfjdVar.zzd(zzfjbVar);
        return zzfjdVar.zzc();
    }
}
