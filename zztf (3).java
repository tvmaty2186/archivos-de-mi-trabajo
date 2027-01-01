package com.google.ads.interactivemedia.v3.internal;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zztf extends zztg {
    final /* synthetic */ zzth zza;
    private final Callable zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zztf(zzth zzthVar, Callable callable, Executor executor) {
        super(zzthVar, executor);
        Objects.requireNonNull(zzthVar);
        this.zza = zzthVar;
        this.zzc = callable;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztz
    public final Object zza() throws Exception {
        return this.zzc.call();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztg
    public final void zzb(Object obj) {
        this.zza.zza(obj);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztz
    public final String zzc() {
        return this.zzc.toString();
    }
}
