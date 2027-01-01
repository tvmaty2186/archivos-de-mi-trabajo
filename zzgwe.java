package com.google.android.gms.internal.ads;

import defpackage.ij6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgwe extends zzgvx {
    private final Object zza;

    public zzgwe(Object obj) {
        this.zza = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgwe) {
            return this.zza.equals(((zzgwe) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        String string = this.zza.toString();
        return ij6.q(new StringBuilder(string.length() + 13), "Optional.of(", string, ")");
    }

    @Override // com.google.android.gms.internal.ads.zzgvx
    public final Object zza(Object obj) {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgvx
    public final zzgvx zzb(zzgvq zzgvqVar) {
        Object objApply = zzgvqVar.apply(this.zza);
        zzgvz.zzj(objApply, "the Function passed to Optional.transform() must not return null.");
        return new zzgwe(objApply);
    }
}
