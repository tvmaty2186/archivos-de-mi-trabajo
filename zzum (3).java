package com.google.ads.interactivemedia.v3.internal;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzum extends zztz {
    final /* synthetic */ zzun zza;
    private final Callable zzb;

    public zzum(zzun zzunVar, Callable callable) {
        Objects.requireNonNull(zzunVar);
        this.zza = zzunVar;
        callable.getClass();
        this.zzb = callable;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztz
    public final Object zza() throws Exception {
        return this.zzb.call();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztz
    public final String zzc() {
        return this.zzb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztz
    public final boolean zzd() {
        return this.zza.isDone();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztz
    public final void zzf(Object obj) {
        this.zza.zza(obj);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztz
    public final void zzg(Throwable th) {
        this.zza.zzb(th);
    }
}
