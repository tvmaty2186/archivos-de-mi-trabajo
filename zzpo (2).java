package com.google.ads.interactivemedia.v3.internal;

import defpackage.ij6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzpo extends zzpl {
    private final Object zza;

    public zzpo(Object obj) {
        this.zza = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpl
    public final boolean equals(Object obj) {
        if (obj instanceof zzpo) {
            return this.zza.equals(((zzpo) obj).zza);
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpl
    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        String string = this.zza.toString();
        return ij6.q(new StringBuilder(string.length() + 13), "Optional.of(", string, ")");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpl
    public final boolean zza() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpl
    public final Object zzb() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpl
    public final Object zzc(Object obj) {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpl
    public final Object zzd() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpl
    public final zzpl zze(zzpg zzpgVar) {
        Object objApply = zzpgVar.apply(this.zza);
        zzpn.zzf(objApply, "the Function passed to Optional.transform() must not return null.");
        return new zzpo(objApply);
    }
}
