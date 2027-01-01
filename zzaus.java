package com.google.android.gms.internal.ads;

import java.io.File;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaus implements zzauv {
    final /* synthetic */ File zza;

    public zzaus(zzauw zzauwVar, File file) {
        this.zza = file;
        Objects.requireNonNull(zzauwVar);
    }

    @Override // com.google.android.gms.internal.ads.zzauv
    public final File zza() {
        return this.zza;
    }
}
