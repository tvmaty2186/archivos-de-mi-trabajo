package com.google.ads.interactivemedia.v3.internal;

import java.io.File;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzhe implements zzol {
    final /* synthetic */ zzna zza;

    public zzhe(zzhg zzhgVar, zzna zznaVar) {
        this.zza = zznaVar;
        Objects.requireNonNull(zzhgVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzol
    public final boolean zza(File file) {
        try {
            return this.zza.zza(file);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }
}
