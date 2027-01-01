package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzanj implements zzahr {
    final /* synthetic */ zzank zza;

    public /* synthetic */ zzanj(zzank zzankVar, byte[] bArr) {
        Objects.requireNonNull(zzankVar);
        this.zza = zzankVar;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        zzank zzankVar = this.zza;
        return zzankVar.zzf().zzh(zzankVar.zzg());
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        zzank zzankVar = this.zza;
        long jZzd = zzankVar.zzd() + BigInteger.valueOf(zzankVar.zzf().zzi(j)).multiply(BigInteger.valueOf(zzankVar.zze() - zzankVar.zzd())).divide(BigInteger.valueOf(zzankVar.zzg())).longValue();
        String str = zzfq.zza;
        zzahs zzahsVar = new zzahs(j, Math.max(zzankVar.zzd(), Math.min(jZzd - 30000, zzankVar.zze() - 1)));
        return new zzahp(zzahsVar, zzahsVar);
    }
}
