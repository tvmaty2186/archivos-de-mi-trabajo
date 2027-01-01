package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhef {
    private final boolean zza;
    private final zzgzb zzb;

    public /* synthetic */ zzhef(boolean z, zzgzb zzgzbVar, byte[] bArr) {
        this.zza = z;
        this.zzb = zzgzbVar;
    }

    public final zu5 zza(Callable callable, Executor executor) {
        return new zzhdu(this.zzb, this.zza, executor, callable);
    }
}
