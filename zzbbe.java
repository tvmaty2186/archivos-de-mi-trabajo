package com.google.android.gms.internal.ads;

import java.io.File;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbbe implements zzgbo {
    final /* synthetic */ zzfzs zza;

    public zzbbe(zzbbg zzbbgVar, zzfzs zzfzsVar) {
        this.zza = zzfzsVar;
        Objects.requireNonNull(zzbbgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final boolean zza(File file) {
        try {
            return this.zza.zza(file);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }
}
