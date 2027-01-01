package com.google.android.gms.internal.ads;

import java.io.File;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzghx {
    private final ExecutorService zza;

    public zzghx(ExecutorService executorService) {
        this.zza = executorService;
    }

    public final zzgho zza(File file, zziii zziiiVar, zzgvq zzgvqVar) {
        return new zzghw(file, this.zza, new zzghu(zziiiVar), zzgvqVar);
    }

    public final zzgho zzb(File file, byte[] bArr, zzgvq zzgvqVar) {
        return new zzghw(file, this.zza, new zzghq(bArr), zzgvqVar);
    }
}
